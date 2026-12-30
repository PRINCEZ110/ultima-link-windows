package h4;

import android.view.View;
import com.google.android.material.carousel.MaskableFrameLayout;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8574e = false;

    public j(MaskableFrameLayout maskableFrameLayout) {
        c(maskableFrameLayout);
    }

    private void c(View view) {
        view.setOutlineProvider(new i(0, this));
    }

    @Override // h4.h
    public final void a(MaskableFrameLayout maskableFrameLayout) {
        p pVar;
        if (!this.f8570c.isEmpty() && (pVar = this.f8569b) != null) {
            this.f8574e = pVar.f(this.f8570c);
        }
        maskableFrameLayout.setClipToOutline(!b());
        if (b()) {
            maskableFrameLayout.invalidate();
        } else {
            maskableFrameLayout.invalidateOutline();
        }
    }

    @Override // h4.h
    public final boolean b() {
        return !this.f8574e || this.f8568a;
    }
}
