package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActionBarOverlayLayout f752b;

    public /* synthetic */ d(ActionBarOverlayLayout actionBarOverlayLayout, int i3) {
        this.f751a = i3;
        this.f752b = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f751a) {
            case 0:
                ActionBarOverlayLayout actionBarOverlayLayout = this.f752b;
                actionBarOverlayLayout.e();
                actionBarOverlayLayout.f535w = actionBarOverlayLayout.f518d.animate().translationY(0.0f).setListener(actionBarOverlayLayout.f536x);
                break;
            default:
                ActionBarOverlayLayout actionBarOverlayLayout2 = this.f752b;
                actionBarOverlayLayout2.e();
                actionBarOverlayLayout2.f535w = actionBarOverlayLayout2.f518d.animate().translationY(-actionBarOverlayLayout2.f518d.getHeight()).setListener(actionBarOverlayLayout2.f536x);
                break;
        }
    }
}
