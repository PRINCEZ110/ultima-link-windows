package h4;

import android.view.View;
import com.google.android.material.carousel.MaskableFrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class l extends h {
    public l(MaskableFrameLayout maskableFrameLayout) {
        c(maskableFrameLayout);
    }

    private void c(View view) {
        view.setOutlineProvider(new k(this));
    }

    @Override // h4.h
    public final void a(MaskableFrameLayout maskableFrameLayout) {
        maskableFrameLayout.setClipToOutline(!this.f8568a);
        if (this.f8568a) {
            maskableFrameLayout.invalidate();
        } else {
            maskableFrameLayout.invalidateOutline();
        }
    }

    @Override // h4.h
    public final boolean b() {
        return this.f8568a;
    }
}
