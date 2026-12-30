package com.google.android.gms.common.internal;

import a3.n;
import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.Button;

/* JADX INFO: loaded from: classes.dex */
public final class zaaa extends Button {
    public zaaa(Context context, AttributeSet attributeSet) {
        super(context, null, R.attr.buttonStyle);
    }

    public static final int a(int i3, int i6, int i7, int i8) {
        if (i3 == 0) {
            return i6;
        }
        if (i3 == 1) {
            return i7;
        }
        if (i3 == 2) {
            return i8;
        }
        throw new IllegalStateException(n.e(i3, "Unknown color scheme: "));
    }
}
