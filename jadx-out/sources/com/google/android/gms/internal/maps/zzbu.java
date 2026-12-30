package com.google.android.gms.internal.maps;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
final class zzbu extends zzbm {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Object[] f3641i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final zzbu f3642j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final transient Object[] f3643d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final transient int f3644e;
    public final transient Object[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final transient int f3645g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final transient int f3646h;

    static {
        Object[] objArr = new Object[0];
        f3641i = objArr;
        f3642j = new zzbu(0, 0, 0, objArr, objArr);
    }

    public zzbu(int i3, int i6, int i7, Object[] objArr, Object[] objArr2) {
        this.f3643d = objArr;
        this.f3644e = i3;
        this.f = objArr2;
        this.f3645g = i6;
        this.f3646h = i7;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int a(Object[] objArr) {
        Object[] objArr2 = this.f3643d;
        int i3 = this.f3646h;
        System.arraycopy(objArr2, 0, objArr, 0, i3);
        return i3;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int b() {
        return this.f3646h;
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final int c() {
        return 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        if (obj == null) {
            return false;
        }
        Object[] objArr = this.f;
        if (objArr.length == 0) {
            return false;
        }
        int iRotateLeft = (int) (((long) Integer.rotateLeft((int) (((long) obj.hashCode()) * (-862048943)), 15)) * 461845907);
        while (true) {
            int i3 = iRotateLeft & this.f3645g;
            Object obj2 = objArr[i3];
            if (obj2 == null) {
                return false;
            }
            if (obj2.equals(obj)) {
                return true;
            }
            iRotateLeft = i3 + 1;
        }
    }

    @Override // com.google.android.gms.internal.maps.zzbf
    public final Object[] d() {
        return this.f3643d;
    }

    @Override // com.google.android.gms.internal.maps.zzbm, java.util.Collection, java.util.Set
    public final int hashCode() {
        return this.f3644e;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzbi zzboVar = this.f3637b;
        if (zzboVar == null) {
            e eVar = zzbi.f3635b;
            int i3 = this.f3646h;
            zzboVar = i3 == 0 ? zzbo.f3638e : new zzbo(i3, this.f3643d);
            this.f3637b = zzboVar;
        }
        return zzboVar.listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f3646h;
    }
}
