package androidx.activity;

import android.app.Dialog;
import android.os.Build;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.window.OnBackInvokedDispatcher;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.r;
import androidx.lifecycle.t;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends Dialog implements r, n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public t f233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final m f234b;

    public h(ContextThemeWrapper contextThemeWrapper, int i3) {
        super(contextThemeWrapper, i3);
        this.f234b = new m(new a0.a(2, this));
    }

    public static void a(h hVar) {
        super.onBackPressed();
    }

    @Override // androidx.lifecycle.r
    public final androidx.lifecycle.m getLifecycle() {
        t tVar = this.f233a;
        if (tVar != null) {
            return tVar;
        }
        t tVar2 = new t(this);
        this.f233a = tVar2;
        return tVar2;
    }

    @Override // androidx.activity.n
    public final m getOnBackPressedDispatcher() {
        return this.f234b;
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        this.f234b.b();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            m mVar = this.f234b;
            mVar.f244e = onBackInvokedDispatcher;
            mVar.c();
        }
        t tVar = this.f233a;
        if (tVar == null) {
            tVar = new t(this);
            this.f233a = tVar;
        }
        tVar.e(Lifecycle$Event.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        t tVar = this.f233a;
        if (tVar == null) {
            tVar = new t(this);
            this.f233a = tVar;
        }
        tVar.e(Lifecycle$Event.ON_RESUME);
    }

    @Override // android.app.Dialog
    public void onStop() {
        t tVar = this.f233a;
        if (tVar == null) {
            tVar = new t(this);
            this.f233a = tVar;
        }
        tVar.e(Lifecycle$Event.ON_DESTROY);
        this.f233a = null;
        super.onStop();
    }
}
