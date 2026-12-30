package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r3 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Toolbar f935b;

    public /* synthetic */ r3(Toolbar toolbar, int i3) {
        this.f934a = i3;
        this.f935b = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f934a) {
            case 0:
                t3 t3Var = this.f935b.M;
                j.m mVar = t3Var == null ? null : t3Var.f949b;
                if (mVar != null) {
                    mVar.collapseActionView();
                }
                break;
            default:
                this.f935b.n();
                break;
        }
    }
}
