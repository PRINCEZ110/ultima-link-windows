package com.google.android.material.textfield;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class s extends ArrayAdapter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f5018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f5019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ MaterialAutoCompleteTextView f5020c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(MaterialAutoCompleteTextView materialAutoCompleteTextView, Context context, int i3, String[] strArr) {
        super(context, i3, strArr);
        this.f5020c = materialAutoCompleteTextView;
        a();
    }

    public final void a() {
        ColorStateList colorStateList;
        MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f5020c;
        ColorStateList colorStateList2 = materialAutoCompleteTextView.f4875k;
        ColorStateList colorStateList3 = null;
        if (colorStateList2 != null) {
            int[] iArr = {R.attr.state_pressed};
            colorStateList = new ColorStateList(new int[][]{iArr, new int[0]}, new int[]{colorStateList2.getColorForState(iArr, 0), 0});
        } else {
            colorStateList = null;
        }
        this.f5019b = colorStateList;
        if (materialAutoCompleteTextView.f4874j != 0 && materialAutoCompleteTextView.f4875k != null) {
            int[] iArr2 = {R.attr.state_hovered, -16842919};
            int[] iArr3 = {R.attr.state_selected, -16842919};
            colorStateList3 = new ColorStateList(new int[][]{iArr3, iArr2, new int[0]}, new int[]{e0.a.c(materialAutoCompleteTextView.f4875k.getColorForState(iArr3, 0), materialAutoCompleteTextView.f4874j), e0.a.c(materialAutoCompleteTextView.f4875k.getColorForState(iArr2, 0), materialAutoCompleteTextView.f4874j), materialAutoCompleteTextView.f4874j});
        }
        this.f5018a = colorStateList3;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) {
        View view2 = super.getView(i3, view, viewGroup);
        if (view2 instanceof TextView) {
            TextView textView = (TextView) view2;
            MaterialAutoCompleteTextView materialAutoCompleteTextView = this.f5020c;
            Drawable rippleDrawable = null;
            if (materialAutoCompleteTextView.getText().toString().contentEquals(textView.getText()) && materialAutoCompleteTextView.f4874j != 0) {
                ColorDrawable colorDrawable = new ColorDrawable(materialAutoCompleteTextView.f4874j);
                if (this.f5019b != null) {
                    f0.b.h(colorDrawable, this.f5018a);
                    rippleDrawable = new RippleDrawable(this.f5019b, colorDrawable, null);
                } else {
                    rippleDrawable = colorDrawable;
                }
            }
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(textView, rippleDrawable);
        }
        return view2;
    }
}
