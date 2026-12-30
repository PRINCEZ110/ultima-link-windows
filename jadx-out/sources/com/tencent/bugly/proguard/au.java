package com.tencent.bugly.proguard;

/* JADX INFO: loaded from: classes.dex */
public final class au extends j implements Cloneable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f6714a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6715b = "";

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6714a, 0);
        iVar.a(this.f6715b, 1);
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6714a = hVar.b(0, true);
        this.f6715b = hVar.b(1, true);
    }
}
