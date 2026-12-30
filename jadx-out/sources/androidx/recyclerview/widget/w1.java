package androidx.recyclerview.widget;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class w1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f2310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f2311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2312e;
    public int[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ StaggeredGridLayoutManager f2313g;

    public w1(StaggeredGridLayoutManager staggeredGridLayoutManager) {
        this.f2313g = staggeredGridLayoutManager;
        a();
    }

    public final void a() {
        this.f2308a = -1;
        this.f2309b = Integer.MIN_VALUE;
        this.f2310c = false;
        this.f2311d = false;
        this.f2312e = false;
        int[] iArr = this.f;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
    }
}
