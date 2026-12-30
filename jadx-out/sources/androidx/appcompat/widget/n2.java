package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.TypedValue;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class n2 {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static n2 f891g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public WeakHashMap f893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final WeakHashMap f894b = new WeakHashMap(0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TypedValue f895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f896d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public z f897e;
    public static final PorterDuff.Mode f = PorterDuff.Mode.SRC_IN;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m2 f892h = new m2(6);

    public static synchronized n2 b() {
        try {
            if (f891g == null) {
                f891g = new n2();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f891g;
    }

    public static synchronized PorterDuffColorFilter e(int i3, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilter;
        m2 m2Var = f892h;
        m2Var.getClass();
        int i6 = (31 + i3) * 31;
        porterDuffColorFilter = (PorterDuffColorFilter) m2Var.a(Integer.valueOf(mode.hashCode() + i6));
        if (porterDuffColorFilter == null) {
            porterDuffColorFilter = new PorterDuffColorFilter(i3, mode);
        }
        return porterDuffColorFilter;
    }

    public final Drawable a(Context context, int i3) {
        Drawable drawableNewDrawable;
        WeakReference weakReference;
        if (this.f895c == null) {
            this.f895c = new TypedValue();
        }
        TypedValue typedValue = this.f895c;
        context.getResources().getValue(i3, typedValue, true);
        long j2 = (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
        synchronized (this) {
            p.e eVar = (p.e) this.f894b.get(context);
            drawableNewDrawable = null;
            if (eVar != null && (weakReference = (WeakReference) eVar.c(j2, null)) != null) {
                Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
                if (constantState != null) {
                    drawableNewDrawable = constantState.newDrawable(context.getResources());
                } else {
                    eVar.f(j2);
                }
            }
        }
        if (drawableNewDrawable != null) {
            return drawableNewDrawable;
        }
        LayerDrawable layerDrawableC = null;
        if (this.f897e != null) {
            if (i3 == R.drawable.abc_cab_background_top_material) {
                layerDrawableC = new LayerDrawable(new Drawable[]{c(context, R.drawable.abc_cab_background_internal_bg), c(context, 2131165241)});
            } else if (i3 == R.drawable.abc_ratingbar_material) {
                layerDrawableC = z.c(this, context, R.dimen.abc_star_big);
            } else if (i3 == R.drawable.abc_ratingbar_indicator_material) {
                layerDrawableC = z.c(this, context, R.dimen.abc_star_medium);
            } else if (i3 == R.drawable.abc_ratingbar_small_material) {
                layerDrawableC = z.c(this, context, R.dimen.abc_star_small);
            }
        }
        if (layerDrawableC == null) {
            return layerDrawableC;
        }
        layerDrawableC.setChangingConfigurations(typedValue.changingConfigurations);
        synchronized (this) {
            try {
                Drawable.ConstantState constantState2 = layerDrawableC.getConstantState();
                if (constantState2 != null) {
                    p.e eVar2 = (p.e) this.f894b.get(context);
                    if (eVar2 == null) {
                        eVar2 = new p.e();
                        this.f894b.put(context, eVar2);
                    }
                    eVar2.e(j2, new WeakReference(constantState2));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return layerDrawableC;
    }

    public final synchronized Drawable c(Context context, int i3) {
        return d(context, i3, false);
    }

    public final synchronized Drawable d(Context context, int i3, boolean z4) {
        Drawable drawableA;
        try {
            if (!this.f896d) {
                this.f896d = true;
                Drawable drawableC = c(context, R.drawable.abc_vector_test);
                if (drawableC == null || (!(drawableC instanceof n1.p) && !"android.graphics.drawable.VectorDrawable".equals(drawableC.getClass().getName()))) {
                    this.f896d = false;
                    throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
                }
            }
            drawableA = a(context, i3);
            if (drawableA == null) {
                drawableA = c0.c.b(context, i3);
            }
            if (drawableA != null) {
                drawableA = g(context, i3, z4, drawableA);
            }
            if (drawableA != null) {
                o1.a(drawableA);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableA;
    }

    public final synchronized ColorStateList f(Context context, int i3) {
        ColorStateList colorStateList;
        p.l lVar;
        WeakHashMap weakHashMap = this.f893a;
        ColorStateList colorStateListD = null;
        colorStateList = (weakHashMap == null || (lVar = (p.l) weakHashMap.get(context)) == null) ? null : (ColorStateList) lVar.b(i3, null);
        if (colorStateList == null) {
            z zVar = this.f897e;
            if (zVar != null) {
                colorStateListD = zVar.d(context, i3);
            }
            if (colorStateListD != null) {
                if (this.f893a == null) {
                    this.f893a = new WeakHashMap();
                }
                p.l lVar2 = (p.l) this.f893a.get(context);
                if (lVar2 == null) {
                    lVar2 = new p.l();
                    this.f893a.put(context, lVar2);
                }
                lVar2.a(i3, colorStateListD);
            }
            colorStateList = colorStateListD;
        }
        return colorStateList;
    }

    public final Drawable g(Context context, int i3, boolean z4, Drawable drawable) {
        boolean z6;
        int iRound;
        ColorStateList colorStateListF = f(context, i3);
        PorterDuff.Mode mode = null;
        if (colorStateListF != null) {
            int[] iArr = o1.f906a;
            Drawable drawableMutate = drawable.mutate();
            f0.b.h(drawableMutate, colorStateListF);
            if (this.f897e != null && i3 == R.drawable.abc_switch_thumb_material) {
                mode = PorterDuff.Mode.MULTIPLY;
            }
            if (mode != null) {
                f0.b.i(drawableMutate, mode);
            }
            return drawableMutate;
        }
        z zVar = this.f897e;
        int i6 = R.attr.colorControlNormal;
        if (zVar != null) {
            if (i3 == R.drawable.abc_seekbar_track_material) {
                LayerDrawable layerDrawable = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId = layerDrawable.findDrawableByLayerId(android.R.id.background);
                int iC = n3.c(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode2 = a0.f726b;
                z.e(drawableFindDrawableByLayerId, iC, mode2);
                z.e(layerDrawable.findDrawableByLayerId(android.R.id.secondaryProgress), n3.c(context, R.attr.colorControlNormal), mode2);
                z.e(layerDrawable.findDrawableByLayerId(android.R.id.progress), n3.c(context, R.attr.colorControlActivated), mode2);
                return drawable;
            }
            if (i3 == R.drawable.abc_ratingbar_material || i3 == R.drawable.abc_ratingbar_indicator_material || i3 == R.drawable.abc_ratingbar_small_material) {
                LayerDrawable layerDrawable2 = (LayerDrawable) drawable;
                Drawable drawableFindDrawableByLayerId2 = layerDrawable2.findDrawableByLayerId(android.R.id.background);
                int iB = n3.b(context, R.attr.colorControlNormal);
                PorterDuff.Mode mode3 = a0.f726b;
                z.e(drawableFindDrawableByLayerId2, iB, mode3);
                z.e(layerDrawable2.findDrawableByLayerId(android.R.id.secondaryProgress), n3.c(context, R.attr.colorControlActivated), mode3);
                z.e(layerDrawable2.findDrawableByLayerId(android.R.id.progress), n3.c(context, R.attr.colorControlActivated), mode3);
                return drawable;
            }
        }
        z zVar2 = this.f897e;
        boolean z7 = false;
        if (zVar2 != null) {
            PorterDuff.Mode mode4 = a0.f726b;
            if (z.a((int[]) zVar2.f1003a, i3)) {
                z6 = true;
                iRound = -1;
            } else {
                if (z.a((int[]) zVar2.f1005c, i3)) {
                    i6 = R.attr.colorControlActivated;
                } else {
                    boolean zA = z.a((int[]) zVar2.f1006d, i3);
                    i6 = android.R.attr.colorBackground;
                    if (zA) {
                        mode4 = PorterDuff.Mode.MULTIPLY;
                    } else if (i3 == 2131165261) {
                        iRound = Math.round(40.8f);
                        i6 = android.R.attr.colorForeground;
                        z6 = true;
                    } else {
                        if (i3 != R.drawable.abc_dialog_material_background) {
                            z6 = false;
                            i6 = 0;
                        }
                        iRound = -1;
                    }
                }
                z6 = true;
                iRound = -1;
            }
            if (z6) {
                int[] iArr2 = o1.f906a;
                Drawable drawableMutate2 = drawable.mutate();
                drawableMutate2.setColorFilter(a0.c(n3.c(context, i6), mode4));
                if (iRound != -1) {
                    drawableMutate2.setAlpha(iRound);
                }
                z7 = true;
            }
        }
        if (z7 || !z4) {
            return drawable;
        }
        return null;
    }
}
