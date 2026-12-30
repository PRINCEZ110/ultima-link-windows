package com.google.android.gms.maps.model;

import a3.n;
import c3.m;

/* JADX INFO: loaded from: classes.dex */
public final class CustomCap extends Cap {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t4.b f3798d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3799e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCap(t4.b bVar, float f) {
        super(3, bVar, Float.valueOf(f));
        m.e(bVar, "bitmapDescriptor must not be null");
        if (f <= 0.0f) {
            throw new IllegalArgumentException("refWidth must be positive");
        }
        this.f3798d = bVar;
        this.f3799e = f;
    }

    @Override // com.google.android.gms.maps.model.Cap
    public final String toString() {
        StringBuilder sbR = n.r("[CustomCap: bitmapDescriptor=", String.valueOf(this.f3798d), " refWidth=");
        sbR.append(this.f3799e);
        sbR.append("]");
        return sbR.toString();
    }
}
