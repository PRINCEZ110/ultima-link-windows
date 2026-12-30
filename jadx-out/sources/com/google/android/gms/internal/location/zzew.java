package com.google.android.gms.internal.location;

/* JADX INFO: loaded from: classes.dex */
final class zzew extends zzex {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final transient int f3607c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient int f3608d;
    final /* synthetic */ zzex zzc;

    public zzew(zzex zzexVar, int i3, int i6) {
        this.zzc = zzexVar;
        this.f3607c = i3;
        this.f3608d = i6;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final Object[] a() {
        return this.zzc.a();
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int b() {
        return this.zzc.b() + this.f3607c;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final int c() {
        return this.zzc.b() + this.f3607c + this.f3608d;
    }

    @Override // com.google.android.gms.internal.location.zzeu
    public final boolean d() {
        return true;
    }

    @Override // com.google.android.gms.internal.location.zzex, java.util.List
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final zzex subList(int i3, int i6) {
        o3.e.Y(i3, i6, this.f3608d);
        zzex zzexVar = this.zzc;
        int i7 = this.f3607c;
        return zzexVar.subList(i3 + i7, i6 + i7);
    }

    @Override // java.util.List
    public final Object get(int i3) {
        o3.e.W(i3, this.f3608d);
        return this.zzc.get(i3 + this.f3607c);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3608d;
    }
}
