package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class at extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static byte[] f6705i = {0};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Map<String, String> f6706j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f6707a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6708b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f6709c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6710d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f6711e = 0;
    public String f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6712g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, String> f6713h = null;

    static {
        HashMap map = new HashMap();
        f6706j = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6707a, 0);
        iVar.a(this.f6708b, 1);
        byte[] bArr = this.f6709c;
        if (bArr != null) {
            iVar.a(bArr, 2);
        }
        String str = this.f6710d;
        if (str != null) {
            iVar.a(str, 3);
        }
        iVar.a(this.f6711e, 4);
        String str2 = this.f;
        if (str2 != null) {
            iVar.a(str2, 5);
        }
        String str3 = this.f6712g;
        if (str3 != null) {
            iVar.a(str3, 6);
        }
        Map<String, String> map = this.f6713h;
        if (map != null) {
            iVar.a((Map) map, 7);
        }
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6707a = hVar.a(this.f6707a, 0, true);
        this.f6708b = hVar.a(this.f6708b, 1, true);
        this.f6709c = hVar.c(2, false);
        this.f6710d = hVar.b(3, false);
        this.f6711e = hVar.a(this.f6711e, 4, false);
        this.f = hVar.b(5, false);
        this.f6712g = hVar.b(6, false);
        this.f6713h = (Map) hVar.a(f6706j, 7, false);
    }
}
