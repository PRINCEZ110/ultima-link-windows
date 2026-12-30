package okhttp3;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final s f9522i = s.a("application/x-www-form-urlencoded");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final List f9523g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f9524h;

    public m(ArrayList arrayList, ArrayList arrayList2) {
        this.f9523g = w5.c.j(arrayList);
        this.f9524h = w5.c.j(arrayList2);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final long j() {
        return x0(null, true);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final s k() {
        return f9522i;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void t0(okio.m mVar) {
        x0(mVar, false);
    }

    public final long x0(okio.m mVar, boolean z4) {
        okio.d dVar = z4 ? new okio.d() : mVar.f9654a;
        List list = this.f9523g;
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (i3 > 0) {
                dVar.R(38);
            }
            String str = (String) list.get(i3);
            dVar.V(0, str.length(), str);
            dVar.R(61);
            String str2 = (String) this.f9524h.get(i3);
            dVar.V(0, str2.length(), str2);
        }
        if (!z4) {
            return 0L;
        }
        long j2 = dVar.f9635b;
        dVar.b();
        return j2;
    }
}
