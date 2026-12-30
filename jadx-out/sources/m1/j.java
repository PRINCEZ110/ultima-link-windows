package m1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class j extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Object f8984a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8985b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8986c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f8987d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f8988e;
    public final /* synthetic */ ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ k f8989g;

    public j(k kVar, Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
        this.f8989g = kVar;
        this.f8984a = obj;
        this.f8985b = arrayList;
        this.f8986c = obj2;
        this.f8987d = arrayList2;
        this.f8988e = obj3;
        this.f = arrayList3;
    }

    @Override // m1.o, m1.m
    public final void a() {
        k kVar = this.f8989g;
        Object obj = this.f8984a;
        if (obj != null) {
            kVar.s(obj, this.f8985b, null);
        }
        Object obj2 = this.f8986c;
        if (obj2 != null) {
            kVar.s(obj2, this.f8987d, null);
        }
        Object obj3 = this.f8988e;
        if (obj3 != null) {
            kVar.s(obj3, this.f, null);
        }
    }

    @Override // m1.m
    public final void e(n nVar) {
        nVar.v(this);
    }
}
