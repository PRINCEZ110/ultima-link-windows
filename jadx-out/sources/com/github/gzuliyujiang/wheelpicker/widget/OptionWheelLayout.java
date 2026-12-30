package com.github.gzuliyujiang.wheelpicker.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.widget.TextView;
import com.github.gzuliyujiang.wheelview.widget.WheelView;
import com.yscoco.kanha.R;
import java.util.Collections;
import java.util.List;
import q2.a;
import r2.g;

/* JADX INFO: loaded from: classes.dex */
public class OptionWheelLayout extends BaseWheelLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public WheelView f3307b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public TextView f3308c;

    public OptionWheelLayout(Context context) {
        super(context);
    }

    public void d(WheelView wheelView, int i3) {
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public void g(Context context, AttributeSet attributeSet) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f);
        this.f3308c.setText(typedArrayObtainStyledAttributes.getString(0));
        typedArrayObtainStyledAttributes.recycle();
    }

    public final TextView getLabelView() {
        return this.f3308c;
    }

    public final WheelView getWheelView() {
        return this.f3307b;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final void h(Context context) {
        this.f3307b = (WheelView) findViewById(R.id.wheel_picker_option_wheel);
        this.f3308c = (TextView) findViewById(R.id.wheel_picker_option_label);
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final int i() {
        return R.layout.wheel_picker_option;
    }

    @Override // com.github.gzuliyujiang.wheelpicker.widget.BaseWheelLayout
    public final List j() {
        return Collections.singletonList(this.f3307b);
    }

    public void setData(List<?> list) {
        this.f3307b.setData(list);
    }

    public void setDefaultPosition(int i3) {
        this.f3307b.setDefaultPosition(i3);
    }

    public void setDefaultValue(Object obj) {
        this.f3307b.setDefaultValue(obj);
    }

    public OptionWheelLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public OptionWheelLayout(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
    }

    public void setOnOptionSelectedListener(g gVar) {
    }
}
