package o;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f9349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9350b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final RectF f9351c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f9352d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f9353e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public ColorStateList f9355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public PorterDuffColorFilter f9356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f9357j;
    public boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f9354g = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public PorterDuff.Mode f9358k = PorterDuff.Mode.SRC_IN;

    public a(ColorStateList colorStateList, float f) {
        this.f9349a = f;
        Paint paint = new Paint(5);
        this.f9350b = paint;
        colorStateList = colorStateList == null ? ColorStateList.valueOf(0) : colorStateList;
        this.f9355h = colorStateList;
        paint.setColor(colorStateList.getColorForState(getState(), this.f9355h.getDefaultColor()));
        this.f9351c = new RectF();
        this.f9352d = new Rect();
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    public final void b(Rect rect) {
        if (rect == null) {
            rect = getBounds();
        }
        float f = rect.left;
        float f3 = rect.top;
        float f7 = rect.right;
        float f8 = rect.bottom;
        RectF rectF = this.f9351c;
        rectF.set(f, f3, f7, f8);
        Rect rect2 = this.f9352d;
        rect2.set(rect);
        if (this.f) {
            rect2.inset((int) Math.ceil(b.a(this.f9353e, this.f9349a, this.f9354g)), (int) Math.ceil(b.b(this.f9353e, this.f9349a, this.f9354g)));
            rectF.set(rect2);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z4;
        PorterDuffColorFilter porterDuffColorFilter = this.f9356i;
        Paint paint = this.f9350b;
        if (porterDuffColorFilter == null || paint.getColorFilter() != null) {
            z4 = false;
        } else {
            paint.setColorFilter(this.f9356i);
            z4 = true;
        }
        RectF rectF = this.f9351c;
        float f = this.f9349a;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (z4) {
            paint.setColorFilter(null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        outline.setRoundRect(this.f9352d, this.f9349a);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f9357j;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        ColorStateList colorStateList2 = this.f9355h;
        return (colorStateList2 != null && colorStateList2.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        super.onBoundsChange(rect);
        b(rect);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        PorterDuff.Mode mode;
        ColorStateList colorStateList = this.f9355h;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        Paint paint = this.f9350b;
        boolean z4 = colorForState != paint.getColor();
        if (z4) {
            paint.setColor(colorForState);
        }
        ColorStateList colorStateList2 = this.f9357j;
        if (colorStateList2 == null || (mode = this.f9358k) == null) {
            return z4;
        }
        this.f9356i = a(colorStateList2, mode);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f9350b.setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f9350b.setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        this.f9357j = colorStateList;
        this.f9356i = a(colorStateList, this.f9358k);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        this.f9358k = mode;
        this.f9356i = a(this.f9357j, mode);
        invalidateSelf();
    }
}
