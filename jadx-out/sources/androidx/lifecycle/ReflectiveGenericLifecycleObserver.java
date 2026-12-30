package androidx.lifecycle;

import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
class ReflectiveGenericLifecycleObserver implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final b f1897b;

    public ReflectiveGenericLifecycleObserver(q qVar) {
        this.f1896a = qVar;
        d dVar = d.f1907c;
        Class<?> cls = qVar.getClass();
        b bVar = (b) dVar.f1908a.get(cls);
        this.f1897b = bVar == null ? dVar.a(cls, null) : bVar;
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        HashMap map = this.f1897b.f1903a;
        List list = (List) map.get(lifecycle$Event);
        Object obj = this.f1896a;
        b.a(list, rVar, lifecycle$Event, obj);
        b.a((List) map.get(Lifecycle$Event.ON_ANY), rVar, lifecycle$Event, obj);
    }
}
