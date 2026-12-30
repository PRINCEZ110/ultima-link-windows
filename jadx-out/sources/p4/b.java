package p4;

import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import y4.r;

/* JADX INFO: loaded from: classes.dex */
public final class b extends Drawable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Paint f9810b;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f9815h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9816i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f9817j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f9818k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f9819l;
    public int m;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public y4.p f9821o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public ColorStateList f9822p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final r f9809a = y4.q.f10979a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f9811c = new Path();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f9812d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f9813e = new RectF();
    public final RectF f = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final n1.e f9814g = new n1.e(this);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f9820n = true;

    public b(y4.p pVar) {
        this.f9821o = pVar;
        Paint paint = new Paint(1);
        this.f9810b = paint;
        paint.setStyle(Paint.Style.STROKE);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        boolean z4 = this.f9820n;
        Rect rect = this.f9812d;
        Paint paint = this.f9810b;
        if (z4) {
            copyBounds(rect);
            float fHeight = this.f9815h / rect.height();
            paint.setShader(new LinearGradient(0.0f, rect.top, 0.0f, rect.bottom, new int[]{e0.a.c(this.f9816i, this.m), e0.a.c(this.f9817j, this.m), e0.a.c(e0.a.e(this.f9817j, 0), this.m), e0.a.c(e0.a.e(this.f9819l, 0), this.m), e0.a.c(this.f9819l, this.m), e0.a.c(this.f9818k, this.m)}, new float[]{0.0f, fHeight, 0.5f, 0.5f, 1.0f - fHeight, 1.0f}, Shader.TileMode.CLAMP));
            this.f9820n = false;
        }
        float strokeWidth = paint.getStrokeWidth() / 2.0f;
        copyBounds(rect);
        RectF rectF = this.f9813e;
        rectF.set(rect);
        y4.d dVar = this.f9821o.f10972e;
        Rect bounds = getBounds();
        RectF rectF2 = this.f;
        rectF2.set(bounds);
        float fMin = Math.min(dVar.a(rectF2), rectF.width() / 2.0f);
        y4.p pVar = this.f9821o;
        rectF2.set(getBounds());
        if (pVar.f(rectF2)) {
            rectF.inset(strokeWidth, strokeWidth);
            canvas.drawRoundRect(rectF, fMin, fMin, paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f9814g;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return this.f9815h > 0.0f ? -3 : -2;
    }

    @Override // android.graphics.drawable.Drawable
    public final void getOutline(Outline outline) {
        y4.p pVar = this.f9821o;
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        if (pVar.f(rectF)) {
            y4.d dVar = this.f9821o.f10972e;
            rectF.set(getBounds());
            outline.setRoundRect(getBounds(), dVar.a(rectF));
            return;
        }
        Rect rect = this.f9812d;
        copyBounds(rect);
        RectF rectF2 = this.f9813e;
        rectF2.set(rect);
        y4.p pVar2 = this.f9821o;
        r rVar = this.f9809a;
        Path path = this.f9811c;
        rVar.a(pVar2, 1.0f, rectF2, null, path);
        m4.a.d(outline, path);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        y4.p pVar = this.f9821o;
        Rect bounds = getBounds();
        RectF rectF = this.f;
        rectF.set(bounds);
        if (!pVar.f(rectF)) {
            return true;
        }
        int iRound = Math.round(this.f9815h);
        rect.set(iRound, iRound, iRound, iRound);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        ColorStateList colorStateList = this.f9822p;
        return (colorStateList != null && colorStateList.isStateful()) || super.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        this.f9820n = true;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        int colorForState;
        ColorStateList colorStateList = this.f9822p;
        if (colorStateList != null && (colorForState = colorStateList.getColorForState(iArr, this.m)) != this.m) {
            this.f9820n = true;
            this.m = colorForState;
        }
        if (this.f9820n) {
            invalidateSelf();
        }
        return this.f9820n;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f9810b.setAlpha(i3);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f9810b.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
