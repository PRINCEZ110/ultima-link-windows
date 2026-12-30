data = open(r"C:\Users\lenovo\AppData\Local\Temp\opencode\ultima\target_info_payload.bin","rb").read()
i=0
while i < len(data):
    ln=data[i]
    if ln==0 or i+1>=len(data): print("bad at",i,data[i:].hex()); break
    typ=data[i+1]
    val=data[i+2:i+1+ln]
    print(f"off={i:2d} len={ln} type={typ:2d} val={val.hex(' ')}")
    i += 1+ln
print("total", i, len(data))
