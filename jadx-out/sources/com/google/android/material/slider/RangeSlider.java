package com.google.android.material.slider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.AbsSavedState;
import android.widget.SeekBar;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.List;
import y4.j;

/* JADX INFO: loaded from: classes.dex */
public class RangeSlider extends c {

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public float f4771j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f4772k0;

    public static class RangeSliderState extends AbsSavedState {
        public static final Parcelable.Creator<RangeSliderState> CREATOR = new e();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public float f4773a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f4774b;

        public RangeSliderState(Parcelable parcelable) {
            super(parcelable);
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeFloat(this.f4773a);
            parcel.writeInt(this.f4774b);
        }

        public RangeSliderState(Parcel parcel) {
            super(parcel.readParcelable(RangeSliderState.class.getClassLoader()));
            this.f4773a = parcel.readFloat();
            this.f4774b = parcel.readInt();
        }
    }

    public RangeSlider(Context context) {
        this(context, null);
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public int getActiveThumbIndex() {
        return this.L;
    }

    public int getFocusedThumbIndex() {
        return this.M;
    }

    public int getHaloRadius() {
        return this.D;
    }

    public ColorStateList getHaloTintList() {
        return this.V;
    }

    public int getLabelBehavior() {
        return this.f4808z;
    }

    @Override // com.google.android.material.slider.c
    public float getMinSeparation() {
        return this.f4771j0;
    }

    public float getStepSize() {
        return this.N;
    }

    public float getThumbElevation() {
        return this.f4786e0.f10934a.m;
    }

    public int getThumbRadius() {
        return this.C;
    }

    public ColorStateList getThumbStrokeColor() {
        return this.f4786e0.f10934a.f10920d;
    }

    public float getThumbStrokeWidth() {
        return this.f4786e0.f10934a.f10925j;
    }

    public ColorStateList getThumbTintList() {
        return this.f4786e0.f10934a.f10919c;
    }

    public int getTickActiveRadius() {
        return this.Q;
    }

    public ColorStateList getTickActiveTintList() {
        return this.f4778a0;
    }

    public int getTickInactiveRadius() {
        return this.R;
    }

    public ColorStateList getTickInactiveTintList() {
        return this.f4780b0;
    }

    public ColorStateList getTickTintList() {
        if (this.f4780b0.equals(this.f4778a0)) {
            return this.f4778a0;
        }
        throw new IllegalStateException("The inactive and active ticks are different colors. Use the getTickColorInactive() and getTickColorActive() methods instead.");
    }

    public ColorStateList getTrackActiveTintList() {
        return this.f4782c0;
    }

    public int getTrackHeight() {
        return this.A;
    }

    public ColorStateList getTrackInactiveTintList() {
        return this.f4784d0;
    }

    public int getTrackSidePadding() {
        return this.B;
    }

    public ColorStateList getTrackTintList() {
        if (this.f4784d0.equals(this.f4782c0)) {
            return this.f4782c0;
        }
        throw new IllegalStateException("The inactive and active parts of the track are different colors. Use the getInactiveTrackColor() and getActiveTrackColor() methods instead.");
    }

    public int getTrackWidth() {
        return this.S;
    }

    @Override // com.google.android.material.slider.c
    public float getValueFrom() {
        return this.I;
    }

    @Override // com.google.android.material.slider.c
    public float getValueTo() {
        return this.J;
    }

    @Override // com.google.android.material.slider.c
    public List<Float> getValues() {
        return super.getValues();
    }

    @Override // com.google.android.material.slider.c, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        RangeSliderState rangeSliderState = (RangeSliderState) parcelable;
        super.onRestoreInstanceState(rangeSliderState.getSuperState());
        this.f4771j0 = rangeSliderState.f4773a;
        int i3 = rangeSliderState.f4774b;
        this.f4772k0 = i3;
        setSeparationUnit(i3);
    }

    @Override // com.google.android.material.slider.c, android.view.View
    public final Parcelable onSaveInstanceState() {
        RangeSliderState rangeSliderState = new RangeSliderState(super.onSaveInstanceState());
        rangeSliderState.f4773a = this.f4771j0;
        rangeSliderState.f4774b = this.f4772k0;
        return rangeSliderState;
    }

    public void setCustomThumbDrawable(int i3) {
        setCustomThumbDrawable(getResources().getDrawable(i3));
    }

    @Override // com.google.android.material.slider.c
    public void setCustomThumbDrawablesForValues(int... iArr) {
        super.setCustomThumbDrawablesForValues(iArr);
    }

    @Override // com.google.android.material.slider.c, android.view.View
    public /* bridge */ /* synthetic */ void setEnabled(boolean z4) {
        super.setEnabled(z4);
    }

    @Override // com.google.android.material.slider.c
    public /* bridge */ /* synthetic */ void setFocusedThumbIndex(int i3) {
        super.setFocusedThumbIndex(i3);
    }

    @Override // com.google.android.material.slider.c
    public /* bridge */ /* synthetic */ void setHaloRadius(int i3) {
        super.setHaloRadius(i3);
    }

    public void setHaloRadiusResource(int i3) {
        setHaloRadius(getResources().getDimensionPixelSize(i3));
    }

    @Override // com.google.android.material.slider.c
    public /* bridge */ /* synthetic */ void setHaloTintList(ColorStateList colorStateList) {
        super.setHaloTintList(colorStateList);
    }

    @Override // com.google.android.material.slider.c
    public void setLabelBehavior(int i3) {
        if (this.f4808z != i3) {
            this.f4808z = i3;
            requestLayout();
        }
    }

    public /* bridge */ /* synthetic */ void setLabelFormatter(d dVar) {
    }

    public void setMinSeparation(float f) {
        this.f4771j0 = f;
        this.f4772k0 = 0;
        setSeparationUnit(0);
    }

    public void setMinSeparationValue(float f) {
        this.f4771j0 = f;
        this.f4772k0 = 1;
        setSeparationUnit(1);
    }

    @Override // com.google.android.material.slider.c
    public /* bridge */ /* synthetic */ void setStepSize(float f) {
        super.setStepSize(f);
    }

    @Override // com.google.android.material.slider.c
    public void setThumbElevation(float f) {
        this.f4786e0.l(f);
    }

    public void setThumbElevationResource(int i3) {
        setThumbElevation(getResources().getDimension(i3));
    }

    @Override // com.google.android.material.slider.c
    public /* bridge */ /* synthetic */ void setThumbRadius(int i3) {
        super.setThumbRadius(i3);
    }

    public void setThumbRadiusResource(int i3) {
        setThumbRadius(getResources().getDimensionPixelSize(i3));
    }

    @Override // com.google.android.material.slider.c
    public void setThumbStrokeColor(ColorStateList colorStateList) {
        this.f4786e0.r(colorStateList);
        postInvalidate();
    }

    public void setThumbStrokeColorResource(int i3) {
        if (i3 != 0) {
            setThumbStrokeColor(c0.e.c(getContext(), i3));
        }
    }

    @Override // com.google.android.material.slider.c
    public void setThumbStrokeWidth(float f) {
        this.f4786e0.s(f);
        postInvalidate();
    }

    public void setThumbStrokeWidthResource(int i3) {
        if (i3 != 0) {
            setThumbStrokeWidth(getResources().getDimension(i3));
        }
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        j jVar = this.f4786e0;
        if (colorStateList.equals(jVar.f10934a.f10919c)) {
            return;
        }
        jVar.m(colorStateList);
        invalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setTickActiveRadius(int i3) {
        if (this.Q != i3) {
            this.Q = i3;
            this.f.setStrokeWidth(i3 * 2);
            v();
        }
    }

    @Override // com.google.android.material.slider.c
    public void setTickActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4778a0)) {
            return;
        }
        this.f4778a0 = colorStateList;
        this.f.setColor(f(colorStateList));
        invalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setTickInactiveRadius(int i3) {
        if (this.R != i3) {
            this.R = i3;
            this.f4785e.setStrokeWidth(i3 * 2);
            v();
        }
    }

    @Override // com.google.android.material.slider.c
    public void setTickInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4780b0)) {
            return;
        }
        this.f4780b0 = colorStateList;
        this.f4785e.setColor(f(colorStateList));
        invalidate();
    }

    public void setTickTintList(ColorStateList colorStateList) {
        setTickInactiveTintList(colorStateList);
        setTickActiveTintList(colorStateList);
    }

    public void setTickVisible(boolean z4) {
        if (this.P != z4) {
            this.P = z4;
            postInvalidate();
        }
    }

    @Override // com.google.android.material.slider.c
    public void setTrackActiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4782c0)) {
            return;
        }
        this.f4782c0 = colorStateList;
        this.f4779b.setColor(f(colorStateList));
        invalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setTrackHeight(int i3) {
        if (this.A != i3) {
            this.A = i3;
            this.f4777a.setStrokeWidth(i3);
            this.f4779b.setStrokeWidth(this.A);
            v();
        }
    }

    @Override // com.google.android.material.slider.c
    public void setTrackInactiveTintList(ColorStateList colorStateList) {
        if (colorStateList.equals(this.f4784d0)) {
            return;
        }
        this.f4784d0 = colorStateList;
        this.f4777a.setColor(f(colorStateList));
        invalidate();
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        setTrackInactiveTintList(colorStateList);
        setTrackActiveTintList(colorStateList);
    }

    public void setValueFrom(float f) {
        this.I = f;
        this.U = true;
        postInvalidate();
    }

    public void setValueTo(float f) {
        this.J = f;
        this.U = true;
        postInvalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setValues(Float... fArr) {
        super.setValues(fArr);
    }

    public RangeSlider(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.sliderStyle);
    }

    public void setCustomThumbDrawable(Drawable drawable) {
        Drawable drawableNewDrawable = drawable.mutate().getConstantState().newDrawable();
        a(drawableNewDrawable);
        this.f4787f0 = drawableNewDrawable;
        this.f4789g0.clear();
        postInvalidate();
    }

    @Override // com.google.android.material.slider.c
    public void setCustomThumbDrawablesForValues(Drawable... drawableArr) {
        super.setCustomThumbDrawablesForValues(drawableArr);
    }

    @Override // com.google.android.material.slider.c
    public void setValues(List<Float> list) {
        super.setValues(list);
    }

    public RangeSlider(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        d0.b(context, attributeSet, i3, R.style.Widget_MaterialComponents_Slider);
        int[] iArr = z3.a.Q;
        d0.c(context, attributeSet, iArr, i3, R.style.Widget_MaterialComponents_Slider, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, R.style.Widget_MaterialComponents_Slider);
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            TypedArray typedArrayObtainTypedArray = typedArrayObtainStyledAttributes.getResources().obtainTypedArray(typedArrayObtainStyledAttributes.getResourceId(1, 0));
            ArrayList arrayList = new ArrayList();
            for (int i6 = 0; i6 < typedArrayObtainTypedArray.length(); i6++) {
                arrayList.add(Float.valueOf(typedArrayObtainTypedArray.getFloat(i6, -1.0f)));
            }
            setValues(arrayList);
        }
        this.f4771j0 = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
        typedArrayObtainStyledAttributes.recycle();
    }
}
