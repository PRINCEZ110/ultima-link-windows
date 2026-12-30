package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1808a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f1809b;

    public /* synthetic */ p(Fragment fragment, int i3) {
        this.f1808a = i3;
        this.f1809b = fragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1808a) {
            case 0:
                this.f1809b.startPostponedEnterTransition();
                break;
            default:
                this.f1809b.callStartTransitionListener(false);
                break;
        }
    }
}
