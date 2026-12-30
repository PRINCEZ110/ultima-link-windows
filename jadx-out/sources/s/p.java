package s;

import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f10032a;

    public p(ViewGroup viewGroup) {
        this.f10032a = viewGroup;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f10032a.setNestedScrollingEnabled(true);
    }
}
