package com.tencent.bugly.proguard;

import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d extends c {
    private static HashMap<String, byte[]> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static HashMap<String, HashMap<String, byte[]>> f6745g;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private f f6746e;

    public d() {
        f fVar = new f();
        this.f6746e = fVar;
        fVar.f6750a = (short) 2;
    }

    @Override // com.tencent.bugly.proguard.c, com.tencent.bugly.proguard.a
    public final <T> void a(String str, T t6) {
        if (str.startsWith(".")) {
            throw new IllegalArgumentException("put name can not startwith . , now is ".concat(str));
        }
        super.a(str, t6);
    }

    public final void b(String str) {
        this.f6746e.f6752c = str;
    }

    public final void c(String str) {
        this.f6746e.f6753d = str;
    }

    @Override // com.tencent.bugly.proguard.c
    public final void d() {
        super.d();
        this.f6746e.f6750a = (short) 3;
    }

    public final void b(int i3) {
        this.f6746e.f6751b = 1;
    }

    @Override // com.tencent.bugly.proguard.c, com.tencent.bugly.proguard.a
    public final byte[] a() {
        f fVar = this.f6746e;
        if (fVar.f6750a == 2) {
            if (!fVar.f6752c.equals("")) {
                if (this.f6746e.f6753d.equals("")) {
                    throw new IllegalArgumentException("funcName can not is null");
                }
            } else {
                throw new IllegalArgumentException("servantName can not is null");
            }
        } else {
            if (fVar.f6752c == null) {
                fVar.f6752c = "";
            }
            if (fVar.f6753d == null) {
                fVar.f6753d = "";
            }
        }
        i iVar = new i(0);
        iVar.a(this.f6617b);
        if (this.f6746e.f6750a == 2) {
            iVar.a((Map) this.f6616a, 0);
        } else {
            iVar.a((Map) ((c) this).f6743d, 0);
        }
        this.f6746e.f6754e = k.a(iVar.a());
        i iVar2 = new i(0);
        iVar2.a(this.f6617b);
        this.f6746e.a(iVar2);
        byte[] bArrA = k.a(iVar2.a());
        int length = bArrA.length + 4;
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length);
        byteBufferAllocate.putInt(length).put(bArrA).flip();
        return byteBufferAllocate.array();
    }

    @Override // com.tencent.bugly.proguard.c, com.tencent.bugly.proguard.a
    public final void a(byte[] bArr) {
        if (bArr.length >= 4) {
            try {
                h hVar = new h(bArr, 4);
                hVar.a(this.f6617b);
                this.f6746e.a(hVar);
                f fVar = this.f6746e;
                if (fVar.f6750a == 3) {
                    h hVar2 = new h(fVar.f6754e);
                    hVar2.a(this.f6617b);
                    if (f == null) {
                        HashMap<String, byte[]> map = new HashMap<>();
                        f = map;
                        map.put("", new byte[0]);
                    }
                    ((c) this).f6743d = hVar2.a((Map) f, 0, false);
                    return;
                }
                h hVar3 = new h(fVar.f6754e);
                hVar3.a(this.f6617b);
                if (f6745g == null) {
                    f6745g = new HashMap<>();
                    HashMap<String, byte[]> map2 = new HashMap<>();
                    map2.put("", new byte[0]);
                    f6745g.put("", map2);
                }
                this.f6616a = hVar3.a((Map) f6745g, 0, false);
                new HashMap();
                return;
            } catch (Exception e7) {
                throw new RuntimeException(e7);
            }
        }
        throw new IllegalArgumentException("decode package must include size head");
    }
}
