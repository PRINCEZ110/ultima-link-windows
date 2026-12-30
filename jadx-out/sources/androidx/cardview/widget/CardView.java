package androidx.cardview.widget;

import a0.u;
import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import o.a;
import y4.f;

/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {
    public static final int[] f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final f f1035g = new f(19);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f1036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Rect f1038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f1039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u f1040e;

    public CardView(Context context) {
        this(context, null);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((a) ((Drawable) this.f1040e.f38b)).f9355h;
    }

    public float getCardElevation() {
        return ((CardView) this.f1040e.f39c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.f1038c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.f1038c.left;
    }

    public int getContentPaddingRight() {
        return this.f1038c.right;
    }

    public int getContentPaddingTop() {
        return this.f1038c.top;
    }

    public float getMaxCardElevation() {
        return ((a) ((Drawable) this.f1040e.f38b)).f9353e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f1037b;
    }

    public float getRadius() {
        return ((a) ((Drawable) this.f1040e.f38b)).f9349a;
    }

    public boolean getUseCompatPadding() {
        return this.f1036a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
    }

    public void setCardBackgroundColor(int i3) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        a aVar = (a) ((Drawable) this.f1040e.f38b);
        if (colorStateListValueOf == null) {
            aVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        aVar.f9355h = colorStateListValueOf;
        aVar.f9350b.setColor(colorStateListValueOf.getColorForState(aVar.getState(), aVar.f9355h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f3) {
        ((CardView) this.f1040e.f39c).setElevation(f3);
    }

    public void setMaxCardElevation(float f3) {
        f1035g.u(f3, this.f1040e);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i3) {
        super.setMinimumHeight(i3);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i3) {
        super.setMinimumWidth(i3);
    }

    @Override // android.view.View
    public final void setPadding(int i3, int i6, int i7, int i8) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i3, int i6, int i7, int i8) {
    }

    public void setPreventCornerOverlap(boolean z4) {
        if (z4 != this.f1037b) {
            this.f1037b = z4;
            u uVar = this.f1040e;
            f1035g.u(((a) ((Drawable) uVar.f38b)).f9353e, uVar);
        }
    }

    public void setRadius(float f3) {
        a aVar = (a) ((Drawable) this.f1040e.f38b);
        if (f3 == aVar.f9349a) {
            return;
        }
        aVar.f9349a = f3;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z4) {
        if (this.f1036a != z4) {
            this.f1036a = z4;
            u uVar = this.f1040e;
            f1035g.u(((a) ((Drawable) uVar.f38b)).f9353e, uVar);
        }
    }

    public CardView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.cardViewStyle);
    }

    public CardView(Context context, AttributeSet attributeSet, int i3) {
        int color;
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, i3);
        Rect rect = new Rect();
        this.f1038c = rect;
        this.f1039d = new Rect();
        u uVar = new u(this);
        this.f1040e = uVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.a.f9066a, i3, com.yscoco.kanha.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f);
            int color2 = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color2, fArr);
            if (fArr[2] > 0.5f) {
                color = getResources().getColor(com.yscoco.kanha.R.color.cardview_light_background);
            } else {
                color = getResources().getColor(com.yscoco.kanha.R.color.cardview_dark_background);
            }
            colorStateListValueOf = ColorStateList.valueOf(color);
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, 0.0f);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, 0.0f);
        this.f1036a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f1037b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        a aVar = new a(colorStateListValueOf, dimension);
        uVar.f38b = aVar;
        setBackgroundDrawable(aVar);
        setClipToOutline(true);
        setElevation(dimension2);
        f1035g.u(dimension3, uVar);
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        a aVar = (a) ((Drawable) this.f1040e.f38b);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f9355h = colorStateList;
        aVar.f9350b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f9355h.getDefaultColor()));
        aVar.invalidateSelf();
    }
}
