package com.google.android.material.internal;

import android.animation.TimeInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class w implements TimeInterpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f4551a;

    public w(TimeInterpolator timeInterpolator) {
        this.f4551a = timeInterpolator;
    }

    public static TimeInterpolator a(boolean z4, TimeInterpolator timeInterpolator) {
        return z4 ? timeInterpolator : new w(timeInterpolator);
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return 1.0f - this.f4551a.getInterpolation(f);
    }
}
