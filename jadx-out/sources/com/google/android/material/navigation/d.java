package com.google.android.material.navigation;

import a3.n;
import android.content.Context;
import android.view.SubMenu;
import j.m;

/* JADX INFO: loaded from: classes.dex */
public final class d extends j.k {
    public final int A;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Class f4646z;

    public d(Context context, Class cls, int i3) {
        super(context);
        this.f4646z = cls;
        this.A = i3;
    }

    @Override // j.k
    public final m a(int i3, int i6, int i7, CharSequence charSequence) {
        int size = this.f.size() + 1;
        int i8 = this.A;
        if (size <= i8) {
            y();
            m mVarA = super.a(i3, i6, i7, charSequence);
            mVarA.f(true);
            x();
            return mVarA;
        }
        String simpleName = this.f4646z.getSimpleName();
        StringBuilder sb = new StringBuilder("Maximum number of items supported by ");
        sb.append(simpleName);
        sb.append(" is ");
        sb.append(i8);
        sb.append(". Limit can be checked with ");
        throw new IllegalArgumentException(n.m(sb, simpleName, "#getMaxItemCount()"));
    }

    @Override // j.k, android.view.Menu
    public final SubMenu addSubMenu(int i3, int i6, int i7, CharSequence charSequence) {
        throw new UnsupportedOperationException(this.f4646z.getSimpleName().concat(" does not support submenus"));
    }
}
