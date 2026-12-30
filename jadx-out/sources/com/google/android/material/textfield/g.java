package com.google.android.material.textfield;

import android.graphics.Canvas;
import android.graphics.Region;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {
    @Override // y4.j
    public final void f(Canvas canvas) {
        if (this.f4944x.f4942s.isEmpty()) {
            super.f(canvas);
            return;
        }
        canvas.save();
        if (Build.VERSION.SDK_INT >= 26) {
            canvas.clipOutRect(this.f4944x.f4942s);
        } else {
            canvas.clipRect(this.f4944x.f4942s, Region.Op.DIFFERENCE);
        }
        super.f(canvas);
        canvas.restore();
    }
}
