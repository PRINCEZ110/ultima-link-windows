package com.google.android.material.textfield;

import android.text.Editable;
import com.google.android.material.internal.c0;

/* JADX INFO: loaded from: classes.dex */
public final class k extends c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n f4958a;

    public k(n nVar) {
        this.f4958a = nVar;
    }

    @Override // com.google.android.material.internal.c0, android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        this.f4958a.b().a();
    }

    @Override // com.google.android.material.internal.c0, android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        this.f4958a.b().b();
    }
}
