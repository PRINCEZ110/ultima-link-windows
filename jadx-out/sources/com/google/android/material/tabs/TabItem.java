package com.google.android.material.tabs;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.app.u0;

/* JADX INFO: loaded from: classes.dex */
public class TabItem extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Drawable f4825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4826c;

    public TabItem(Context context) {
        this(context, null);
    }

    public TabItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        u0 u0VarI = u0.I(context, attributeSet, z3.a.f11163b0);
        TypedArray typedArray = (TypedArray) u0VarI.f423c;
        this.f4824a = typedArray.getText(2);
        this.f4825b = u0VarI.y(0);
        this.f4826c = typedArray.getResourceId(1, 0);
        u0VarI.L();
    }
}
