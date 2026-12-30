package com.google.android.gms.maps;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import t3.g;

/* JADX INFO: loaded from: classes.dex */
public class MapView extends FrameLayout {
    public MapView(Context context) {
        super(context);
        new g(this, context, null);
        setClickable(true);
    }

    public MapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new g(this, context, GoogleMapOptions.R(context, attributeSet));
        setClickable(true);
    }

    public MapView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        new g(this, context, GoogleMapOptions.R(context, attributeSet));
        setClickable(true);
    }
}
