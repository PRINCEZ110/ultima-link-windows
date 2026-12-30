package i;

import android.view.View;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.y3;
import java.util.ArrayList;
import n0.h1;
import n0.i1;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Interpolator f8633c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public i1 f8634d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f8635e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f8632b = -1;
    public final y3 f = new y3(this);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f8631a = new ArrayList();

    public final void a() {
        if (this.f8635e) {
            ArrayList arrayList = this.f8631a;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ((h1) obj).b();
            }
            this.f8635e = false;
        }
    }

    public final void b() {
        View view;
        if (this.f8635e) {
            return;
        }
        ArrayList arrayList = this.f8631a;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            h1 h1Var = (h1) obj;
            long j2 = this.f8632b;
            if (j2 >= 0) {
                h1Var.c(j2);
            }
            Interpolator interpolator = this.f8633c;
            if (interpolator != null && (view = (View) h1Var.f9102a.get()) != null) {
                view.animate().setInterpolator(interpolator);
            }
            if (this.f8634d != null) {
                h1Var.d(this.f);
            }
            View view2 = (View) h1Var.f9102a.get();
            if (view2 != null) {
                view2.animate().start();
            }
        }
        this.f8635e = true;
    }
}
