import sys, re
from elftools.elf.elffile import ELFFile

for path in sys.argv[1:]:
    print("=" * 80)
    print(path)
    with open(path, "rb") as f:
        elf = ELFFile(f)
        print("machine:", elf.header.e_machine, "class:", elf.elfclass, "entry:", hex(elf.header.e_entry))
        for sec in elf.iter_sections():
            if sec.name in (".text", ".rodata", ".data", ".bss", ".init_array", ".fini_array"):
                print("section:", sec.name, hex(sec["sh_addr"]), "size", hex(sec["sh_size"]))
        for symtab_name in (".dynsym", ".symtab"):
            sec = elf.get_section_by_name(symtab_name)
            if not sec:
                continue
            print("symbols in", symtab_name)
            for sym in sec.iter_symbols():
                if sym.name or (sym["st_value"] and sym["st_info"]["type"] in ("STT_FUNC", "STT_OBJECT")):
                    print("  ", sym.name or "<anon>", hex(sym["st_value"]), sym["st_size"], sym["st_info"]["type"])
        data = open(path, "rb").read()
        print("strings:")
        for m in re.finditer(rb"[\x20-\x7e]{4,}", data):
            print("  ", hex(m.start()), m.group().decode("ascii", "replace"))
