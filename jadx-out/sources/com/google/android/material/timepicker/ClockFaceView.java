package com.google.android.material.timepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import androidx.constraintlayout.widget.m;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends e implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ClockHandView f5037d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f5038e;
    public final RectF f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Rect f5039g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray f5040h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final c f5041i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int[] f5042j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float[] f5043k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5044l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f5045n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f5046o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String[] f5047p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f5048q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final ColorStateList f5049r;

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5038e = new Rect();
        this.f = new RectF();
        this.f5039g = new Rect();
        SparseArray sparseArray = new SparseArray();
        this.f5040h = sparseArray;
        this.f5043k = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, z3.a.f11178l, R.attr.materialClockStyle, R.style.Widget_MaterialComponents_TimePicker_Clock);
        Resources resources = getResources();
        ColorStateList colorStateListQ = u3.f.q(context, typedArrayObtainStyledAttributes, 1);
        this.f5049r = colorStateListQ;
        LayoutInflater.from(context).inflate(R.layout.material_clockface_view, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(R.id.material_clock_hand);
        this.f5037d = clockHandView;
        this.f5044l = resources.getDimensionPixelSize(R.dimen.material_clock_hand_padding);
        int colorForState = colorStateListQ.getColorForState(new int[]{android.R.attr.state_selected}, colorStateListQ.getDefaultColor());
        this.f5042j = new int[]{colorForState, colorForState, colorStateListQ.getDefaultColor()};
        clockHandView.f5052c.add(this);
        int defaultColor = c0.e.c(context, R.color.material_timepicker_clockface).getDefaultColor();
        ColorStateList colorStateListQ2 = u3.f.q(context, typedArrayObtainStyledAttributes, 0);
        setBackgroundColor(colorStateListQ2 != null ? colorStateListQ2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new b(this));
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.f5041i = new c(this);
        String[] strArr = new String[12];
        Arrays.fill(strArr, "");
        this.f5047p = strArr;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = sparseArray.size();
        boolean z4 = false;
        for (int i3 = 0; i3 < Math.max(this.f5047p.length, size); i3++) {
            TextView textView = (TextView) sparseArray.get(i3);
            if (i3 >= this.f5047p.length) {
                removeView(textView);
                sparseArray.remove(i3);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(R.layout.material_clockface_textview, (ViewGroup) this, false);
                    sparseArray.put(i3, textView);
                    addView(textView);
                }
                textView.setText(this.f5047p[i3]);
                textView.setTag(R.id.material_value_index, Integer.valueOf(i3));
                int i6 = (i3 / 12) + 1;
                textView.setTag(R.id.material_clock_level, Integer.valueOf(i6));
                z4 = i6 > 1 ? true : z4;
                a1.p(textView, this.f5041i);
                textView.setTextColor(this.f5049r);
            }
        }
        ClockHandView clockHandView2 = this.f5037d;
        if (clockHandView2.f5051b && !z4) {
            clockHandView2.m = 1;
        }
        clockHandView2.f5051b = z4;
        clockHandView2.invalidate();
        this.m = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_height);
        this.f5045n = resources.getDimensionPixelSize(R.dimen.material_time_picker_minimum_screen_width);
        this.f5046o = resources.getDimensionPixelSize(R.dimen.material_clock_size);
    }

    @Override // com.google.android.material.timepicker.e
    public final void e() {
        m mVar = new m();
        mVar.e(this);
        HashMap map = new HashMap();
        for (int i3 = 0; i3 < getChildCount(); i3++) {
            View childAt = getChildAt(i3);
            if (childAt.getId() != R.id.circle_center && !"skip".equals(childAt.getTag())) {
                int i6 = (Integer) childAt.getTag(R.id.material_clock_level);
                if (i6 == null) {
                    i6 = 1;
                }
                if (!map.containsKey(i6)) {
                    map.put(i6, new ArrayList());
                }
                ((List) map.get(i6)).add(childAt);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            List list = (List) entry.getValue();
            int iRound = ((Integer) entry.getKey()).intValue() == 2 ? Math.round(this.f5071b * 0.66f) : this.f5071b;
            Iterator it = list.iterator();
            float size = 0.0f;
            while (it.hasNext()) {
                androidx.constraintlayout.widget.i iVar = mVar.i(((View) it.next()).getId()).f1314d;
                iVar.f1347x = R.id.circle_center;
                iVar.f1348y = iRound;
                iVar.f1349z = size;
                size += 360.0f / list.size();
            }
        }
        mVar.b(this);
        int i7 = 0;
        while (true) {
            SparseArray sparseArray = this.f5040h;
            if (i7 >= sparseArray.size()) {
                return;
            }
            ((TextView) sparseArray.get(i7)).setVisibility(0);
            i7++;
        }
    }

    public final void f() {
        SparseArray sparseArray;
        Rect rect;
        RectF rectF;
        RectF rectF2 = this.f5037d.f5055g;
        float f = Float.MAX_VALUE;
        TextView textView = null;
        int i3 = 0;
        while (true) {
            sparseArray = this.f5040h;
            int size = sparseArray.size();
            rect = this.f5038e;
            rectF = this.f;
            if (i3 >= size) {
                break;
            }
            TextView textView2 = (TextView) sparseArray.get(i3);
            if (textView2 != null) {
                textView2.getHitRect(rect);
                rectF.set(rect);
                rectF.union(rectF2);
                float fHeight = rectF.height() * rectF.width();
                if (fHeight < f) {
                    textView = textView2;
                    f = fHeight;
                }
            }
            i3++;
        }
        for (int i6 = 0; i6 < sparseArray.size(); i6++) {
            TextView textView3 = (TextView) sparseArray.get(i6);
            if (textView3 != null) {
                textView3.setSelected(textView3 == textView);
                textView3.getHitRect(rect);
                rectF.set(rect);
                Rect rect2 = this.f5039g;
                textView3.getLineBounds(0, rect2);
                rectF.inset(rect2.left, rect2.top);
                textView3.getPaint().setShader(RectF.intersects(rectF2, rectF) ? new RadialGradient(rectF2.centerX() - rectF.left, rectF2.centerY() - rectF.top, 0.5f * rectF2.width(), this.f5042j, this.f5043k, Shader.TileMode.CLAMP) : null);
                textView3.invalidate();
            }
        }
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setCollectionInfo((AccessibilityNodeInfo.CollectionInfo) d.a.a(1, this.f5047p.length, 1).f8249a);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        super.onLayout(z4, i3, i6, i7, i8);
        f();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iMax = (int) (this.f5046o / Math.max(Math.max(this.m / displayMetrics.heightPixels, this.f5045n / displayMetrics.widthPixels), 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMax, 1073741824);
        setMeasuredDimension(iMax, iMax);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }
}
