package u;

import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class i extends d {

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public d[] f10465g0 = new d[4];

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public int f10466h0 = 0;

    public final void C(d dVar) {
        if (dVar == this || dVar == null) {
            return;
        }
        int i3 = this.f10466h0 + 1;
        d[] dVarArr = this.f10465g0;
        if (i3 > dVarArr.length) {
            this.f10465g0 = (d[]) Arrays.copyOf(dVarArr, dVarArr.length * 2);
        }
        d[] dVarArr2 = this.f10465g0;
        int i6 = this.f10466h0;
        dVarArr2[i6] = dVar;
        this.f10466h0 = i6 + 1;
    }

    @Override // u.d
    public void f(d dVar, HashMap map) {
        super.f(dVar, map);
        i iVar = (i) dVar;
        this.f10466h0 = 0;
        int i3 = iVar.f10466h0;
        for (int i6 = 0; i6 < i3; i6++) {
            C((d) map.get(iVar.f10465g0[i6]));
        }
    }

    public void D() {
    }
}
