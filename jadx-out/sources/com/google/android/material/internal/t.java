package com.google.android.material.internal;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.LinearLayout;
import com.yscoco.kanha.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t implements j.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NavigationMenuView f4525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public LinearLayout f4526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public j.k f4527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4528d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l f4529e;
    public LayoutInflater f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f4531h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public ColorStateList f4534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Drawable f4535l;
    public RippleDrawable m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4536n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4537o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4538p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4539q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f4540r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4541s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f4542t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f4543u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4544v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f4546x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f4547y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f4548z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f4530g = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4532i = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4545w = true;
    public int A = -1;
    public final androidx.appcompat.app.c B = new androidx.appcompat.app.c(3, this);

    @Override // j.x
    public final boolean c(j.m mVar) {
        return false;
    }

    @Override // j.x
    public final void e(Parcelable parcelable) {
        j.m mVar;
        View actionView;
        ParcelableSparseArray parcelableSparseArray;
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
            if (sparseParcelableArray != null) {
                this.f4525a.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle("android:menu:adapter");
            if (bundle2 != null) {
                l lVar = this.f4529e;
                ArrayList arrayList = lVar.f4517a;
                int i3 = bundle2.getInt("android:menu:checked", 0);
                if (i3 != 0) {
                    lVar.f4519c = true;
                    int size = arrayList.size();
                    for (int i6 = 0; i6 < size; i6++) {
                        n nVar = (n) arrayList.get(i6);
                        if (nVar instanceof p) {
                            j.m mVar2 = ((p) nVar).f4523a;
                            if (mVar2.f8786a == i3) {
                                lVar.b(mVar2);
                                break;
                            }
                        }
                    }
                    lVar.f4519c = false;
                    lVar.a();
                }
                SparseArray sparseParcelableArray2 = bundle2.getSparseParcelableArray("android:menu:action_views");
                if (sparseParcelableArray2 != null) {
                    int size2 = arrayList.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        n nVar2 = (n) arrayList.get(i7);
                        if ((nVar2 instanceof p) && (actionView = (mVar = ((p) nVar2).f4523a).getActionView()) != null && (parcelableSparseArray = (ParcelableSparseArray) sparseParcelableArray2.get(mVar.f8786a)) != null) {
                            actionView.restoreHierarchyState(parcelableSparseArray);
                        }
                    }
                }
            }
            SparseArray<Parcelable> sparseParcelableArray3 = bundle.getSparseParcelableArray("android:menu:header");
            if (sparseParcelableArray3 != null) {
                this.f4526b.restoreHierarchyState(sparseParcelableArray3);
            }
        }
    }

    @Override // j.x
    public final void f(boolean z4) {
        l lVar = this.f4529e;
        if (lVar != null) {
            lVar.a();
            lVar.notifyDataSetChanged();
        }
    }

    @Override // j.x
    public final int getId() {
        return this.f4528d;
    }

    @Override // j.x
    public final void h(Context context, j.k kVar) {
        this.f = LayoutInflater.from(context);
        this.f4527c = kVar;
        this.f4548z = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    @Override // j.x
    public final boolean i() {
        return false;
    }

    @Override // j.x
    public final Parcelable j() {
        Bundle bundle = new Bundle();
        if (this.f4525a != null) {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.f4525a.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        }
        l lVar = this.f4529e;
        if (lVar != null) {
            ArrayList arrayList = lVar.f4517a;
            Bundle bundle2 = new Bundle();
            j.m mVar = lVar.f4518b;
            if (mVar != null) {
                bundle2.putInt("android:menu:checked", mVar.f8786a);
            }
            SparseArray<? extends Parcelable> sparseArray2 = new SparseArray<>();
            int size = arrayList.size();
            for (int i3 = 0; i3 < size; i3++) {
                n nVar = (n) arrayList.get(i3);
                if (nVar instanceof p) {
                    j.m mVar2 = ((p) nVar).f4523a;
                    View actionView = mVar2 != null ? mVar2.getActionView() : null;
                    if (actionView != null) {
                        ParcelableSparseArray parcelableSparseArray = new ParcelableSparseArray();
                        actionView.saveHierarchyState(parcelableSparseArray);
                        sparseArray2.put(mVar2.f8786a, parcelableSparseArray);
                    }
                }
            }
            bundle2.putSparseParcelableArray("android:menu:action_views", sparseArray2);
            bundle.putBundle("android:menu:adapter", bundle2);
        }
        if (this.f4526b != null) {
            SparseArray<Parcelable> sparseArray3 = new SparseArray<>();
            this.f4526b.saveHierarchyState(sparseArray3);
            bundle.putSparseParcelableArray("android:menu:header", sparseArray3);
        }
        return bundle;
    }

    @Override // j.x
    public final boolean k(j.m mVar) {
        return false;
    }

    @Override // j.x
    public final boolean m(j.d0 d0Var) {
        return false;
    }

    @Override // j.x
    public final void a(j.k kVar, boolean z4) {
    }
}
