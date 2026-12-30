package com.google.android.material.internal;

import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public CharSequence f4552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f4553b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4554c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4555d;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4561k;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Layout.Alignment f4556e = Layout.Alignment.ALIGN_NORMAL;
    public int f = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4557g = 0.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4558h = 1.0f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4559i = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f4560j = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public TextUtils.TruncateAt f4562l = null;

    public x(CharSequence charSequence, TextPaint textPaint, int i3) {
        this.f4552a = charSequence;
        this.f4553b = textPaint;
        this.f4554c = i3;
        this.f4555d = charSequence.length();
    }

    public final StaticLayout a() {
        if (this.f4552a == null) {
            this.f4552a = "";
        }
        int iMax = Math.max(0, this.f4554c);
        CharSequence charSequenceEllipsize = this.f4552a;
        int i3 = this.f;
        TextPaint textPaint = this.f4553b;
        if (i3 == 1) {
            charSequenceEllipsize = TextUtils.ellipsize(charSequenceEllipsize, textPaint, iMax, this.f4562l);
        }
        int iMin = Math.min(charSequenceEllipsize.length(), this.f4555d);
        this.f4555d = iMin;
        if (this.f4561k && this.f == 1) {
            this.f4556e = Layout.Alignment.ALIGN_OPPOSITE;
        }
        StaticLayout.Builder builderObtain = StaticLayout.Builder.obtain(charSequenceEllipsize, 0, iMin, textPaint, iMax);
        builderObtain.setAlignment(this.f4556e);
        builderObtain.setIncludePad(this.f4560j);
        builderObtain.setTextDirection(this.f4561k ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        TextUtils.TruncateAt truncateAt = this.f4562l;
        if (truncateAt != null) {
            builderObtain.setEllipsize(truncateAt);
        }
        builderObtain.setMaxLines(this.f);
        float f = this.f4557g;
        if (f != 0.0f || this.f4558h != 1.0f) {
            builderObtain.setLineSpacing(f, this.f4558h);
        }
        if (this.f > 1) {
            builderObtain.setHyphenationFrequency(this.f4559i);
        }
        return builderObtain.build();
    }
}
