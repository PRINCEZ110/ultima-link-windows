package com.tencent.bugly.proguard;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class as extends j {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static byte[] f6681y = {0};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static Map<String, String> f6682z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6683a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6684b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6685c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6686d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6687e = "";
    public String f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f6688g = 0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public byte[] f6689h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f6690i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f6691j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Map<String, String> f6692k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6693l = "";
    public long m = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f6694n = "";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f6695o = "";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f6696p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f6697q = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public String f6698r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public String f6699s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f6700t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public String f6701u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public String f6702v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public String f6703w = "";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f6704x = "";

    static {
        HashMap map = new HashMap();
        f6682z = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6683a, 0);
        iVar.a(this.f6684b, 1);
        iVar.a(this.f6685c, 2);
        iVar.a(this.f6686d, 3);
        String str = this.f6687e;
        if (str != null) {
            iVar.a(str, 4);
        }
        iVar.a(this.f, 5);
        iVar.a(this.f6688g, 6);
        iVar.a(this.f6689h, 7);
        String str2 = this.f6690i;
        if (str2 != null) {
            iVar.a(str2, 8);
        }
        String str3 = this.f6691j;
        if (str3 != null) {
            iVar.a(str3, 9);
        }
        Map<String, String> map = this.f6692k;
        if (map != null) {
            iVar.a((Map) map, 10);
        }
        String str4 = this.f6693l;
        if (str4 != null) {
            iVar.a(str4, 11);
        }
        iVar.a(this.m, 12);
        String str5 = this.f6694n;
        if (str5 != null) {
            iVar.a(str5, 13);
        }
        String str6 = this.f6695o;
        if (str6 != null) {
            iVar.a(str6, 14);
        }
        String str7 = this.f6696p;
        if (str7 != null) {
            iVar.a(str7, 15);
        }
        iVar.a(this.f6697q, 16);
        String str8 = this.f6698r;
        if (str8 != null) {
            iVar.a(str8, 17);
        }
        String str9 = this.f6699s;
        if (str9 != null) {
            iVar.a(str9, 18);
        }
        String str10 = this.f6700t;
        if (str10 != null) {
            iVar.a(str10, 19);
        }
        String str11 = this.f6701u;
        if (str11 != null) {
            iVar.a(str11, 20);
        }
        String str12 = this.f6702v;
        if (str12 != null) {
            iVar.a(str12, 21);
        }
        String str13 = this.f6703w;
        if (str13 != null) {
            iVar.a(str13, 22);
        }
        String str14 = this.f6704x;
        if (str14 != null) {
            iVar.a(str14, 23);
        }
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6683a = hVar.a(this.f6683a, 0, true);
        this.f6684b = hVar.b(1, true);
        this.f6685c = hVar.b(2, true);
        this.f6686d = hVar.b(3, true);
        this.f6687e = hVar.b(4, false);
        this.f = hVar.b(5, true);
        this.f6688g = hVar.a(this.f6688g, 6, true);
        this.f6689h = hVar.c(7, true);
        this.f6690i = hVar.b(8, false);
        this.f6691j = hVar.b(9, false);
        this.f6692k = (Map) hVar.a(f6682z, 10, false);
        this.f6693l = hVar.b(11, false);
        this.m = hVar.a(this.m, 12, false);
        this.f6694n = hVar.b(13, false);
        this.f6695o = hVar.b(14, false);
        this.f6696p = hVar.b(15, false);
        this.f6697q = hVar.a(this.f6697q, 16, false);
        this.f6698r = hVar.b(17, false);
        this.f6699s = hVar.b(18, false);
        this.f6700t = hVar.b(19, false);
        this.f6701u = hVar.b(20, false);
        this.f6702v = hVar.b(21, false);
        this.f6703w = hVar.b(22, false);
        this.f6704x = hVar.b(23, false);
    }
}
