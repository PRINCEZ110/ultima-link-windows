package t1;

import com.airbnb.lottie.w;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class r implements u1.a, d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final w f10311a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u1.e f10312b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public y1.k f10313c;

    public r(w wVar, z1.b bVar, y1.j jVar) {
        this.f10311a = wVar;
        u1.e eVarA = jVar.f10868a.a();
        this.f10312b = eVarA;
        bVar.d(eVarA);
        eVarA.a(this);
    }

    public static int d(int i3, int i6) {
        int i7 = i3 / i6;
        if ((i3 ^ i6) < 0 && i7 * i6 != i3) {
            i7--;
        }
        return i3 - (i7 * i6);
    }

    @Override // u1.a
    public final void b() {
        this.f10311a.invalidateSelf();
    }

    @Override // t1.d
    public final void c(List list, List list2) {
    }
}
