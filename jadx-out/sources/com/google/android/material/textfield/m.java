package com.google.android.material.textfield;

import android.content.res.TypedArray;
import android.util.SparseArray;
import androidx.appcompat.app.u0;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f4960a = new SparseArray();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f4961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4962c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4963d;

    public m(n nVar, u0 u0Var) {
        this.f4961b = nVar;
        TypedArray typedArray = (TypedArray) u0Var.f423c;
        this.f4962c = typedArray.getResourceId(26, 0);
        this.f4963d = typedArray.getResourceId(50, 0);
    }
}
