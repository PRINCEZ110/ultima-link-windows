package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.List;
import v2.a;

/* JADX INFO: loaded from: classes.dex */
public abstract class BaseWheelLayout extends LinearLayout implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f3282a;

    public BaseWheelLayout(Context context) {
        super(context);
        this.f3282a = new ArrayList();
        e(context, null, R.attr.WheelStyle);
    }

    @Override // v2.a
    public void a(WheelView wheelView, int i3) {
    }

    public final void e(Context context, AttributeSet attributeSet, int i3) {
        setOrientation(1);
        View.inflate(context, i(), this);
        h(context);
        ArrayList arrayList = this.f3282a;
        arrayList.clear();
        arrayList.addAll(j());
        f(context, attributeSet, i3, R.style.WheelDefault);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setOnWheelChangedListener(this);
        }
    }

    public final void f(Context context, AttributeSet attributeSet, int i3, int i6) {
        float f = context.getResources().getDisplayMetrics().density;
        float f3 = context.getResources().getDisplayMetrics().scaledDensity;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q2.a.f9910a, i3, i6);
        setVisibleItemCount(typedArrayObtainStyledAttributes.getInt(21, 5));
        setSameWidthEnabled(typedArrayObtainStyledAttributes.getBoolean(20, false));
        setMaxWidthText(typedArrayObtainStyledAttributes.getString(19));
        setTextColor(typedArrayObtainStyledAttributes.getColor(15, -7829368));
        setSelectedTextColor(typedArrayObtainStyledAttributes.getColor(16, -16777216));
        float f7 = f3 * 15.0f;
        setTextSize(typedArrayObtainStyledAttributes.getDimension(17, f7));
        setSelectedTextSize(typedArrayObtainStyledAttributes.getDimension(18, f7));
        setSelectedTextBold(typedArrayObtainStyledAttributes.getBoolean(14, false));
        setTextAlign(typedArrayObtainStyledAttributes.getInt(13, 0));
        setItemSpace(typedArrayObtainStyledAttributes.getDimensionPixelSize(12, (int) (20.0f * f)));
        setCyclicEnabled(typedArrayObtainStyledAttributes.getBoolean(8, false));
        setIndicatorEnabled(typedArrayObtainStyledAttributes.getBoolean(10, false));
        setIndicatorColor(typedArrayObtainStyledAttributes.getColor(9, -3552823));
        float f8 = f * 1.0f;
        setIndicatorSize(typedArrayObtainStyledAttributes.getDimension(11, f8));
        setCurvedIndicatorSpace(typedArrayObtainStyledAttributes.getDimensionPixelSize(6, (int) f8));
        setCurtainEnabled(typedArrayObtainStyledAttributes.getBoolean(3, false));
        setCurtainColor(typedArrayObtainStyledAttributes.getColor(1, -1996488705));
        setCurtainCorner(typedArrayObtainStyledAttributes.getInt(2, 0));
        setCurtainRadius(typedArrayObtainStyledAttributes.getDimension(4, 0.0f));
        setAtmosphericEnabled(typedArrayObtainStyledAttributes.getBoolean(0, false));
        setCurvedEnabled(typedArrayObtainStyledAttributes.getBoolean(5, false));
        setCurvedMaxAngle(typedArrayObtainStyledAttributes.getInteger(7, 90));
        typedArrayObtainStyledAttributes.recycle();
        g(context, attributeSet);
    }

    public void g(Context context, AttributeSet attributeSet) {
    }

    public void h(Context context) {
    }

    public abstract int i();

    public abstract List j();

    public void setAtmosphericEnabled(boolean z4) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setAtmosphericEnabled(z4);
        }
    }

    public void setCurtainColor(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setCurtainColor(i3);
        }
    }

    public void setCurtainCorner(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setCurtainCorner(i3);
        }
    }

    public void setCurtainEnabled(boolean z4) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setCurtainEnabled(z4);
        }
    }

    public void setCurtainRadius(float f) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setCurtainRadius(f);
        }
    }

    public void setCurvedEnabled(boolean z4) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setCurvedEnabled(z4);
        }
    }

    public void setCurvedIndicatorSpace(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setCurvedIndicatorSpace(i3);
        }
    }

    public void setCurvedMaxAngle(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setCurvedMaxAngle(i3);
        }
    }

    public void setCyclicEnabled(boolean z4) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setCyclicEnabled(z4);
        }
    }

    public void setDefaultItemPosition(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setDefaultPosition(i3);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setEnabled(z4);
        }
    }

    public void setIndicatorColor(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setIndicatorColor(i3);
        }
    }

    public void setIndicatorEnabled(boolean z4) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setIndicatorEnabled(z4);
        }
    }

    public void setIndicatorSize(float f) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setIndicatorSize(f);
        }
    }

    public void setItemSpace(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setItemSpace(i3);
        }
    }

    public void setMaxWidthText(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setMaxWidthText(str);
        }
    }

    public void setSameWidthEnabled(boolean z4) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setSameWidthEnabled(z4);
        }
    }

    public void setSelectedTextBold(boolean z4) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setSelectedTextBold(z4);
        }
    }

    public void setSelectedTextColor(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setSelectedTextColor(i3);
        }
    }

    public void setSelectedTextSize(float f) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setSelectedTextSize(f);
        }
    }

    public void setStyle(int i3) {
        f(getContext(), null, R.attr.WheelStyle, i3);
        requestLayout();
        invalidate();
    }

    public void setTextAlign(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setTextAlign(i3);
        }
    }

    public void setTextColor(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setTextColor(i3);
        }
    }

    public void setTextSize(float f) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((WheelView) obj).setTextSize(f);
        }
    }

    public void setVisibleItemCount(int i3) {
        ArrayList arrayList = this.f3282a;
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            ((WheelView) obj).setVisibleItemCount(i3);
        }
    }

    public BaseWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f3282a = new ArrayList();
        e(context, attributeSet, R.attr.WheelStyle);
    }

    public BaseWheelLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f3282a = new ArrayList();
        e(context, attributeSet, i3);
    }

    @Override // v2.a
    public void b() {
    }

    @Override // v2.a
    public void c() {
    }
}
