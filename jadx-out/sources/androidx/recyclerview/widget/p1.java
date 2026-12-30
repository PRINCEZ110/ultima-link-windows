package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2260a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2261b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f2262c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2264e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f2265g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f2266h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2267i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f2268j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f2269k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f2270l;
    public long m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f2271n;

    public final void a(int i3) {
        if ((this.f2263d & i3) != 0) {
            return;
        }
        throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i3) + " but it is " + Integer.toBinaryString(this.f2263d));
    }

    public final int b() {
        return this.f2265g ? this.f2261b - this.f2262c : this.f2264e;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("State{mTargetPosition=");
        sb.append(this.f2260a);
        sb.append(", mData=null, mItemCount=");
        sb.append(this.f2264e);
        sb.append(", mIsMeasuring=");
        sb.append(this.f2267i);
        sb.append(", mPreviousLayoutItemCount=");
        sb.append(this.f2261b);
        sb.append(", mDeletedInvisibleItemCountSincePreviousLayout=");
        sb.append(this.f2262c);
        sb.append(", mStructureChanged=");
        sb.append(this.f);
        sb.append(", mInPreLayout=");
        sb.append(this.f2265g);
        sb.append(", mRunSimpleAnimations=");
        sb.append(this.f2268j);
        sb.append(", mRunPredictiveAnimations=");
        return a3.n.n(sb, this.f2269k, '}');
    }
}
