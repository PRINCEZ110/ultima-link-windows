from elftools.elf.elffile import ELFFile
import sys
elf=ELFFile(open(sys.argv[1],'rb'))
print("PHDRS")
for p in elf.iter_segments():
    print(p['p_type'],hex(p['p_offset']),hex(p['p_vaddr']),hex(p['p_filesz']),hex(p['p_memsz']),hex(p['p_flags']))
print("SHDRS")
for s in elf.iter_sections():
    if s['sh_addr'] or s.name in ('.text','.rodata','.data','.bss','.got','.got.plt','.data.rel.ro','.dynamic'):
        print(s.name,'addr',hex(s['sh_addr']),'off',hex(s['sh_offset']),'size',hex(s['sh_size']))
