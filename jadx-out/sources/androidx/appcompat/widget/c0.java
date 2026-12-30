package androidx.appcompat.widget;

import android.content.res.TypedArray;
import android.text.InputFilter;
import android.util.AttributeSet;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextView f736a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y0.h f737b;

    public c0(TextView textView) {
        this.f736a = textView;
        this.f737b = new y0.h(textView);
    }

    public final InputFilter[] a(InputFilter[] inputFilterArr) {
        return ((u3.f) this.f737b.f10817a).v(inputFilterArr);
    }

    public final void b(AttributeSet attributeSet, int i3) {
        TypedArray typedArrayObtainStyledAttributes = this.f736a.getContext().obtainStyledAttributes(attributeSet, e.a.f8355j, i3, 0);
        try {
            boolean z4 = typedArrayObtainStyledAttributes.hasValue(14) ? typedArrayObtainStyledAttributes.getBoolean(14, true) : true;
            typedArrayObtainStyledAttributes.recycle();
            d(z4);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public final void c(boolean z4) {
        ((u3.f) this.f737b.f10817a).P(z4);
    }

    public final void d(boolean z4) {
        ((u3.f) this.f737b.f10817a).Q(z4);
    }
}
