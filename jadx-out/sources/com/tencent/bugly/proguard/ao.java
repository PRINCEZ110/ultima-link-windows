package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
public final class ao extends j implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static ArrayList<String> f6648c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6649a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<String> f6650b = null;

    @Override // com.tencent.bugly.proguard.j
    public final void a(StringBuilder sb, int i3) {
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(i iVar) {
        iVar.a(this.f6649a, 0);
        ArrayList<String> arrayList = this.f6650b;
        if (arrayList != null) {
            iVar.a((Collection) arrayList, 1);
        }
    }

    @Override // com.tencent.bugly.proguard.j
    public final void a(h hVar) {
        this.f6649a = hVar.b(0, true);
        if (f6648c == null) {
            ArrayList<String> arrayList = new ArrayList<>();
            f6648c = arrayList;
            arrayList.add("");
        }
        this.f6650b = (ArrayList) hVar.a(f6648c, 1, false);
    }
}
