package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class ar extends j implements Cloneable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList<aq> f6679b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList<aq> f6680a = null;

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a((Collection) this.f6680a, 0);
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        if (f6679b == null) {
            f6679b = new ArrayList<>();
            f6679b.add(new aq());
        }
        this.f6680a = (ArrayList) hVar.a(f6679b, 0, true);
    }
}
