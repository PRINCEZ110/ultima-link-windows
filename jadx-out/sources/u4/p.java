package u4;

import android.animation.ObjectAnimator;
import androidx.appcompat.widget.k3;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class p extends p.j {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final k3 f10585j = new k3(Float.class, "animationFraction", 15);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f10586d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a1.a f10587e;
    public final s f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f10588g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f10589h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10590i;

    public p(s sVar) {
        super(3);
        this.f10588g = 1;
        this.f = sVar;
        this.f10587e = new a1.a();
    }

    @Override // p.j
    public final void a() {
        ObjectAnimator objectAnimator = this.f10586d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p.j
    public final void l() {
        this.f10589h = true;
        this.f10588g = 1;
        Arrays.fill((int[]) this.f9784c, u3.f.g(this.f.f10540c[0], ((n) this.f9782a).f10578j));
    }

    @Override // p.j
    public final void p() {
        if (this.f10586d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f10585j, 0.0f, 1.0f);
            this.f10586d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(333L);
            this.f10586d.setInterpolator(null);
            this.f10586d.setRepeatCount(-1);
            this.f10586d.addListener(new androidx.appcompat.widget.c(9, this));
        }
        this.f10589h = true;
        this.f10588g = 1;
        Arrays.fill((int[]) this.f9784c, u3.f.g(this.f.f10540c[0], ((n) this.f9782a).f10578j));
        this.f10586d.start();
    }

    @Override // p.j
    public final void n() {
    }

    @Override // p.j
    public final void r() {
    }

    @Override // p.j
    public final void m(c cVar) {
    }
}
