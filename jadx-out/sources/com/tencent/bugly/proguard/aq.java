package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class aq extends j {
    private static ArrayList<ap> A;
    private static Map<String, String> B;
    private static Map<String, String> C;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Map<String, String> f6655v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static ao f6656w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static an f6657x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static ArrayList<an> f6658y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static ArrayList<an> f6659z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6660a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f6661b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6662c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6663d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6664e = "";
    public String f = "";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f6665g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Map<String, String> f6666h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f6667i = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ao f6668j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f6669k = 0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f6670l = "";
    public String m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public an f6671n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList<an> f6672o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ArrayList<an> f6673p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ArrayList<ap> f6674q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public Map<String, String> f6675r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Map<String, String> f6676s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public String f6677t = "";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private boolean f6678u = true;

    static {
        HashMap map = new HashMap();
        f6655v = map;
        map.put("", "");
        f6656w = new ao();
        f6657x = new an();
        f6658y = new ArrayList<>();
        f6658y.add(new an());
        f6659z = new ArrayList<>();
        f6659z.add(new an());
        A = new ArrayList<>();
        A.add(new ap());
        HashMap map2 = new HashMap();
        B = map2;
        map2.put("", "");
        HashMap map3 = new HashMap();
        C = map3;
        map3.put("", "");
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6660a, 0);
        iVar.a(this.f6661b, 1);
        iVar.a(this.f6662c, 2);
        String str = this.f6663d;
        if (str != null) {
            iVar.a(str, 3);
        }
        String str2 = this.f6664e;
        if (str2 != null) {
            iVar.a(str2, 4);
        }
        String str3 = this.f;
        if (str3 != null) {
            iVar.a(str3, 5);
        }
        String str4 = this.f6665g;
        if (str4 != null) {
            iVar.a(str4, 6);
        }
        Map<String, String> map = this.f6666h;
        if (map != null) {
            iVar.a((Map) map, 7);
        }
        String str5 = this.f6667i;
        if (str5 != null) {
            iVar.a(str5, 8);
        }
        ao aoVar = this.f6668j;
        if (aoVar != null) {
            iVar.a((j) aoVar, 9);
        }
        iVar.a(this.f6669k, 10);
        String str6 = this.f6670l;
        if (str6 != null) {
            iVar.a(str6, 11);
        }
        String str7 = this.m;
        if (str7 != null) {
            iVar.a(str7, 12);
        }
        an anVar = this.f6671n;
        if (anVar != null) {
            iVar.a((j) anVar, 13);
        }
        ArrayList<an> arrayList = this.f6672o;
        if (arrayList != null) {
            iVar.a((Collection) arrayList, 14);
        }
        ArrayList<an> arrayList2 = this.f6673p;
        if (arrayList2 != null) {
            iVar.a((Collection) arrayList2, 15);
        }
        ArrayList<ap> arrayList3 = this.f6674q;
        if (arrayList3 != null) {
            iVar.a((Collection) arrayList3, 16);
        }
        Map<String, String> map2 = this.f6675r;
        if (map2 != null) {
            iVar.a((Map) map2, 17);
        }
        Map<String, String> map3 = this.f6676s;
        if (map3 != null) {
            iVar.a((Map) map3, 18);
        }
        String str8 = this.f6677t;
        if (str8 != null) {
            iVar.a(str8, 19);
        }
        iVar.a(this.f6678u, 20);
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6660a = hVar.b(0, true);
        this.f6661b = hVar.a(this.f6661b, 1, true);
        this.f6662c = hVar.b(2, true);
        this.f6663d = hVar.b(3, false);
        this.f6664e = hVar.b(4, false);
        this.f = hVar.b(5, false);
        this.f6665g = hVar.b(6, false);
        this.f6666h = (Map) hVar.a(f6655v, 7, false);
        this.f6667i = hVar.b(8, false);
        this.f6668j = (ao) hVar.a((j) f6656w, 9, false);
        this.f6669k = hVar.a(this.f6669k, 10, false);
        this.f6670l = hVar.b(11, false);
        this.m = hVar.b(12, false);
        this.f6671n = (an) hVar.a((j) f6657x, 13, false);
        this.f6672o = (ArrayList) hVar.a(f6658y, 14, false);
        this.f6673p = (ArrayList) hVar.a(f6659z, 15, false);
        this.f6674q = (ArrayList) hVar.a(A, 16, false);
        this.f6675r = (Map) hVar.a(B, 17, false);
        this.f6676s = (Map) hVar.a(C, 18, false);
        this.f6677t = hVar.b(19, false);
        this.f6678u = hVar.a(20, false);
    }
}
