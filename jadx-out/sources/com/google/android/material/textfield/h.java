package com.google.android.material.textfield;

import android.graphics.RectF;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public abstract class h extends y4.j {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final /* synthetic */ int f4943y = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public f f4944x;

    @Override // y4.j, android.graphics.drawable.Drawable
    public final Drawable mutate() {
        this.f4944x = new f(this.f4944x);
        return this;
    }

    public final void w(float f, float f3, float f7, float f8) {
        RectF rectF = this.f4944x.f4942s;
        if (f == rectF.left && f3 == rectF.top && f7 == rectF.right && f8 == rectF.bottom) {
            return;
        }
        rectF.set(f, f3, f7, f8);
        invalidateSelf();
    }
}
