package com.google.android.material.textfield;

import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class d extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4934e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f4935g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final TimeInterpolator f4936h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public EditText f4937i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final a f4938j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.material.datepicker.j f4939k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public AnimatorSet f4940l;
    public ValueAnimator m;

    public d(n nVar) {
        super(nVar);
        this.f4938j = new a(0, this);
        this.f4939k = new com.google.android.material.datepicker.j(1, this);
        this.f4934e = no.nordicsemi.android.support.v18.scanner.b.f0(nVar.getContext(), R.attr.motionDurationShort3, 100);
        this.f = no.nordicsemi.android.support.v18.scanner.b.f0(nVar.getContext(), R.attr.motionDurationShort3, 150);
        this.f4935g = no.nordicsemi.android.support.v18.scanner.b.g0(nVar.getContext(), R.attr.motionEasingLinearInterpolator, a4.a.f172a);
        this.f4936h = no.nordicsemi.android.support.v18.scanner.b.g0(nVar.getContext(), R.attr.motionEasingEmphasizedInterpolator, a4.a.f175d);
    }

    @Override // com.google.android.material.textfield.o
    public final void a() {
        if (this.f4985b.f4977p != null) {
            return;
        }
        s(t());
    }

    @Override // com.google.android.material.textfield.o
    public final int c() {
        return R.string.clear_text_end_icon_content_description;
    }

    @Override // com.google.android.material.textfield.o
    public final int d() {
        return R.drawable.mtrl_ic_cancel;
    }

    @Override // com.google.android.material.textfield.o
    public final View.OnFocusChangeListener e() {
        return this.f4939k;
    }

    @Override // com.google.android.material.textfield.o
    public final View.OnClickListener f() {
        return this.f4938j;
    }

    @Override // com.google.android.material.textfield.o
    public final View.OnFocusChangeListener g() {
        return this.f4939k;
    }

    @Override // com.google.android.material.textfield.o
    public final void l(EditText editText) {
        this.f4937i = editText;
        this.f4984a.setEndIconVisible(t());
    }

    @Override // com.google.android.material.textfield.o
    public final void o(boolean z4) {
        if (this.f4985b.f4977p == null) {
            return;
        }
        s(z4);
    }

    @Override // com.google.android.material.textfield.o
    public final void q() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.8f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(this.f4936h);
        valueAnimatorOfFloat.setDuration(this.f);
        final int i3 = 1;
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.google.android.material.textfield.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f4931b;

            {
                this.f4931b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i3) {
                    case 0:
                        d dVar = this.f4931b;
                        dVar.getClass();
                        dVar.f4987d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f4931b;
                        dVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f4987d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f4935g;
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        int i6 = this.f4934e;
        valueAnimatorOfFloat2.setDuration(i6);
        final int i7 = 0;
        valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.google.android.material.textfield.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f4931b;

            {
                this.f4931b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        d dVar = this.f4931b;
                        dVar.getClass();
                        dVar.f4987d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f4931b;
                        dVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f4987d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        AnimatorSet animatorSet = new AnimatorSet();
        this.f4940l = animatorSet;
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        this.f4940l.addListener(new c(this, i7));
        ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat3.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat3.setDuration(i6);
        valueAnimatorOfFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.google.android.material.textfield.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ d f4931b;

            {
                this.f4931b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                switch (i7) {
                    case 0:
                        d dVar = this.f4931b;
                        dVar.getClass();
                        dVar.f4987d.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
                        break;
                    default:
                        d dVar2 = this.f4931b;
                        dVar2.getClass();
                        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        CheckableImageButton checkableImageButton = dVar2.f4987d;
                        checkableImageButton.setScaleX(fFloatValue);
                        checkableImageButton.setScaleY(fFloatValue);
                        break;
                }
            }
        });
        this.m = valueAnimatorOfFloat3;
        valueAnimatorOfFloat3.addListener(new c(this, i3));
    }

    @Override // com.google.android.material.textfield.o
    public final void r() {
        EditText editText = this.f4937i;
        if (editText != null) {
            editText.post(new a0.a(8, this));
        }
    }

    public final void s(boolean z4) {
        boolean z6 = this.f4985b.c() == z4;
        if (z4 && !this.f4940l.isRunning()) {
            this.m.cancel();
            this.f4940l.start();
            if (z6) {
                this.f4940l.end();
                return;
            }
            return;
        }
        if (z4) {
            return;
        }
        this.f4940l.cancel();
        this.m.start();
        if (z6) {
            this.m.end();
        }
    }

    public final boolean t() {
        EditText editText = this.f4937i;
        if (editText != null) {
            return (editText.hasFocus() || this.f4987d.hasFocus()) && this.f4937i.getText().length() > 0;
        }
        return false;
    }
}
