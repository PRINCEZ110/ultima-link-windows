package androidx.emoji2.text;

import android.os.Build;
import android.text.Editable;
import android.text.SpanWatcher;
import android.text.Spannable;
import android.text.TextWatcher;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public final class v implements TextWatcher, SpanWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1629a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AtomicInteger f1630b = new AtomicInteger(0);

    public v(Object obj) {
        this.f1629a = obj;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        ((TextWatcher) this.f1629a).afterTextChanged(editable);
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        ((TextWatcher) this.f1629a).beforeTextChanged(charSequence, i3, i6, i7);
    }

    @Override // android.text.SpanWatcher
    public final void onSpanAdded(Spannable spannable, Object obj, int i3, int i6) {
        if (this.f1630b.get() <= 0 || !(obj instanceof x)) {
            ((SpanWatcher) this.f1629a).onSpanAdded(spannable, obj, i3, i6);
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x001c A[PHI: r11
  0x001c: PHI (r11v1 int) = (r11v0 int), (r11v3 int) binds: [B:8:0x0011, B:12:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.text.SpanWatcher
    public final void onSpanChanged(Spannable spannable, Object obj, int i3, int i6, int i7, int i8) {
        int i9;
        int i10;
        if (this.f1630b.get() <= 0 || !(obj instanceof x)) {
            if (Build.VERSION.SDK_INT >= 28) {
                i9 = i3;
                i10 = i7;
            } else {
                if (i3 > i6) {
                    i3 = 0;
                }
                if (i7 > i8) {
                    i9 = i3;
                    i10 = 0;
                } else {
                    i9 = i3;
                    i10 = i7;
                }
            }
            ((SpanWatcher) this.f1629a).onSpanChanged(spannable, obj, i9, i6, i10, i8);
        }
    }

    @Override // android.text.SpanWatcher
    public final void onSpanRemoved(Spannable spannable, Object obj, int i3, int i6) {
        if (this.f1630b.get() <= 0 || !(obj instanceof x)) {
            ((SpanWatcher) this.f1629a).onSpanRemoved(spannable, obj, i3, i6);
        }
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        ((TextWatcher) this.f1629a).onTextChanged(charSequence, i3, i6, i7);
    }
}
