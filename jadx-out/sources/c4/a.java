package c4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.badge.BadgeState$State;
import com.google.android.material.internal.a0;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.z;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import v4.e;
import y4.j;
import y4.n;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable implements z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f2879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f2880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a0 f2881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f2882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b f2883e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f2884g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f2885h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f2886i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f2887j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f2888k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public WeakReference f2889l;
    public WeakReference m;

    public a(Context context, BadgeState$State badgeState$State) {
        e eVar;
        WeakReference weakReference = new WeakReference(context);
        this.f2879a = weakReference;
        d0.d(context, d0.f4498b, "Theme.MaterialComponents");
        this.f2882d = new Rect();
        a0 a0Var = new a0(this);
        this.f2881c = a0Var;
        Paint.Align align = Paint.Align.CENTER;
        TextPaint textPaint = a0Var.f4450a;
        textPaint.setTextAlign(align);
        b bVar = new b(context, badgeState$State);
        this.f2883e = bVar;
        boolean zA = bVar.a();
        BadgeState$State badgeState$State2 = bVar.f2891b;
        j jVar = new j(p.a(context, zA ? badgeState$State2.f3992g.intValue() : badgeState$State2.f3991e.intValue(), bVar.a() ? badgeState$State2.f3993h.intValue() : badgeState$State2.f.intValue()).a());
        this.f2880b = jVar;
        e();
        Context context2 = (Context) weakReference.get();
        if (context2 != null && a0Var.f != (eVar = new e(context2, badgeState$State2.f3990d.intValue()))) {
            a0Var.b(eVar, context2);
            textPaint.setColor(badgeState$State2.f3989c.intValue());
            invalidateSelf();
            g();
            invalidateSelf();
        }
        this.f2885h = ((int) Math.pow(10.0d, ((double) badgeState$State2.f3996k) - 1.0d)) - 1;
        a0Var.f4453d = true;
        g();
        invalidateSelf();
        a0Var.f4453d = true;
        e();
        g();
        invalidateSelf();
        textPaint.setAlpha(getAlpha());
        invalidateSelf();
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(badgeState$State2.f3988b.intValue());
        if (jVar.f10934a.f10919c != colorStateListValueOf) {
            jVar.m(colorStateListValueOf);
            invalidateSelf();
        }
        textPaint.setColor(badgeState$State2.f3989c.intValue());
        invalidateSelf();
        WeakReference weakReference2 = this.f2889l;
        if (weakReference2 != null && weakReference2.get() != null) {
            View view = (View) this.f2889l.get();
            WeakReference weakReference3 = this.m;
            f(view, weakReference3 != null ? (FrameLayout) weakReference3.get() : null);
        }
        g();
        setVisible(badgeState$State2.f4001q.booleanValue(), false);
    }

    @Override // com.google.android.material.internal.z
    public final void a() {
        invalidateSelf();
    }

    public final String b() {
        int iD = d();
        int i3 = this.f2885h;
        b bVar = this.f2883e;
        if (iD <= i3) {
            return NumberFormat.getInstance(bVar.f2891b.f3997l).format(d());
        }
        Context context = (Context) this.f2879a.get();
        return context == null ? "" : String.format(bVar.f2891b.f3997l, context.getString(R.string.mtrl_exceed_max_badge_number_suffix), Integer.valueOf(this.f2885h), "+");
    }

    public final CharSequence c() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        b bVar = this.f2883e;
        boolean zA = bVar.a();
        BadgeState$State badgeState$State = bVar.f2891b;
        if (!zA) {
            return badgeState$State.m;
        }
        if (badgeState$State.f3998n == 0 || (context = (Context) this.f2879a.get()) == null) {
            return null;
        }
        int iD = d();
        int i3 = this.f2885h;
        return iD <= i3 ? context.getResources().getQuantityString(badgeState$State.f3998n, d(), Integer.valueOf(d())) : context.getString(badgeState$State.f3999o, Integer.valueOf(i3));
    }

    public final int d() {
        b bVar = this.f2883e;
        if (bVar.a()) {
            return bVar.f2891b.f3995j;
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (getBounds().isEmpty() || getAlpha() == 0 || !isVisible()) {
            return;
        }
        this.f2880b.draw(canvas);
        if (this.f2883e.a()) {
            Rect rect = new Rect();
            String strB = b();
            a0 a0Var = this.f2881c;
            a0Var.f4450a.getTextBounds(strB, 0, strB.length(), rect);
            canvas.drawText(strB, this.f, this.f2884g + (rect.height() / 2), a0Var.f4450a);
        }
    }

    public final void e() {
        Context context = (Context) this.f2879a.get();
        if (context == null) {
            return;
        }
        b bVar = this.f2883e;
        boolean zA = bVar.a();
        BadgeState$State badgeState$State = bVar.f2891b;
        this.f2880b.setShapeAppearanceModel(p.a(context, zA ? badgeState$State.f3992g.intValue() : badgeState$State.f3991e.intValue(), bVar.a() ? badgeState$State.f3993h.intValue() : badgeState$State.f.intValue()).a());
        invalidateSelf();
    }

    public final void f(View view, FrameLayout frameLayout) {
        this.f2889l = new WeakReference(view);
        this.m = new WeakReference(frameLayout);
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
        g();
        invalidateSelf();
    }

    public final void g() {
        Context context = (Context) this.f2879a.get();
        WeakReference weakReference = this.f2889l;
        View view = weakReference != null ? (View) weakReference.get() : null;
        if (context == null || view == null) {
            return;
        }
        Rect rect = new Rect();
        Rect rect2 = this.f2882d;
        rect.set(rect2);
        Rect rect3 = new Rect();
        view.getDrawingRect(rect3);
        WeakReference weakReference2 = this.m;
        ViewGroup viewGroup = weakReference2 != null ? (ViewGroup) weakReference2.get() : null;
        if (viewGroup != null) {
            viewGroup.offsetDescendantRectToMyCoords(view, rect3);
        }
        b bVar = this.f2883e;
        boolean zA = bVar.a();
        BadgeState$State badgeState$State = bVar.f2891b;
        int i3 = bVar.f2900l;
        float f = !zA ? bVar.f2892c : bVar.f2893d;
        this.f2886i = f;
        if (f != -1.0f) {
            this.f2888k = f;
            this.f2887j = f;
        } else {
            this.f2888k = Math.round((!bVar.a() ? bVar.f : bVar.f2896h) / 2.0f);
            this.f2887j = Math.round((!bVar.a() ? bVar.f2894e : bVar.f2895g) / 2.0f);
        }
        if (d() > 9) {
            this.f2887j = Math.max(this.f2887j, (this.f2881c.a(b()) / 2.0f) + bVar.f2897i);
        }
        int iIntValue = bVar.a() ? badgeState$State.f4005u.intValue() : badgeState$State.f4003s.intValue();
        if (i3 == 0) {
            iIntValue -= Math.round(this.f2888k);
        }
        int iIntValue2 = badgeState$State.f4007w.intValue() + iIntValue;
        int iIntValue3 = badgeState$State.f4000p.intValue();
        if (iIntValue3 == 8388691 || iIntValue3 == 8388693) {
            this.f2884g = rect3.bottom - iIntValue2;
        } else {
            this.f2884g = rect3.top + iIntValue2;
        }
        int iIntValue4 = bVar.a() ? badgeState$State.f4004t.intValue() : badgeState$State.f4002r.intValue();
        if (i3 == 1) {
            iIntValue4 += bVar.a() ? bVar.f2899k : bVar.f2898j;
        }
        int iIntValue5 = badgeState$State.f4006v.intValue() + iIntValue4;
        int iIntValue6 = badgeState$State.f4000p.intValue();
        if (iIntValue6 == 8388659 || iIntValue6 == 8388691) {
            WeakHashMap weakHashMap = a1.f9068a;
            this.f = j0.d(view) == 0 ? (rect3.left - this.f2887j) + iIntValue5 : (rect3.right + this.f2887j) - iIntValue5;
        } else {
            WeakHashMap weakHashMap2 = a1.f9068a;
            this.f = j0.d(view) == 0 ? (rect3.right + this.f2887j) - iIntValue5 : (rect3.left - this.f2887j) + iIntValue5;
        }
        float f3 = this.f;
        float f7 = this.f2884g;
        float f8 = this.f2887j;
        float f9 = this.f2888k;
        rect2.set((int) (f3 - f8), (int) (f7 - f9), (int) (f3 + f8), (int) (f7 + f9));
        float f10 = this.f2886i;
        j jVar = this.f2880b;
        if (f10 != -1.0f) {
            n nVarG = jVar.f10934a.f10917a.g();
            nVarG.b(f10);
            jVar.setShapeAppearanceModel(nVarG.a());
        }
        if (rect.equals(rect2)) {
            return;
        }
        jVar.setBounds(rect2);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f2883e.f2891b.f3994i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f2882d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f2882d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        return false;
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.z
    public final boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        b bVar = this.f2883e;
        bVar.f2890a.f3994i = i3;
        bVar.f2891b.f3994i = i3;
        this.f2881c.f4450a.setAlpha(getAlpha());
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }
}
