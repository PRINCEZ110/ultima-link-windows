package com.google.android.material.datepicker;

import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import n0.a1;
import n0.k2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements View.OnFocusChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4303b;

    public /* synthetic */ j(int i3, Object obj) {
        this.f4302a = i3;
        this.f4303b = obj;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z4) {
        switch (this.f4302a) {
            case 0:
                for (EditText editText : (EditText[]) this.f4303b) {
                    if (editText.hasFocus()) {
                    }
                    break;
                }
                k2 k2VarH = a1.h(view);
                if (k2VarH != null) {
                    k2VarH.f9108a.K();
                } else {
                    InputMethodManager inputMethodManager = (InputMethodManager) c0.d.b(view.getContext(), InputMethodManager.class);
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
                    }
                }
                break;
            case 1:
                com.google.android.material.textfield.d dVar = (com.google.android.material.textfield.d) this.f4303b;
                dVar.s(dVar.t());
                break;
            default:
                com.google.android.material.textfield.j jVar = (com.google.android.material.textfield.j) this.f4303b;
                jVar.f4952l = z4;
                jVar.p();
                if (!z4) {
                    jVar.s(false);
                    jVar.m = false;
                }
                break;
        }
    }
}
