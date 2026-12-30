package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class ax extends j implements Cloneable {
    private static ArrayList<aw> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static Map<String, String> f6737g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte f6738a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6739b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6740c = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList<aw> f6741d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Map<String, String> f6742e = null;

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6738a, 0);
        String str = this.f6739b;
        if (str != null) {
            iVar.a(str, 1);
        }
        String str2 = this.f6740c;
        if (str2 != null) {
            iVar.a(str2, 2);
        }
        ArrayList<aw> arrayList = this.f6741d;
        if (arrayList != null) {
            iVar.a((Collection) arrayList, 3);
        }
        Map<String, String> map = this.f6742e;
        if (map != null) {
            iVar.a((Map) map, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6738a = hVar.a(this.f6738a, 0, true);
        this.f6739b = hVar.b(1, false);
        this.f6740c = hVar.b(2, false);
        if (f == null) {
            f = new ArrayList<>();
            f.add(new aw());
        }
        this.f6741d = (ArrayList) hVar.a(f, 3, false);
        if (f6737g == null) {
            HashMap map = new HashMap();
            f6737g = map;
            map.put("", "");
        }
        this.f6742e = (Map) hVar.a(f6737g, 4, false);
    }
}
