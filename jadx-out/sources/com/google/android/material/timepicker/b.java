package com.google.android.material.timepicker;

import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class b implements ViewTreeObserver.OnPreDrawListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f5068a;

    public b(ClockFaceView clockFaceView) {
        this.f5068a = clockFaceView;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        ClockFaceView clockFaceView = this.f5068a;
        if (!clockFaceView.isShown()) {
            return true;
        }
        clockFaceView.getViewTreeObserver().removeOnPreDrawListener(this);
        int height = ((clockFaceView.getHeight() / 2) - clockFaceView.f5037d.f5053d) - clockFaceView.f5044l;
        if (height != clockFaceView.f5071b) {
            clockFaceView.f5071b = height;
            clockFaceView.e();
            ClockHandView clockHandView = clockFaceView.f5037d;
            clockHandView.f5060l = clockFaceView.f5071b;
            clockHandView.invalidate();
        }
        return true;
    }
}
