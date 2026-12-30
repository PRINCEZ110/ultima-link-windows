package androidx.constraintlayout.motion.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f1102a = Float.NaN;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f1103b = Float.NaN;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1104c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1105d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionLayout f1106e;

    public a(MotionLayout motionLayout) {
        this.f1106e = motionLayout;
    }

    public final void a() {
        int i3 = this.f1104c;
        MotionLayout motionLayout = this.f1106e;
        if (i3 != -1 || this.f1105d != -1) {
            if (i3 == -1) {
                motionLayout.y(this.f1105d);
            } else {
                int i6 = this.f1105d;
                if (i6 == -1) {
                    motionLayout.setState(i3, -1, -1);
                } else {
                    motionLayout.w(i3, i6);
                }
            }
            motionLayout.setState(MotionLayout.TransitionState.f1098b);
        }
        if (Float.isNaN(this.f1103b)) {
            if (Float.isNaN(this.f1102a)) {
                return;
            }
            motionLayout.setProgress(this.f1102a);
        } else {
            motionLayout.v(this.f1102a, this.f1103b);
            this.f1102a = Float.NaN;
            this.f1103b = Float.NaN;
            this.f1104c = -1;
            this.f1105d = -1;
        }
    }
}
