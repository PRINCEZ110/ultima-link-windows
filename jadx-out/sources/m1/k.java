package m1;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.j1;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class k extends j1 {
    @Override // androidx.fragment.app.j1
    public final void a(View view, Object obj) {
        if (obj != null) {
            ((n) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.j1
    public final void b(ArrayList arrayList, Object obj) {
        n nVar = (n) obj;
        if (nVar == null) {
            return;
        }
        int i3 = 0;
        if (nVar instanceof s) {
            s sVar = (s) nVar;
            int size = sVar.f9023x.size();
            while (i3 < size) {
                b(arrayList, (i3 < 0 || i3 >= sVar.f9023x.size()) ? null : (n) sVar.f9023x.get(i3));
                i3++;
            }
            return;
        }
        if (j1.h(nVar.f9002e) && j1.h(nVar.f)) {
            int size2 = arrayList.size();
            while (i3 < size2) {
                nVar.b((View) arrayList.get(i3));
                i3++;
            }
        }
    }

    @Override // androidx.fragment.app.j1
    public final void c(ViewGroup viewGroup, Object obj) {
        r.a(viewGroup, (n) obj);
    }

    @Override // androidx.fragment.app.j1
    public final boolean e(Object obj) {
        return obj instanceof n;
    }

    @Override // androidx.fragment.app.j1
    public final Object f(Object obj) {
        if (obj != null) {
            return ((n) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.j1
    public final Object i(Object obj, Object obj2, Object obj3) {
        n nVar = (n) obj;
        n nVar2 = (n) obj2;
        n nVar3 = (n) obj3;
        if (nVar != null && nVar2 != null) {
            s sVar = new s();
            sVar.H(nVar);
            sVar.H(nVar2);
            sVar.K(1);
            nVar = sVar;
        } else if (nVar == null) {
            nVar = nVar2 != null ? nVar2 : null;
        }
        if (nVar3 == null) {
            return nVar;
        }
        s sVar2 = new s();
        if (nVar != null) {
            sVar2.H(nVar);
        }
        sVar2.H(nVar3);
        return sVar2;
    }

    @Override // androidx.fragment.app.j1
    public final Object j(Object obj, Object obj2, Object obj3) {
        s sVar = new s();
        if (obj != null) {
            sVar.H((n) obj);
        }
        if (obj2 != null) {
            sVar.H((n) obj2);
        }
        if (obj3 != null) {
            sVar.H((n) obj3);
        }
        return sVar;
    }

    @Override // androidx.fragment.app.j1
    public final void k(Object obj, View view, ArrayList arrayList) {
        ((n) obj).a(new i(view, arrayList));
    }

    @Override // androidx.fragment.app.j1
    public final void l(Object obj, Object obj2, ArrayList arrayList, Object obj3, ArrayList arrayList2, Object obj4, ArrayList arrayList3) {
        ((n) obj).a(new j(this, obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.j1
    public final void m(View view, Object obj) {
        if (view != null) {
            j1.g(view, new Rect());
            ((n) obj).A(new h());
        }
    }

    @Override // androidx.fragment.app.j1
    public final void n(Object obj, Rect rect) {
        if (obj != null) {
            ((n) obj).A(new h());
        }
    }

    @Override // androidx.fragment.app.j1
    public final void p(Object obj, View view, ArrayList arrayList) {
        s sVar = (s) obj;
        ArrayList arrayList2 = sVar.f;
        arrayList2.clear();
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            j1.d((View) arrayList.get(i3), arrayList2);
        }
        arrayList2.add(view);
        arrayList.add(view);
        b(arrayList, sVar);
    }

    @Override // androidx.fragment.app.j1
    public final void q(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        s sVar = (s) obj;
        if (sVar != null) {
            ArrayList arrayList3 = sVar.f;
            arrayList3.clear();
            arrayList3.addAll(arrayList2);
            s(sVar, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.j1
    public final Object r(Object obj) {
        if (obj == null) {
            return null;
        }
        s sVar = new s();
        sVar.H((n) obj);
        return sVar;
    }

    public final void s(Object obj, ArrayList arrayList, ArrayList arrayList2) {
        n nVar = (n) obj;
        int i3 = 0;
        if (nVar instanceof s) {
            s sVar = (s) nVar;
            int size = sVar.f9023x.size();
            while (i3 < size) {
                s((i3 < 0 || i3 >= sVar.f9023x.size()) ? null : (n) sVar.f9023x.get(i3), arrayList, arrayList2);
                i3++;
            }
            return;
        }
        if (j1.h(nVar.f9002e)) {
            ArrayList arrayList3 = nVar.f;
            if (arrayList3.size() == arrayList.size() && arrayList3.containsAll(arrayList)) {
                int size2 = arrayList2 == null ? 0 : arrayList2.size();
                while (i3 < size2) {
                    nVar.b((View) arrayList2.get(i3));
                    i3++;
                }
                for (int size3 = arrayList.size() - 1; size3 >= 0; size3--) {
                    nVar.w((View) arrayList.get(size3));
                }
            }
        }
    }
}
