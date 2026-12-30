package androidx.lifecycle;

import android.os.Bundle;
import androidx.appcompat.app.u0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class i0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o0 f1926a = new o0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o0 f1927b = new o0();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final o0 f1928c = new o0();

    public static final void a(n0 n0Var, h1.d dVar, m mVar) {
        s5.d.e(dVar, "registry");
        s5.d.e(mVar, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) n0Var.getTag("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController == null || savedStateHandleController.f1901c) {
            return;
        }
        savedStateHandleController.c(mVar, dVar);
        Lifecycle$State lifecycle$State = ((t) mVar).f1953c;
        if (lifecycle$State == Lifecycle$State.f1890b || lifecycle$State.compareTo(Lifecycle$State.f1892d) >= 0) {
            dVar.d();
        } else {
            mVar.a(new LegacySavedStateHandleController$tryToAddRecreator$1(mVar, dVar));
        }
    }

    public static h0 b(Bundle bundle, Bundle bundle2) {
        if (bundle == null) {
            if (bundle2 == null) {
                return new h0();
            }
            HashMap map = new HashMap();
            for (String str : bundle2.keySet()) {
                s5.d.d(str, "key");
                map.put(str, bundle2.get(str));
            }
            return new h0(map);
        }
        ArrayList parcelableArrayList = bundle.getParcelableArrayList("keys");
        ArrayList parcelableArrayList2 = bundle.getParcelableArrayList("values");
        if (parcelableArrayList == null || parcelableArrayList2 == null || parcelableArrayList.size() != parcelableArrayList2.size()) {
            throw new IllegalStateException("Invalid bundle passed as restored state");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = parcelableArrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = parcelableArrayList.get(i3);
            s5.d.c(obj, "null cannot be cast to non-null type kotlin.String");
            linkedHashMap.put((String) obj, parcelableArrayList2.get(i3));
        }
        return new h0(linkedHashMap);
    }

    public static final h0 c(b1.c cVar) {
        LinkedHashMap linkedHashMap = cVar.f2581a;
        h1.f fVar = (h1.f) linkedHashMap.get(f1926a);
        if (fVar == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
        }
        s0 s0Var = (s0) linkedHashMap.get(f1927b);
        if (s0Var == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        Bundle bundle = (Bundle) linkedHashMap.get(f1928c);
        String str = (String) linkedHashMap.get(o0.f1944b);
        if (str == null) {
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
        }
        h1.c cVarB = fVar.getSavedStateRegistry().b();
        j0 j0Var = cVarB instanceof j0 ? (j0) cVarB : null;
        if (j0Var == null) {
            throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
        }
        LinkedHashMap linkedHashMap2 = d(s0Var).f1933a;
        h0 h0Var = (h0) linkedHashMap2.get(str);
        if (h0Var != null) {
            return h0Var;
        }
        Class[] clsArr = h0.f;
        j0Var.a();
        Bundle bundle2 = j0Var.f1931c;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle(str) : null;
        Bundle bundle4 = j0Var.f1931c;
        if (bundle4 != null) {
            bundle4.remove(str);
        }
        Bundle bundle5 = j0Var.f1931c;
        if (bundle5 != null && bundle5.isEmpty()) {
            j0Var.f1931c = null;
        }
        h0 h0VarB = b(bundle3, bundle);
        linkedHashMap2.put(str, h0VarB);
        return h0VarB;
    }

    public static final k0 d(s0 s0Var) {
        s5.d.e(s0Var, "<this>");
        ArrayList arrayList = new ArrayList();
        s5.e.f10145a.getClass();
        s5.c cVar = new s5.c(k0.class);
        SavedStateHandleSupport$savedStateHandlesVM$1$1 savedStateHandleSupport$savedStateHandlesVM$1$1 = new r5.l() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
            @Override // r5.l
            public final Object b(Object obj) {
                s5.d.e((b1.b) obj, "$this$initializer");
                return new k0();
            }
        };
        s5.d.e(savedStateHandleSupport$savedStateHandlesVM$1$1, "initializer");
        Class clsA = cVar.a();
        s5.d.c(clsA, "null cannot be cast to non-null type java.lang.Class<T of kotlin.jvm.JvmClassMappingKt.<get-java>>");
        arrayList.add(new b1.d(clsA, savedStateHandleSupport$savedStateHandlesVM$1$1));
        b1.d[] dVarArr = (b1.d[]) arrayList.toArray(new b1.d[0]);
        return (k0) new u0(s0Var.getViewModelStore(), new a2.b((b1.d[]) Arrays.copyOf(dVarArr, dVarArr.length)), s0Var instanceof i ? ((i) s0Var).getDefaultViewModelCreationExtras() : b1.a.f2580b).t(k0.class, "androidx.lifecycle.internal.SavedStateHandlesVM");
    }
}
