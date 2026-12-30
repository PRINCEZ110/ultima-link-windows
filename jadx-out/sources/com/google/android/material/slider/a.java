package com.google.android.material.slider;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.bluetrum.fota.OtaConstants;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import o0.g;
import o0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends s0.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f4775q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Rect f4776r;

    public a(c cVar) {
        super(cVar);
        this.f4776r = new Rect();
        this.f4775q = cVar;
    }

    @Override // s0.b
    public final int n(float f, float f3) {
        int i3 = 0;
        while (true) {
            c cVar = this.f4775q;
            if (i3 >= cVar.getValues().size()) {
                return -1;
            }
            Rect rect = this.f4776r;
            cVar.t(i3, rect);
            if (rect.contains((int) f, (int) f3)) {
                return i3;
            }
            i3++;
        }
    }

    @Override // s0.b
    public final void o(ArrayList arrayList) {
        for (int i3 = 0; i3 < this.f4775q.getValues().size(); i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
    }

    @Override // s0.b
    public final boolean s(int i3, int i6, Bundle bundle) {
        c cVar = this.f4775q;
        if (!cVar.isEnabled()) {
            return false;
        }
        if (i6 != 4096 && i6 != 8192) {
            if (i6 != 16908349 || bundle == null || !bundle.containsKey("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE") || !cVar.r(i3, bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"))) {
                return false;
            }
            cVar.u();
            cVar.postInvalidate();
            p(i3);
            return true;
        }
        float fRound = cVar.N;
        if (fRound == 0.0f) {
            fRound = 1.0f;
        }
        float f = (cVar.J - cVar.I) / fRound;
        float f3 = 20;
        if (f > f3) {
            fRound *= Math.round(f / f3);
        }
        if (i6 == 8192) {
            fRound = -fRound;
        }
        if (cVar.i()) {
            fRound = -fRound;
        }
        if (!cVar.r(i3, m2.a.c(cVar.getValues().get(i3).floatValue() + fRound, cVar.getValueFrom(), cVar.getValueTo()))) {
            return false;
        }
        cVar.u();
        cVar.postInvalidate();
        p(i3);
        return true;
    }

    @Override // s0.b
    public final void u(int i3, h hVar) {
        String string;
        AccessibilityNodeInfo accessibilityNodeInfo = hVar.f9378a;
        hVar.b(g.f9372o);
        c cVar = this.f4775q;
        List<Float> values = cVar.getValues();
        Float f = values.get(i3);
        float fFloatValue = f.floatValue();
        float valueFrom = cVar.getValueFrom();
        float valueTo = cVar.getValueTo();
        if (cVar.isEnabled()) {
            if (fFloatValue > valueFrom) {
                hVar.a(8192);
            }
            if (fFloatValue < valueTo) {
                hVar.a(OtaConstants.DEFAULT_BLOCK_SIZE);
            }
        }
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, valueFrom, valueTo, fFloatValue));
        hVar.h(SeekBar.class.getName());
        StringBuilder sb = new StringBuilder();
        if (cVar.getContentDescription() != null) {
            sb.append(cVar.getContentDescription());
            sb.append(",");
        }
        String str = String.format(((float) ((int) fFloatValue)) == fFloatValue ? "%.0f" : "%.2f", f);
        String string2 = cVar.getContext().getString(R.string.material_slider_value);
        if (values.size() > 1) {
            if (i3 == cVar.getValues().size() - 1) {
                string = cVar.getContext().getString(R.string.material_slider_range_end);
            } else {
                string = i3 == 0 ? cVar.getContext().getString(R.string.material_slider_range_start) : "";
            }
            string2 = string;
        }
        Locale locale = Locale.US;
        sb.append(string2 + ", " + str);
        hVar.j(sb.toString());
        Rect rect = this.f4776r;
        cVar.t(i3, rect);
        accessibilityNodeInfo.setBoundsInParent(rect);
    }
}
