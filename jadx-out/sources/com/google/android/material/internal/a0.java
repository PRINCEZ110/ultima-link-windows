package com.google.android.material.internal;

import android.content.Context;
import android.text.TextPaint;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4452c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final WeakReference f4454e;
    public v4.e f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f4450a = new TextPaint(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f4451b = new y(0, this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f4453d = true;

    public a0(z zVar) {
        this.f4454e = new WeakReference(null);
        this.f4454e = new WeakReference(zVar);
    }

    public final float a(String str) {
        if (!this.f4453d) {
            return this.f4452c;
        }
        float fMeasureText = str == null ? 0.0f : this.f4450a.measureText((CharSequence) str, 0, str.length());
        this.f4452c = fMeasureText;
        this.f4453d = false;
        return fMeasureText;
    }

    public final void b(v4.e eVar, Context context) {
        if (this.f != eVar) {
            this.f = eVar;
            if (eVar != null) {
                TextPaint textPaint = this.f4450a;
                y yVar = this.f4451b;
                eVar.f(context, textPaint, yVar);
                z zVar = (z) this.f4454e.get();
                if (zVar != null) {
                    textPaint.drawableState = zVar.getState();
                }
                eVar.e(context, textPaint, yVar);
                this.f4453d = true;
            }
            z zVar2 = (z) this.f4454e.get();
            if (zVar2 != null) {
                zVar2.a();
                zVar2.onStateChange(zVar2.getState());
            }
        }
    }
}
