package u4;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import androidx.appcompat.widget.k3;
import com.yscoco.kanha.R;
import com.yscoco.lib.util.LicenseUtil;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p.j {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int[] f10593l = {533, 567, 850, 750};
    public static final int[] m = {1267, LicenseUtil.VALIDATE_LINE, 333, 0};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final k3 f10594n = new k3(Float.class, "animationFraction", 16);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f10595d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f10596e;
    public final Interpolator[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f10597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f10598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f10599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public float f10600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public c f10601k;

    public r(Context context, s sVar) {
        super(2);
        this.f10598h = 0;
        this.f10601k = null;
        this.f10597g = sVar;
        this.f = new Interpolator[]{AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line1_tail_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_head_interpolator), AnimationUtils.loadInterpolator(context, R.anim.linear_indeterminate_line2_tail_interpolator)};
    }

    @Override // p.j
    public final void a() {
        ObjectAnimator objectAnimator = this.f10595d;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }

    @Override // p.j
    public final void l() {
        this.f10598h = 0;
        int iG = u3.f.g(this.f10597g.f10540c[0], ((n) this.f9782a).f10578j);
        int[] iArr = (int[]) this.f9784c;
        iArr[0] = iG;
        iArr[1] = iG;
    }

    @Override // p.j
    public final void m(c cVar) {
        this.f10601k = cVar;
    }

    @Override // p.j
    public final void n() {
        ObjectAnimator objectAnimator = this.f10596e;
        if (objectAnimator == null || objectAnimator.isRunning()) {
            return;
        }
        a();
        if (((n) this.f9782a).isVisible()) {
            this.f10596e.setFloatValues(this.f10600j, 1.0f);
            this.f10596e.setDuration((long) ((1.0f - this.f10600j) * 1800.0f));
            this.f10596e.start();
        }
    }

    @Override // p.j
    public final void p() {
        ObjectAnimator objectAnimator = this.f10595d;
        k3 k3Var = f10594n;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, k3Var, 0.0f, 1.0f);
            this.f10595d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(1800L);
            this.f10595d.setInterpolator(null);
            this.f10595d.setRepeatCount(-1);
            this.f10595d.addListener(new q(this, 0));
        }
        if (this.f10596e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, k3Var, 1.0f);
            this.f10596e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(1800L);
            this.f10596e.setInterpolator(null);
            this.f10596e.addListener(new q(this, 1));
        }
        this.f10598h = 0;
        int iG = u3.f.g(this.f10597g.f10540c[0], ((n) this.f9782a).f10578j);
        int[] iArr = (int[]) this.f9784c;
        iArr[0] = iG;
        iArr[1] = iG;
        this.f10595d.start();
    }

    @Override // p.j
    public final void r() {
        this.f10601k = null;
    }
}
