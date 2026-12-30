package com.google.android.material.imageview;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import c0.e;
import com.yscoco.kanha.R;
import d5.a;
import u3.f;
import y4.a0;
import y4.j;
import y4.p;
import y4.q;
import y4.r;

/* JADX INFO: loaded from: classes.dex */
public class ShapeableImageView extends AppCompatImageView implements a0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final r f4400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RectF f4401e;
    public final RectF f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Paint f4402g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Paint f4403h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Path f4404i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ColorStateList f4405j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f4406k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public p f4407l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Path f4408n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f4409o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f4410p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f4411q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f4412r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f4413s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f4414t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4415u;

    public ShapeableImageView(Context context) {
        this(context, null, 0);
    }

    public final boolean b() {
        return getLayoutDirection() == 1;
    }

    public final void d(int i3, int i6) {
        float paddingLeft = getPaddingLeft();
        float paddingTop = getPaddingTop();
        float paddingRight = i3 - getPaddingRight();
        float paddingBottom = i6 - getPaddingBottom();
        RectF rectF = this.f4401e;
        rectF.set(paddingLeft, paddingTop, paddingRight, paddingBottom);
        p pVar = this.f4407l;
        r rVar = this.f4400d;
        Path path = this.f4404i;
        rVar.a(pVar, 1.0f, rectF, null, path);
        Path path2 = this.f4408n;
        path2.rewind();
        path2.addPath(path);
        RectF rectF2 = this.f;
        rectF2.set(0.0f, 0.0f, i3, i6);
        path2.addRect(rectF2, Path.Direction.CCW);
    }

    public int getContentPaddingBottom() {
        return this.f4412r;
    }

    public final int getContentPaddingEnd() {
        int i3 = this.f4414t;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        return b() ? this.f4409o : this.f4411q;
    }

    public int getContentPaddingLeft() {
        int i3 = this.f4414t;
        int i6 = this.f4413s;
        if (i6 != Integer.MIN_VALUE || i3 != Integer.MIN_VALUE) {
            if (b() && i3 != Integer.MIN_VALUE) {
                return i3;
            }
            if (!b() && i6 != Integer.MIN_VALUE) {
                return i6;
            }
        }
        return this.f4409o;
    }

    public int getContentPaddingRight() {
        int i3 = this.f4414t;
        int i6 = this.f4413s;
        if (i6 != Integer.MIN_VALUE || i3 != Integer.MIN_VALUE) {
            if (b() && i6 != Integer.MIN_VALUE) {
                return i6;
            }
            if (!b() && i3 != Integer.MIN_VALUE) {
                return i3;
            }
        }
        return this.f4411q;
    }

    public final int getContentPaddingStart() {
        int i3 = this.f4413s;
        if (i3 != Integer.MIN_VALUE) {
            return i3;
        }
        return b() ? this.f4411q : this.f4409o;
    }

    public int getContentPaddingTop() {
        return this.f4410p;
    }

    @Override // android.view.View
    public int getPaddingBottom() {
        return super.getPaddingBottom() - getContentPaddingBottom();
    }

    @Override // android.view.View
    public int getPaddingEnd() {
        return super.getPaddingEnd() - getContentPaddingEnd();
    }

    @Override // android.view.View
    public int getPaddingLeft() {
        return super.getPaddingLeft() - getContentPaddingLeft();
    }

    @Override // android.view.View
    public int getPaddingRight() {
        return super.getPaddingRight() - getContentPaddingRight();
    }

    @Override // android.view.View
    public int getPaddingStart() {
        return super.getPaddingStart() - getContentPaddingStart();
    }

    @Override // android.view.View
    public int getPaddingTop() {
        return super.getPaddingTop() - getContentPaddingTop();
    }

    public p getShapeAppearanceModel() {
        return this.f4407l;
    }

    public ColorStateList getStrokeColor() {
        return this.f4405j;
    }

    public float getStrokeWidth() {
        return this.m;
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawPath(this.f4408n, this.f4403h);
        if (this.f4405j == null) {
            return;
        }
        float f = this.m;
        Paint paint = this.f4402g;
        paint.setStrokeWidth(f);
        int colorForState = this.f4405j.getColorForState(getDrawableState(), this.f4405j.getDefaultColor());
        if (this.m <= 0.0f || colorForState == 0) {
            return;
        }
        paint.setColor(colorForState);
        canvas.drawPath(this.f4404i, paint);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        if (!this.f4415u && isLayoutDirectionResolved()) {
            this.f4415u = true;
            if (!isPaddingRelative() && this.f4413s == Integer.MIN_VALUE && this.f4414t == Integer.MIN_VALUE) {
                setPadding(super.getPaddingLeft(), super.getPaddingTop(), super.getPaddingRight(), super.getPaddingBottom());
            } else {
                setPaddingRelative(super.getPaddingStart(), super.getPaddingTop(), super.getPaddingEnd(), super.getPaddingBottom());
            }
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i3, int i6, int i7, int i8) {
        super.onSizeChanged(i3, i6, i7, i8);
        d(i3, i6);
    }

    @Override // android.view.View
    public final void setPadding(int i3, int i6, int i7, int i8) {
        super.setPadding(getContentPaddingLeft() + i3, getContentPaddingTop() + i6, getContentPaddingRight() + i7, getContentPaddingBottom() + i8);
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i3, int i6, int i7, int i8) {
        super.setPaddingRelative(getContentPaddingStart() + i3, getContentPaddingTop() + i6, getContentPaddingEnd() + i7, getContentPaddingBottom() + i8);
    }

    @Override // y4.a0
    public void setShapeAppearanceModel(p pVar) {
        this.f4407l = pVar;
        j jVar = this.f4406k;
        if (jVar != null) {
            jVar.setShapeAppearanceModel(pVar);
        }
        d(getWidth(), getHeight());
        invalidate();
        invalidateOutline();
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        this.f4405j = colorStateList;
        invalidate();
    }

    public void setStrokeColorResource(int i3) {
        setStrokeColor(e.c(getContext(), i3));
    }

    public void setStrokeWidth(float f) {
        if (this.m != f) {
            this.m = f;
            invalidate();
        }
    }

    public void setStrokeWidthResource(int i3) {
        setStrokeWidth(getResources().getDimensionPixelSize(i3));
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShapeableImageView(Context context, AttributeSet attributeSet, int i3) {
        super(a.a(context, attributeSet, i3, R.style.Widget_MaterialComponents_ShapeableImageView), attributeSet, i3);
        this.f4400d = q.f10979a;
        this.f4404i = new Path();
        this.f4415u = false;
        Context context2 = getContext();
        Paint paint = new Paint();
        this.f4403h = paint;
        paint.setAntiAlias(true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        this.f4401e = new RectF();
        this.f = new RectF();
        this.f4408n = new Path();
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, z3.a.W, i3, R.style.Widget_MaterialComponents_ShapeableImageView);
        setLayerType(2, null);
        this.f4405j = f.q(context2, typedArrayObtainStyledAttributes, 9);
        this.m = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, 0);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        this.f4409o = dimensionPixelSize;
        this.f4410p = dimensionPixelSize;
        this.f4411q = dimensionPixelSize;
        this.f4412r = dimensionPixelSize;
        this.f4409o = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, dimensionPixelSize);
        this.f4410p = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, dimensionPixelSize);
        this.f4411q = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, dimensionPixelSize);
        this.f4412r = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, dimensionPixelSize);
        this.f4413s = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, Integer.MIN_VALUE);
        this.f4414t = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, Integer.MIN_VALUE);
        typedArrayObtainStyledAttributes.recycle();
        Paint paint2 = new Paint();
        this.f4402g = paint2;
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setAntiAlias(true);
        this.f4407l = p.d(context2, attributeSet, i3, R.style.Widget_MaterialComponents_ShapeableImageView).a();
        setOutlineProvider(new q4.a(this));
    }
}
