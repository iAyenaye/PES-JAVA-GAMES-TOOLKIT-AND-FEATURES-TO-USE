"""Java ME suite branding helpers. Do not change a launcher class, vendor, or icon."""
MANIFEST = 'META-INF/MANIFEST.MF'
BRAND = 'ONLINE BY Ayenaye'


def fields(data):
    main = data.decode('utf-8').replace('\r\n', '\n').replace('\r', '\n').split('\n\n', 1)[0]
    return dict(line.split(': ', 1) for line in main.replace('\n ', '').splitlines() if line)


def brand_e23(data):
    # Use exact original field values as a guard. Patch only those CRLF lines; leave all others byte-identical.
    original = fields(data)
    suite, launcher = original['MIDlet-Name'], original['MIDlet-1']
    title, icon, midlet = launcher.split(',', 2)
    if (suite, title, icon, midlet) != ('eFootball 23', 'e23', '/Latifanz/Z/Icon.png', 'a'):
        raise ValueError('Unexpected e23 suite or MIDlet-1. Verify the new target before adapting this template.')
    target = {'MIDlet-Name': suite+' '+BRAND, 'MIDlet-1': title+' '+BRAND+','+icon+','+midlet}
    for k, value in target.items():
        old = f'{k}: {original[k]}\r\n'.encode('utf-8')
        new = f'{k}: {value}\r\n'.encode('utf-8')
        if data.count(old) != 1 or len(new.rstrip(b'\r\n')) > 72:
            raise ValueError('Expected a unique, unfolded e23 manifest line: '+k)
        data = data.replace(old,new,1)
    changed=fields(data)
    if changed != {**original, **target}:
        raise ValueError('Unexpected metadata change')
    return data
