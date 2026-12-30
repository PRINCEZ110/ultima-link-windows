from capstone import *
from elftools.elf.elffile import ELFFile
import struct
path=r'C:\Users\lenovo\AppData\Local\Temp\opencode\ultima\libs\libjl_bluetooth.so'
data=open(path,'rb').read()
md=Cs(CS_ARCH_ARM,CS_MODE_ARM)
print("PLT")
for i in md.disasm(data[0x1990:0x1a80],0x1990):
    print(f"{i.address:#06x}: {i.bytes.hex():<8} {i.mnemonic:<8} {i.op_str}")
print("GOT.PLT relocs")
elf=ELFFile(open(path,'rb'))
for rel in elf.get_section_by_name('.rel.plt').iter_relocations():
    print(hex(rel['r_offset']))
print("DATA 9be0 bytes:", data[0x1be0:0x1bf6].hex())
print("DATA 9bf4 bytes:", data[0x1bf4:0x1c04].hex())
