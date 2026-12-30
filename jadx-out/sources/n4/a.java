package n4;

import android.content.Context;
import android.graphics.Color;
import com.yscoco.kanha.R;
import o3.e;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final int f = (int) Math.round(5.1000000000000005d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9266a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9267b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9268c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9269d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f9270e;

    public a(Context context) {
        boolean zD = e.D(context, R.attr.elevationOverlayEnabled, false);
        int iO = f.o(context, R.attr.elevationOverlayColor, 0);
        int iO2 = f.o(context, R.attr.elevationOverlayAccentColor, 0);
        int iO3 = f.o(context, R.attr.colorSurface, 0);
        float f3 = context.getResources().getDisplayMetrics().density;
        this.f9266a = zD;
        this.f9267b = iO;
        this.f9268c = iO2;
        this.f9269d = iO3;
        this.f9270e = f3;
    }

    public final int a(int i3, float f3) {
        int i6;
        if (!this.f9266a || e0.a.e(i3, 255) != this.f9269d) {
            return i3;
        }
        float f7 = this.f9270e;
        float fMin = (f7 <= 0.0f || f3 <= 0.0f) ? 0.0f : Math.min(((((float) Math.log1p(f3 / f7)) * 4.5f) + 2.0f) / 100.0f, 1.0f);
        int iAlpha = Color.alpha(i3);
        int iH = f.H(e0.a.e(i3, 255), fMin, this.f9267b);
        if (fMin > 0.0f && (i6 = this.f9268c) != 0) {
            iH = e0.a.c(e0.a.e(i6, f), iH);
        }
        return e0.a.e(iH, iAlpha);
    }
}
