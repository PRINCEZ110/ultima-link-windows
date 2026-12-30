package com.google.android.gms.internal.maps;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzbo extends zzbi {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzbi f3638e = new zzbo(0, new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f3639c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f3640d;

    public zzbo(int i3, Object[] objArr) {
        this.f3639c = objArr;
        this.f3640d = i3;
    }

    @Override // com.google.android.gms.internal.maps.zzbi, com.google.android.gms.internal.maps.zzbf
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f3639c;
        int i3 = this.f3640d;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int b() {
        return this.f3640d;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int c() {
        return 0;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final Object[] d() {
        return this.f3639c;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        m2.a.T(i3, this.f3640d);
        Object obj = this.f3639c[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3640d;
    }
}
