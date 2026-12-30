package androidx.activity.result;

import a3.n;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.m;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Random;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Random f263a = new Random();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f264b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final HashMap f265c = new HashMap();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f266d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f267e = new ArrayList();
    public final transient HashMap f = new HashMap();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f268g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Bundle f269h = new Bundle();

    public final boolean a(int i3, int i6, Intent intent) {
        a aVar;
        String str = (String) this.f264b.get(Integer.valueOf(i3));
        if (str == null) {
            return false;
        }
        d dVar = (d) this.f.get(str);
        if (dVar == null || (aVar = dVar.f259a) == null || !this.f267e.contains(str)) {
            this.f268g.remove(str);
            this.f269h.putParcelable(str, new ActivityResult(intent, i6));
            return true;
        }
        aVar.a(dVar.f260b.c(intent, i6));
        this.f267e.remove(str);
        return true;
    }

    public abstract void b(int i3, d.b bVar, Object obj);

    public final c c(final String str, r rVar, final d.b bVar, final a aVar) {
        m lifecycle = rVar.getLifecycle();
        t tVar = (t) lifecycle;
        if (tVar.f1953c.compareTo(Lifecycle$State.f1892d) >= 0) {
            throw new IllegalStateException("LifecycleOwner " + rVar + " is attempting to register while current state is " + tVar.f1953c + ". LifecycleOwners must call register before they are STARTED.");
        }
        e(str);
        HashMap map = this.f266d;
        e eVar = (e) map.get(str);
        if (eVar == null) {
            eVar = new e(lifecycle);
        }
        p pVar = new p() { // from class: androidx.activity.result.ActivityResultRegistry$1
            @Override // androidx.lifecycle.p
            public final void b(r rVar2, Lifecycle$Event lifecycle$Event) {
                boolean zEquals = Lifecycle$Event.ON_START.equals(lifecycle$Event);
                String str2 = str;
                f fVar = this.f250d;
                if (!zEquals) {
                    if (Lifecycle$Event.ON_STOP.equals(lifecycle$Event)) {
                        fVar.f.remove(str2);
                        return;
                    } else {
                        if (Lifecycle$Event.ON_DESTROY.equals(lifecycle$Event)) {
                            fVar.f(str2);
                            return;
                        }
                        return;
                    }
                }
                HashMap map2 = fVar.f;
                Bundle bundle = fVar.f269h;
                HashMap map3 = fVar.f268g;
                d.b bVar2 = bVar;
                a aVar2 = aVar;
                map2.put(str2, new d(bVar2, aVar2));
                if (map3.containsKey(str2)) {
                    Object obj = map3.get(str2);
                    map3.remove(str2);
                    aVar2.a(obj);
                }
                ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str2);
                if (activityResult != null) {
                    bundle.remove(str2);
                    aVar2.a(bVar2.c(activityResult.f246b, activityResult.f245a));
                }
            }
        };
        eVar.f261a.a(pVar);
        eVar.f262b.add(pVar);
        map.put(str, eVar);
        return new c(this, str, bVar, 0);
    }

    public final c d(String str, d.b bVar, a aVar) {
        e(str);
        this.f.put(str, new d(bVar, aVar));
        HashMap map = this.f268g;
        if (map.containsKey(str)) {
            Object obj = map.get(str);
            map.remove(str);
            aVar.a(obj);
        }
        Bundle bundle = this.f269h;
        ActivityResult activityResult = (ActivityResult) bundle.getParcelable(str);
        if (activityResult != null) {
            bundle.remove(str);
            aVar.a(bVar.c(activityResult.f246b, activityResult.f245a));
        }
        return new c(this, str, bVar, 1);
    }

    public final void e(String str) {
        HashMap map = this.f265c;
        if (((Integer) map.get(str)) != null) {
            return;
        }
        int iNextInt = this.f263a.nextInt(2147418112);
        while (true) {
            int i3 = iNextInt + 65536;
            Integer numValueOf = Integer.valueOf(i3);
            HashMap map2 = this.f264b;
            if (!map2.containsKey(numValueOf)) {
                map2.put(Integer.valueOf(i3), str);
                map.put(str, Integer.valueOf(i3));
                return;
            }
            iNextInt = this.f263a.nextInt(2147418112);
        }
    }

    public final void f(String str) {
        Integer num;
        if (!this.f267e.contains(str) && (num = (Integer) this.f265c.remove(str)) != null) {
            this.f264b.remove(num);
        }
        this.f.remove(str);
        HashMap map = this.f268g;
        if (map.containsKey(str)) {
            StringBuilder sbR = n.r("Dropping pending result for request ", str, ": ");
            sbR.append(map.get(str));
            Log.w("ActivityResultRegistry", sbR.toString());
            map.remove(str);
        }
        Bundle bundle = this.f269h;
        if (bundle.containsKey(str)) {
            StringBuilder sbR2 = n.r("Dropping pending result for request ", str, ": ");
            sbR2.append(bundle.getParcelable(str));
            Log.w("ActivityResultRegistry", sbR2.toString());
            bundle.remove(str);
        }
        HashMap map2 = this.f266d;
        e eVar = (e) map2.get(str);
        if (eVar != null) {
            ArrayList arrayList = eVar.f262b;
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                eVar.f261a.b((p) obj);
            }
            arrayList.clear();
            map2.remove(str);
        }
    }
}
