package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class x extends g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z f2314a;

    public x(z zVar) {
        this.f2314a = zVar;
    }

    @Override // androidx.recyclerview.widget.g1
    public final void b(RecyclerView recyclerView, int i3, int i6) {
        int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        z zVar = this.f2314a;
        int i7 = zVar.f2319a;
        int iComputeVerticalScrollRange = zVar.f2335s.computeVerticalScrollRange();
        int i8 = zVar.f2334r;
        zVar.f2336t = iComputeVerticalScrollRange - i8 > 0 && i8 >= i7;
        int iComputeHorizontalScrollRange = zVar.f2335s.computeHorizontalScrollRange();
        int i9 = zVar.f2333q;
        boolean z4 = iComputeHorizontalScrollRange - i9 > 0 && i9 >= i7;
        zVar.f2337u = z4;
        boolean z6 = zVar.f2336t;
        if (!z6 && !z4) {
            if (zVar.f2338v != 0) {
                zVar.f(0);
                return;
            }
            return;
        }
        if (z6) {
            float f = i8;
            zVar.f2329l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
            zVar.f2328k = Math.min(i8, (i8 * i8) / iComputeVerticalScrollRange);
        }
        if (zVar.f2337u) {
            float f3 = iComputeHorizontalScrollOffset;
            float f7 = i9;
            zVar.f2331o = (int) ((((f7 / 2.0f) + f3) * f7) / iComputeHorizontalScrollRange);
            zVar.f2330n = Math.min(i9, (i9 * i9) / iComputeHorizontalScrollRange);
        }
        int i10 = zVar.f2338v;
        if (i10 == 0 || i10 == 1) {
            zVar.f(1);
        }
    }
}
