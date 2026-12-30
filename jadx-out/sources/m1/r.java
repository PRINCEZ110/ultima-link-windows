package m1;

import android.view.ViewGroup;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f9020a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadLocal f9021b = new ThreadLocal();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ArrayList f9022c = new ArrayList();

    public static void a(ViewGroup viewGroup, n nVar) {
        ArrayList arrayList = f9022c;
        if (arrayList.contains(viewGroup)) {
            return;
        }
        WeakHashMap weakHashMap = a1.f9068a;
        if (l0.c(viewGroup)) {
            arrayList.add(viewGroup);
            if (nVar == null) {
                nVar = f9020a;
            }
            n nVarClone = nVar.clone();
            ArrayList arrayList2 = (ArrayList) b().getOrDefault(viewGroup, null);
            if (arrayList2 != null && arrayList2.size() > 0) {
                int size = arrayList2.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList2.get(i3);
                    i3++;
                    ((n) obj).u(viewGroup);
                }
            }
            if (nVarClone != null) {
                nVarClone.h(viewGroup, true);
            }
            if (viewGroup.getTag(R.id.transition_current_scene) != null) {
                throw new ClassCastException();
            }
            viewGroup.setTag(R.id.transition_current_scene, null);
            if (nVarClone != null) {
                q qVar = new q();
                qVar.f9018a = nVarClone;
                qVar.f9019b = viewGroup;
                viewGroup.addOnAttachStateChangeListener(qVar);
                viewGroup.getViewTreeObserver().addOnPreDrawListener(qVar);
            }
        }
    }

    public static p.b b() {
        p.b bVar;
        ThreadLocal threadLocal = f9021b;
        WeakReference weakReference = (WeakReference) threadLocal.get();
        if (weakReference != null && (bVar = (p.b) weakReference.get()) != null) {
            return bVar;
        }
        p.b bVar2 = new p.b();
        threadLocal.set(new WeakReference(bVar2));
        return bVar2;
    }
}
