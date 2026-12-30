package androidx.viewpager.widget;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;
import q1.c;
import q1.d;
import q1.f;
import q1.j;

/* JADX INFO: loaded from: classes.dex */
@f
public class PagerTitleStrip extends ViewGroup {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f2474n = {R.attr.textAppearance, R.attr.textSize, R.attr.textColor, R.attr.gravity};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int[] f2475o = {R.attr.textAllCaps};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ViewPager f2476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f2477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final TextView f2478c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TextView f2479d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2480e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f2481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final c f2485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2486l;
    public int m;

    public PagerTitleStrip(Context context) {
        this(context, null);
    }

    private static void setSingleLineAllCaps(TextView textView) {
        Context context = textView.getContext();
        d dVar = new d();
        dVar.f9904a = context.getResources().getConfiguration().locale;
        textView.setTransformationMethod(dVar);
    }

    public final void a() {
        ViewPager viewPager = this.f2476a;
        if (viewPager != null) {
            this.f2480e = -1;
            this.f = -1.0f;
            b(viewPager.getCurrentItem());
            requestLayout();
        }
    }

    public final void b(int i3) {
        this.f2483i = true;
        TextView textView = this.f2477b;
        textView.setText((CharSequence) null);
        TextView textView2 = this.f2478c;
        textView2.setText((CharSequence) null);
        TextView textView3 = this.f2479d;
        textView3.setText((CharSequence) null);
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(Math.max(0, (int) (((getWidth() - getPaddingLeft()) - getPaddingRight()) * 0.8f)), Integer.MIN_VALUE);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(Math.max(0, (getHeight() - getPaddingTop()) - getPaddingBottom()), Integer.MIN_VALUE);
        textView.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView2.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        textView3.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        this.f2480e = i3;
        if (!this.f2484j) {
            c(this.f, i3, false);
        }
        this.f2483i = false;
    }

    public void c(float f, int i3, boolean z4) {
        int i6;
        int i7;
        int i8;
        int i9;
        if (i3 != this.f2480e) {
            this.f2476a.getAdapter();
            b(i3);
        } else if (!z4 && f == this.f) {
            return;
        }
        this.f2484j = true;
        TextView textView = this.f2477b;
        int measuredWidth = textView.getMeasuredWidth();
        TextView textView2 = this.f2478c;
        int measuredWidth2 = textView2.getMeasuredWidth();
        TextView textView3 = this.f2479d;
        int measuredWidth3 = textView3.getMeasuredWidth();
        int i10 = measuredWidth2 / 2;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i11 = paddingRight + i10;
        int i12 = (width - (paddingLeft + i10)) - i11;
        float f3 = f + 0.5f;
        if (f3 > 1.0f) {
            f3 -= 1.0f;
        }
        int i13 = ((width - i11) - ((int) (i12 * f3))) - i10;
        int i14 = measuredWidth2 + i13;
        int baseline = textView.getBaseline();
        int baseline2 = textView2.getBaseline();
        int baseline3 = textView3.getBaseline();
        int iMax = Math.max(Math.max(baseline, baseline2), baseline3);
        int i15 = iMax - baseline;
        int i16 = iMax - baseline2;
        int i17 = iMax - baseline3;
        int iMax2 = Math.max(Math.max(textView.getMeasuredHeight() + i15, textView2.getMeasuredHeight() + i16), textView3.getMeasuredHeight() + i17);
        int i18 = this.f2482h & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (i18 != 16) {
            if (i18 != 80) {
                i7 = i15 + paddingTop;
                i8 = paddingTop + i16;
                i9 = paddingTop + i17;
            } else {
                i6 = (height - paddingBottom) - iMax2;
            }
            textView2.layout(i13, i8, i14, textView2.getMeasuredHeight() + i8);
            int iMin = Math.min(paddingLeft, (i13 - this.f2481g) - measuredWidth);
            textView.layout(iMin, i7, iMin + measuredWidth, textView.getMeasuredHeight() + i7);
            int iMax3 = Math.max((width - paddingRight) - measuredWidth3, i14 + this.f2481g);
            textView3.layout(iMax3, i9, iMax3 + measuredWidth3, textView3.getMeasuredHeight() + i9);
            this.f = f;
            this.f2484j = false;
        }
        i6 = (((height - paddingTop) - paddingBottom) - iMax2) / 2;
        i7 = i15 + i6;
        i8 = i6 + i16;
        i9 = i6 + i17;
        textView2.layout(i13, i8, i14, textView2.getMeasuredHeight() + i8);
        int iMin2 = Math.min(paddingLeft, (i13 - this.f2481g) - measuredWidth);
        textView.layout(iMin2, i7, iMin2 + measuredWidth, textView.getMeasuredHeight() + i7);
        int iMax4 = Math.max((width - paddingRight) - measuredWidth3, i14 + this.f2481g);
        textView3.layout(iMax4, i9, iMax4 + measuredWidth3, textView3.getMeasuredHeight() + i9);
        this.f = f;
        this.f2484j = false;
    }

    public int getMinHeight() {
        Drawable background = getBackground();
        if (background != null) {
            return background.getIntrinsicHeight();
        }
        return 0;
    }

    public int getTextSpacing() {
        return this.f2481g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        if (!(parent instanceof ViewPager)) {
            throw new IllegalStateException("PagerTitleStrip must be a direct child of a ViewPager.");
        }
        ViewPager viewPager = (ViewPager) parent;
        viewPager.getAdapter();
        c cVar = this.f2485k;
        viewPager.F = cVar;
        if (viewPager.G == null) {
            viewPager.G = new ArrayList();
        }
        viewPager.G.add(cVar);
        this.f2476a = viewPager;
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ViewPager viewPager = this.f2476a;
        if (viewPager != null) {
            viewPager.getAdapter();
            a();
            ViewPager viewPager2 = this.f2476a;
            j jVar = viewPager2.F;
            viewPager2.F = null;
            ArrayList arrayList = viewPager2.G;
            if (arrayList != null) {
                arrayList.remove(this.f2485k);
            }
            this.f2476a = null;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        if (this.f2476a != null) {
            float f = this.f;
            if (f < 0.0f) {
                f = 0.0f;
            }
            c(f, this.f2480e, true);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        int iMax;
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            throw new IllegalStateException("Must measure with an exact width");
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i6, paddingBottom, -2);
        int size = View.MeasureSpec.getSize(i3);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i3, (int) (size * 0.2f), -2);
        this.f2477b.measure(childMeasureSpec2, childMeasureSpec);
        TextView textView = this.f2478c;
        textView.measure(childMeasureSpec2, childMeasureSpec);
        this.f2479d.measure(childMeasureSpec2, childMeasureSpec);
        if (View.MeasureSpec.getMode(i6) == 1073741824) {
            iMax = View.MeasureSpec.getSize(i6);
        } else {
            iMax = Math.max(getMinHeight(), textView.getMeasuredHeight() + paddingBottom);
        }
        setMeasuredDimension(size, View.resolveSizeAndState(iMax, i6, textView.getMeasuredState() << 16));
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.f2483i) {
            return;
        }
        super.requestLayout();
    }

    public void setGravity(int i3) {
        this.f2482h = i3;
        requestLayout();
    }

    public void setNonPrimaryAlpha(float f) {
        int i3 = ((int) (f * 255.0f)) & 255;
        this.f2486l = i3;
        int i6 = (i3 << 24) | (this.m & 16777215);
        this.f2477b.setTextColor(i6);
        this.f2479d.setTextColor(i6);
    }

    public void setTextColor(int i3) {
        this.m = i3;
        this.f2478c.setTextColor(i3);
        int i6 = (this.f2486l << 24) | (this.m & 16777215);
        this.f2477b.setTextColor(i6);
        this.f2479d.setTextColor(i6);
    }

    public void setTextSpacing(int i3) {
        this.f2481g = i3;
        requestLayout();
    }

    public PagerTitleStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f2480e = -1;
        this.f = -1.0f;
        this.f2485k = new c(this);
        TextView textView = new TextView(context);
        this.f2477b = textView;
        addView(textView);
        TextView textView2 = new TextView(context);
        this.f2478c = textView2;
        addView(textView2);
        TextView textView3 = new TextView(context);
        this.f2479d = textView3;
        addView(textView3);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, f2474n);
        boolean z4 = false;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        if (resourceId != 0) {
            textView.setTextAppearance(resourceId);
            textView2.setTextAppearance(resourceId);
            textView3.setTextAppearance(resourceId);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        if (dimensionPixelSize != 0) {
            float f = dimensionPixelSize;
            textView.setTextSize(0, f);
            textView2.setTextSize(0, f);
            textView3.setTextSize(0, f);
        }
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            int color = typedArrayObtainStyledAttributes.getColor(2, 0);
            textView.setTextColor(color);
            textView2.setTextColor(color);
            textView3.setTextColor(color);
        }
        this.f2482h = typedArrayObtainStyledAttributes.getInteger(3, 80);
        typedArrayObtainStyledAttributes.recycle();
        this.m = textView2.getTextColors().getDefaultColor();
        setNonPrimaryAlpha(0.6f);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        textView2.setEllipsize(truncateAt);
        textView3.setEllipsize(truncateAt);
        if (resourceId != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(resourceId, f2475o);
            z4 = typedArrayObtainStyledAttributes2.getBoolean(0, false);
            typedArrayObtainStyledAttributes2.recycle();
        }
        if (z4) {
            setSingleLineAllCaps(textView);
            setSingleLineAllCaps(textView2);
            setSingleLineAllCaps(textView3);
        } else {
            textView.setSingleLine();
            textView2.setSingleLine();
            textView3.setSingleLine();
        }
        this.f2481g = (int) (context.getResources().getDisplayMetrics().density * 16.0f);
    }
}
