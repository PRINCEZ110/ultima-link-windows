package androidx.fragment.app;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1733b;

    public /* synthetic */ e(int i3, Object obj) {
        this.f1732a = i3;
        this.f1733b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1732a) {
            case 0:
                f fVar = (f) this.f1733b;
                fVar.f1737a.endViewTransition(fVar.f1738b);
                fVar.f1739c.a();
                break;
            case 1:
                c1.b(4, (ArrayList) this.f1733b);
                break;
            case 2:
                ((j) this.f1733b).a();
                break;
            case 3:
                o oVar = (o) this.f1733b;
                oVar.mOnDismissListener.onDismiss(oVar.mDialog);
                break;
            case 4:
                ((k) this.f1733b).d();
                break;
            default:
                ((s0) this.f1733b).s(true);
                break;
        }
    }
}
