package y4;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import java.util.BitSet;

/* JADX INFO: loaded from: classes.dex */
public class j extends Drawable implements a0 {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final Paint f10933w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f10934a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y[] f10935b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final y[] f10936c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final BitSet f10937d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f10938e;
    public final Matrix f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f10939g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Path f10940h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f10941i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f10942j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Region f10943k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Region f10944l;
    public p m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Paint f10945n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Paint f10946o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final x4.a f10947p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final y0.h f10948q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final r f10949r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public PorterDuffColorFilter f10950s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public PorterDuffColorFilter f10951t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final RectF f10952u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f10953v;

    static {
        Paint paint = new Paint(1);
        f10933w = paint;
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    public j() {
        this(new p());
    }

    public void a() {
        invalidateSelf();
    }

    public final void b(RectF rectF, Path path) {
        i iVar = this.f10934a;
        this.f10949r.a(iVar.f10917a, iVar.f10924i, rectF, this.f10948q, path);
        if (this.f10934a.f10923h != 1.0f) {
            Matrix matrix = this.f;
            matrix.reset();
            float f = this.f10934a.f10923h;
            matrix.setScale(f, f, rectF.width() / 2.0f, rectF.height() / 2.0f);
            path.transform(matrix);
        }
        path.computeBounds(this.f10952u, true);
    }

    public final int c(int i3) {
        i iVar = this.f10934a;
        float f = iVar.m + 0.0f + iVar.f10927l;
        n4.a aVar = iVar.f10918b;
        return aVar != null ? aVar.a(i3, f) : i3;
    }

    public final void d(Canvas canvas) {
        if (this.f10937d.cardinality() > 0) {
            Log.w("j", "Compatibility shadow requested but can't be drawn for all operations in this shape.");
        }
        int i3 = this.f10934a.f10930p;
        Path path = this.f10939g;
        x4.a aVar = this.f10947p;
        if (i3 != 0) {
            canvas.drawPath(path, aVar.f10777a);
        }
        for (int i6 = 0; i6 < 4; i6++) {
            y yVar = this.f10935b[i6];
            int i7 = this.f10934a.f10929o;
            Matrix matrix = y.f11006b;
            yVar.a(matrix, aVar, i7, canvas);
            this.f10936c[i6].a(matrix, aVar, this.f10934a.f10929o, canvas);
        }
        if (this.f10953v) {
            i iVar = this.f10934a;
            int iSin = (int) (Math.sin(Math.toRadians(iVar.f10931q)) * ((double) iVar.f10930p));
            int iH = h();
            canvas.translate(-iSin, -iH);
            canvas.drawPath(path, f10933w);
            canvas.translate(iSin, iH);
        }
    }

    /* JADX WARN: Code duplicated, block: B:24:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:26:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e4  */
    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        int iWidth;
        PorterDuffColorFilter porterDuffColorFilter = this.f10950s;
        Paint paint = this.f10945n;
        paint.setColorFilter(porterDuffColorFilter);
        int alpha = paint.getAlpha();
        int i3 = this.f10934a.f10926k;
        paint.setAlpha(((i3 + (i3 >>> 7)) * alpha) >>> 8);
        PorterDuffColorFilter porterDuffColorFilter2 = this.f10951t;
        Paint paint2 = this.f10946o;
        paint2.setColorFilter(porterDuffColorFilter2);
        paint2.setStrokeWidth(this.f10934a.f10925j);
        int alpha2 = paint2.getAlpha();
        int i6 = this.f10934a.f10926k;
        paint2.setAlpha(((i6 + (i6 >>> 7)) * alpha2) >>> 8);
        boolean z4 = this.f10938e;
        Path path = this.f10939g;
        if (z4) {
            p pVarH = this.f10934a.f10917a.h(new h(-(j() ? paint2.getStrokeWidth() / 2.0f : 0.0f)));
            this.m = pVarH;
            float f = this.f10934a.f10924i;
            RectF rectFG = g();
            RectF rectF = this.f10942j;
            rectF.set(rectFG);
            float strokeWidth = j() ? paint2.getStrokeWidth() / 2.0f : 0.0f;
            rectF.inset(strokeWidth, strokeWidth);
            this.f10949r.a(pVarH, f, rectF, null, this.f10940h);
            b(g(), path);
            this.f10938e = false;
        }
        i iVar = this.f10934a;
        int i7 = iVar.f10928n;
        if (i7 != 1 && iVar.f10929o > 0) {
            if (i7 != 2) {
                int i8 = Build.VERSION.SDK_INT;
                if (!iVar.f10917a.f(g()) && !path.isConvex() && i8 < 29) {
                    canvas.save();
                    i iVar2 = this.f10934a;
                    canvas.translate((int) (Math.sin(Math.toRadians(iVar2.f10931q)) * ((double) iVar2.f10930p)), h());
                    if (!this.f10953v) {
                        RectF rectF2 = this.f10952u;
                        iWidth = (int) (rectF2.width() - getBounds().width());
                        int iHeight = (int) (rectF2.height() - getBounds().height());
                        if (iWidth >= 0 || iHeight < 0) {
                            throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                        }
                        Bitmap bitmapCreateBitmap = Bitmap.createBitmap((this.f10934a.f10929o * 2) + ((int) rectF2.width()) + iWidth, (this.f10934a.f10929o * 2) + ((int) rectF2.height()) + iHeight, Bitmap.Config.ARGB_8888);
                        Canvas canvas2 = new Canvas(bitmapCreateBitmap);
                        float f3 = (getBounds().left - this.f10934a.f10929o) - iWidth;
                        float f7 = (getBounds().top - this.f10934a.f10929o) - iHeight;
                        canvas2.translate(-f3, -f7);
                        d(canvas2);
                        canvas.drawBitmap(bitmapCreateBitmap, f3, f7, (Paint) null);
                        bitmapCreateBitmap.recycle();
                        canvas.restore();
                    } else {
                        d(canvas);
                        canvas.restore();
                    }
                }
            } else {
                canvas.save();
                i iVar3 = this.f10934a;
                canvas.translate((int) (Math.sin(Math.toRadians(iVar3.f10931q)) * ((double) iVar3.f10930p)), h());
                if (!this.f10953v) {
                    RectF rectF3 = this.f10952u;
                    iWidth = (int) (rectF3.width() - getBounds().width());
                    int iHeight2 = (int) (rectF3.height() - getBounds().height());
                    if (iWidth >= 0) {
                    }
                    throw new IllegalStateException("Invalid shadow bounds. Check that the treatments result in a valid path.");
                }
                d(canvas);
                canvas.restore();
            }
        }
        i iVar4 = this.f10934a;
        Paint.Style style = iVar4.f10932r;
        if (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.FILL) {
            e(canvas, paint, path, iVar4.f10917a, g());
        }
        if (j()) {
            f(canvas);
        }
        paint.setAlpha(alpha);
        paint2.setAlpha(alpha2);
    }

    public final void e(Canvas canvas, Paint paint, Path path, p pVar, RectF rectF) {
        if (!pVar.f(rectF)) {
            canvas.drawPath(path, paint);
        } else {
            float fA = pVar.f.a(rectF) * this.f10934a.f10924i;
            canvas.drawRoundRect(rectF, fA, fA, paint);
        }
    }

    public void f(Canvas canvas) {
        p pVar = this.m;
        RectF rectFG = g();
        RectF rectF = this.f10942j;
        rectF.set(rectFG);
        boolean zJ = j();
        Paint paint = this.f10946o;
        float strokeWidth = zJ ? paint.getStrokeWidth() / 2.0f : 0.0f;
        rectF.inset(strokeWidth, strokeWidth);
        e(canvas, paint, this.f10940h, pVar, rectF);
    }

    public final RectF g() {
        Rect bounds = getBounds();
        RectF rectF = this.f10941i;
        rectF.set(bounds);
        return rectF;
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f10934a.f10926k;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        return this.f10934a;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        i iVar = this.f10934a;
        if (iVar.f10928n == 2) {
            return;
        }
        if (iVar.f10917a.f(g())) {
            outline.setRoundRect(getBounds(), i() * this.f10934a.f10924i);
        } else {
            RectF rectFG = g();
            Path path = this.f10939g;
            b(rectFG, path);
            m4.a.d(outline, path);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        Rect rect2 = this.f10934a.f10922g;
        if (rect2 == null) {
            return super.getPadding(rect);
        }
        rect.set(rect2);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final Region getTransparentRegion() {
        Rect bounds = getBounds();
        Region region = this.f10943k;
        region.set(bounds);
        RectF rectFG = g();
        Path path = this.f10939g;
        b(rectFG, path);
        Region region2 = this.f10944l;
        region2.setPath(path, region);
        region.op(region2, Region.Op.DIFFERENCE);
        return region;
    }

    public final int h() {
        i iVar = this.f10934a;
        return (int) (Math.cos(Math.toRadians(iVar.f10931q)) * ((double) iVar.f10930p));
    }

    public final float i() {
        return this.f10934a.f10917a.f10972e.a(g());
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        this.f10938e = true;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        if (super.isStateful()) {
            return true;
        }
        ColorStateList colorStateList = this.f10934a.f10921e;
        if (colorStateList != null && colorStateList.isStateful()) {
            return true;
        }
        this.f10934a.getClass();
        ColorStateList colorStateList2 = this.f10934a.f10920d;
        if (colorStateList2 != null && colorStateList2.isStateful()) {
            return true;
        }
        ColorStateList colorStateList3 = this.f10934a.f10919c;
        return colorStateList3 != null && colorStateList3.isStateful();
    }

    public final boolean j() {
        Paint.Style style = this.f10934a.f10932r;
        return (style == Paint.Style.FILL_AND_STROKE || style == Paint.Style.STROKE) && this.f10946o.getStrokeWidth() > 0.0f;
    }

    public final void k(Context context) {
        this.f10934a.f10918b = new n4.a(context);
        v();
    }

    public final void l(float f) {
        i iVar = this.f10934a;
        if (iVar.m != f) {
            iVar.m = f;
            v();
        }
    }

    public final void m(ColorStateList colorStateList) {
        i iVar = this.f10934a;
        if (iVar.f10919c != colorStateList) {
            iVar.f10919c = colorStateList;
            onStateChange(getState());
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() {
        this.f10934a = new i(this.f10934a);
        return this;
    }

    public final void n(float f) {
        i iVar = this.f10934a;
        if (iVar.f10924i != f) {
            iVar.f10924i = f;
            this.f10938e = true;
            invalidateSelf();
        }
    }

    public final void o() {
        this.f10934a.f10932r = Paint.Style.FILL;
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        this.f10938e = true;
        super.onBoundsChange(rect);
    }

    @Override // android.graphics.drawable.Drawable, com.google.android.material.internal.z
    public boolean onStateChange(int[] iArr) {
        boolean z4 = t(iArr) || u();
        if (z4) {
            invalidateSelf();
        }
        return z4;
    }

    public final void p() {
        this.f10947p.a(-12303292);
        this.f10934a.getClass();
        super.invalidateSelf();
    }

    public final void q(int i3) {
        i iVar = this.f10934a;
        if (iVar.f10928n != i3) {
            iVar.f10928n = i3;
            super.invalidateSelf();
        }
    }

    public final void r(ColorStateList colorStateList) {
        i iVar = this.f10934a;
        if (iVar.f10920d != colorStateList) {
            iVar.f10920d = colorStateList;
            onStateChange(getState());
        }
    }

    public final void s(float f) {
        this.f10934a.f10925j = f;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        i iVar = this.f10934a;
        if (iVar.f10926k != i3) {
            iVar.f10926k = i3;
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        this.f10934a.getClass();
        super.invalidateSelf();
    }

    @Override // y4.a0
    public final void setShapeAppearanceModel(p pVar) {
        this.f10934a.f10917a = pVar;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i3) {
        setTintList(ColorStateList.valueOf(i3));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        this.f10934a.f10921e = colorStateList;
        u();
        super.invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(PorterDuff.Mode mode) {
        i iVar = this.f10934a;
        if (iVar.f != mode) {
            iVar.f = mode;
            u();
            super.invalidateSelf();
        }
    }

    public final boolean t(int[] iArr) {
        boolean z4;
        Paint paint;
        int color;
        int colorForState;
        Paint paint2;
        int color2;
        int colorForState2;
        if (this.f10934a.f10919c == null || color2 == (colorForState2 = this.f10934a.f10919c.getColorForState(iArr, (color2 = (paint2 = this.f10945n).getColor())))) {
            z4 = false;
        } else {
            paint2.setColor(colorForState2);
            z4 = true;
        }
        if (this.f10934a.f10920d == null || color == (colorForState = this.f10934a.f10920d.getColorForState(iArr, (color = (paint = this.f10946o).getColor())))) {
            return z4;
        }
        paint.setColor(colorForState);
        return true;
    }

    public final boolean u() {
        PorterDuffColorFilter porterDuffColorFilter;
        PorterDuffColorFilter porterDuffColorFilter2 = this.f10950s;
        PorterDuffColorFilter porterDuffColorFilter3 = this.f10951t;
        i iVar = this.f10934a;
        ColorStateList colorStateList = iVar.f10921e;
        PorterDuff.Mode mode = iVar.f;
        if (colorStateList == null || mode == null) {
            int color = this.f10945n.getColor();
            int iC = c(color);
            porterDuffColorFilter = iC != color ? new PorterDuffColorFilter(iC, PorterDuff.Mode.SRC_IN) : null;
        } else {
            porterDuffColorFilter = new PorterDuffColorFilter(c(colorStateList.getColorForState(getState(), 0)), mode);
        }
        this.f10950s = porterDuffColorFilter;
        this.f10934a.getClass();
        this.f10951t = null;
        this.f10934a.getClass();
        return (m0.b.a(porterDuffColorFilter2, this.f10950s) && m0.b.a(porterDuffColorFilter3, this.f10951t)) ? false : true;
    }

    public final void v() {
        i iVar = this.f10934a;
        float f = iVar.m + 0.0f;
        iVar.f10929o = (int) Math.ceil(0.75f * f);
        this.f10934a.f10930p = (int) Math.ceil(f * 0.25f);
        u();
        super.invalidateSelf();
    }

    public j(p pVar) {
        this(new i(pVar));
    }

    public j(i iVar) {
        r rVar;
        this.f10935b = new y[4];
        this.f10936c = new y[4];
        this.f10937d = new BitSet(8);
        this.f = new Matrix();
        this.f10939g = new Path();
        this.f10940h = new Path();
        this.f10941i = new RectF();
        this.f10942j = new RectF();
        this.f10943k = new Region();
        this.f10944l = new Region();
        Paint paint = new Paint(1);
        this.f10945n = paint;
        Paint paint2 = new Paint(1);
        this.f10946o = paint2;
        this.f10947p = new x4.a();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            rVar = q.f10979a;
        } else {
            rVar = new r();
        }
        this.f10949r = rVar;
        this.f10952u = new RectF();
        this.f10953v = true;
        this.f10934a = iVar;
        paint2.setStyle(Paint.Style.STROKE);
        paint.setStyle(Paint.Style.FILL);
        u();
        t(getState());
        this.f10948q = new y0.h(this);
    }

    public j(Context context, AttributeSet attributeSet, int i3, int i6) {
        this(p.d(context, attributeSet, i3, i6).a());
    }
}
