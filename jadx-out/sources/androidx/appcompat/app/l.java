package androidx.appcompat.app;

import androidx.activity.ComponentActivity;

/* JADX INFO: loaded from: classes.dex */
public final class l implements c.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f379a;

    public l(AppCompatActivity appCompatActivity) {
        this.f379a = appCompatActivity;
    }

    @Override // c.b
    public final void a(ComponentActivity componentActivity) {
        AppCompatActivity appCompatActivity = this.f379a;
        q delegate = appCompatActivity.getDelegate();
        delegate.a();
        appCompatActivity.getSavedStateRegistry().a("androidx:appcompat");
        delegate.d();
    }
}
