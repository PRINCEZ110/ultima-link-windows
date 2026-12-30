package com.google.android.material.textfield;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4946e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final TimeInterpolator f4947g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AutoCompleteTextView f4948h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final a f4949i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.material.datepicker.j f4950j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final com.google.android.material.search.a f4951k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4952l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4953n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f4954o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AccessibilityManager f4955p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public ValueAnimator f4956q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public ValueAnimator f4957r;

    public j(n nVar) {
        super(nVar);
        this.f4949i = new a(1, this);
        this.f4950j = new com.google.android.material.datepicker.j(2, this);
        this.f4951k = new com.google.android.material.search.a(1, this);
        this.f4954o = Long.MAX_VALUE;
        this.f = no.nordicsemi.android.support.v18.scanner.b.f0(nVar.getContext(), R.attr.motionDurationShort3, 67);
        this.f4946e = no.nordicsemi.android.support.v18.scanner.b.f0(nVar.getContext(), R.attr.motionDurationShort3, 50);
        this.f4947g = no.nordicsemi.android.support.v18.scanner.b.g0(nVar.getContext(), R.attr.motionEasingLinearInterpolator, a4.a.f172a);
    }

    @Override // com.google.android.material.textfield.o
    public final void a() {
        if (this.f4955p.isTouchExplorationEnabled() && this.f4948h.getInputType() != 0 && !this.f4987d.hasFocus()) {
            this.f4948h.dismissDropDown();
        }
        this.f4948h.post(new a0.a(9, this));
    }

    @Override // com.google.android.material.textfield.o
    public final int c() {
        return R.string.exposed_dropdown_menu_content_description;
    }

    @Override // com.google.android.material.textfield.o
    public final int d() {
        return R.drawable.mtrl_dropdown_arrow;
    }

    @Override // com.google.android.material.textfield.o
    public final View.OnFocusChangeListener e() {
        return this.f4950j;
    }

    @Override // com.google.android.material.textfield.o
    public final View.OnClickListener f() {
        return this.f4949i;
    }

    @Override // com.google.android.material.textfield.o
    public final o0.d h() {
        return this.f4951k;
    }

    @Override // com.google.android.material.textfield.o
    public final boolean i(int i3) {
        return i3 != 0;
    }

    @Override // com.google.android.material.textfield.o
    public final boolean k() {
        return this.f4953n;
    }

    @Override // com.google.android.material.textfield.o
    public final void l(EditText editText) {
        if (!(editText instanceof AutoCompleteTextView)) {
            throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
        }
        AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) editText;
        this.f4948h = autoCompleteTextView;
        autoCompleteTextView.setOnTouchListener(new com.google.android.material.search.g(1, this));
        this.f4948h.setOnDismissListener(new AutoCompleteTextView.OnDismissListener() { // from class: com.google.android.material.textfield.i
            @Override // android.widget.AutoCompleteTextView.OnDismissListener
            public final void onDismiss() {
                j jVar = this.f4945a;
                jVar.m = true;
                jVar.f4954o = System.currentTimeMillis();
                jVar.s(false);
            }
        });
        this.f4948h.setThreshold(0);
        TextInputLayout textInputLayout = this.f4984a;
        textInputLayout.setErrorIconDrawable((Drawable) null);
        if (editText.getInputType() == 0 && this.f4955p.isTouchExplorationEnabled()) {
            WeakHashMap weakHashMap = a1.f9068a;
            i0.s(this.f4987d, 2);
        }
        textInputLayout.setEndIconVisible(true);
    }

    @Override // com.google.android.material.textfield.o
    public final void m(o0.h hVar) {
        if (this.f4948h.getInputType() == 0) {
            hVar.h(Spinner.class.getName());
        }
        if (hVar.f()) {
            hVar.l(null);
        }
    }

    @Override // com.google.android.material.textfield.o
    public final void n(AccessibilityEvent accessibilityEvent) {
        if (this.f4955p.isEnabled() && this.f4948h.getInputType() == 0) {
            boolean z4 = accessibilityEvent.getEventType() == 32768 && this.f4953n && !this.f4948h.isPopupShowing();
            if (accessibilityEvent.getEventType() == 1 || z4) {
                t();
                this.m = true;
                this.f4954o = System.currentTimeMillis();
            }
        }
    }

    @Override // com.google.android.material.textfield.o
    public final void q() {
        int i3 = 2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        TimeInterpolator timeInterpolator = this.f4947g;
        valueAnimatorOfFloat.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat.setDuration(this.f);
        valueAnimatorOfFloat.addUpdateListener(new com.google.android.material.search.k(i3, this));
        this.f4957r = valueAnimatorOfFloat;
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat2.setInterpolator(timeInterpolator);
        valueAnimatorOfFloat2.setDuration(this.f4946e);
        valueAnimatorOfFloat2.addUpdateListener(new com.google.android.material.search.k(i3, this));
        this.f4956q = valueAnimatorOfFloat2;
        valueAnimatorOfFloat2.addListener(new androidx.appcompat.widget.c(3, this));
        this.f4955p = (AccessibilityManager) this.f4986c.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.o
    public final void r() {
        AutoCompleteTextView autoCompleteTextView = this.f4948h;
        if (autoCompleteTextView != null) {
            autoCompleteTextView.setOnTouchListener(null);
            this.f4948h.setOnDismissListener(null);
        }
    }

    public final void s(boolean z4) {
        if (this.f4953n != z4) {
            this.f4953n = z4;
            this.f4957r.cancel();
            this.f4956q.start();
        }
    }

    public final void t() {
        if (this.f4948h == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f4954o;
        if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
            this.m = false;
        }
        if (this.m) {
            this.m = false;
            return;
        }
        s(!this.f4953n);
        if (!this.f4953n) {
            this.f4948h.dismissDropDown();
        } else {
            this.f4948h.requestFocus();
            this.f4948h.showDropDown();
        }
    }
}
