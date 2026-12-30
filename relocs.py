import sys, struct
from elftools.elf.elffile import ELFFile
path=sys.argv[1]
f=open(path,'rb'); data=f.read()
elf=ELFFile(open(path,'rb'))
def v2o(va):
    for s in elf.iter_segments():
        if s['p_type']=='PT_LOAD' and s['p_vaddr']<=va<s['p_vaddr']+s['p_filesz']:
            return s['p_offset']+(va-s['p_vaddr'])
    return None
def rd(va,n=4):
    o=v2o(va)
    return data[o:o+n] if o is not None else None
def cstr(va):
    o=v2o(va)
    if o is None: return None
    e=data.find(b'\0',o)
    try: return data[o:e].decode()
    except: return None
print("SECTIONS")
for sec in elf.iter_sections():
    if sec.name in ('.data.rel.ro','.got','.got.plt','.rel.plt','.rel.dyn','.data','.rodata','.text'):
        print(sec.name, hex(sec['sh_addr']), hex(sec['sh_size']), sec['sh_type'])
for secname in ('.rel.plt','.rel.dyn','.rela.plt','.rela.dyn'):
    sec=elf.get_section_by_name(secname)
    if not sec: continue
    print("RELOCS",secname)
    dynsym=elf.get_section_by_name('.dynsym')
    for rel in sec.iter_relocations():
        sym=dynsym.get_symbol(rel['r_info_sym']) if rel['r_info_sym'] else None
        print(hex(rel['r_offset']), '->', sym.name if sym else '?', 'addend', rel.entry.get('r_addend',''))
for secname in ('.data.rel.ro','.data','.rodata'):
    sec=elf.get_section_by_name(secname)
    if not sec: continue
    print("WORDS",secname)
    base=sec['sh_addr']; blob=sec.data()
    for i in range(0,len(blob)-3,4):
        w=struct.unpack('<I',blob[i:i+4])[0]
        desc=''
        s=cstr(w)
        if s and len(s)>=2 and all(32<=ord(c)<127 for c in s): desc=f'str={s!r}'
        elif w==0: continue
        else:
            o=v2o(w)
            if o is not None:
                # check if it's an ASCII method string/sig
                desc='ptr-in-load'
            else:
                desc=f'abs={w:#x}'
        if desc: print(hex(base+i), hex(w), desc)

