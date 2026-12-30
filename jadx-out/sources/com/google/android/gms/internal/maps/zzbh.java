package com.google.android.gms.internal.maps;

/* JADX INFO: loaded from: classes.dex */
final class zzbh extends zzbi {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f3633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f3634d;
    final /* synthetic */ zzbi zzc;

    public zzbh(zzbi zzbiVar, int i3, int i6) {
        this.zzc = zzbiVar;
        this.f3633c = i3;
        this.f3634d = i6;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int b() {
        return this.zzc.c() + this.f3633c + this.f3634d;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int c() {
        return this.zzc.c() + this.f3633c;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final Object[] d() {
        return this.zzc.d();
    }

    @Override // com.google.android.gms.internal.maps.zzbi, java.util.List
    /* JADX INFO: renamed from: e */
    public final zzbi subList(int i3, int i6) {
        m2.a.V(i3, i6, this.f3634d);
        zzbi zzbiVar = this.zzc;
        int i7 = this.f3633c;
        return zzbiVar.subList(i3 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i3) {
        m2.a.T(i3, this.f3634d);
        return this.zzc.get(i3 + this.f3633c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3634d;
    }
}
