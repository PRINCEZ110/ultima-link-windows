package androidx.emoji2.text;

import android.util.SparseArray;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray f1622a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p f1623b;

    public t(int i3) {
        this.f1622a = new SparseArray(i3);
    }

    public final void a(p pVar, int i3, int i6) {
        int iA = pVar.a(i3);
        SparseArray sparseArray = this.f1622a;
        t tVar = sparseArray == null ? null : (t) sparseArray.get(iA);
        if (tVar == null) {
            tVar = new t(1);
            sparseArray.put(pVar.a(i3), tVar);
        }
        if (i6 > i3) {
            tVar.a(pVar, i3 + 1, i6);
        } else {
            tVar.f1623b = pVar;
        }
    }
}
