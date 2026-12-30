package com.google.android.material.internal;

import android.graphics.Typeface;
import com.google.android.material.chip.Chip;

/* JADX INFO: loaded from: classes.dex */
public final class y extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f4563h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Object f4564i;

    public /* synthetic */ y(int i3, Object obj) {
        this.f4563h = i3;
        this.f4564i = obj;
    }

    @Override // m2.a
    public final void H(int i3) {
        switch (this.f4563h) {
            case 0:
                a0 a0Var = (a0) this.f4564i;
                a0Var.f4453d = true;
                z zVar = (z) a0Var.f4454e.get();
                if (zVar != null) {
                    zVar.a();
                }
                break;
        }
    }

    @Override // m2.a
    public final void I(Typeface typeface, boolean z4) {
        switch (this.f4563h) {
            case 0:
                if (!z4) {
                    a0 a0Var = (a0) this.f4564i;
                    a0Var.f4453d = true;
                    z zVar = (z) a0Var.f4454e.get();
                    if (zVar != null) {
                        zVar.a();
                    }
                    break;
                }
                break;
            default:
                Chip chip = (Chip) this.f4564i;
                i4.d dVar = chip.f4203e;
                chip.setText(dVar.D0 ? dVar.E : chip.getText());
                chip.requestLayout();
                chip.invalidate();
                break;
        }
    }

    private final void Y(int i3) {
    }
}
