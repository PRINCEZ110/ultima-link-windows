package androidx.databinding;

import java.lang.ref.ReferenceQueue;

/* JADX INFO: loaded from: classes.dex */
public final class w extends j implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final y f1545a;

    public w(x xVar, int i3, ReferenceQueue referenceQueue) {
        this.f1545a = new y(xVar, i3, this, referenceQueue);
    }

    @Override // androidx.databinding.o
    public final void i(Object obj) {
        ((k) obj).removeOnPropertyChangedCallback(this);
    }

    @Override // androidx.databinding.o
    public final void n(Object obj) {
        ((k) obj).addOnPropertyChangedCallback(this);
    }

    @Override // androidx.databinding.o
    public final void s(androidx.lifecycle.r rVar) {
    }
}
