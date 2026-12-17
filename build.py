#!/usr/bin/env python3
"""Rebuild e23+Wok from two known inputs, without recompiling the game decompile."""
import argparse, hashlib, json, os, shutil, struct, subprocess, tempfile
from pathlib import Path
from zipfile import ZipFile, ZipInfo, ZIP_DEFLATED
from tools.pes_metadata import MANIFEST, brand_e23, fields
ROOT=Path(__file__).resolve().parent
BASE='12e506208cf6ba75154c73b536c9a33c65a2b5da9cb9f0ebdc6e6849b24b457d'
DONOR='d5f4d676d2e4dd54ae6e41ab4cdd85009de14859959e02c35b24a30e5915f2db'
NAME='e23_PES2016_Online_LAN_Options'
PRIOR=ROOT/'inputs/previous-release.entries.json'
PRIOR_SHA='74570305af902e2fdbb2ebe2ba647bf00f97c1ce8f391e9bd698bd3b84031473'
PREVIOUS_CHANGED={'zMatchHud.class','PlayerMenuOrder.class'}
CHANGED={'b.class','zOnline.class','zLocal.class','zPlayer.class','zCamera.class','PlayerMenuOrder.class','FontStyles.class',MANIFEST,'c.class','d.class','g.class'}
ADDED={'zOnlineEditor.class','online.txt','zMatchHud.class','zLagCache.class'}
DEPS=ROOT/'tools'/'deps'
def digest(p): return hashlib.sha256(p.read_bytes()).hexdigest()
def run(args): subprocess.run(list(map(str,args)),check=True)
def zip_add(z,n,data):
    info=ZipInfo(n,(2000,1,1,0,0,0)); info.compress_type=ZIP_DEFLATED; info.external_attr=0o100644<<16
    z.writestr(info,data,compresslevel=9)
def jad(z, jar_bytes):
    keys=('MIDlet-Name','MIDlet-Version','MIDlet-Vendor','MIDlet-Icon','MIDlet-1','MIDlet-Build','MIDlet-Delete-Confirm','MIDlet-Permissions-Opt','MicroEdition-Configuration','MicroEdition-Profile')
    attrs=fields(z.read(MANIFEST))
    return ('\r\n'.join([f'{k}: {attrs[k]}' for k in keys if k in attrs]+[f'MIDlet-Jar-URL: {NAME}.jar',f'MIDlet-Jar-Size: {jar_bytes}'])+'\r\n').encode('utf-8')
def main():
    cli=argparse.ArgumentParser(description=__doc__)
    cli.add_argument('--jdk',type=Path,default=os.environ.get('JAVA_HOME'),help='JDK 8 home (or set JAVA_HOME)')
    cli.add_argument('--base',type=Path,default=ROOT/'inputs/e23-base.jar')
    cli.add_argument('--donor',type=Path,default=ROOT/'inputs/wok-donor.jar')
    cli.add_argument('--out',type=Path,default=ROOT/'rebuilt')
    cli.add_argument('--tests',action='store_true')
    a=cli.parse_args()
    for file,expected in [(a.base,BASE),(a.donor,DONOR)]:
        if digest(file)!=expected: cli.error(f'Unrecognized input (SHA-256 mismatch): {file}')
    if not a.jdk: cli.error('Give --jdk or set JAVA_HOME (JDK 8)')
    java=a.jdk/'bin'/('java.exe' if os.name=='nt' else 'java'); javac=a.jdk/'bin'/('javac.exe' if os.name=='nt' else 'javac'); rt=a.jdk/'jre/lib/rt.jar'
    if not (java.is_file() and javac.is_file() and rt.is_file()): cli.error('Expected a full JDK 8')
    a.out.mkdir(parents=True,exist_ok=True)
    for suffix in ('.jar','.jad','.json'):
        if (a.out/(NAME+suffix)).exists(): cli.error('Outputs exist in that folder; choose a fresh --out folder')
    asm=DEPS/'asm-all.jar'
    with tempfile.TemporaryDirectory(prefix='e23port-') as tmp:
        t=Path(tmp).resolve(); tool=t/'tool'; classes=t/'classes'; tool.mkdir(); classes.mkdir()
        run([javac,'-cp',asm,'-d',tool,*sorted(p for p in (ROOT/'source/patch').glob('*.java') if not p.name.startswith('z'))])
        run([java,'-cp',os.pathsep.join(map(str,[asm,tool])),'E23Port',a.base.resolve(),a.donor.resolve(),classes])
        raw=t/'raw'; raw.mkdir()
        classpath=os.pathsep.join(map(str,[classes,a.base.resolve(),DEPS/'microemu-midp.jar']))
        run([javac,'-source','7','-target','7','-Xlint:-options','-cp',classpath,'-d',raw,ROOT/'source/patch/zMatchHud.java',ROOT/'source/patch/zLagCache.java'])
        for helper in ('zMatchHud.class','zLagCache.class'):
            run([java,'-cp',os.pathsep.join(map(str,[asm,tool])),'E23Port','--legacy',raw/helper,a.base.resolve(),classes])
        jar=t/(NAME+'.jar'); final_jad=t/(NAME+'.jad')
        with ZipFile(a.base) as src, ZipFile(a.donor) as donor, ZipFile(jar,'w') as out:
            assert len(src.namelist())==len(set(src.namelist())) and (CHANGED<=set(src.namelist())) and not (ADDED&set(src.namelist()))
            for i in src.infolist():
                n=i.filename
                data=brand_e23(src.read(i)) if n==MANIFEST else (classes/n).read_bytes() if n in CHANGED else src.read(i)
                zip_add(out,n,data)
            zip_add(out,'zOnlineEditor.class',(classes/'zOnlineEditor.class').read_bytes())
            zip_add(out,'online.txt',donor.read('online.txt'))
            for helper in ('zMatchHud.class','zLagCache.class'):
                zip_add(out,helper,(classes/helper).read_bytes())
        with ZipFile(a.base) as src, ZipFile(jar) as out:
            assert out.testzip() is None and len(out.namelist())==len(set(out.namelist()))
            assert set(out.namelist())==set(src.namelist())|ADDED
            assert {n for n in src.namelist() if src.read(n)!=out.read(n)}==CHANGED
            for n in {n for n in CHANGED|ADDED if n.endswith('.class')}:
                data=out.read(n); assert struct.unpack('>IHH',data[:8])==(0xcafebabe,3,45) and b'StackMap' in data, n
            final_jad.write_bytes(jad(out,jar.stat().st_size))
        assert digest(PRIOR)==PRIOR_SHA, 'Previous release entry manifest hash mismatch'
        previous=json.loads(PRIOR.read_text(encoding='utf-8'))
        with ZipFile(jar) as new:
            assert set(new.namelist())==set(previous['entries']), 'Unexpected JAR entry added or removed'
            delta={n for n, h in previous['entries'].items() if hashlib.sha256(new.read(n)).hexdigest()!=h}
            assert delta==PREVIOUS_CHANGED, f'Unexpected previous release delta: {sorted(delta)}'
        report={'previous_release_sha256':previous['jar_sha256'],'changed_vs_previous':sorted(delta),'added_vs_previous':[],'input_e23_sha256':BASE,'input_wok_sha256':DONOR,'jar_sha256':digest(jar),'jar_bytes':jar.stat().st_size,'jad_sha256':digest(final_jad),'changed':sorted(CHANGED),'added':sorted(ADDED),'validation':['SHA-256 input guards','ASM method data-flow analysis','CLDC StackMap and class-version check','ZIP CRC and exact entry/diff allowlists against the baseline and previous playable JAR','Branding applied to both MIDlet names, matched in JAD; JAD uses final JAR length']}
        if a.tests:
            libs=[jar,asm]+[DEPS/n for n in ['microemu-javase.jar','microemu-midp.jar','microemu-cldc.jar','microemu-swing.jar','bluecove.jar']]
            tests=t/'tests'; tests.mkdir(); cp=os.pathsep.join(map(str,libs)); run([javac,'-XDignore.symbol.file','-cp',cp,'-d',tests,*sorted((ROOT/'source/tests').glob('*.java'))]);
            for suite in ('LanEditorTest','PortTest','MatchHudTest','OpponentHudTest','HudRegressionTest','CameraLockTest','LagCacheTest','StaminaTest'):
                run([java,'-Xverify:all','-Djava.awt.headless=true',f'-Duser.home={t}','-cp',str(tests)+os.pathsep+cp,'TestRunner',suite])
            report['validation']+=['Headless Java 8/MicroEmulator LAN editor, targeted port, match HUD/weather, pass receiver across all PLAYER modes, opponent corner HUD, edge/pass/font regressions, Low Memory camera/menu/buffer/RMS and Normal 2D HUD parity, PNG cache routing/lifecycle, and both teams’ stamina tests; Java -Xverify:all']
        for f in (jar,final_jad): shutil.copyfile(f,a.out/f.name)
        (a.out/(NAME+'.json')).write_text(json.dumps(report,indent=2)+'\n',encoding='utf-8')
        print(json.dumps(report,indent=2),flush=True)
if __name__=='__main__': main()
