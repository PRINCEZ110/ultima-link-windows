package androidx.room;

import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class j extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final k f2380b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final WeakReference f2381c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(k kVar, v vVar) {
        super(vVar.f2375a);
        s5.d.e(vVar, "delegate");
        this.f2380b = kVar;
        this.f2381c = new WeakReference(vVar);
    }

    @Override // androidx.room.h
    public final void a(Set set) {
        i iVar;
        boolean z4;
        s5.d.e(set, "tables");
        h hVar = (h) this.f2381c.get();
        if (hVar != null) {
            hVar.a(set);
            return;
        }
        k kVar = this.f2380b;
        synchronized (kVar.f2392k) {
            iVar = (i) kVar.f2392k.b(this);
        }
        if (iVar != null) {
            g gVar = kVar.f2390i;
            int[] iArr = iVar.f2377b;
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length);
            gVar.getClass();
            s5.d.e(iArrCopyOf, "tableIds");
            synchronized (gVar) {
                z4 = false;
                for (int i3 : iArrCopyOf) {
                    long[] jArr = (long[]) gVar.f2372c;
                    long j2 = jArr[i3];
                    jArr[i3] = j2 - 1;
                    if (j2 == 1) {
                        z4 = true;
                        gVar.f2371b = true;
                    }
                }
            }
            if (z4) {
                p pVar = kVar.f2383a;
                if (pVar.isOpenInternal()) {
                    kVar.d(((androidx.sqlite.db.framework.f) pVar.getOpenHelper()).b());
                }
            }
        }
    }
}
