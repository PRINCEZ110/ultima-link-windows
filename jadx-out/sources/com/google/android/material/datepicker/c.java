package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f4283a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f4284b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f4285c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f4286d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f4287e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f4288g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f4289h;

    public c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(o3.e.E(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, z3.a.A);
        this.f4283a = androidx.recyclerview.widget.b.d(context, typedArrayObtainStyledAttributes.getResourceId(3, 0));
        this.f4288g = androidx.recyclerview.widget.b.d(context, typedArrayObtainStyledAttributes.getResourceId(1, 0));
        this.f4284b = androidx.recyclerview.widget.b.d(context, typedArrayObtainStyledAttributes.getResourceId(2, 0));
        this.f4285c = androidx.recyclerview.widget.b.d(context, typedArrayObtainStyledAttributes.getResourceId(4, 0));
        ColorStateList colorStateListQ = u3.f.q(context, typedArrayObtainStyledAttributes, 6);
        this.f4286d = androidx.recyclerview.widget.b.d(context, typedArrayObtainStyledAttributes.getResourceId(8, 0));
        this.f4287e = androidx.recyclerview.widget.b.d(context, typedArrayObtainStyledAttributes.getResourceId(7, 0));
        this.f = androidx.recyclerview.widget.b.d(context, typedArrayObtainStyledAttributes.getResourceId(9, 0));
        Paint paint = new Paint();
        this.f4289h = paint;
        paint.setColor(colorStateListQ.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
