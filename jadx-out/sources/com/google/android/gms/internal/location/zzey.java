package com.google.android.gms.internal.location;

import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
final class zzey extends zzex {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final zzex f3610e = new zzey(0, new Object[0]);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient Object[] f3611c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f3612d;

    public zzey(int i3, Object[] objArr) {
        this.f3611c = objArr;
        this.f3612d = i3;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final Object[] a() {
        return this.f3611c;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int b() {
        return 0;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int c() {
        return this.f3612d;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final boolean d() {
        return false;
    }

    @Override // com.google.android.gms.internal.location.zzex, com.google.android.gms.internal.location.zzeu
    public final int e(Object[] objArr) {
        Object[] objArr2 = this.f3611c;
        int i3 = this.f3612d;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // java.util.List
    public final Object get(int i3) {
        o3.e.W(i3, this.f3612d);
        Object obj = this.f3611c[i3];
        Objects.requireNonNull(obj);
        return obj;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3612d;
    }
}
