package n0;

import android.R;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public class h2 extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Window f9103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final View f9104h;

    public h2(Window window, View view) {
        this.f9103g = window;
        this.f9104h = view;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void K() {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((8 & i3) != 0) {
                if (i3 == 1) {
                    x0(4);
                } else if (i3 == 2) {
                    x0(2);
                } else if (i3 == 8) {
                    Window window = this.f9103g;
                    ((InputMethodManager) window.getContext().getSystemService("input_method")).hideSoftInputFromWindow(window.getDecorView().getWindowToken(), 0);
                }
            }
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void i0(boolean z4) {
        if (!z4) {
            y0(8192);
            return;
        }
        Window window = this.f9103g;
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        x0(8192);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void n0() {
        for (int i3 = 1; i3 <= 256; i3 <<= 1) {
            if ((8 & i3) != 0) {
                Window window = this.f9103g;
                if (i3 == 1) {
                    y0(4);
                    window.clearFlags(1024);
                } else if (i3 == 2) {
                    y0(2);
                } else if (i3 == 8) {
                    View viewFindViewById = this.f9104h;
                    if (viewFindViewById.isInEditMode() || viewFindViewById.onCheckIsTextEditor()) {
                        viewFindViewById.requestFocus();
                    } else {
                        viewFindViewById = window.getCurrentFocus();
                    }
                    if (viewFindViewById == null) {
                        viewFindViewById = window.findViewById(R.id.content);
                    }
                    if (viewFindViewById != null && viewFindViewById.hasWindowFocus()) {
                        viewFindViewById.post(new com.google.android.material.bottomappbar.a(viewFindViewById, 1));
                    }
                }
            }
        }
    }

    public final void x0(int i3) {
        View decorView = this.f9103g.getDecorView();
        decorView.setSystemUiVisibility(i3 | decorView.getSystemUiVisibility());
    }

    public final void y0(int i3) {
        View decorView = this.f9103g.getDecorView();
        decorView.setSystemUiVisibility((~i3) & decorView.getSystemUiVisibility());
    }
}
