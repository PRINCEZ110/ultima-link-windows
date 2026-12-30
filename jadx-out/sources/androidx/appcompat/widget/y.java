package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import android.widget.TextView;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ColorStateList f993a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public PorterDuff.Mode f994b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f995c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f996d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f997e;
    public final TextView f;

    public /* synthetic */ y(TextView textView) {
        this.f = textView;
    }

    public void a() {
        CompoundButton compoundButton = (CompoundButton) this.f;
        Drawable drawableA = androidx.core.widget.c.a(compoundButton);
        if (drawableA != null) {
            if (this.f995c || this.f996d) {
                Drawable drawableMutate = drawableA.mutate();
                if (this.f995c) {
                    f0.b.h(drawableMutate, this.f993a);
                }
                if (this.f996d) {
                    f0.b.i(drawableMutate, this.f994b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(compoundButton.getDrawableState());
                }
                compoundButton.setButtonDrawable(drawableMutate);
            }
        }
    }

    public void b() {
        AppCompatCheckedTextView appCompatCheckedTextView = (AppCompatCheckedTextView) this.f;
        Drawable checkMarkDrawable = appCompatCheckedTextView.getCheckMarkDrawable();
        if (checkMarkDrawable != null) {
            if (this.f995c || this.f996d) {
                Drawable drawableMutate = checkMarkDrawable.mutate();
                if (this.f995c) {
                    f0.b.h(drawableMutate, this.f993a);
                }
                if (this.f996d) {
                    f0.b.i(drawableMutate, this.f994b);
                }
                if (drawableMutate.isStateful()) {
                    drawableMutate.setState(appCompatCheckedTextView.getDrawableState());
                }
                appCompatCheckedTextView.setCheckMarkDrawable(drawableMutate);
            }
        }
    }

    public void c(AttributeSet attributeSet, int i3) {
        int resourceId;
        int resourceId2;
        CompoundButton compoundButton = (CompoundButton) this.f;
        Context context = compoundButton.getContext();
        int[] iArr = e.a.f8358n;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        n0.a1.o(compoundButton, compoundButton.getContext(), iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        try {
            if (typedArray.hasValue(1) && (resourceId2 = typedArray.getResourceId(1, 0)) != 0) {
                try {
                    compoundButton.setButtonDrawable(u3.f.t(compoundButton.getContext(), resourceId2));
                } catch (Resources.NotFoundException unused) {
                    if (typedArray.hasValue(0)) {
                        compoundButton.setButtonDrawable(u3.f.t(compoundButton.getContext(), resourceId));
                    }
                }
            } else if (typedArray.hasValue(0) && (resourceId = typedArray.getResourceId(0, 0)) != 0) {
                compoundButton.setButtonDrawable(u3.f.t(compoundButton.getContext(), resourceId));
            }
            if (typedArray.hasValue(2)) {
                androidx.core.widget.b.c(compoundButton, u0VarJ.x(2));
            }
            if (typedArray.hasValue(3)) {
                androidx.core.widget.b.d(compoundButton, o1.c(typedArray.getInt(3, -1), null));
            }
        } finally {
            u0VarJ.L();
        }
    }
}
