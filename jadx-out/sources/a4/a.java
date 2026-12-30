package a4;

import a3.n;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinearInterpolator f172a = new LinearInterpolator();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a1.a f173b = new a1.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a1.a f174c = new a1.a(a1.a.f58c);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final a1.a f175d = new a1.a(a1.a.f60e);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final DecelerateInterpolator f176e = new DecelerateInterpolator();

    public static float a(float f, float f3, float f7) {
        return n.a(f3, f, f7, f);
    }

    public static float b(float f, float f3, float f7, float f8, float f9) {
        if (f9 <= f7) {
            return f;
        }
        return f9 >= f8 ? f3 : a(f, f3, (f9 - f7) / (f8 - f7));
    }

    public static int c(int i3, float f, int i6) {
        return Math.round(f * (i6 - i3)) + i3;
    }
}
