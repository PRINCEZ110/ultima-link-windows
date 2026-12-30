package g;

import a3.n;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.yscoco.kanha.R;
import f0.c;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Drawable {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final float f8447l = (float) Math.toRadians(45.0d);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f8448a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f8449b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f8450c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f8451d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f8452e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Path f8453g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f8454h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f8455i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f8456j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f8457k;

    public a(Context context) {
        Paint paint = new Paint();
        this.f8448a = paint;
        this.f8453g = new Path();
        this.f8457k = 2;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeJoin(Paint.Join.MITER);
        paint.setStrokeCap(Paint.Cap.BUTT);
        paint.setAntiAlias(true);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(null, e.a.f8359o, R.attr.drawerArrowStyle, R.style.Base_Widget_AppCompat_DrawerArrowToggle);
        int color = typedArrayObtainStyledAttributes.getColor(3, 0);
        if (color != paint.getColor()) {
            paint.setColor(color);
            invalidateSelf();
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
        if (paint.getStrokeWidth() != dimension) {
            paint.setStrokeWidth(dimension);
            this.f8456j = (float) (Math.cos(f8447l) * ((double) (dimension / 2.0f)));
            invalidateSelf();
        }
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(6, true);
        if (this.f != z4) {
            this.f = z4;
            invalidateSelf();
        }
        float fRound = Math.round(typedArrayObtainStyledAttributes.getDimension(5, 0.0f));
        if (fRound != this.f8452e) {
            this.f8452e = fRound;
            invalidateSelf();
        }
        this.f8454h = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, 0);
        this.f8450c = Math.round(typedArrayObtainStyledAttributes.getDimension(2, 0.0f));
        this.f8449b = Math.round(typedArrayObtainStyledAttributes.getDimension(0, 0.0f));
        this.f8451d = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }

    public static float a(float f, float f3, float f7) {
        return n.a(f3, f, f7, f);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        boolean z4 = false;
        int i3 = this.f8457k;
        if (i3 != 0 && (i3 == 1 || (i3 == 3 ? c.a(this) == 0 : c.a(this) == 1))) {
            z4 = true;
        }
        float f = this.f8449b;
        float fSqrt = (float) Math.sqrt(f * f * 2.0f);
        float f3 = this.f8455i;
        float f7 = this.f8450c;
        float fA = a(f7, fSqrt, f3);
        float fA2 = a(f7, this.f8451d, this.f8455i);
        float fRound = Math.round(a(0.0f, this.f8456j, this.f8455i));
        float fA3 = a(0.0f, f8447l, this.f8455i);
        float fA4 = a(z4 ? 0.0f : -180.0f, z4 ? 180.0f : 0.0f, this.f8455i);
        double d3 = fA;
        double d7 = fA3;
        float fRound2 = Math.round(Math.cos(d7) * d3);
        float fRound3 = Math.round(Math.sin(d7) * d3);
        Path path = this.f8453g;
        path.rewind();
        float f8 = this.f8452e;
        Paint paint = this.f8448a;
        float fA5 = a(f8 + paint.getStrokeWidth(), -this.f8456j, this.f8455i);
        float f9 = (-fA2) / 2.0f;
        path.moveTo(f9 + fRound, 0.0f);
        path.rLineTo(fA2 - (fRound * 2.0f), 0.0f);
        path.moveTo(f9, fA5);
        path.rLineTo(fRound2, fRound3);
        path.moveTo(f9, -fA5);
        path.rLineTo(fRound2, -fRound3);
        path.close();
        canvas.save();
        float strokeWidth = paint.getStrokeWidth();
        float fHeight = bounds.height() - (3.0f * strokeWidth);
        float f10 = this.f8452e;
        canvas.translate(bounds.centerX(), (strokeWidth * 1.5f) + f10 + ((((int) (fHeight - (f10 * 2.0f))) / 4) * 2));
        if (this.f) {
            canvas.rotate(fA4 * (z4 ? -1 : 1));
        } else if (z4) {
            canvas.rotate(180.0f);
        }
        canvas.drawPath(path, paint);
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.f8454h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.f8454h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        Paint paint = this.f8448a;
        if (i3 != paint.getAlpha()) {
            paint.setAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f8448a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
