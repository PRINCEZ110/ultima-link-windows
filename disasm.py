import sys
from capstone import Cs, CS_ARCH_ARM, CS_MODE_THUMB, CS_MODE_ARM
from elftools.elf.elffile import ELFFile

path = sys.argv[1]
names = set(sys.argv[2:])
with open(path, "rb") as f:
    data = f.read()
elf = ELFFile(open(path, "rb"))
symtab = elf.get_section_by_name(".dynsym")


def off_to_vaddr(off):
    for seg in elf.iter_segments():
        if seg["p_type"] == "PT_LOAD":
            if seg["p_offset"] <= off < seg["p_offset"] + seg["p_filesz"]:
                return seg["p_vaddr"] + (off - seg["p_offset"])
    return None


def vaddr_to_off(va):
    for seg in elf.iter_segments():
        if seg["p_type"] == "PT_LOAD":
            if seg["p_vaddr"] <= va < seg["p_vaddr"] + seg["p_filesz"]:
                return seg["p_offset"] + (va - seg["p_vaddr"])
    return None


def read_cstr(va):
    off = vaddr_to_off(va)
    if off is None:
        return None
    end = data.find(b"\0", off)
    try:
        return data[off:end].decode("ascii")
    except Exception:
        return None


for sym in symtab.iter_symbols():
    if sym["st_info"]["type"] != "STT_FUNC":
        continue
    if names and sym.name not in names:
        continue
    va = sym["st_value"]
    thumb = bool(va & 1)
    size = sym["st_size"] or 256
    start = va & ~1
    off = vaddr_to_off(start)
    print("=" * 80)
    print(f"{sym.name} @ {start:#x} size={sym['st_size']} thumb={thumb}")
    md = Cs(CS_ARCH_ARM, CS_MODE_THUMB if thumb else CS_MODE_ARM)
    md.detail = True
    code = data[off:off + size + 16]
    for i in md.disasm(code, start):
        line = f"  {i.address:#06x}: {i.mnemonic:<8} {i.op_str}"
        for op in i.operands:
            if op.type == 2 and i.mnemonic in ("ldr", "adr"):
                try:
                    target = i.address + op.mem.disp + (4 if thumb else 8)
                    if i.mnemonic == "ldr":
                        o = vaddr_to_off(target)
                        if o is not None:
                            import struct
                            val = struct.unpack("<I", data[o:o + 4])[0]
                            s = read_cstr(val)
                            if s and len(s) >= 3 and all(32 <= ord(c) < 127 for c in s):
                                line += f"  ; -> {val:#x} {s!r}"
                except Exception:
                    pass
        print(line)
