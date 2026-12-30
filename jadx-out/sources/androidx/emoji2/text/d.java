package androidx.emoji2.text;

import android.text.TextPaint;

/* JADX INFO: loaded from: classes.dex */
public final class d implements h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f1579b = new ThreadLocal();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f1580a;

    public d() {
        TextPaint textPaint = new TextPaint();
        this.f1580a = textPaint;
        textPaint.setTextSize(10.0f);
    }
}
