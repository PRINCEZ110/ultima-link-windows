package com.google.android.gms.internal.maps;

import a3.n;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class zzbw extends zzbm {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object f3647d;

    public zzbw(Object obj) {
        this.f3647d = obj;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int a(Object[] objArr) {
        objArr[0] = this.f3647d;
        return 1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return this.f3647d.equals(obj);
    }

    @Override // com.google.android.gms.internal.maps.zzbm, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f3647d.hashCode();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* synthetic */ Iterator iterator() {
        return new f(this.f3647d);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return 1;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return n.i("[", this.f3647d.toString(), "]");
    }
}
