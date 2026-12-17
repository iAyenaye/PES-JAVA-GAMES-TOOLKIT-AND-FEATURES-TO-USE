#!/usr/bin/env python3
"""Read-only PES JAR fingerprint, class/anchor inventory and entry-content diff."""
import argparse
from collections import Counter
import hashlib
import io
import json
from pathlib import Path
import struct
from zipfile import ZipFile

from pes_metadata import MANIFEST, fields

ANCHORS={
    'low_memory':(b'low memory',b'zlowmemory',b'pes2016_low_memory'),
    'camera':(b'camera view',b'pes2016_camera',b'zzcameramode',b'zcamera'),
    'hud':(b'p1/p2',b'zmatchhud',b'fontstyles',b'zopponenthud'),
    'network_settings':(b'zlaneditor',b'zonlineeditor',b'pes.online.address',b'recordstore'),
}


def sha(data):
    return hashlib.sha256(data).hexdigest()


def inventory(path):
    archive=path.read_bytes()
    with ZipFile(io.BytesIO(archive)) as jar:
        names=jar.namelist()
        if len(names)!=len(set(names)):
            raise ValueError('Duplicate JAR entries; refusing ambiguous inventory')
        versions, hints, hashes=Counter(),{key:[] for key in ANCHORS},{}
        for name in sorted(names):
            data=jar.read(name)  # ZIP read checks each entry's CRC.
            hashes[name]=sha(data)
            if not name.endswith('.class'):
                continue
            if data[:4]!=b'\xca\xfe\xba\xbe' or len(data)<8:
                raise ValueError('Invalid classfile: '+name)
            minor,major=struct.unpack('>HH',data[4:8]); versions[f'{major}.{minor}']+=1
            lower=data.lower()
            for topic,terms in ANCHORS.items():
                matched=[word.decode('ascii') for word in terms if word in lower]
                if matched:
                    hints[topic].append({'entry':name,'matched':matched})
        attrs={}; warnings=[]
        try:
            attrs={k:v for k,v in fields(jar.read(MANIFEST)).items() if k.startswith(('MIDlet-','MicroEdition-'))}
        except (KeyError,UnicodeError,ValueError) as e:
            warnings.append('Could not parse Java ME manifest: '+str(e))
        signed=[name for name in sorted(names) if name.upper().startswith('META-INF/') and '/' not in name[9:] and (name.upper().endswith(('.SF','.RSA','.DSA','.EC')) or name[9:].upper().startswith('SIG-'))]
        if signed:
            warnings.append('Signature entries present. Byte changes can invalidate signatures.')
        return {'jar':path.name,'sha256':sha(archive),'bytes':len(archive),'entry_count':len(names),
            'manifest':attrs,'potential_signature_entries':signed,'classfile_versions':dict(versions),
            'candidate_anchors':hints,'warnings':warnings,'entries':hashes}


def main():
    parser=argparse.ArgumentParser(description=__doc__)
    parser.add_argument('jar',type=Path); parser.add_argument('--compare',type=Path,help='Baseline JAR (optional)')
    parser.add_argument('--out',type=Path,help='New JSON file; never overwritten. Default: stdout.')
    args=parser.parse_args()
    try:
        result=inventory(args.jar)
        if args.compare:
            before=inventory(args.compare); a,b=before['entries'],result['entries']
            result['entry_delta']={'baseline_sha256':before['sha256'],'added':sorted(b.keys()-a.keys()),
                'removed':sorted(a.keys()-b.keys()),'changed':sorted(n for n in a.keys()&b.keys() if a[n]!=b[n])}
        text=json.dumps(result,indent=2)+'\n'
        if args.out:
            with args.out.open('x',encoding='utf-8') as out:
                out.write(text)
        else:
            print(text,end='')
    except (OSError,ValueError) as e:
        parser.error(str(e))


if __name__=='__main__':
    main()
