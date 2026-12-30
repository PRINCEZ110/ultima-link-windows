package n0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public final class j2 extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final WindowInsetsController f9106g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Window f9107h;

    public j2(WindowInsetsController windowInsetsController) {
        this.f9106g = windowInsetsController;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void K() {
        this.f9106g.hide(8);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void h0(boolean z4) {
        Window window = this.f9107h;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 16);
            }
            this.f9106g.setSystemBarsAppearance(16, 16);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-17));
        }
        this.f9106g.setSystemBarsAppearance(0, 16);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void i0(boolean z4) {
        Window window = this.f9107h;
        if (z4) {
            if (window != null) {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
            }
            this.f9106g.setSystemBarsAppearance(8, 8);
            return;
        }
        if (window != null) {
            View decorView2 = window.getDecorView();
            decorView2.setSystemUiVisibility(decorView2.getSystemUiVisibility() & (-8193));
        }
        this.f9106g.setSystemBarsAppearance(0, 8);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void n0() {
        Window window = this.f9107h;
        if (window != null && Build.VERSION.SDK_INT < 32) {
            ((InputMethodManager) window.getContext().getSystemService("input_method")).isActive();
        }
        this.f9106g.show(8);
    }

    public j2(Window window) {
        this(window.getInsetsController());
        this.f9107h = window;
    }
}
