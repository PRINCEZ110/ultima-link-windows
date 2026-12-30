package com.github.gzuliyujiang.wheelview.widget;

import android.content.Context;
import android.util.AttributeSet;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class NumberWheelView extends WheelView {
    public NumberWheelView(Context context) {
        super(context);
    }

    @Override // com.github.gzuliyujiang.wheelview.widget.WheelView
    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        for (int i3 = 1; i3 <= 10; i3++) {
            arrayList.add(Integer.valueOf(i3));
        }
        return arrayList;
    }

    public final void p(int i3, int i6, int i7) {
        int iMin = Math.min(i3, i6);
        int iMax = Math.max(i3, i6);
        ArrayList arrayList = new ArrayList((iMax - iMin) / i7);
        while (iMin <= iMax) {
            arrayList.add(Integer.valueOf(iMin));
            iMin += i7;
        }
        super.setData(arrayList);
    }

    @Override // com.github.gzuliyujiang.wheelview.widget.WheelView
    @Deprecated
    public void setData(List<?> list) {
        if (!isInEditMode()) {
            throw new UnsupportedOperationException("Use setRange instead");
        }
        super.setData(i());
    }

    public NumberWheelView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public NumberWheelView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }
}
