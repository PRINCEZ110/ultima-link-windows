package com.google.android.material.textfield;

import android.content.Context;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f4984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final n f4985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f4986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final CheckableImageButton f4987d;

    public o(n nVar) {
        this.f4984a = nVar.f4964a;
        this.f4985b = nVar;
        this.f4986c = nVar.getContext();
        this.f4987d = nVar.f4969g;
    }

    public int c() {
        return 0;
    }

    public int d() {
        return 0;
    }

    public View.OnFocusChangeListener e() {
        return null;
    }

    public View.OnClickListener f() {
        return null;
    }

    public View.OnFocusChangeListener g() {
        return null;
    }

    public o0.d h() {
        return null;
    }

    public boolean i(int i3) {
        return true;
    }

    public boolean j() {
        return this instanceof j;
    }

    public boolean k() {
        return false;
    }

    public void l(EditText editText) {
    }

    public void o(boolean z4) {
    }

    public final void p() {
        this.f4985b.e(false);
    }

    public void q() {
    }

    public void r() {
    }

    public void a() {
    }

    public void b() {
    }

    public void m(o0.h hVar) {
    }

    public void n(AccessibilityEvent accessibilityEvent) {
    }
}
