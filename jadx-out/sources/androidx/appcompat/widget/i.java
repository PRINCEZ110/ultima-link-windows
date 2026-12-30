package androidx.appcompat.widget;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class i implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f815b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f816c;

    public /* synthetic */ i(int i3, Object obj, Object obj2) {
        this.f814a = i3;
        this.f816c = obj;
        this.f815b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        j.i iVar;
        switch (this.f814a) {
            case 0:
                g gVar = (g) this.f815b;
                m mVar = (m) this.f816c;
                j.k kVar = mVar.f857c;
                if (kVar != null && (iVar = kVar.f8765e) != null) {
                    iVar.j(kVar);
                }
                View view = (View) mVar.f861h;
                if (view != null && view.getWindowToken() != null) {
                    if (gVar.b()) {
                        mVar.f872t = gVar;
                    } else if (gVar.f8825e != null) {
                        gVar.d(0, 0, false, false);
                        mVar.f872t = gVar;
                    }
                }
                mVar.f874v = null;
                break;
            default:
                View view2 = (View) this.f815b;
                int left = view2.getLeft();
                ScrollingTabContainerView scrollingTabContainerView = (ScrollingTabContainerView) this.f816c;
                scrollingTabContainerView.smoothScrollTo(left - ((scrollingTabContainerView.getWidth() - view2.getWidth()) / 2), 0);
                scrollingTabContainerView.f639a = null;
                break;
        }
    }
}
