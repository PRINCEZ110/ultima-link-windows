import sys, struct
from capstone import Cs, CS_ARCH_ARM, CS_MODE_THUMB
from elftools.elf.elffile import ELFFile

path = sys.argv[1]
start = int(sys.argv[2], 16)
size = int(sys.argv[3], 16)
with open(path, "rb") as f:
    data = f.read()
elf = ELFFile(open(path, "rb"))


def vaddr_to_off(va):
    for seg in elf.iter_segments():
        if seg["p_type"] == "PT_LOAD" and seg["p_vaddr"] <= va < seg["p_vaddr"] + seg["p_filesz"]:
            return seg["p_offset"] + (va - seg["p_vaddr"])
    return None


def read_word(va):
    off = vaddr_to_off(va)
    if off is None:
        return None
    return struct.unpack("<I", data[off:off + 4])[0]


def read_cstr(va):
    off = vaddr_to_off(va)
    if off is None:
        return None
    end = data.find(b"\0", off)
    try:
        s = data[off:end].decode("ascii")
    except Exception:
        return None
    if 2 <= len(s) <= 80 and all(32 <= ord(c) < 127 for c in s):
        return s
    return None


off = vaddr_to_off(start)
md = Cs(CS_ARCH_ARM, CS_MODE_THUMB)
md.detail = True
for i in md.disasm(data[off:off + size], start):
    line = f"{i.address:#06x}: {i.bytes.hex():<12} {i.mnemonic:<9} {i.op_str}"
    if i.mnemonic == "ldr" and len(i.operands) == 2 and i.operands[1].type == 2 and i.operands[1].mem.base == 0xffffffff:
        # PC-relative based on reg id? ARM PC is not represented that way; check op_str
        pass
    if i.mnemonic == "ldr" and "[pc" in i.op_str:
        try:
            imm = int(i.op_str.split("#")[1].rstrip("]"), 0)
            target = ((i.address + 4) & ~3) + imm
            w = read_word(target)
            extra = f"; lit@{target:#x}={w:#x}" if w is not None else ""
            if w is not None:
                s = read_cstr(w)
                if s:
                    extra += f" -> {s!r}"
                else:
                    extra += f" -> code/addr {w:#x}"
            line += extra
        except Exception as e:
            line += f" ; err {e}"
    elif i.mnemonic in ("add", "adr") and "pc" in i.op_str:
        try:
            imm = int(i.op_str.split("#")[1], 0)
            target = ((i.address + 4) & ~3) + imm
            line += f"; pc-rel target {target:#x}"
        except Exception:
            pass
    print(line)
