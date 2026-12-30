package androidx.recyclerview.widget;

import android.animation.ValueAnimator;

/* JADX INFO: loaded from: classes.dex */
public final class w implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2306a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2307b;

    public /* synthetic */ w(int i3, Object obj) {
        this.f2306a = i3;
        this.f2307b = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f2306a;
        Object obj = this.f2307b;
        switch (i3) {
            case 0:
                z zVar = (z) obj;
                ValueAnimator valueAnimator = zVar.f2342z;
                int i6 = zVar.A;
                if (i6 == 1) {
                    valueAnimator.cancel();
                } else if (i6 != 2) {
                }
                zVar.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500);
                valueAnimator.start();
                break;
            default:
                ((StaggeredGridLayoutManager) obj).y0();
                break;
        }
    }
}
