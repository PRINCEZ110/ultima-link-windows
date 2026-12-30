package com.google.android.material.snackbar;

import a4.a;
import android.content.Context;
import android.text.Layout;
import android.util.AttributeSet;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import no.nordicsemi.android.support.v18.scanner.b;

/* JADX INFO: loaded from: classes.dex */
public class SnackbarContentLayout extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public TextView f4818a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Button f4819b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4820c;

    public SnackbarContentLayout(Context context) {
        this(context, null);
    }

    public final boolean a(int i3, int i6, int i7) {
        boolean z4;
        if (i3 != getOrientation()) {
            setOrientation(i3);
            z4 = true;
        } else {
            z4 = false;
        }
        if (this.f4818a.getPaddingTop() == i6 && this.f4818a.getPaddingBottom() == i7) {
            return z4;
        }
        TextView textView = this.f4818a;
        WeakHashMap weakHashMap = a1.f9068a;
        if (j0.g(textView)) {
            j0.k(textView, j0.f(textView), i6, j0.e(textView), i7);
            return true;
        }
        textView.setPadding(textView.getPaddingLeft(), i6, textView.getPaddingRight(), i7);
        return true;
    }

    public Button getActionView() {
        return this.f4819b;
    }

    public TextView getMessageView() {
        return this.f4818a;
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f4818a = (TextView) findViewById(R.id.snackbar_text);
        this.f4819b = (Button) findViewById(R.id.snackbar_action);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        super.onMeasure(i3, i6);
        if (getOrientation() == 1) {
            return;
        }
        int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical_2lines);
        int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.design_snackbar_padding_vertical);
        Layout layout = this.f4818a.getLayout();
        boolean z4 = layout != null && layout.getLineCount() > 1;
        if (!z4 || this.f4820c <= 0 || this.f4819b.getMeasuredWidth() <= this.f4820c) {
            if (!z4) {
                dimensionPixelSize = dimensionPixelSize2;
            }
            if (!a(0, dimensionPixelSize, dimensionPixelSize)) {
                return;
            }
        } else if (!a(1, dimensionPixelSize, dimensionPixelSize - dimensionPixelSize2)) {
            return;
        }
        super.onMeasure(i3, i6);
    }

    public void setMaxInlineActionWidth(int i3) {
        this.f4820c = i3;
    }

    public SnackbarContentLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b.g0(context, R.attr.motionEasingEmphasizedInterpolator, a.f173b);
    }
}
