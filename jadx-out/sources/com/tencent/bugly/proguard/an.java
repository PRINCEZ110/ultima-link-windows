package com.tencent.bugly.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class an extends j implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6643a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f6644b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6645c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6647e = "";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f6646d = "";

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6643a, 0);
        String str = this.f6644b;
        if (str != null) {
            iVar.a(str, 1);
        }
        String str2 = this.f6645c;
        if (str2 != null) {
            iVar.a(str2, 2);
        }
        String str3 = this.f6647e;
        if (str3 != null) {
            iVar.a(str3, 3);
        }
        String str4 = this.f6646d;
        if (str4 != null) {
            iVar.a(str4, 4);
        }
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6643a = hVar.b(0, true);
        this.f6644b = hVar.b(1, false);
        this.f6645c = hVar.b(2, false);
        this.f6647e = hVar.b(3, false);
        this.f6646d = hVar.b(4, false);
    }
}
