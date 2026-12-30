package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class aw extends j {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static Map<String, String> f6729i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f6730a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public byte f6731b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6732c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6733d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6734e = "";
    public Map<String, String> f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6735g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f6736h = true;

    static {
        HashMap map = new HashMap();
        f6729i = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6730a, 0);
        iVar.a(this.f6731b, 1);
        String str = this.f6732c;
        if (str != null) {
            iVar.a(str, 2);
        }
        String str2 = this.f6733d;
        if (str2 != null) {
            iVar.a(str2, 3);
        }
        String str3 = this.f6734e;
        if (str3 != null) {
            iVar.a(str3, 4);
        }
        Map<String, String> map = this.f;
        if (map != null) {
            iVar.a((Map) map, 5);
        }
        String str4 = this.f6735g;
        if (str4 != null) {
            iVar.a(str4, 6);
        }
        iVar.a(this.f6736h, 7);
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6730a = hVar.a(this.f6730a, 0, true);
        this.f6731b = hVar.a(this.f6731b, 1, true);
        this.f6732c = hVar.b(2, false);
        this.f6733d = hVar.b(3, false);
        this.f6734e = hVar.b(4, false);
        this.f = (Map) hVar.a(f6729i, 5, false);
        this.f6735g = hVar.b(6, false);
        this.f6736h = hVar.a(7, false);
    }
}
