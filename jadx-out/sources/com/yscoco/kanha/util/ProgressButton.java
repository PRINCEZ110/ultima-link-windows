package com.yscoco.kanha.util;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatButton;
import c0.d;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public class ProgressButton extends AppCompatButton {
    private float mCornerRadius;
    private GradientDrawable mDrawableButton;
    private GradientDrawable mDrawableProgress;
    private GradientDrawable mDrawableProgressBackground;
    private boolean mFinish;
    private int mMaxProgress;
    private int mMinProgress;
    private int mProgress;
    private float mProgressMargin;

    public ProgressButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCornerRadius = 0.0f;
        this.mProgressMargin = 0.0f;
        this.mMaxProgress = 100;
        this.mMinProgress = 0;
        initialize(context, attributeSet);
    }

    private void initialize(Context context, AttributeSet attributeSet) {
        this.mDrawableProgressBackground = new GradientDrawable();
        this.mDrawableProgress = new GradientDrawable();
        this.mDrawableButton = new GradientDrawable();
        int iA = d.a(context, R.color.ota_cant_update);
        int iA2 = d.a(context, R.color.ota_progess_not);
        int iA3 = d.a(context, R.color.ota_progess);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.ProgressButton);
        try {
            this.mProgressMargin = typedArrayObtainStyledAttributes.getDimension(R.styleable.ProgressButton_progressMargin, this.mProgressMargin);
            this.mCornerRadius = typedArrayObtainStyledAttributes.getDimension(R.styleable.ProgressButton_cornerRadius, this.mCornerRadius);
            this.mDrawableButton.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressButton_buttonColor, iA));
            this.mDrawableProgressBackground.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressButton_progressBackColor, iA3));
            this.mDrawableProgress.setColor(typedArrayObtainStyledAttributes.getColor(R.styleable.ProgressButton_progressColor, iA2));
            this.mProgress = typedArrayObtainStyledAttributes.getInteger(R.styleable.ProgressButton_progress, this.mProgress);
            this.mMinProgress = typedArrayObtainStyledAttributes.getInteger(R.styleable.ProgressButton_minProgress, this.mMinProgress);
            this.mMaxProgress = typedArrayObtainStyledAttributes.getInteger(R.styleable.ProgressButton_maxProgress, this.mMaxProgress);
            typedArrayObtainStyledAttributes.recycle();
            this.mDrawableButton.setCornerRadius(this.mCornerRadius);
            this.mDrawableProgressBackground.setCornerRadius(this.mCornerRadius);
            this.mDrawableProgress.setCornerRadius(this.mCornerRadius - this.mProgressMargin);
            setBackgroundDrawable(this.mDrawableButton);
            this.mFinish = false;
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        int i3 = this.mProgress;
        if (i3 > this.mMinProgress && i3 <= this.mMaxProgress && !this.mFinish) {
            float measuredWidth = getMeasuredWidth();
            int i6 = this.mProgress;
            int i7 = this.mMinProgress;
            float f = (((i6 - i7) / this.mMaxProgress) - i7) * measuredWidth;
            float f3 = this.mCornerRadius;
            if (f < f3 * 2.0f) {
                f = f3 * 2.0f;
            }
            GradientDrawable gradientDrawable = this.mDrawableProgress;
            float f7 = this.mProgressMargin;
            gradientDrawable.setBounds((int) f7, (int) f7, (int) (f - f7), getMeasuredHeight() - ((int) this.mProgressMargin));
            this.mDrawableProgress.draw(canvas);
            if (this.mProgress == this.mMaxProgress) {
                setBackgroundDrawable(this.mDrawableButton);
                this.mFinish = true;
            }
        }
        super.onDraw(canvas);
    }

    public void reset() {
        this.mFinish = false;
        this.mProgress = this.mMinProgress;
    }

    public void setMaxProgress(int i3) {
        this.mMaxProgress = i3;
    }

    public void setMinProgress(int i3) {
        this.mMinProgress = i3;
    }

    public void setProgress(int i3) {
        if (this.mFinish) {
            return;
        }
        this.mProgress = i3;
        setBackgroundDrawable(this.mDrawableProgressBackground);
        invalidate();
    }

    public ProgressButton(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.mCornerRadius = 0.0f;
        this.mProgressMargin = 0.0f;
        this.mMaxProgress = 100;
        this.mMinProgress = 0;
        initialize(context, attributeSet);
    }
}
