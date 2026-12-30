package com.google.android.material.textfield;

import com.google.android.material.internal.CheckableImageButton;

/* JADX INFO: loaded from: classes.dex */
public final class e extends o {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4941e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e(n nVar, int i3) {
        super(nVar);
        this.f4941e = i3;
    }

    @Override // com.google.android.material.textfield.o
    public void q() {
        switch (this.f4941e) {
            case 0:
                n nVar = this.f4985b;
                nVar.f4976o = null;
                CheckableImageButton checkableImageButton = nVar.f4969g;
                checkableImageButton.setOnLongClickListener(null);
                u3.f.S(checkableImageButton, null);
                break;
        }
    }
}
