package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import com.jieli.bluetooth.constant.Command;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;
import n0.l0;

/* JADX INFO: loaded from: classes.dex */
public final class r {
    public ColorStateList A;
    public Typeface B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4994a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4995b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4996c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final TimeInterpolator f4997d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TimeInterpolator f4998e;
    public final TimeInterpolator f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Context f4999g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TextInputLayout f5000h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public LinearLayout f5001i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5002j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public FrameLayout f5003k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f5004l;
    public final float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f5005n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f5006o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f5007p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5008q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public AppCompatTextView f5009r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public CharSequence f5010s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f5011t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f5012u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ColorStateList f5013v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public CharSequence f5014w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f5015x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public AppCompatTextView f5016y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public int f5017z;

    public r(TextInputLayout textInputLayout) {
        Context context = textInputLayout.getContext();
        this.f4999g = context;
        this.f5000h = textInputLayout;
        this.m = context.getResources().getDimensionPixelSize(R.dimen.design_textinput_caption_translate_y);
        this.f4994a = no.nordicsemi.android.support.v18.scanner.b.f0(context, R.attr.motionDurationShort4, Command.CMD_GET_DEVICE_CONFIG_INFO);
        this.f4995b = no.nordicsemi.android.support.v18.scanner.b.f0(context, R.attr.motionDurationMedium4, 167);
        this.f4996c = no.nordicsemi.android.support.v18.scanner.b.f0(context, R.attr.motionDurationShort4, 167);
        this.f4997d = no.nordicsemi.android.support.v18.scanner.b.g0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, a4.a.f175d);
        LinearInterpolator linearInterpolator = a4.a.f172a;
        this.f4998e = no.nordicsemi.android.support.v18.scanner.b.g0(context, R.attr.motionEasingEmphasizedDecelerateInterpolator, linearInterpolator);
        this.f = no.nordicsemi.android.support.v18.scanner.b.g0(context, R.attr.motionEasingLinearInterpolator, linearInterpolator);
    }

    public final void a(AppCompatTextView appCompatTextView, int i3) {
        if (this.f5001i == null && this.f5003k == null) {
            Context context = this.f4999g;
            LinearLayout linearLayout = new LinearLayout(context);
            this.f5001i = linearLayout;
            linearLayout.setOrientation(0);
            LinearLayout linearLayout2 = this.f5001i;
            TextInputLayout textInputLayout = this.f5000h;
            textInputLayout.addView(linearLayout2, -1, -2);
            this.f5003k = new FrameLayout(context);
            this.f5001i.addView(this.f5003k, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (textInputLayout.getEditText() != null) {
                b();
            }
        }
        if (i3 == 0 || i3 == 1) {
            this.f5003k.setVisibility(0);
            this.f5003k.addView(appCompatTextView);
        } else {
            this.f5001i.addView(appCompatTextView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f5001i.setVisibility(0);
        this.f5002j++;
    }

    public final void b() {
        if (this.f5001i != null) {
            TextInputLayout textInputLayout = this.f5000h;
            if (textInputLayout.getEditText() != null) {
                EditText editText = textInputLayout.getEditText();
                Context context = this.f4999g;
                boolean zG = u3.f.G(context);
                LinearLayout linearLayout = this.f5001i;
                WeakHashMap weakHashMap = a1.f9068a;
                int iF = j0.f(editText);
                if (zG) {
                    iF = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_default_padding_top);
                if (zG) {
                    dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_top);
                }
                int iE = j0.e(editText);
                if (zG) {
                    iE = context.getResources().getDimensionPixelSize(R.dimen.material_helper_text_font_1_3_padding_horizontal);
                }
                j0.k(linearLayout, iF, dimensionPixelSize, iE, 0);
            }
        }
    }

    public final void c() {
        AnimatorSet animatorSet = this.f5004l;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
    }

    public final void d(ArrayList arrayList, boolean z4, AppCompatTextView appCompatTextView, int i3, int i6, int i7) {
        if (appCompatTextView == null || !z4) {
            return;
        }
        if (i3 == i7 || i3 == i6) {
            boolean z6 = i7 == i3;
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.ALPHA, z6 ? 1.0f : 0.0f);
            int i8 = this.f4996c;
            objectAnimatorOfFloat.setDuration(z6 ? this.f4995b : i8);
            objectAnimatorOfFloat.setInterpolator(z6 ? this.f4998e : this.f);
            if (i3 == i7 && i6 != 0) {
                objectAnimatorOfFloat.setStartDelay(i8);
            }
            arrayList.add(objectAnimatorOfFloat);
            if (i7 != i3 || i6 == 0) {
                return;
            }
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(appCompatTextView, (Property<AppCompatTextView, Float>) View.TRANSLATION_Y, -this.m, 0.0f);
            objectAnimatorOfFloat2.setDuration(this.f4994a);
            objectAnimatorOfFloat2.setInterpolator(this.f4997d);
            objectAnimatorOfFloat2.setStartDelay(i8);
            arrayList.add(objectAnimatorOfFloat2);
        }
    }

    public final TextView e(int i3) {
        if (i3 == 1) {
            return this.f5009r;
        }
        if (i3 != 2) {
            return null;
        }
        return this.f5016y;
    }

    public final void f() {
        this.f5007p = null;
        c();
        if (this.f5005n == 1) {
            if (!this.f5015x || TextUtils.isEmpty(this.f5014w)) {
                this.f5006o = 0;
            } else {
                this.f5006o = 2;
            }
        }
        i(this.f5005n, this.f5006o, h(this.f5009r, ""));
    }

    public final void g(AppCompatTextView appCompatTextView, int i3) {
        FrameLayout frameLayout;
        LinearLayout linearLayout = this.f5001i;
        if (linearLayout == null) {
            return;
        }
        if ((i3 == 0 || i3 == 1) && (frameLayout = this.f5003k) != null) {
            frameLayout.removeView(appCompatTextView);
        } else {
            linearLayout.removeView(appCompatTextView);
        }
        int i6 = this.f5002j - 1;
        this.f5002j = i6;
        LinearLayout linearLayout2 = this.f5001i;
        if (i6 == 0) {
            linearLayout2.setVisibility(8);
        }
    }

    public final boolean h(AppCompatTextView appCompatTextView, CharSequence charSequence) {
        WeakHashMap weakHashMap = a1.f9068a;
        TextInputLayout textInputLayout = this.f5000h;
        if (l0.c(textInputLayout) && textInputLayout.isEnabled()) {
            return (this.f5006o == this.f5005n && appCompatTextView != null && TextUtils.equals(appCompatTextView.getText(), charSequence)) ? false : true;
        }
        return false;
    }

    public final void i(int i3, int i6, boolean z4) {
        TextView textViewE;
        TextView textViewE2;
        if (i3 == i6) {
            return;
        }
        if (z4) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f5004l = animatorSet;
            ArrayList arrayList = new ArrayList();
            d(arrayList, this.f5015x, this.f5016y, 2, i3, i6);
            d(arrayList, this.f5008q, this.f5009r, 1, i3, i6);
            no.nordicsemi.android.support.v18.scanner.b.Q(animatorSet, arrayList);
            animatorSet.addListener(new p(this, i6, e(i3), i3, e(i6)));
            animatorSet.start();
        } else if (i3 != i6) {
            if (i6 != 0 && (textViewE2 = e(i6)) != null) {
                textViewE2.setVisibility(0);
                textViewE2.setAlpha(1.0f);
            }
            if (i3 != 0 && (textViewE = e(i3)) != null) {
                textViewE.setVisibility(4);
                if (i3 == 1) {
                    textViewE.setText((CharSequence) null);
                }
            }
            this.f5005n = i6;
        }
        TextInputLayout textInputLayout = this.f5000h;
        textInputLayout.q();
        textInputLayout.t(z4, false);
        textInputLayout.w();
    }
}
