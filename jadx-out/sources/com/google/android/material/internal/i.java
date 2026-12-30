package com.google.android.material.internal;

import android.view.SubMenu;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j.k {
    @Override // j.k, android.view.Menu
    public final SubMenu addSubMenu(int i3, int i6, int i7, CharSequence charSequence) {
        j.m mVarA = a(i3, i6, i7, charSequence);
        u uVar = new u(this.f8761a, this, mVarA);
        mVarA.f8798o = uVar;
        uVar.setHeaderTitle(mVarA.f8790e);
        return uVar;
    }
}
