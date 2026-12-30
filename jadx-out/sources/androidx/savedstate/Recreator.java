package androidx.savedstate;

import a3.n;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.i0;
import androidx.lifecycle.n0;
import androidx.lifecycle.p;
import androidx.lifecycle.r;
import androidx.lifecycle.r0;
import androidx.lifecycle.s0;
import h1.b;
import h1.f;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashMap;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
public final class Recreator implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f2436a;

    public Recreator(f fVar) {
        this.f2436a = fVar;
    }

    /* JADX WARN: Type inference failed for: r9v3, types: [androidx.lifecycle.r, h1.f, java.lang.Object] */
    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        if (lifecycle$Event != Lifecycle$Event.ON_CREATE) {
            throw new AssertionError("Next event must be ON_CREATE");
        }
        rVar.getLifecycle().b(this);
        ?? r9 = this.f2436a;
        Bundle bundleA = r9.getSavedStateRegistry().a("androidx.savedstate.Restarter");
        if (bundleA == null) {
            return;
        }
        ArrayList<String> stringArrayList = bundleA.getStringArrayList("classes_to_restore");
        if (stringArrayList == null) {
            throw new IllegalStateException("Bundle with restored state for the component \"androidx.savedstate.Restarter\" must contain list of strings by the key \"classes_to_restore\"");
        }
        int size = stringArrayList.size();
        int i3 = 0;
        while (i3 < size) {
            String str = stringArrayList.get(i3);
            i3++;
            String str2 = str;
            try {
                Class<? extends U> clsAsSubclass = Class.forName(str2, false, Recreator.class.getClassLoader()).asSubclass(b.class);
                d.d(clsAsSubclass, "{\n                Class.…class.java)\n            }");
                try {
                    Constructor declaredConstructor = clsAsSubclass.getDeclaredConstructor(null);
                    declaredConstructor.setAccessible(true);
                    try {
                        Object objNewInstance = declaredConstructor.newInstance(null);
                        d.d(objNewInstance, "{\n                constr…wInstance()\n            }");
                        r0 viewModelStore = ((s0) r9).getViewModelStore();
                        h1.d savedStateRegistry = r9.getSavedStateRegistry();
                        viewModelStore.getClass();
                        LinkedHashMap linkedHashMap = viewModelStore.f1948a;
                        for (String str3 : new HashSet(linkedHashMap.keySet())) {
                            d.e(str3, "key");
                            n0 n0Var = (n0) linkedHashMap.get(str3);
                            d.b(n0Var);
                            i0.a(n0Var, savedStateRegistry, r9.getLifecycle());
                        }
                        if (!new HashSet(linkedHashMap.keySet()).isEmpty()) {
                            savedStateRegistry.d();
                        }
                    } catch (Exception e7) {
                        throw new RuntimeException(n.h("Failed to instantiate ", str2), e7);
                    }
                } catch (NoSuchMethodException e8) {
                    throw new IllegalStateException("Class " + clsAsSubclass.getSimpleName() + " must have default constructor in order to be automatically recreated", e8);
                }
            } catch (ClassNotFoundException e9) {
                throw new RuntimeException(n.i("Class ", str2, " wasn't found"), e9);
            }
        }
    }
}
