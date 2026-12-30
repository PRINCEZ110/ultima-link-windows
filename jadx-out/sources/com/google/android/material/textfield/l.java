package com.google.android.material.textfield;

import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f4959a;

    public l(n nVar) {
        this.f4959a = nVar;
    }

    public final void a(TextInputLayout textInputLayout) {
        n nVar = this.f4959a;
        k kVar = nVar.f4983v;
        if (nVar.f4980s == textInputLayout.getEditText()) {
            return;
        }
        EditText editText = nVar.f4980s;
        if (editText != null) {
            editText.removeTextChangedListener(kVar);
            if (nVar.f4980s.getOnFocusChangeListener() == nVar.b().e()) {
                nVar.f4980s.setOnFocusChangeListener(null);
            }
        }
        EditText editText2 = textInputLayout.getEditText();
        nVar.f4980s = editText2;
        if (editText2 != null) {
            editText2.addTextChangedListener(kVar);
        }
        nVar.b().l(nVar.f4980s);
        nVar.i(nVar.b());
    }
}
