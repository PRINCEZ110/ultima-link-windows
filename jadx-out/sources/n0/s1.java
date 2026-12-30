package n0;

import android.os.Build;
import android.view.animation.DecelerateInterpolator;

/* JADX INFO: loaded from: classes.dex */
public final class s1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public r1 f9136a;

    public s1(int i3, DecelerateInterpolator decelerateInterpolator, long j2) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.f9136a = new q1(o1.b(i3, decelerateInterpolator, j2));
        } else {
            this.f9136a = new n1(i3, decelerateInterpolator, j2);
        }
    }
}
