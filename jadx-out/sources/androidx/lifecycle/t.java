package androidx.lifecycle;

import android.os.Looper;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class t extends m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1951a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public l.a f1952b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Lifecycle$State f1953c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final WeakReference f1954d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1955e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1956g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f1957h;

    public t(r rVar) {
        new AtomicReference();
        this.f1951a = true;
        this.f1952b = new l.a();
        this.f1953c = Lifecycle$State.f1890b;
        this.f1957h = new ArrayList();
        this.f1954d = new WeakReference(rVar);
    }

    @Override // androidx.lifecycle.m
    public final void a(q qVar) {
        p reflectiveGenericLifecycleObserver;
        Object obj;
        r rVar;
        Lifecycle$Event lifecycle$Event;
        s5.d.e(qVar, "observer");
        d("addObserver");
        Lifecycle$State lifecycle$State = this.f1953c;
        Lifecycle$State lifecycle$State2 = Lifecycle$State.f1889a;
        if (lifecycle$State != lifecycle$State2) {
            lifecycle$State2 = Lifecycle$State.f1890b;
        }
        s sVar = new s();
        HashMap map = u.f1958a;
        boolean z4 = qVar instanceof p;
        boolean z6 = qVar instanceof e;
        if (z4 && z6) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((e) qVar, (p) qVar);
        } else if (z6) {
            reflectiveGenericLifecycleObserver = new DefaultLifecycleObserverAdapter((e) qVar, null);
        } else if (z4) {
            reflectiveGenericLifecycleObserver = (p) qVar;
        } else {
            Class<?> cls = qVar.getClass();
            if (u.c(cls) == 2) {
                Object obj2 = u.f1959b.get(cls);
                s5.d.b(obj2);
                List list = (List) obj2;
                if (list.size() == 1) {
                    u.a((Constructor) list.get(0), qVar);
                    throw null;
                }
                int size = list.size();
                h[] hVarArr = new h[size];
                if (size > 0) {
                    u.a((Constructor) list.get(0), qVar);
                    throw null;
                }
                reflectiveGenericLifecycleObserver = new CompositeGeneratedAdaptersObserver(hVarArr);
            } else {
                reflectiveGenericLifecycleObserver = new ReflectiveGenericLifecycleObserver(qVar);
            }
        }
        sVar.f1950b = reflectiveGenericLifecycleObserver;
        sVar.f1949a = lifecycle$State2;
        l.a aVar = this.f1952b;
        l.c cVarA = aVar.a(qVar);
        if (cVarA != null) {
            obj = cVarA.f8899b;
        } else {
            HashMap map2 = aVar.f8894e;
            l.c cVar = new l.c(qVar, sVar);
            aVar.f8908d++;
            l.c cVar2 = aVar.f8906b;
            if (cVar2 == null) {
                aVar.f8905a = cVar;
                aVar.f8906b = cVar;
            } else {
                cVar2.f8900c = cVar;
                cVar.f8901d = cVar2;
                aVar.f8906b = cVar;
            }
            map2.put(qVar, cVar);
            obj = null;
        }
        if (((s) obj) == null && (rVar = (r) this.f1954d.get()) != null) {
            boolean z7 = this.f1955e != 0 || this.f;
            Lifecycle$State lifecycle$StateC = c(qVar);
            this.f1955e++;
            while (sVar.f1949a.compareTo(lifecycle$StateC) < 0 && this.f1952b.f8894e.containsKey(qVar)) {
                Lifecycle$State lifecycle$State3 = sVar.f1949a;
                ArrayList arrayList = this.f1957h;
                arrayList.add(lifecycle$State3);
                k kVar = Lifecycle$Event.Companion;
                Lifecycle$State lifecycle$State4 = sVar.f1949a;
                kVar.getClass();
                s5.d.e(lifecycle$State4, "state");
                int iOrdinal = lifecycle$State4.ordinal();
                if (iOrdinal == 1) {
                    lifecycle$Event = Lifecycle$Event.ON_CREATE;
                } else if (iOrdinal != 2) {
                    lifecycle$Event = iOrdinal != 3 ? null : Lifecycle$Event.ON_RESUME;
                } else {
                    lifecycle$Event = Lifecycle$Event.ON_START;
                }
                if (lifecycle$Event == null) {
                    throw new IllegalStateException("no event up from " + sVar.f1949a);
                }
                sVar.a(rVar, lifecycle$Event);
                arrayList.remove(arrayList.size() - 1);
                lifecycle$StateC = c(qVar);
            }
            if (!z7) {
                h();
            }
            this.f1955e--;
        }
    }

    @Override // androidx.lifecycle.m
    public final void b(q qVar) {
        s5.d.e(qVar, "observer");
        d("removeObserver");
        this.f1952b.b(qVar);
    }

    public final Lifecycle$State c(q qVar) {
        s sVar;
        HashMap map = this.f1952b.f8894e;
        l.c cVar = map.containsKey(qVar) ? ((l.c) map.get(qVar)).f8901d : null;
        Lifecycle$State lifecycle$State = (cVar == null || (sVar = (s) cVar.f8899b) == null) ? null : sVar.f1949a;
        ArrayList arrayList = this.f1957h;
        Lifecycle$State lifecycle$State2 = arrayList.isEmpty() ? null : (Lifecycle$State) arrayList.get(arrayList.size() - 1);
        Lifecycle$State lifecycle$State3 = this.f1953c;
        s5.d.e(lifecycle$State3, "state1");
        if (lifecycle$State == null || lifecycle$State.compareTo(lifecycle$State3) >= 0) {
            lifecycle$State = lifecycle$State3;
        }
        return (lifecycle$State2 == null || lifecycle$State2.compareTo(lifecycle$State) >= 0) ? lifecycle$State : lifecycle$State2;
    }

    public final void d(String str) {
        if (this.f1951a) {
            k.a.x0().f8855g.getClass();
            if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
                throw new IllegalStateException(a3.n.i("Method ", str, " must be called on the main thread").toString());
            }
        }
    }

    public final void e(Lifecycle$Event lifecycle$Event) {
        s5.d.e(lifecycle$Event, "event");
        d("handleLifecycleEvent");
        f(lifecycle$Event.a());
    }

    public final void f(Lifecycle$State lifecycle$State) {
        Lifecycle$State lifecycle$State2 = this.f1953c;
        if (lifecycle$State2 == lifecycle$State) {
            return;
        }
        Lifecycle$State lifecycle$State3 = Lifecycle$State.f1890b;
        Lifecycle$State lifecycle$State4 = Lifecycle$State.f1889a;
        if (lifecycle$State2 == lifecycle$State3 && lifecycle$State == lifecycle$State4) {
            throw new IllegalStateException(("no event down from " + this.f1953c + " in component " + this.f1954d.get()).toString());
        }
        this.f1953c = lifecycle$State;
        if (this.f || this.f1955e != 0) {
            this.f1956g = true;
            return;
        }
        this.f = true;
        h();
        this.f = false;
        if (this.f1953c == lifecycle$State4) {
            this.f1952b = new l.a();
        }
    }

    public final void g() {
        d("setCurrentState");
        f(Lifecycle$State.f1891c);
    }

    public final void h() {
        Lifecycle$Event lifecycle$Event;
        Lifecycle$Event lifecycle$Event2;
        r rVar = (r) this.f1954d.get();
        if (rVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is already garbage collected. It is too late to change lifecycle state.");
        }
        while (true) {
            l.a aVar = this.f1952b;
            if (aVar.f8908d != 0) {
                l.c cVar = aVar.f8905a;
                s5.d.b(cVar);
                Lifecycle$State lifecycle$State = ((s) cVar.f8899b).f1949a;
                l.c cVar2 = this.f1952b.f8906b;
                s5.d.b(cVar2);
                Lifecycle$State lifecycle$State2 = ((s) cVar2.f8899b).f1949a;
                if (lifecycle$State == lifecycle$State2 && this.f1953c == lifecycle$State2) {
                    break;
                }
                this.f1956g = false;
                Lifecycle$State lifecycle$State3 = this.f1953c;
                l.c cVar3 = this.f1952b.f8905a;
                s5.d.b(cVar3);
                int iCompareTo = lifecycle$State3.compareTo(((s) cVar3.f8899b).f1949a);
                ArrayList arrayList = this.f1957h;
                if (iCompareTo < 0) {
                    l.a aVar2 = this.f1952b;
                    l.b bVar = new l.b(aVar2.f8906b, aVar2.f8905a, 1);
                    aVar2.f8907c.put(bVar, Boolean.FALSE);
                    while (bVar.hasNext() && !this.f1956g) {
                        Map.Entry entry = (Map.Entry) bVar.next();
                        s5.d.d(entry, "next()");
                        q qVar = (q) entry.getKey();
                        s sVar = (s) entry.getValue();
                        while (sVar.f1949a.compareTo(this.f1953c) > 0 && !this.f1956g && this.f1952b.f8894e.containsKey(qVar)) {
                            k kVar = Lifecycle$Event.Companion;
                            Lifecycle$State lifecycle$State4 = sVar.f1949a;
                            kVar.getClass();
                            s5.d.e(lifecycle$State4, "state");
                            int iOrdinal = lifecycle$State4.ordinal();
                            if (iOrdinal == 2) {
                                lifecycle$Event2 = Lifecycle$Event.ON_DESTROY;
                            } else if (iOrdinal != 3) {
                                lifecycle$Event2 = iOrdinal != 4 ? null : Lifecycle$Event.ON_PAUSE;
                            } else {
                                lifecycle$Event2 = Lifecycle$Event.ON_STOP;
                            }
                            if (lifecycle$Event2 == null) {
                                throw new IllegalStateException("no event down from " + sVar.f1949a);
                            }
                            arrayList.add(lifecycle$Event2.a());
                            sVar.a(rVar, lifecycle$Event2);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
                l.c cVar4 = this.f1952b.f8906b;
                if (!this.f1956g && cVar4 != null && this.f1953c.compareTo(((s) cVar4.f8899b).f1949a) > 0) {
                    l.a aVar3 = this.f1952b;
                    aVar3.getClass();
                    l.d dVar = new l.d(aVar3);
                    aVar3.f8907c.put(dVar, Boolean.FALSE);
                    while (dVar.hasNext() && !this.f1956g) {
                        Map.Entry entry2 = (Map.Entry) dVar.next();
                        q qVar2 = (q) entry2.getKey();
                        s sVar2 = (s) entry2.getValue();
                        while (sVar2.f1949a.compareTo(this.f1953c) < 0 && !this.f1956g && this.f1952b.f8894e.containsKey(qVar2)) {
                            arrayList.add(sVar2.f1949a);
                            k kVar2 = Lifecycle$Event.Companion;
                            Lifecycle$State lifecycle$State5 = sVar2.f1949a;
                            kVar2.getClass();
                            s5.d.e(lifecycle$State5, "state");
                            int iOrdinal2 = lifecycle$State5.ordinal();
                            if (iOrdinal2 == 1) {
                                lifecycle$Event = Lifecycle$Event.ON_CREATE;
                            } else if (iOrdinal2 != 2) {
                                lifecycle$Event = iOrdinal2 != 3 ? null : Lifecycle$Event.ON_RESUME;
                            } else {
                                lifecycle$Event = Lifecycle$Event.ON_START;
                            }
                            if (lifecycle$Event == null) {
                                throw new IllegalStateException("no event up from " + sVar2.f1949a);
                            }
                            sVar2.a(rVar, lifecycle$Event);
                            arrayList.remove(arrayList.size() - 1);
                        }
                    }
                }
            } else {
                break;
            }
        }
        this.f1956g = false;
    }
}
