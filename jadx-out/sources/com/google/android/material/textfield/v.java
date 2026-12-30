package com.google.android.material.textfield;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public final class v implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextInputLayout f5033b;

    public /* synthetic */ v(TextInputLayout textInputLayout, int i3) {
        this.f5032a = i3;
        this.f5033b = textInputLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f5032a) {
            case 0:
                CheckableImageButton checkableImageButton = this.f5033b.f4883c.f4969g;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                break;
            default:
                this.f5033b.f4885d.requestLayout();
                break;
        }
    }
}
