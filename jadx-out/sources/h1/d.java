package h1;

import android.os.Bundle;
import androidx.appcompat.app.k;
import androidx.lifecycle.j;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8536b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Bundle f8537c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8538d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public k f8539e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l.f f8535a = new l.f();
    public boolean f = true;

    public final Bundle a(String str) {
        if (!this.f8538d) {
            throw new IllegalStateException("You can consumeRestoredStateForKey only after super.onCreate of corresponding component");
        }
        Bundle bundle = this.f8537c;
        if (bundle == null) {
            return null;
        }
        Bundle bundle2 = bundle.getBundle(str);
        Bundle bundle3 = this.f8537c;
        if (bundle3 != null) {
            bundle3.remove(str);
        }
        Bundle bundle4 = this.f8537c;
        if (bundle4 != null && !bundle4.isEmpty()) {
            return bundle2;
        }
        this.f8537c = null;
        return bundle2;
    }

    public final c b() {
        String str;
        c cVar;
        Iterator it = this.f8535a.iterator();
        do {
            l.b bVar = (l.b) it;
            if (!bVar.hasNext()) {
                return null;
            }
            Map.Entry entry = (Map.Entry) bVar.next();
            s5.d.d(entry, "components");
            str = (String) entry.getKey();
            cVar = (c) entry.getValue();
        } while (!s5.d.a(str, "androidx.lifecycle.internal.SavedStateHandlesProvider"));
        return cVar;
    }

    public final void c(String str, c cVar) {
        Object obj;
        s5.d.e(cVar, com.umeng.analytics.pro.f.M);
        l.f fVar = this.f8535a;
        l.c cVarA = fVar.a(str);
        if (cVarA != null) {
            obj = cVarA.f8899b;
        } else {
            l.c cVar2 = new l.c(str, cVar);
            fVar.f8908d++;
            l.c cVar3 = fVar.f8906b;
            if (cVar3 == null) {
                fVar.f8905a = cVar2;
                fVar.f8906b = cVar2;
            } else {
                cVar3.f8900c = cVar2;
                cVar2.f8901d = cVar3;
                fVar.f8906b = cVar2;
            }
            obj = null;
        }
        if (((c) obj) != null) {
            throw new IllegalArgumentException("SavedStateProvider with the given key is already registered");
        }
    }

    public final void d() {
        if (!this.f) {
            throw new IllegalStateException("Can not perform this action after onSaveInstanceState");
        }
        k kVar = this.f8539e;
        if (kVar == null) {
            kVar = new k(this);
        }
        this.f8539e = kVar;
        try {
            j.class.getDeclaredConstructor(null);
            k kVar2 = this.f8539e;
            if (kVar2 != null) {
                ((LinkedHashSet) kVar2.f378b).add(j.class.getName());
            }
        } catch (NoSuchMethodException e7) {
            throw new IllegalArgumentException("Class " + j.class.getSimpleName() + " must have default constructor in order to be automatically recreated", e7);
        }
    }
}
