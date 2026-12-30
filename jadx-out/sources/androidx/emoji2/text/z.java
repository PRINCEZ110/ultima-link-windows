package androidx.emoji2.text;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import java.util.stream.IntStream;

/* JADX INFO: loaded from: classes.dex */
public final class z implements Spannable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1636a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Spannable f1637b;

    public z(Spannable spannable) {
        this.f1637b = spannable;
    }

    public final void a() {
        Spannable spannable = this.f1637b;
        if (!this.f1636a) {
            if ((Build.VERSION.SDK_INT < 28 ? new y4.f(8) : new y(8)).r(spannable)) {
                this.f1637b = new SpannableString(spannable);
            }
        }
        this.f1636a = true;
    }

    @Override // java.lang.CharSequence
    public final char charAt(int i3) {
        return this.f1637b.charAt(i3);
    }

    @Override // java.lang.CharSequence
    public final IntStream chars() {
        return this.f1637b.chars();
    }

    @Override // java.lang.CharSequence
    public final IntStream codePoints() {
        return this.f1637b.codePoints();
    }

    @Override // android.text.Spanned
    public final int getSpanEnd(Object obj) {
        return this.f1637b.getSpanEnd(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanFlags(Object obj) {
        return this.f1637b.getSpanFlags(obj);
    }

    @Override // android.text.Spanned
    public final int getSpanStart(Object obj) {
        return this.f1637b.getSpanStart(obj);
    }

    @Override // android.text.Spanned
    public final Object[] getSpans(int i3, int i6, Class cls) {
        return this.f1637b.getSpans(i3, i6, cls);
    }

    @Override // java.lang.CharSequence
    public final int length() {
        return this.f1637b.length();
    }

    @Override // android.text.Spanned
    public final int nextSpanTransition(int i3, int i6, Class cls) {
        return this.f1637b.nextSpanTransition(i3, i6, cls);
    }

    @Override // android.text.Spannable
    public final void removeSpan(Object obj) {
        a();
        this.f1637b.removeSpan(obj);
    }

    @Override // android.text.Spannable
    public final void setSpan(Object obj, int i3, int i6, int i7) {
        a();
        this.f1637b.setSpan(obj, i3, i6, i7);
    }

    @Override // java.lang.CharSequence
    public final CharSequence subSequence(int i3, int i6) {
        return this.f1637b.subSequence(i3, i6);
    }

    @Override // java.lang.CharSequence
    public final String toString() {
        return this.f1637b.toString();
    }

    public z(CharSequence charSequence) {
        this.f1637b = new SpannableString(charSequence);
    }
}
