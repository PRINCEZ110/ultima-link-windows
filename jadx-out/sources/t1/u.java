package t1;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class u implements d, u1.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f10324a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10325b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ShapeTrimPath$Type f10326c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final u1.i f10327d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final u1.i f10328e;
    public final u1.i f;

    public u(z1.b bVar, y1.i iVar) {
        this.f10324a = iVar.f10866d;
        this.f10326c = (ShapeTrimPath$Type) iVar.f10864b;
        u1.e eVarA = iVar.f10865c.a();
        this.f10327d = (u1.i) eVarA;
        u1.e eVarA2 = ((x1.b) iVar.f10867e).a();
        this.f10328e = (u1.i) eVarA2;
        u1.e eVarA3 = ((x1.b) iVar.f).a();
        this.f = (u1.i) eVarA3;
        bVar.d(eVarA);
        bVar.d(eVarA2);
        bVar.d(eVarA3);
        eVarA.a(this);
        eVarA2.a(this);
        eVarA3.a(this);
    }

    @Override // u1.a
    public final void b() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f10325b;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((u1.a) arrayList.get(i3)).b();
            i3++;
        }
    }

    public final void d(u1.a aVar) {
        this.f10325b.add(aVar);
    }

    @Override // t1.d
    public final void c(List list, List list2) {
    }
}
