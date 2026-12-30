package androidx.emoji2.text;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f1581g;

    public e(f fVar) {
        this.f1581g = fVar;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void O(Throwable th) {
        this.f1581g.f1582a.d(th);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void P(u uVar) {
        f fVar = this.f1581g;
        fVar.f1584c = uVar;
        fVar.f1583b = new a0.u(fVar.f1584c, new y4.f(7), fVar.f1582a.f1596h);
        k kVar = fVar.f1582a;
        kVar.getClass();
        ArrayList arrayList = new ArrayList();
        kVar.f1590a.writeLock().lock();
        try {
            kVar.f1592c = 1;
            arrayList.addAll(kVar.f1591b);
            kVar.f1591b.clear();
            kVar.f1590a.writeLock().unlock();
            kVar.f1593d.post(new a3.m(arrayList, kVar.f1592c, (Throwable) null));
        } catch (Throwable th) {
            kVar.f1590a.writeLock().unlock();
            throw th;
        }
    }
}
