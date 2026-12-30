package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutCompat extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f626d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f627e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f628g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f629h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int[] f630i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int[] f631j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Drawable f632k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f633l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f634n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f635o;

    public LinearLayoutCompat(Context context) {
        this(context, null);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof y1;
    }

    public final void d(Canvas canvas, int i3) {
        this.f632k.setBounds(getPaddingLeft() + this.f635o, i3, (getWidth() - getPaddingRight()) - this.f635o, this.m + i3);
        this.f632k.draw(canvas);
    }

    public final void e(Canvas canvas, int i3) {
        this.f632k.setBounds(i3, getPaddingTop() + this.f635o, this.f633l + i3, (getHeight() - getPaddingBottom()) - this.f635o);
        this.f632k.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public y1 generateDefaultLayoutParams() {
        int i3 = this.f626d;
        if (i3 == 0) {
            return new y1(-2, -2);
        }
        if (i3 == 1) {
            return new y1(-1, -2);
        }
        return null;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public y1 generateLayoutParams(AttributeSet attributeSet) {
        return new y1(getContext(), attributeSet);
    }

    @Override // android.view.View
    public int getBaseline() {
        int i3;
        if (this.f624b < 0) {
            return super.getBaseline();
        }
        int childCount = getChildCount();
        int i6 = this.f624b;
        if (childCount <= i6) {
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout set to an index that is out of bounds.");
        }
        View childAt = getChildAt(i6);
        int baseline = childAt.getBaseline();
        if (baseline == -1) {
            if (this.f624b == 0) {
                return -1;
            }
            throw new RuntimeException("mBaselineAlignedChildIndex of LinearLayout points to a View that doesn't know how to get its baseline.");
        }
        int bottom = this.f625c;
        if (this.f626d == 1 && (i3 = this.f627e & UMErrorCode.E_UM_BE_DEFLATE_FAILED) != 48) {
            if (i3 == 16) {
                bottom += ((((getBottom() - getTop()) - getPaddingTop()) - getPaddingBottom()) - this.f) / 2;
            } else if (i3 == 80) {
                bottom = ((getBottom() - getTop()) - getPaddingBottom()) - this.f;
            }
        }
        return bottom + ((LinearLayout.LayoutParams) ((y1) childAt.getLayoutParams())).topMargin + baseline;
    }

    public int getBaselineAlignedChildIndex() {
        return this.f624b;
    }

    public Drawable getDividerDrawable() {
        return this.f632k;
    }

    public int getDividerPadding() {
        return this.f635o;
    }

    public int getDividerWidth() {
        return this.f633l;
    }

    public int getGravity() {
        return this.f627e;
    }

    public int getOrientation() {
        return this.f626d;
    }

    public int getShowDividers() {
        return this.f634n;
    }

    public int getVirtualChildCount() {
        return getChildCount();
    }

    public float getWeightSum() {
        return this.f628g;
    }

    @Override // android.view.ViewGroup
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public y1 generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new y1(layoutParams);
    }

    public final boolean i(int i3) {
        if (i3 == 0) {
            return (this.f634n & 1) != 0;
        }
        if (i3 == getChildCount()) {
            return (this.f634n & 4) != 0;
        }
        if ((this.f634n & 2) != 0) {
            for (int i6 = i3 - 1; i6 >= 0; i6--) {
                if (getChildAt(i6).getVisibility() != 8) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int right;
        int left;
        int i3;
        int bottom;
        if (this.f632k == null) {
            return;
        }
        int i6 = 0;
        if (this.f626d == 1) {
            int virtualChildCount = getVirtualChildCount();
            while (i6 < virtualChildCount) {
                View childAt = getChildAt(i6);
                if (childAt != null && childAt.getVisibility() != 8 && i(i6)) {
                    d(canvas, (childAt.getTop() - ((LinearLayout.LayoutParams) ((y1) childAt.getLayoutParams())).topMargin) - this.m);
                }
                i6++;
            }
            if (i(virtualChildCount)) {
                View childAt2 = getChildAt(virtualChildCount - 1);
                if (childAt2 == null) {
                    bottom = (getHeight() - getPaddingBottom()) - this.m;
                } else {
                    bottom = childAt2.getBottom() + ((LinearLayout.LayoutParams) ((y1) childAt2.getLayoutParams())).bottomMargin;
                }
                d(canvas, bottom);
                return;
            }
            return;
        }
        int virtualChildCount2 = getVirtualChildCount();
        boolean zA = g4.a(this);
        while (i6 < virtualChildCount2) {
            View childAt3 = getChildAt(i6);
            if (childAt3 != null && childAt3.getVisibility() != 8 && i(i6)) {
                y1 y1Var = (y1) childAt3.getLayoutParams();
                e(canvas, zA ? childAt3.getRight() + ((LinearLayout.LayoutParams) y1Var).rightMargin : (childAt3.getLeft() - ((LinearLayout.LayoutParams) y1Var).leftMargin) - this.f633l);
            }
            i6++;
        }
        if (i(virtualChildCount2)) {
            View childAt4 = getChildAt(virtualChildCount2 - 1);
            if (childAt4 != null) {
                y1 y1Var2 = (y1) childAt4.getLayoutParams();
                if (zA) {
                    left = childAt4.getLeft() - ((LinearLayout.LayoutParams) y1Var2).leftMargin;
                    i3 = this.f633l;
                    right = left - i3;
                } else {
                    right = childAt4.getRight() + ((LinearLayout.LayoutParams) y1Var2).rightMargin;
                }
            } else if (zA) {
                right = getPaddingLeft();
            } else {
                left = getWidth() - getPaddingRight();
                i3 = this.f633l;
                right = left - i3;
            }
            e(canvas, right);
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("androidx.appcompat.widget.LinearLayoutCompat");
    }

    /* JADX WARN: Code duplicated, block: B:29:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0157  */
    /* JADX WARN: Code duplicated, block: B:61:0x0160  */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:68:0x0174  */
    /* JADX WARN: Code duplicated, block: B:70:0x0180  */
    /* JADX WARN: Code duplicated, block: B:72:0x0187  */
    /* JADX WARN: Code duplicated, block: B:73:0x018e  */
    /* JADX WARN: Code duplicated, block: B:76:0x01a1  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a6  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int paddingLeft;
        int i9;
        int i10;
        int i11;
        int i12;
        int baseline;
        int i13;
        int i14;
        int i15;
        int measuredHeight;
        int i16;
        int paddingTop;
        int i17;
        int i18;
        int i19;
        int i20 = 8;
        char c2 = 2;
        if (this.f626d == 1) {
            int paddingLeft2 = getPaddingLeft();
            int i21 = i7 - i3;
            int paddingRight = i21 - getPaddingRight();
            int paddingRight2 = (i21 - paddingLeft2) - getPaddingRight();
            int virtualChildCount = getVirtualChildCount();
            int i22 = this.f627e;
            int i23 = i22 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
            int i24 = 8388615 & i22;
            if (i23 != 16) {
                paddingTop = i23 != 80 ? getPaddingTop() : ((getPaddingTop() + i8) - i6) - this.f;
            } else {
                paddingTop = getPaddingTop() + (((i8 - i6) - this.f) / 2);
            }
            int i25 = 0;
            while (i25 < virtualChildCount) {
                View childAt = getChildAt(i25);
                if (childAt != null && childAt.getVisibility() != i20) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    y1 y1Var = (y1) childAt.getLayoutParams();
                    int i26 = ((LinearLayout.LayoutParams) y1Var).gravity;
                    if (i26 < 0) {
                        i26 = i24;
                    }
                    WeakHashMap weakHashMap = n0.a1.f9068a;
                    int absoluteGravity = Gravity.getAbsoluteGravity(i26, n0.j0.d(this)) & 7;
                    if (absoluteGravity != 1) {
                        if (absoluteGravity != 5) {
                            i19 = ((LinearLayout.LayoutParams) y1Var).leftMargin + paddingLeft2;
                        } else {
                            i17 = paddingRight - measuredWidth;
                            i18 = ((LinearLayout.LayoutParams) y1Var).rightMargin;
                        }
                        if (i(i25)) {
                            paddingTop += this.m;
                        }
                        int i27 = paddingTop + ((LinearLayout.LayoutParams) y1Var).topMargin;
                        childAt.layout(i19, i27, measuredWidth + i19, i27 + measuredHeight2);
                        paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) y1Var).bottomMargin + i27;
                    } else {
                        i17 = ((paddingRight2 - measuredWidth) / 2) + paddingLeft2 + ((LinearLayout.LayoutParams) y1Var).leftMargin;
                        i18 = ((LinearLayout.LayoutParams) y1Var).rightMargin;
                    }
                    i19 = i17 - i18;
                    if (i(i25)) {
                        paddingTop += this.m;
                    }
                    int i28 = paddingTop + ((LinearLayout.LayoutParams) y1Var).topMargin;
                    childAt.layout(i19, i28, measuredWidth + i19, i28 + measuredHeight2);
                    paddingTop = measuredHeight2 + ((LinearLayout.LayoutParams) y1Var).bottomMargin + i28;
                }
                i25++;
                c2 = c2;
                i20 = 8;
            }
            return;
        }
        boolean zA = g4.a(this);
        int paddingTop2 = getPaddingTop();
        int i29 = i8 - i6;
        int paddingBottom = i29 - getPaddingBottom();
        int paddingBottom2 = (i29 - paddingTop2) - getPaddingBottom();
        int virtualChildCount2 = getVirtualChildCount();
        int i30 = this.f627e;
        int i31 = 8388615 & i30;
        int i32 = i30 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        boolean z6 = this.f623a;
        int[] iArr = this.f630i;
        int[] iArr2 = this.f631j;
        WeakHashMap weakHashMap2 = n0.a1.f9068a;
        int absoluteGravity2 = Gravity.getAbsoluteGravity(i31, n0.j0.d(this));
        if (absoluteGravity2 != 1) {
            paddingLeft = absoluteGravity2 != 5 ? getPaddingLeft() : ((getPaddingLeft() + i7) - i3) - this.f;
        } else {
            paddingLeft = getPaddingLeft() + (((i7 - i3) - this.f) / 2);
        }
        if (zA) {
            i10 = virtualChildCount2 - 1;
            i9 = -1;
        } else {
            i9 = 1;
            i10 = 0;
        }
        int i33 = 0;
        while (i33 < virtualChildCount2) {
            int i34 = (i9 * i33) + i10;
            View childAt2 = getChildAt(i34);
            if (childAt2 == null) {
                i11 = i10;
            } else {
                i11 = i10;
                if (childAt2.getVisibility() != 8) {
                    int measuredWidth2 = childAt2.getMeasuredWidth();
                    int measuredHeight3 = childAt2.getMeasuredHeight();
                    y1 y1Var2 = (y1) childAt2.getLayoutParams();
                    int i35 = paddingLeft;
                    if (z6) {
                        i12 = paddingTop2;
                        baseline = ((LinearLayout.LayoutParams) y1Var2).height != -1 ? childAt2.getBaseline() : -1;
                        i13 = ((LinearLayout.LayoutParams) y1Var2).gravity;
                        if (i13 < 0) {
                            i13 = i32;
                        }
                        i14 = i13 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                        if (i14 != 16) {
                            if (i14 != 48) {
                                i15 = i12 + ((LinearLayout.LayoutParams) y1Var2).topMargin;
                                if (baseline != -1) {
                                    i15 = (iArr[1] - baseline) + i15;
                                }
                            } else if (i14 != 80) {
                                i15 = i12;
                            } else {
                                i15 = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) y1Var2).bottomMargin;
                                if (baseline != -1) {
                                    measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                                }
                            }
                            if (i(i34)) {
                                i16 = i35 + this.f633l;
                            } else {
                                i16 = i35;
                            }
                            int i36 = i16 + ((LinearLayout.LayoutParams) y1Var2).leftMargin;
                            childAt2.layout(i36, i15, i36 + measuredWidth2, i15 + measuredHeight3);
                            paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) y1Var2).rightMargin + i36;
                        } else {
                            i15 = ((paddingBottom2 - measuredHeight3) / 2) + i12 + ((LinearLayout.LayoutParams) y1Var2).topMargin;
                            measuredHeight = ((LinearLayout.LayoutParams) y1Var2).bottomMargin;
                        }
                        i15 -= measuredHeight;
                        if (i(i34)) {
                            i16 = i35 + this.f633l;
                        } else {
                            i16 = i35;
                        }
                        int i37 = i16 + ((LinearLayout.LayoutParams) y1Var2).leftMargin;
                        childAt2.layout(i37, i15, i37 + measuredWidth2, i15 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) y1Var2).rightMargin + i37;
                    } else {
                        i12 = paddingTop2;
                    }
                    i13 = ((LinearLayout.LayoutParams) y1Var2).gravity;
                    if (i13 < 0) {
                        i13 = i32;
                    }
                    i14 = i13 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                    if (i14 != 16) {
                        if (i14 != 48) {
                            i15 = i12 + ((LinearLayout.LayoutParams) y1Var2).topMargin;
                            if (baseline != -1) {
                                i15 = (iArr[1] - baseline) + i15;
                            }
                        } else if (i14 != 80) {
                            i15 = i12;
                        } else {
                            i15 = (paddingBottom - measuredHeight3) - ((LinearLayout.LayoutParams) y1Var2).bottomMargin;
                            if (baseline != -1) {
                                measuredHeight = iArr2[2] - (childAt2.getMeasuredHeight() - baseline);
                            }
                        }
                        if (i(i34)) {
                            i16 = i35 + this.f633l;
                        } else {
                            i16 = i35;
                        }
                        int i38 = i16 + ((LinearLayout.LayoutParams) y1Var2).leftMargin;
                        childAt2.layout(i38, i15, i38 + measuredWidth2, i15 + measuredHeight3);
                        paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) y1Var2).rightMargin + i38;
                    } else {
                        i15 = ((paddingBottom2 - measuredHeight3) / 2) + i12 + ((LinearLayout.LayoutParams) y1Var2).topMargin;
                        measuredHeight = ((LinearLayout.LayoutParams) y1Var2).bottomMargin;
                    }
                    i15 -= measuredHeight;
                    if (i(i34)) {
                        i16 = i35 + this.f633l;
                    } else {
                        i16 = i35;
                    }
                    int i39 = i16 + ((LinearLayout.LayoutParams) y1Var2).leftMargin;
                    childAt2.layout(i39, i15, i39 + measuredWidth2, i15 + measuredHeight3);
                    paddingLeft = measuredWidth2 + ((LinearLayout.LayoutParams) y1Var2).rightMargin + i39;
                }
                i33++;
                i10 = i11;
                paddingTop2 = i12;
            }
            i12 = paddingTop2;
            i33++;
            i10 = i11;
            paddingTop2 = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:228:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:231:0x04f8  */
    /* JADX WARN: Code duplicated, block: B:233:0x0501  */
    /* JADX WARN: Code duplicated, block: B:235:0x0505  */
    /* JADX WARN: Code duplicated, block: B:237:0x0526  */
    /* JADX WARN: Code duplicated, block: B:243:0x0536  */
    /* JADX WARN: Code duplicated, block: B:246:0x053d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:248:0x0540  */
    /* JADX WARN: Code duplicated, block: B:250:0x0547 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:252:0x054a  */
    /* JADX WARN: Code duplicated, block: B:366:0x079c  */
    /* JADX WARN: Code duplicated, block: B:64:0x013f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:66:0x0142  */
    /* JADX WARN: Code duplicated, block: B:68:0x0148 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x014b  */
    @Override // android.view.View
    public void onMeasure(int i3, int i6) {
        int i7;
        int i8;
        int i9;
        int iMax;
        int i10;
        int baseline;
        int i11;
        int i12;
        int[] iArr;
        int i13;
        int i14;
        boolean z4;
        boolean z6;
        y1 y1Var;
        View view;
        int i15;
        int[] iArr2;
        int i16;
        int i17;
        boolean z7;
        int i18;
        int measuredHeight;
        boolean z8;
        boolean z9;
        int iMax2;
        int i19;
        int baseline2;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z10;
        int i25;
        int i26;
        int i27;
        View view2;
        boolean z11;
        LinearLayoutCompat linearLayoutCompat = this;
        int i28 = -2;
        int iMax3 = 0;
        int i29 = 1073741824;
        int i30 = 8;
        if (linearLayoutCompat.f626d == 1) {
            linearLayoutCompat.f = 0;
            int virtualChildCount = linearLayoutCompat.getVirtualChildCount();
            int mode = View.MeasureSpec.getMode(i3);
            int mode2 = View.MeasureSpec.getMode(i6);
            int i31 = linearLayoutCompat.f624b;
            boolean z12 = linearLayoutCompat.f629h;
            int i32 = 0;
            int iMax4 = 0;
            int iMax5 = 0;
            boolean z13 = false;
            int i33 = 0;
            boolean z14 = false;
            boolean z15 = true;
            float f = 0.0f;
            int iMax6 = 0;
            while (i32 < virtualChildCount) {
                int i34 = mode;
                View childAt = linearLayoutCompat.getChildAt(i32);
                if (childAt == null) {
                    linearLayoutCompat.f = linearLayoutCompat.f;
                } else {
                    if (childAt.getVisibility() != i30) {
                        if (linearLayoutCompat.i(i32)) {
                            linearLayoutCompat.f += linearLayoutCompat.m;
                        }
                        y1 y1Var2 = (y1) childAt.getLayoutParams();
                        float f3 = ((LinearLayout.LayoutParams) y1Var2).weight;
                        f += f3;
                        if (mode2 == i29 && ((LinearLayout.LayoutParams) y1Var2).height == 0 && f3 > 0.0f) {
                            int i35 = linearLayoutCompat.f;
                            linearLayoutCompat.f = Math.max(i35, ((LinearLayout.LayoutParams) y1Var2).topMargin + i35 + ((LinearLayout.LayoutParams) y1Var2).bottomMargin);
                            view2 = childAt;
                            i24 = mode2;
                            i25 = i31;
                            z10 = z12;
                            i26 = i32;
                            z13 = true;
                            i27 = i34;
                        } else {
                            if (((LinearLayout.LayoutParams) y1Var2).height != 0 || f3 <= 0.0f) {
                                i23 = Integer.MIN_VALUE;
                            } else {
                                ((LinearLayout.LayoutParams) y1Var2).height = i28;
                                i23 = 0;
                            }
                            i24 = mode2;
                            z10 = z12;
                            i25 = i31;
                            i26 = i32;
                            i27 = i34;
                            linearLayoutCompat.measureChildWithMargins(childAt, i3, 0, i6, f == 0.0f ? linearLayoutCompat.f : 0);
                            if (i23 != Integer.MIN_VALUE) {
                                ((LinearLayout.LayoutParams) y1Var2).height = i23;
                            }
                            int measuredHeight2 = childAt.getMeasuredHeight();
                            int i36 = linearLayoutCompat.f;
                            view2 = childAt;
                            linearLayoutCompat.f = Math.max(i36, i36 + measuredHeight2 + ((LinearLayout.LayoutParams) y1Var2).topMargin + ((LinearLayout.LayoutParams) y1Var2).bottomMargin);
                            if (z10) {
                                iMax6 = Math.max(measuredHeight2, iMax6);
                            }
                        }
                        if (i25 >= 0 && i25 == i26 + 1) {
                            linearLayoutCompat.f625c = linearLayoutCompat.f;
                        }
                        if (i26 < i25 && ((LinearLayout.LayoutParams) y1Var2).weight > 0.0f) {
                            throw new RuntimeException("A child of LinearLayout with index less than mBaselineAlignedChildIndex has weight > 0, which won't work.  Either remove the weight, or don't set mBaselineAlignedChildIndex.");
                        }
                        if (i27 == 1073741824 || ((LinearLayout.LayoutParams) y1Var2).width != -1) {
                            z11 = false;
                        } else {
                            z11 = true;
                            z14 = true;
                        }
                        int i37 = ((LinearLayout.LayoutParams) y1Var2).leftMargin + ((LinearLayout.LayoutParams) y1Var2).rightMargin;
                        int measuredWidth = view2.getMeasuredWidth() + i37;
                        iMax3 = Math.max(iMax3, measuredWidth);
                        int measuredState = view2.getMeasuredState();
                        boolean z16 = z11;
                        int iCombineMeasuredStates = View.combineMeasuredStates(i33, measuredState);
                        if (z15) {
                            i33 = iCombineMeasuredStates;
                            boolean z17 = ((LinearLayout.LayoutParams) y1Var2).width == -1;
                            if (((LinearLayout.LayoutParams) y1Var2).weight > 0.0f) {
                                if (!z16) {
                                    i37 = measuredWidth;
                                }
                                iMax5 = Math.max(iMax5, i37);
                            } else {
                                if (!z16) {
                                    i37 = measuredWidth;
                                }
                                iMax4 = Math.max(iMax4, i37);
                            }
                            z15 = z17;
                        } else {
                            i33 = iCombineMeasuredStates;
                        }
                        if (((LinearLayout.LayoutParams) y1Var2).weight > 0.0f) {
                            if (!z16) {
                                i37 = measuredWidth;
                            }
                            iMax5 = Math.max(iMax5, i37);
                        } else {
                            if (!z16) {
                                i37 = measuredWidth;
                            }
                            iMax4 = Math.max(iMax4, i37);
                        }
                        z15 = z17;
                    }
                    i32 = i26 + 1;
                    i31 = i25;
                    mode = i27;
                    z12 = z10;
                    mode2 = i24;
                    i28 = -2;
                    i29 = 1073741824;
                    i30 = 8;
                }
                i24 = mode2;
                i25 = i31;
                z10 = z12;
                i26 = i32;
                i27 = i34;
                i32 = i26 + 1;
                i31 = i25;
                mode = i27;
                z12 = z10;
                mode2 = i24;
                i28 = -2;
                i29 = 1073741824;
                i30 = 8;
            }
            int i38 = mode;
            int i39 = mode2;
            boolean z18 = z12;
            int i40 = i33;
            int i41 = i6;
            if (linearLayoutCompat.f > 0 && linearLayoutCompat.i(virtualChildCount)) {
                linearLayoutCompat.f += linearLayoutCompat.m;
            }
            if (z18 && (i39 == Integer.MIN_VALUE || i39 == 0)) {
                linearLayoutCompat.f = 0;
                for (int i42 = 0; i42 < virtualChildCount; i42++) {
                    View childAt2 = linearLayoutCompat.getChildAt(i42);
                    if (childAt2 == null) {
                        linearLayoutCompat.f = linearLayoutCompat.f;
                    } else if (childAt2.getVisibility() != 8) {
                        y1 y1Var3 = (y1) childAt2.getLayoutParams();
                        int i43 = linearLayoutCompat.f;
                        linearLayoutCompat.f = Math.max(i43, i43 + iMax6 + ((LinearLayout.LayoutParams) y1Var3).topMargin + ((LinearLayout.LayoutParams) y1Var3).bottomMargin);
                    }
                }
            }
            int paddingBottom = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f;
            linearLayoutCompat.f = paddingBottom;
            int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingBottom, linearLayoutCompat.getSuggestedMinimumHeight()), i41, 0);
            int i44 = (iResolveSizeAndState & 16777215) - linearLayoutCompat.f;
            if (z13 || (i44 != 0 && f > 0.0f)) {
                float f7 = linearLayoutCompat.f628g;
                if (f7 > 0.0f) {
                    f = f7;
                }
                linearLayoutCompat.f = 0;
                int iCombineMeasuredStates2 = i40;
                int i45 = 0;
                while (i45 < virtualChildCount) {
                    View childAt3 = linearLayoutCompat.getChildAt(i45);
                    if (childAt3.getVisibility() == 8) {
                        i45 = i45;
                    } else {
                        y1 y1Var4 = (y1) childAt3.getLayoutParams();
                        float f8 = ((LinearLayout.LayoutParams) y1Var4).weight;
                        if (f8 > 0.0f) {
                            int i46 = (int) ((i44 * f8) / f);
                            f -= f8;
                            i44 -= i46;
                            int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + ((LinearLayout.LayoutParams) y1Var4).leftMargin + ((LinearLayout.LayoutParams) y1Var4).rightMargin, ((LinearLayout.LayoutParams) y1Var4).width);
                            if (((LinearLayout.LayoutParams) y1Var4).height == 0) {
                                i22 = 1073741824;
                                if (i39 == 1073741824) {
                                    if (i46 <= 0) {
                                        i46 = 0;
                                    }
                                    childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(i46, 1073741824));
                                }
                                iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                            } else {
                                i22 = 1073741824;
                            }
                            int measuredHeight3 = childAt3.getMeasuredHeight() + i46;
                            if (measuredHeight3 < 0) {
                                measuredHeight3 = 0;
                            }
                            childAt3.measure(childMeasureSpec, View.MeasureSpec.makeMeasureSpec(measuredHeight3, i22));
                            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, childAt3.getMeasuredState() & (-256));
                        }
                        int i47 = ((LinearLayout.LayoutParams) y1Var4).leftMargin + ((LinearLayout.LayoutParams) y1Var4).rightMargin;
                        int measuredWidth2 = childAt3.getMeasuredWidth() + i47;
                        iMax3 = Math.max(iMax3, measuredWidth2);
                        if (i38 != 1073741824) {
                            i21 = -1;
                            if (((LinearLayout.LayoutParams) y1Var4).width == -1) {
                                measuredWidth2 = i47;
                            }
                        } else {
                            i21 = -1;
                        }
                        iMax4 = Math.max(iMax4, measuredWidth2);
                        boolean z19 = z15 && ((LinearLayout.LayoutParams) y1Var4).width == i21;
                        int i48 = linearLayoutCompat.f;
                        linearLayoutCompat.f = Math.max(i48, childAt3.getMeasuredHeight() + i48 + ((LinearLayout.LayoutParams) y1Var4).topMargin + ((LinearLayout.LayoutParams) y1Var4).bottomMargin);
                        z15 = z19;
                    }
                    i45++;
                }
                linearLayoutCompat.f = linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + linearLayoutCompat.f;
                i40 = iCombineMeasuredStates2;
            } else {
                iMax4 = Math.max(iMax4, iMax5);
                if (z18 && i39 != 1073741824) {
                    for (int i49 = 0; i49 < virtualChildCount; i49++) {
                        View childAt4 = linearLayoutCompat.getChildAt(i49);
                        if (childAt4 != null && childAt4.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((y1) childAt4.getLayoutParams())).weight > 0.0f) {
                            childAt4.measure(View.MeasureSpec.makeMeasureSpec(childAt4.getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(iMax6, 1073741824));
                        }
                    }
                }
            }
            if (z15 || i38 == 1073741824) {
                iMax4 = iMax3;
            }
            linearLayoutCompat.setMeasuredDimension(View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + iMax4, linearLayoutCompat.getSuggestedMinimumWidth()), i3, i40), iResolveSizeAndState);
            if (z14) {
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredWidth(), 1073741824);
                int i50 = 0;
                while (i50 < virtualChildCount) {
                    View childAt5 = linearLayoutCompat.getChildAt(i50);
                    if (childAt5.getVisibility() != 8) {
                        y1 y1Var5 = (y1) childAt5.getLayoutParams();
                        if (((LinearLayout.LayoutParams) y1Var5).width == -1) {
                            int i51 = ((LinearLayout.LayoutParams) y1Var5).height;
                            ((LinearLayout.LayoutParams) y1Var5).height = childAt5.getMeasuredHeight();
                            linearLayoutCompat.measureChildWithMargins(childAt5, iMakeMeasureSpec, 0, i41, 0);
                            ((LinearLayout.LayoutParams) y1Var5).height = i51;
                        }
                    }
                    i50++;
                    i41 = i6;
                }
                return;
            }
            return;
        }
        int i52 = i3;
        linearLayoutCompat.f = 0;
        int virtualChildCount2 = linearLayoutCompat.getVirtualChildCount();
        int mode3 = View.MeasureSpec.getMode(i52);
        int mode4 = View.MeasureSpec.getMode(i6);
        if (linearLayoutCompat.f630i == null || linearLayoutCompat.f631j == null) {
            linearLayoutCompat.f630i = new int[4];
            linearLayoutCompat.f631j = new int[4];
        }
        int[] iArr3 = linearLayoutCompat.f630i;
        int[] iArr4 = linearLayoutCompat.f631j;
        iArr3[3] = -1;
        char c2 = 2;
        iArr3[2] = -1;
        iArr3[1] = -1;
        iArr3[0] = -1;
        iArr4[3] = -1;
        iArr4[2] = -1;
        iArr4[1] = -1;
        iArr4[0] = -1;
        boolean z20 = linearLayoutCompat.f623a;
        boolean z21 = linearLayoutCompat.f629h;
        boolean z22 = mode3 == 1073741824;
        float f9 = 0.0f;
        boolean z23 = true;
        int i53 = 0;
        int i54 = 0;
        int i55 = 0;
        int iMax7 = 0;
        int iMax8 = 0;
        int iCombineMeasuredStates3 = 0;
        boolean z24 = false;
        boolean z25 = false;
        while (i53 < virtualChildCount2) {
            char c7 = c2;
            View childAt6 = linearLayoutCompat.getChildAt(i53);
            if (childAt6 == null) {
                linearLayoutCompat.f = linearLayoutCompat.f;
                i14 = i53;
                i19 = i55;
                iArr2 = iArr3;
                iArr = iArr4;
                z4 = z20;
                z6 = z21;
            } else {
                int i56 = i54;
                if (childAt6.getVisibility() == 8) {
                    i52 = i3;
                    i14 = i53;
                    i19 = i55;
                    iArr = iArr4;
                    z4 = z20;
                    z6 = z21;
                    i54 = i56;
                    iArr2 = iArr3;
                } else {
                    if (linearLayoutCompat.i(i53)) {
                        linearLayoutCompat.f += linearLayoutCompat.f633l;
                    }
                    y1 y1Var6 = (y1) childAt6.getLayoutParams();
                    float f10 = ((LinearLayout.LayoutParams) y1Var6).weight;
                    f9 += f10;
                    int i57 = i53;
                    if (mode3 == 1073741824 && ((LinearLayout.LayoutParams) y1Var6).width == 0 && f10 > 0.0f) {
                        if (z22) {
                            linearLayoutCompat.f = ((LinearLayout.LayoutParams) y1Var6).leftMargin + ((LinearLayout.LayoutParams) y1Var6).rightMargin + linearLayoutCompat.f;
                        } else {
                            int i58 = linearLayoutCompat.f;
                            linearLayoutCompat.f = Math.max(i58, ((LinearLayout.LayoutParams) y1Var6).leftMargin + i58 + ((LinearLayout.LayoutParams) y1Var6).rightMargin);
                        }
                        if (z20) {
                            int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
                            childAt6.measure(iMakeMeasureSpec2, iMakeMeasureSpec2);
                            view = childAt6;
                            z4 = z20;
                            z6 = z21;
                            i15 = i56;
                            i14 = i57;
                            y1Var = y1Var6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i52 = i3;
                            i16 = i55;
                            i13 = iMax7;
                        } else {
                            view = childAt6;
                            z4 = z20;
                            z6 = z21;
                            z25 = true;
                            i15 = i56;
                            i14 = i57;
                            i17 = 1073741824;
                            y1Var = y1Var6;
                            iArr2 = iArr3;
                            iArr = iArr4;
                            i52 = i3;
                            i16 = i55;
                            i13 = iMax7;
                        }
                        if (mode4 == i17 && ((LinearLayout.LayoutParams) y1Var).height == -1) {
                            z7 = true;
                            z24 = true;
                        } else {
                            z7 = false;
                        }
                        i18 = ((LinearLayout.LayoutParams) y1Var).topMargin + ((LinearLayout.LayoutParams) y1Var).bottomMargin;
                        measuredHeight = view.getMeasuredHeight() + i18;
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                        if (z4) {
                            baseline2 = view.getBaseline();
                            z8 = z7;
                            if (baseline2 != -1) {
                                i20 = ((LinearLayout.LayoutParams) y1Var).gravity;
                                if (i20 < 0) {
                                    i20 = linearLayoutCompat.f627e;
                                }
                                int i59 = (((i20 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) >> 4) & (-2)) >> 1;
                                iArr2[i59] = Math.max(iArr2[i59], baseline2);
                                iArr[i59] = Math.max(iArr[i59], measuredHeight - baseline2);
                            }
                        } else {
                            z8 = z7;
                        }
                        int iMax9 = Math.max(i15, measuredHeight);
                        if (z23 || ((LinearLayout.LayoutParams) y1Var).height != -1) {
                            z9 = false;
                        } else {
                            z9 = true;
                        }
                        if (((LinearLayout.LayoutParams) y1Var).weight > 0.0f) {
                            if (!z8) {
                                i18 = measuredHeight;
                            }
                            iMax7 = Math.max(i13, i18);
                            iMax2 = i16;
                        } else {
                            if (!z8) {
                                i18 = measuredHeight;
                            }
                            iMax2 = Math.max(i16, i18);
                            iMax7 = i13;
                        }
                        int i60 = iMax2;
                        i54 = iMax9;
                        i19 = i60;
                        z23 = z9;
                    } else {
                        if (((LinearLayout.LayoutParams) y1Var6).width != 0 || f10 <= 0.0f) {
                            i12 = Integer.MIN_VALUE;
                        } else {
                            ((LinearLayout.LayoutParams) y1Var6).width = -2;
                            i12 = 0;
                        }
                        iArr = iArr4;
                        i13 = iMax7;
                        i14 = i57;
                        z4 = z20;
                        z6 = z21;
                        int i61 = i12;
                        y1Var = y1Var6;
                        view = childAt6;
                        i15 = i56;
                        i52 = i3;
                        iArr2 = iArr3;
                        i16 = i55;
                        linearLayoutCompat.measureChildWithMargins(view, i52, f9 == 0.0f ? linearLayoutCompat.f : 0, i6, 0);
                        if (i61 != Integer.MIN_VALUE) {
                            ((LinearLayout.LayoutParams) y1Var).width = i61;
                        }
                        int measuredWidth3 = view.getMeasuredWidth();
                        if (z22) {
                            linearLayoutCompat.f = ((LinearLayout.LayoutParams) y1Var).leftMargin + measuredWidth3 + ((LinearLayout.LayoutParams) y1Var).rightMargin + linearLayoutCompat.f;
                        } else {
                            int i62 = linearLayoutCompat.f;
                            linearLayoutCompat.f = Math.max(i62, i62 + measuredWidth3 + ((LinearLayout.LayoutParams) y1Var).leftMargin + ((LinearLayout.LayoutParams) y1Var).rightMargin);
                        }
                        if (z6) {
                            iMax8 = Math.max(measuredWidth3, iMax8);
                        }
                    }
                    i17 = 1073741824;
                    if (mode4 == i17) {
                        z7 = false;
                    } else {
                        z7 = false;
                    }
                    i18 = ((LinearLayout.LayoutParams) y1Var).topMargin + ((LinearLayout.LayoutParams) y1Var).bottomMargin;
                    measuredHeight = view.getMeasuredHeight() + i18;
                    iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, view.getMeasuredState());
                    if (z4) {
                        baseline2 = view.getBaseline();
                        z8 = z7;
                        if (baseline2 != -1) {
                            i20 = ((LinearLayout.LayoutParams) y1Var).gravity;
                            if (i20 < 0) {
                                i20 = linearLayoutCompat.f627e;
                            }
                            int i510 = (((i20 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) >> 4) & (-2)) >> 1;
                            iArr2[i510] = Math.max(iArr2[i510], baseline2);
                            iArr[i510] = Math.max(iArr[i510], measuredHeight - baseline2);
                        }
                    } else {
                        z8 = z7;
                    }
                    int iMax10 = Math.max(i15, measuredHeight);
                    if (z23) {
                        z9 = false;
                    } else {
                        z9 = false;
                    }
                    if (((LinearLayout.LayoutParams) y1Var).weight > 0.0f) {
                        if (!z8) {
                            i18 = measuredHeight;
                        }
                        iMax7 = Math.max(i13, i18);
                        iMax2 = i16;
                    } else {
                        if (!z8) {
                            i18 = measuredHeight;
                        }
                        iMax2 = Math.max(i16, i18);
                        iMax7 = i13;
                    }
                    int i63 = iMax2;
                    i54 = iMax10;
                    i19 = i63;
                    z23 = z9;
                }
            }
            i55 = i19;
            i53 = i14 + 1;
            c2 = c7;
            iArr3 = iArr2;
            iArr4 = iArr;
            z20 = z4;
            z21 = z6;
        }
        int[] iArr5 = iArr3;
        int[] iArr6 = iArr4;
        char c8 = c2;
        boolean z26 = z20;
        boolean z27 = z21;
        int i64 = i54;
        int i65 = i55;
        int i66 = iMax7;
        if (linearLayoutCompat.f > 0 && linearLayoutCompat.i(virtualChildCount2)) {
            linearLayoutCompat.f += linearLayoutCompat.f633l;
        }
        int i67 = iArr5[1];
        int iMax11 = (i67 == -1 && iArr5[0] == -1 && iArr5[c8] == -1 && iArr5[3] == -1) ? i64 : Math.max(i64, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c8]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i67, iArr5[c8]))));
        if (z27 && (mode3 == Integer.MIN_VALUE || mode3 == 0)) {
            linearLayoutCompat.f = 0;
            for (int i68 = 0; i68 < virtualChildCount2; i68++) {
                View childAt7 = linearLayoutCompat.getChildAt(i68);
                if (childAt7 == null) {
                    linearLayoutCompat.f = linearLayoutCompat.f;
                } else if (childAt7.getVisibility() != 8) {
                    y1 y1Var7 = (y1) childAt7.getLayoutParams();
                    if (z22) {
                        linearLayoutCompat.f = ((LinearLayout.LayoutParams) y1Var7).leftMargin + iMax8 + ((LinearLayout.LayoutParams) y1Var7).rightMargin + linearLayoutCompat.f;
                    } else {
                        int i69 = linearLayoutCompat.f;
                        linearLayoutCompat.f = Math.max(i69, i69 + iMax8 + ((LinearLayout.LayoutParams) y1Var7).leftMargin + ((LinearLayout.LayoutParams) y1Var7).rightMargin);
                    }
                }
            }
        }
        int paddingRight = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f;
        linearLayoutCompat.f = paddingRight;
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingRight, linearLayoutCompat.getSuggestedMinimumWidth()), i52, 0);
        int i70 = (iResolveSizeAndState2 & 16777215) - linearLayoutCompat.f;
        if (z25 || (i70 != 0 && f9 > 0.0f)) {
            float f11 = linearLayoutCompat.f628g;
            if (f11 > 0.0f) {
                f9 = f11;
            }
            iArr5[3] = -1;
            iArr5[c8] = -1;
            iArr5[1] = -1;
            iArr5[0] = -1;
            iArr6[3] = -1;
            iArr6[c8] = -1;
            iArr6[1] = -1;
            iArr6[0] = -1;
            linearLayoutCompat.f = 0;
            iMax11 = -1;
            int i71 = 0;
            while (i71 < virtualChildCount2) {
                View childAt8 = linearLayoutCompat.getChildAt(i71);
                if (childAt8 == null || childAt8.getVisibility() == 8) {
                    iResolveSizeAndState2 = iResolveSizeAndState2;
                } else {
                    y1 y1Var8 = (y1) childAt8.getLayoutParams();
                    float f12 = ((LinearLayout.LayoutParams) y1Var8).weight;
                    if (f12 > 0.0f) {
                        int i72 = (int) ((i70 * f12) / f9);
                        f9 -= f12;
                        i70 -= i72;
                        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i6, linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + ((LinearLayout.LayoutParams) y1Var8).topMargin + ((LinearLayout.LayoutParams) y1Var8).bottomMargin, ((LinearLayout.LayoutParams) y1Var8).height);
                        if (((LinearLayout.LayoutParams) y1Var8).width == 0) {
                            i11 = 1073741824;
                            if (mode3 == 1073741824) {
                                if (i72 <= 0) {
                                    i72 = 0;
                                }
                                childAt8.measure(View.MeasureSpec.makeMeasureSpec(i72, 1073741824), childMeasureSpec2);
                            }
                            iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                        } else {
                            i11 = 1073741824;
                        }
                        int measuredWidth4 = childAt8.getMeasuredWidth() + i72;
                        if (measuredWidth4 < 0) {
                            measuredWidth4 = 0;
                        }
                        childAt8.measure(View.MeasureSpec.makeMeasureSpec(measuredWidth4, i11), childMeasureSpec2);
                        iCombineMeasuredStates3 = View.combineMeasuredStates(iCombineMeasuredStates3, childAt8.getMeasuredState() & (-16777216));
                    }
                    if (z22) {
                        linearLayoutCompat.f = childAt8.getMeasuredWidth() + ((LinearLayout.LayoutParams) y1Var8).leftMargin + ((LinearLayout.LayoutParams) y1Var8).rightMargin + linearLayoutCompat.f;
                    } else {
                        int i73 = linearLayoutCompat.f;
                        linearLayoutCompat.f = Math.max(i73, childAt8.getMeasuredWidth() + i73 + ((LinearLayout.LayoutParams) y1Var8).leftMargin + ((LinearLayout.LayoutParams) y1Var8).rightMargin);
                    }
                    boolean z28 = mode4 != 1073741824 && ((LinearLayout.LayoutParams) y1Var8).height == -1;
                    int i74 = ((LinearLayout.LayoutParams) y1Var8).topMargin + ((LinearLayout.LayoutParams) y1Var8).bottomMargin;
                    int measuredHeight4 = childAt8.getMeasuredHeight() + i74;
                    iMax11 = Math.max(iMax11, measuredHeight4);
                    if (!z28) {
                        i74 = measuredHeight4;
                    }
                    int iMax12 = Math.max(i65, i74);
                    if (z23) {
                        i10 = -1;
                        boolean z29 = ((LinearLayout.LayoutParams) y1Var8).height == -1;
                        if (!z26 && (baseline = childAt8.getBaseline()) != i10) {
                            int i75 = ((LinearLayout.LayoutParams) y1Var8).gravity;
                            if (i75 < 0) {
                                i75 = linearLayoutCompat.f627e;
                            }
                            int i76 = (((i75 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) >> 4) & (-2)) >> 1;
                            iArr5[i76] = Math.max(iArr5[i76], baseline);
                            iArr6[i76] = Math.max(iArr6[i76], measuredHeight4 - baseline);
                        }
                        z23 = z29;
                        i65 = iMax12;
                    } else {
                        i10 = -1;
                    }
                    if (!z26) {
                    }
                    z23 = z29;
                    i65 = iMax12;
                }
                i71++;
                iResolveSizeAndState2 = iResolveSizeAndState2;
            }
            i7 = iResolveSizeAndState2;
            i8 = -16777216;
            linearLayoutCompat.f = linearLayoutCompat.getPaddingRight() + linearLayoutCompat.getPaddingLeft() + linearLayoutCompat.f;
            int i77 = iArr5[1];
            if (i77 == -1 && iArr5[0] == -1 && iArr5[c8] == -1 && iArr5[3] == -1) {
                i9 = 0;
            } else {
                i9 = 0;
                iMax11 = Math.max(iMax11, Math.max(iArr6[3], Math.max(iArr6[0], Math.max(iArr6[1], iArr6[c8]))) + Math.max(iArr5[3], Math.max(iArr5[0], Math.max(i77, iArr5[c8]))));
            }
            iMax = i65;
        } else {
            iMax = Math.max(i65, i66);
            if (z27 && mode3 != 1073741824) {
                for (int i78 = 0; i78 < virtualChildCount2; i78++) {
                    View childAt9 = linearLayoutCompat.getChildAt(i78);
                    if (childAt9 != null && childAt9.getVisibility() != 8 && ((LinearLayout.LayoutParams) ((y1) childAt9.getLayoutParams())).weight > 0.0f) {
                        childAt9.measure(View.MeasureSpec.makeMeasureSpec(iMax8, 1073741824), View.MeasureSpec.makeMeasureSpec(childAt9.getMeasuredHeight(), 1073741824));
                    }
                }
            }
            i7 = iResolveSizeAndState2;
            i8 = -16777216;
            i9 = 0;
        }
        if (!z23 && mode4 != 1073741824) {
            iMax11 = iMax;
        }
        linearLayoutCompat.setMeasuredDimension(i7 | (iCombineMeasuredStates3 & i8), View.resolveSizeAndState(Math.max(linearLayoutCompat.getPaddingBottom() + linearLayoutCompat.getPaddingTop() + iMax11, linearLayoutCompat.getSuggestedMinimumHeight()), i6, iCombineMeasuredStates3 << 16));
        if (z24) {
            int iMakeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(linearLayoutCompat.getMeasuredHeight(), 1073741824);
            int i79 = i9;
            while (i79 < virtualChildCount2) {
                View childAt10 = linearLayoutCompat.getChildAt(i79);
                if (childAt10.getVisibility() != 8) {
                    y1 y1Var9 = (y1) childAt10.getLayoutParams();
                    if (((LinearLayout.LayoutParams) y1Var9).height == -1) {
                        int i80 = ((LinearLayout.LayoutParams) y1Var9).width;
                        ((LinearLayout.LayoutParams) y1Var9).width = childAt10.getMeasuredWidth();
                        linearLayoutCompat.measureChildWithMargins(childAt10, i52, 0, iMakeMeasureSpec3, 0);
                        ((LinearLayout.LayoutParams) y1Var9).width = i80;
                    }
                }
                i79++;
                linearLayoutCompat = this;
                i52 = i3;
            }
        }
    }

    public void setBaselineAligned(boolean z4) {
        this.f623a = z4;
    }

    public void setBaselineAlignedChildIndex(int i3) {
        if (i3 >= 0 && i3 < getChildCount()) {
            this.f624b = i3;
            return;
        }
        throw new IllegalArgumentException("base aligned child index out of range (0, " + getChildCount() + ")");
    }

    public void setDividerDrawable(Drawable drawable) {
        if (drawable == this.f632k) {
            return;
        }
        this.f632k = drawable;
        if (drawable != null) {
            this.f633l = drawable.getIntrinsicWidth();
            this.m = drawable.getIntrinsicHeight();
        } else {
            this.f633l = 0;
            this.m = 0;
        }
        setWillNotDraw(drawable == null);
        requestLayout();
    }

    public void setDividerPadding(int i3) {
        this.f635o = i3;
    }

    public void setGravity(int i3) {
        if (this.f627e != i3) {
            if ((8388615 & i3) == 0) {
                i3 |= 8388611;
            }
            if ((i3 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) == 0) {
                i3 |= 48;
            }
            this.f627e = i3;
            requestLayout();
        }
    }

    public void setHorizontalGravity(int i3) {
        int i6 = i3 & 8388615;
        int i7 = this.f627e;
        if ((8388615 & i7) != i6) {
            this.f627e = i6 | ((-8388616) & i7);
            requestLayout();
        }
    }

    public void setMeasureWithLargestChildEnabled(boolean z4) {
        this.f629h = z4;
    }

    public void setOrientation(int i3) {
        if (this.f626d != i3) {
            this.f626d = i3;
            requestLayout();
        }
    }

    public void setShowDividers(int i3) {
        if (i3 != this.f634n) {
            requestLayout();
        }
        this.f634n = i3;
    }

    public void setVerticalGravity(int i3) {
        int i6 = i3 & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        int i7 = this.f627e;
        if ((i7 & UMErrorCode.E_UM_BE_DEFLATE_FAILED) != i6) {
            this.f627e = i6 | (i7 & (-113));
            requestLayout();
        }
    }

    public void setWeightSum(float f) {
        this.f628g = Math.max(0.0f, f);
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LinearLayoutCompat(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f623a = true;
        this.f624b = -1;
        this.f625c = 0;
        this.f627e = 8388659;
        int[] iArr = e.a.f8360p;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        n0.a1.o(this, context, iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        int i6 = typedArray.getInt(1, -1);
        if (i6 >= 0) {
            setOrientation(i6);
        }
        int i7 = typedArray.getInt(0, -1);
        if (i7 >= 0) {
            setGravity(i7);
        }
        boolean z4 = typedArray.getBoolean(2, true);
        if (!z4) {
            setBaselineAligned(z4);
        }
        this.f628g = typedArray.getFloat(4, -1.0f);
        this.f624b = typedArray.getInt(3, -1);
        this.f629h = typedArray.getBoolean(7, false);
        setDividerDrawable(u0VarJ.y(5));
        this.f634n = typedArray.getInt(8, 0);
        this.f635o = typedArray.getDimensionPixelSize(6, 0);
        u0VarJ.L();
    }
}
