package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public abstract class n3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f898a = new ThreadLocal();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int[] f899b = {-16842910};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int[] f900c = {R.attr.state_focused};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f901d = {R.attr.state_pressed};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int[] f902e = {R.attr.state_checked};
    public static final int[] f = new int[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int[] f903g = new int[1];

    public static void a(View view, Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e.a.f8356k);
        try {
            if (!typedArrayObtainStyledAttributes.hasValue(117)) {
                Log.e("ThemeUtils", "View " + view.getClass() + " is an AppCompat widget that can only be used with a Theme.AppCompat theme (or descendant).");
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static int b(Context context, int i3) {
        ColorStateList colorStateListD = d(context, i3);
        if (colorStateListD != null && colorStateListD.isStateful()) {
            return colorStateListD.getColorForState(f899b, colorStateListD.getDefaultColor());
        }
        ThreadLocal threadLocal = f898a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        context.getTheme().resolveAttribute(R.attr.disabledAlpha, typedValue, true);
        float f3 = typedValue.getFloat();
        int iC = c(context, i3);
        return e0.a.e(iC, Math.round(Color.alpha(iC) * f3));
    }

    public static int c(Context context, int i3) {
        int[] iArr = f903g;
        iArr[0] = i3;
        androidx.appcompat.app.u0 u0VarI = androidx.appcompat.app.u0.I(context, null, iArr);
        try {
            return ((TypedArray) u0VarI.f423c).getColor(0, 0);
        } finally {
            u0VarI.L();
        }
    }

    public static ColorStateList d(Context context, int i3) {
        int[] iArr = f903g;
        iArr[0] = i3;
        androidx.appcompat.app.u0 u0VarI = androidx.appcompat.app.u0.I(context, null, iArr);
        try {
            return u0VarI.x(0);
        } finally {
            u0VarI.L();
        }
    }
}
