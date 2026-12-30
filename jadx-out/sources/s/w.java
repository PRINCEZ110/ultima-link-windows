package s;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Interpolator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r.e f10069a;

    public w(r.e eVar) {
        this.f10069a = eVar;
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return (float) this.f10069a.a(f);
    }
}
