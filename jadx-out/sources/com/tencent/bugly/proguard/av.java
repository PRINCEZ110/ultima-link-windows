package com.tencent.bugly.proguard;

import com.yscoco.kanha.constant.BundleConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class av extends j implements Cloneable {
    private static au m = new au();

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Map<String, String> f6716n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static /* synthetic */ boolean f6717o = true;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f6718a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f6719b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f6720c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6721d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f6722e = "";
    public au f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Map<String, String> f6723g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f6724h = 0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private String f6726j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f6727k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f6728l = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6725i = 0;

    static {
        HashMap map = new HashMap();
        f6716n = map;
        map.put("", "");
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6718a, 0);
        iVar.a(this.f6719b, 1);
        iVar.a(this.f6720c, 2);
        String str = this.f6721d;
        if (str != null) {
            iVar.a(str, 3);
        }
        String str2 = this.f6722e;
        if (str2 != null) {
            iVar.a(str2, 4);
        }
        au auVar = this.f;
        if (auVar != null) {
            iVar.a((j) auVar, 5);
        }
        Map<String, String> map = this.f6723g;
        if (map != null) {
            iVar.a((Map) map, 6);
        }
        iVar.a(this.f6724h, 7);
        String str3 = this.f6726j;
        if (str3 != null) {
            iVar.a(str3, 8);
        }
        String str4 = this.f6727k;
        if (str4 != null) {
            iVar.a(str4, 9);
        }
        iVar.a(this.f6728l, 10);
        iVar.a(this.f6725i, 11);
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (f6717o) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        av avVar = (av) obj;
        return k.a(this.f6718a, avVar.f6718a) && k.a(this.f6719b, avVar.f6719b) && k.a(this.f6720c, avVar.f6720c) && k.a(this.f6721d, avVar.f6721d) && k.a(this.f6722e, avVar.f6722e) && k.a(this.f, avVar.f) && k.a(this.f6723g, avVar.f6723g) && k.a(this.f6724h, avVar.f6724h) && k.a(this.f6726j, avVar.f6726j) && k.a(this.f6727k, avVar.f6727k) && k.a(this.f6728l, avVar.f6728l) && k.a(this.f6725i, avVar.f6725i);
    }

    public final int hashCode() {
        try {
            throw new Exception("Need define key first!");
        } catch (Exception e7) {
            e7.printStackTrace();
            return 0;
        }
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6718a = hVar.a(0, true);
        this.f6719b = hVar.a(1, true);
        this.f6720c = hVar.a(2, true);
        this.f6721d = hVar.b(3, false);
        this.f6722e = hVar.b(4, false);
        this.f = (au) hVar.a((j) m, 5, false);
        this.f6723g = (Map) hVar.a(f6716n, 6, false);
        this.f6724h = hVar.a(this.f6724h, 7, false);
        this.f6726j = hVar.b(8, false);
        this.f6727k = hVar.b(9, false);
        this.f6728l = hVar.a(this.f6728l, 10, false);
        this.f6725i = hVar.a(this.f6725i, 11, false);
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
        com.tencent.bugly.crashreport.crash.jni.b bVar = new com.tencent.bugly.crashreport.crash.jni.b(sb, i3);
        bVar.a(this.f6718a, "enable");
        bVar.a(this.f6719b, "enableUserInfo");
        bVar.a(this.f6720c, "enableQuery");
        bVar.b(this.f6721d, BundleConstant.URL);
        bVar.b(this.f6722e, "expUrl");
        bVar.a((j) this.f, "security");
        bVar.a((Map) this.f6723g, "valueMap");
        bVar.a(this.f6724h, "strategylastUpdateTime");
        bVar.b(this.f6726j, "httpsUrl");
        bVar.b(this.f6727k, "httpsExpUrl");
        bVar.a(this.f6728l, "eventRecordCount");
        bVar.a(this.f6725i, "eventTimeInterval");
    }
}
