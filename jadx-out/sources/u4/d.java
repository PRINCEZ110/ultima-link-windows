package u4;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f10538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f10539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f10540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f10541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f10542e;
    public int f;

    public d(Context context, AttributeSet attributeSet, int i3, int i6) {
        this.f10540c = new int[0];
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.mtrl_progress_track_thickness);
        d0.b(context, attributeSet, i3, i6);
        int[] iArr = z3.a.f11166d;
        d0.c(context, attributeSet, iArr, i3, i6, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, i6);
        this.f10538a = u3.f.s(context, typedArrayObtainStyledAttributes, 8, dimensionPixelSize);
        this.f10539b = Math.min(u3.f.s(context, typedArrayObtainStyledAttributes, 7, 0), this.f10538a / 2);
        this.f10542e = typedArrayObtainStyledAttributes.getInt(4, 0);
        this.f = typedArrayObtainStyledAttributes.getInt(1, 0);
        if (!typedArrayObtainStyledAttributes.hasValue(2)) {
            this.f10540c = new int[]{u3.f.o(context, R.attr.colorPrimary, -1)};
        } else if (typedArrayObtainStyledAttributes.peekValue(2).type != 1) {
            this.f10540c = new int[]{typedArrayObtainStyledAttributes.getColor(2, -1)};
        } else {
            int[] intArray = context.getResources().getIntArray(typedArrayObtainStyledAttributes.getResourceId(2, -1));
            this.f10540c = intArray;
            if (intArray.length == 0) {
                throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
            }
        }
        if (typedArrayObtainStyledAttributes.hasValue(6)) {
            this.f10541d = typedArrayObtainStyledAttributes.getColor(6, -1);
        } else {
            this.f10541d = this.f10540c[0];
            TypedArray typedArrayObtainStyledAttributes2 = context.getTheme().obtainStyledAttributes(new int[]{android.R.attr.disabledAlpha});
            float f = typedArrayObtainStyledAttributes2.getFloat(0, 0.2f);
            typedArrayObtainStyledAttributes2.recycle();
            this.f10541d = u3.f.g(this.f10541d, (int) (f * 255.0f));
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public abstract void a();
}
