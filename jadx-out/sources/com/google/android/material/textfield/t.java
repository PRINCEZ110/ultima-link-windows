package com.google.android.material.textfield;

import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.EditText;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class t extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5021e;
    public EditText f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f5022g;

    public t(n nVar, int i3) {
        super(nVar);
        this.f5021e = R.drawable.design_password_eye;
        this.f5022g = new a(2, this);
        if (i3 != 0) {
            this.f5021e = i3;
        }
    }

    @Override // com.google.android.material.textfield.o
    public final void b() {
        p();
    }

    @Override // com.google.android.material.textfield.o
    public final int c() {
        return R.string.password_toggle_content_description;
    }

    @Override // com.google.android.material.textfield.o
    public final int d() {
        return this.f5021e;
    }

    @Override // com.google.android.material.textfield.o
    public final View.OnClickListener f() {
        return this.f5022g;
    }

    @Override // com.google.android.material.textfield.o
    public final boolean j() {
        return true;
    }

    @Override // com.google.android.material.textfield.o
    public final boolean k() {
        EditText editText = this.f;
        return !(editText != null && (editText.getTransformationMethod() instanceof PasswordTransformationMethod));
    }

    @Override // com.google.android.material.textfield.o
    public final void l(EditText editText) {
        this.f = editText;
        p();
    }

    @Override // com.google.android.material.textfield.o
    public final void q() {
        EditText editText = this.f;
        if (editText != null) {
            if (editText.getInputType() == 16 || editText.getInputType() == 128 || editText.getInputType() == 144 || editText.getInputType() == 224) {
                this.f.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
    }

    @Override // com.google.android.material.textfield.o
    public final void r() {
        EditText editText = this.f;
        if (editText != null) {
            editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
        }
    }
}
