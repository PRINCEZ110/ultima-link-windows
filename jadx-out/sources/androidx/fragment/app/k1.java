package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.lifecycle.Lifecycle$Event;

/* JADX INFO: loaded from: classes.dex */
public final class k1 implements androidx.lifecycle.i, h1.f, androidx.lifecycle.s0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Fragment f1783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.lifecycle.r0 f1784b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public androidx.lifecycle.q0 f1785c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.lifecycle.t f1786d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public h1.e f1787e = null;

    public k1(Fragment fragment, androidx.lifecycle.r0 r0Var) {
        this.f1783a = fragment;
        this.f1784b = r0Var;
    }

    public final void a(Lifecycle$Event lifecycle$Event) {
        this.f1786d.e(lifecycle$Event);
    }

    public final void b() {
        if (this.f1786d == null) {
            this.f1786d = new androidx.lifecycle.t(this);
            this.f1787e = new h1.e(this);
        }
    }

    @Override // androidx.lifecycle.i
    public final androidx.lifecycle.q0 getDefaultViewModelProviderFactory() {
        Application application;
        Fragment fragment = this.f1783a;
        androidx.lifecycle.q0 defaultViewModelProviderFactory = fragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(fragment.mDefaultFactory)) {
            this.f1785c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.f1785c == null) {
            Context applicationContext = fragment.requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            this.f1785c = new androidx.lifecycle.l0(application, this, fragment.getArguments());
        }
        return this.f1785c;
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.m getLifecycle() {
        b();
        return this.f1786d;
    }

    @Override // h1.f
    public final h1.d getSavedStateRegistry() {
        b();
        return this.f1787e.f8541b;
    }

    @Override // androidx.lifecycle.s0
    public final androidx.lifecycle.r0 getViewModelStore() {
        b();
        return this.f1784b;
    }
}
