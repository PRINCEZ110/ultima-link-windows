package com.google.android.material.timepicker;

import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class c extends n0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ClockFaceView f5069d;

    public c(ClockFaceView clockFaceView) {
        this.f5069d = clockFaceView;
    }

    @Override // n0.c
    public final void d(View view, o0.h hVar) {
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f9378a;
        this.f9077a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        int iIntValue = ((Integer) view.getTag(R.id.material_value_index)).intValue();
        if (iIntValue > 0) {
            accessibilityNodeInfo.setTraversalAfter((View) this.f5069d.f5040h.get(iIntValue - 1));
        }
        hVar.i(a5.e.a(0, 1, iIntValue, 1, false, view.isSelected()));
        accessibilityNodeInfo.setClickable(true);
        hVar.b(o0.g.f9365g);
    }

    @Override // n0.c
    public final boolean g(View view, int i3, Bundle bundle) {
        if (i3 != 16) {
            return super.g(view, i3, bundle);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        ClockFaceView clockFaceView = this.f5069d;
        view.getHitRect(clockFaceView.f5038e);
        float fCenterX = clockFaceView.f5038e.centerX();
        float fCenterY = clockFaceView.f5038e.centerY();
        clockFaceView.f5037d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, fCenterX, fCenterY, 0));
        clockFaceView.f5037d.onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 1, fCenterX, fCenterY, 0));
        return true;
    }
}
