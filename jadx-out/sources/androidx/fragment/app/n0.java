package androidx.fragment.app;

/* JADX INFO: loaded from: classes.dex */
public final class n0 implements v0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f1799a;

    public n0(Fragment fragment) {
        this.f1799a = fragment;
    }

    @Override // androidx.fragment.app.v0
    public final void a(Fragment fragment) {
        this.f1799a.onAttachFragment(fragment);
    }
}
