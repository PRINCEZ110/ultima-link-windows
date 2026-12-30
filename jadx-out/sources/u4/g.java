package u4;

import android.animation.ObjectAnimator;
import androidx.appcompat.widget.k3;
import com.yscoco.lib.util.LicenseUtil;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p.j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f10548l = {0, 1350, 2700, 4050};
    public static final int[] m = {667, 2017, 3367, 4717};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f10549n = {LicenseUtil.VALIDATE_LINE, 2350, 3700, 5050};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final k3 f10550o = new k3(Float.class, "animationFraction", 12);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final k3 f10551p = new k3(Float.class, "completeEndFraction", 13);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f10552d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f10553e;
    public final a1.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h f10554g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f10556i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10557j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f10558k;

    public g(h hVar) {
        super(1);
        this.f10555h = 0;
        this.f10558k = null;
        this.f10554g = hVar;
        this.f = new a1.a();
    }

    @Override // p.j
    public final void a() {
        ObjectAnimator objectAnimator = this.f10552d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p.j
    public final void l() {
        this.f10555h = 0;
        ((int[]) this.f9784c)[0] = u3.f.g(this.f10554g.f10540c[0], ((n) this.f9782a).f10578j);
        this.f10557j = 0.0f;
    }

    @Override // p.j
    public final void m(c cVar) {
        this.f10558k = cVar;
    }

    @Override // p.j
    public final void n() {
        ObjectAnimator objectAnimator = this.f10553e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        if (((n) this.f9782a).isVisible()) {
            this.f10553e.start();
        } else {
            a();
        }
    }

    @Override // p.j
    public final void p() {
        if (this.f10552d == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, f10550o, 0.0f, 1.0f);
            this.f10552d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(5400L);
            this.f10552d.setInterpolator(null);
            this.f10552d.setRepeatCount(-1);
            this.f10552d.addListener(new f(this, 0));
        }
        if (this.f10553e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, f10551p, 0.0f, 1.0f);
            this.f10553e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(333L);
            this.f10553e.setInterpolator(this.f);
            this.f10553e.addListener(new f(this, 1));
        }
        this.f10555h = 0;
        ((int[]) this.f9784c)[0] = u3.f.g(this.f10554g.f10540c[0], ((n) this.f9782a).f10578j);
        this.f10557j = 0.0f;
        this.f10552d.start();
    }

    @Override // p.j
    public final void r() {
        this.f10558k = null;
    }
}
