package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final PorterDuff.Mode f726b = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static a0 f727c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n2 f728a;

    public static synchronized a0 a() {
        try {
            if (f727c == null) {
                d();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f727c;
    }

    public static synchronized PorterDuffColorFilter c(int i3, PorterDuff.Mode mode) {
        return n2.e(i3, mode);
    }

    public static synchronized void d() {
        if (f727c == null) {
            a0 a0Var = new a0();
            f727c = a0Var;
            a0Var.f728a = n2.b();
            n2 n2Var = f727c.f728a;
            z zVar = new z();
            synchronized (n2Var) {
                n2Var.f897e = zVar;
            }
        }
    }

    public static void e(Drawable drawable, p3 p3Var, int[] iArr) {
        PorterDuff.Mode mode = n2.f;
        int[] state = drawable.getState();
        int[] iArr2 = o1.f906a;
        if (drawable.mutate() != drawable) {
            Log.d("ResourceManagerInternal", "Mutated drawable is not the same instance as the input.");
            return;
        }
        if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
            drawable.setState(new int[0]);
            drawable.setState(state);
        }
        boolean z4 = p3Var.f927d;
        if (!z4 && !p3Var.f926c) {
            drawable.clearColorFilter();
            return;
        }
        PorterDuffColorFilter porterDuffColorFilterE = null;
        ColorStateList colorStateList = z4 ? p3Var.f924a : null;
        PorterDuff.Mode mode2 = p3Var.f926c ? p3Var.f925b : n2.f;
        if (colorStateList != null && mode2 != null) {
            porterDuffColorFilterE = n2.e(colorStateList.getColorForState(iArr, 0), mode2);
        }
        drawable.setColorFilter(porterDuffColorFilterE);
    }

    public final synchronized Drawable b(Context context, int i3) {
        return this.f728a.c(context, i3);
    }
}
