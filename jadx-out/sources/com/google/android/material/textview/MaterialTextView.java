package com.google.android.material.textview;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.yscoco.kanha.R;
import o3.e;
import u3.f;
import z3.a;

/* JADX INFO: loaded from: classes.dex */
public class MaterialTextView extends AppCompatTextView {
    public MaterialTextView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        if (e.D(context, R.attr.textAppearanceLineHeightEnabled, true)) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(i3, a.I);
            Context context2 = getContext();
            int[] iArr = {1, 2};
            int iS = -1;
            for (int i6 = 0; i6 < 2 && iS < 0; i6++) {
                iS = f.s(context2, typedArrayObtainStyledAttributes, iArr[i6], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iS >= 0) {
                setLineHeight(iS);
            }
        }
    }

    public MaterialTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, android.R.attr.textViewStyle);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MaterialTextView(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, 0), attributeSet, i3);
        Context context2 = getContext();
        if (e.D(context2, R.attr.textAppearanceLineHeightEnabled, true)) {
            Resources.Theme theme = context2.getTheme();
            int[] iArr = a.J;
            TypedArray typedArrayObtainStyledAttributes = theme.obtainStyledAttributes(attributeSet, iArr, i3, 0);
            int[] iArr2 = {1, 2};
            int iS = -1;
            for (int i6 = 0; i6 < 2 && iS < 0; i6++) {
                iS = f.s(context2, typedArrayObtainStyledAttributes, iArr2[i6], -1);
            }
            typedArrayObtainStyledAttributes.recycle();
            if (iS != -1) {
                return;
            }
            TypedArray typedArrayObtainStyledAttributes2 = theme.obtainStyledAttributes(attributeSet, iArr, i3, 0);
            int resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, -1);
            typedArrayObtainStyledAttributes2.recycle();
            if (resourceId != -1) {
                TypedArray typedArrayObtainStyledAttributes3 = theme.obtainStyledAttributes(resourceId, a.I);
                Context context3 = getContext();
                int[] iArr3 = {1, 2};
                int iS2 = -1;
                for (int i7 = 0; i7 < 2 && iS2 < 0; i7++) {
                    iS2 = f.s(context3, typedArrayObtainStyledAttributes3, iArr3[i7], -1);
                }
                typedArrayObtainStyledAttributes3.recycle();
                if (iS2 >= 0) {
                    setLineHeight(iS2);
                }
            }
        }
    }
}
