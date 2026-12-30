package androidx.recyclerview.widget;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class i1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SparseArray f2181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2182b;

    public final h1 a(int i3) {
        SparseArray sparseArray = this.f2181a;
        h1 h1Var = (h1) sparseArray.get(i3);
        if (h1Var != null) {
            return h1Var;
        }
        h1 h1Var2 = new h1();
        sparseArray.put(i3, h1Var2);
        return h1Var2;
    }
}
