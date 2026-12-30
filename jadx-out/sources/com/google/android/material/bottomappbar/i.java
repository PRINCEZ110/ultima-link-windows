package com.google.android.material.bottomappbar;

import a3.n;
import y4.z;

/* JADX INFO: loaded from: classes.dex */
public final class i extends y4.f implements Cloneable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f4063c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4064d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4065e;
    public float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f4066g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f4067h;

    @Override // y4.f
    public final void l(float f, float f3, float f7, z zVar) {
        float f8;
        float f9;
        float f10 = this.f4065e;
        if (f10 == 0.0f) {
            zVar.d(f, 0.0f);
            return;
        }
        float f11 = ((this.f4064d * 2.0f) + f10) / 2.0f;
        float f12 = f7 * this.f4063c;
        float f13 = f3 + this.f4066g;
        float fA = n.a(1.0f, f7, f11, this.f * f7);
        if (fA / f11 >= 1.0f) {
            zVar.d(f, 0.0f);
            return;
        }
        float f14 = this.f4067h;
        float f15 = f14 * f7;
        boolean z4 = f14 == -1.0f || Math.abs((f14 * 2.0f) - f10) < 0.1f;
        if (z4) {
            f8 = fA;
            f9 = 0.0f;
        } else {
            f9 = 1.75f;
            f8 = 0.0f;
        }
        float f16 = f11 + f12;
        float f17 = f8 + f12;
        float fSqrt = (float) Math.sqrt((f16 * f16) - (f17 * f17));
        float f18 = f13 - fSqrt;
        float f19 = f13 + fSqrt;
        float degrees = (float) Math.toDegrees(Math.atan(fSqrt / f17));
        float f20 = (90.0f - degrees) + f9;
        zVar.d(f18, 0.0f);
        float f21 = f18 - f12;
        float f22 = f18 + f12;
        float f23 = f12 * 2.0f;
        zVar.a(f21, 0.0f, f22, f23, 270.0f, degrees);
        if (z4) {
            zVar.a(f13 - f11, (-f11) - f8, f13 + f11, f11 - f8, 180.0f - f20, (f20 * 2.0f) - 180.0f);
        } else {
            float f24 = this.f4064d;
            float f25 = f15 * 2.0f;
            float f26 = f24 + f25;
            float f27 = f13 - f11;
            zVar.a(f27, -(f15 + f24), f26 + f27, f24 + f15, 180.0f - f20, ((f20 * 2.0f) - 180.0f) / 2.0f);
            float f28 = f13 + f11;
            float f29 = this.f4064d;
            zVar.d(f28 - ((f29 / 2.0f) + f15), f29 + f15);
            float f30 = this.f4064d;
            zVar.a(f28 - (f25 + f30), -(f15 + f30), f28, f30 + f15, 90.0f, f20 - 90.0f);
        }
        zVar.a(f19 - f12, 0.0f, f19 + f12, f23, 270.0f - degrees, degrees);
        zVar.d(f, 0.0f);
    }

    public final void v(float f) {
        if (f < 0.0f) {
            throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
        }
        this.f = f;
    }
}
