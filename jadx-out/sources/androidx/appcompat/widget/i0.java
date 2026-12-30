package androidx.appcompat.widget;

/* JADX INFO: loaded from: classes.dex */
public final class i0 extends x1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q0 f817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ AppCompatSpinner f818k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(AppCompatSpinner appCompatSpinner, AppCompatSpinner appCompatSpinner2, q0 q0Var) {
        super(appCompatSpinner2);
        this.f818k = appCompatSpinner;
        this.f817j = q0Var;
    }

    @Override // androidx.appcompat.widget.x1
    public final j.b0 b() {
        return this.f817j;
    }

    @Override // androidx.appcompat.widget.x1
    public final boolean c() {
        AppCompatSpinner appCompatSpinner = this.f818k;
        if (appCompatSpinner.getInternalPopup().b()) {
            return true;
        }
        appCompatSpinner.f.n(k0.b(appCompatSpinner), k0.a(appCompatSpinner));
        return true;
    }
}
