package com.google.android.material.textfield;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class f extends y4.i {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final RectF f4942s;

    public f(y4.p pVar, RectF rectF) {
        super(pVar);
        this.f4942s = rectF;
    }

    @Override // y4.i, android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        g gVar = new g(this);
        gVar.f4944x = this;
        gVar.invalidateSelf();
        return gVar;
    }

    public f(f fVar) {
        super(fVar);
        this.f4942s = fVar.f4942s;
    }
}
