package k0;

import a0.u;
import java.util.ArrayList;
import p.k;

/* JADX INFO: loaded from: classes.dex */
public final class d implements m0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8866a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8867b;

    public /* synthetic */ d(int i3, Object obj) {
        this.f8866a = i3;
        this.f8867b = obj;
    }

    @Override // m0.a
    public final void accept(Object obj) {
        switch (this.f8866a) {
            case 0:
                e eVar = (e) obj;
                if (eVar == null) {
                    eVar = new e(-3);
                }
                ((u) this.f8867b).x(eVar);
                return;
            default:
                e eVar2 = (e) obj;
                synchronized (f.f8872c) {
                    try {
                        k kVar = f.f8873d;
                        ArrayList arrayList = (ArrayList) kVar.getOrDefault((String) this.f8867b, null);
                        if (arrayList == null) {
                            return;
                        }
                        kVar.remove((String) this.f8867b);
                        for (int i3 = 0; i3 < arrayList.size(); i3++) {
                            ((m0.a) arrayList.get(i3)).accept(eVar2);
                        }
                        return;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
        }
    }
}
