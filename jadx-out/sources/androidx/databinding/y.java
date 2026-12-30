package androidx.databinding;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class y extends WeakReference {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f1546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1547b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1548c;

    public y(x xVar, int i3, o oVar, ReferenceQueue referenceQueue) {
        super(xVar, referenceQueue);
        this.f1547b = i3;
        this.f1546a = oVar;
    }

    public final boolean a() {
        boolean z4;
        Object obj = this.f1548c;
        if (obj != null) {
            this.f1546a.i(obj);
            z4 = true;
        } else {
            z4 = false;
        }
        this.f1548c = null;
        return z4;
    }
}
