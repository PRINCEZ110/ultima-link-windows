package com.yscoco.kanha.ui.customview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.util.AttributeSet;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public class ShadowConstraintLayout extends ConstraintLayout {
    private final Paint mPaint;
    private float shadowBlur;
    private int shadowColor;
    private float shadowDx;
    private float shadowDy;
    private float shadowRadius;

    public ShadowConstraintLayout(Context context) {
        this(context, null);
    }

    private void dealAttrs(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ShadowConstraintLayout);
        if (typedArrayObtainStyledAttributes != null) {
            this.shadowColor = typedArrayObtainStyledAttributes.getColor(R.styleable.ShadowConstraintLayout_shadow_color, this.shadowColor);
            this.shadowRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShadowConstraintLayout_shadow_radius, this.shadowRadius);
            this.shadowBlur = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShadowConstraintLayout_shadow_blur, this.shadowBlur);
            this.shadowDx = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShadowConstraintLayout_shadow_dx, this.shadowDx);
            this.shadowDy = typedArrayObtainStyledAttributes.getDimension(R.styleable.ShadowConstraintLayout_shadow_dy, this.shadowDy);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private RectF getRectF() {
        return new RectF(getPaddingLeft() + this.shadowDx, getPaddingTop() + this.shadowDy, (getWidth() - getPaddingRight()) + this.shadowDx, (getHeight() - getPaddingBottom()) + this.shadowDy);
    }

    private boolean setInsetBackground() {
        Drawable background = getBackground();
        if (background == null || (background instanceof InsetDrawable)) {
            return false;
        }
        setBackground(new InsetDrawable(background, getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom()));
        return true;
    }

    private void setPaint() {
        setLayerType(1, null);
        this.mPaint.setAntiAlias(true);
        this.mPaint.setColor(this.shadowColor);
        this.mPaint.setMaskFilter(new BlurMaskFilter(this.shadowBlur, BlurMaskFilter.Blur.NORMAL));
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        setInsetBackground();
        RectF rectF = getRectF();
        float f = this.shadowRadius;
        canvas.drawRoundRect(rectF, f, f, this.mPaint);
        super.draw(canvas);
    }

    @Override // android.view.View
    public boolean isOpaque() {
        return false;
    }

    public ShadowConstraintLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ShadowConstraintLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.shadowColor = Color.argb(90, 0, 0, 0);
        this.shadowBlur = 30.0f;
        this.shadowRadius = 0.0f;
        this.shadowDx = 0.0f;
        this.shadowDy = 0.0f;
        this.mPaint = new Paint(1);
        dealAttrs(context, attributeSet);
        setPaint();
    }
}
