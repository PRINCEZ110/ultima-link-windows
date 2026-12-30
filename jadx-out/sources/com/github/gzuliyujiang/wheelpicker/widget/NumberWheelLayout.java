package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import java.util.ArrayList;
import java.util.List;
import q2.a;
import r2.f;
import r2.g;

/* JADX INFO: loaded from: classes.dex */
public class NumberWheelLayout extends OptionWheelLayout {
    public NumberWheelLayout(Context context) {
        super(context);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.OptionWheelLayout, v2.a
    public final void d(WheelView wheelView, int i3) {
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.OptionWheelLayout, com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void g(Context context, AttributeSet attributeSet) {
        super.g(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f9914e);
        float f = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
        float f3 = typedArrayObtainStyledAttributes.getFloat(1, 10.0f);
        float f7 = typedArrayObtainStyledAttributes.getFloat(3, 1.0f);
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z4) {
            float fMin = Math.min(f, f3);
            float fMax = Math.max(f, f3);
            ArrayList arrayList = new ArrayList((int) ((fMax - fMin) / f7));
            while (fMin <= fMax) {
                arrayList.add(Float.valueOf(fMin));
                fMin += f7;
            }
            super.setData(arrayList);
            return;
        }
        int i3 = (int) f;
        int i6 = (int) f3;
        int i7 = (int) f7;
        int iMin = Math.min(i3, i6);
        int iMax = Math.max(i3, i6);
        ArrayList arrayList2 = new ArrayList((iMax - iMin) / i7);
        while (iMin <= iMax) {
            arrayList2.add(Integer.valueOf(iMin));
            iMin += i7;
        }
        super.setData(arrayList2);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.OptionWheelLayout
    @Deprecated
    public void setData(List<?> list) {
        throw new UnsupportedOperationException("Use setRange instead");
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.OptionWheelLayout
    @Deprecated
    public void setOnOptionSelectedListener(g gVar) {
        throw new UnsupportedOperationException("Use setOnNumberSelectedListener instead");
    }

    public NumberWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NumberWheelLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    public void setOnNumberSelectedListener(f fVar) {
    }
}
