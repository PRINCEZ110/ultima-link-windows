package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1775b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f1776c = new ArrayList();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1777d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1778e = false;

    public k(ViewGroup viewGroup) {
        this.f1774a = viewGroup;
    }

    public static void a(View view, ArrayList arrayList) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (n0.e1.b(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt.getVisibility() == 0) {
                a(childAt, arrayList);
            }
        }
    }

    public static void e(p.b bVar, View view) {
        WeakHashMap weakHashMap = n0.a1.f9068a;
        String strK = n0.o0.k(view);
        if (strK != null) {
            bVar.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt = viewGroup.getChildAt(i3);
                if (childAt.getVisibility() == 0) {
                    e(bVar, childAt);
                }
            }
        }
    }

    public static k h(ViewGroup viewGroup, l0 l0Var) {
        Object tag = viewGroup.getTag(R.id.special_effects_controller_view_tag);
        if (tag instanceof k) {
            return (k) tag;
        }
        l0Var.getClass();
        k kVar = new k(viewGroup);
        viewGroup.setTag(R.id.special_effects_controller_view_tag, kVar);
        return kVar;
    }

    public static k i(ViewGroup viewGroup, s0 s0Var) {
        return h(viewGroup, s0Var.z());
    }

    public static void k(p.b bVar, Collection collection) {
        Iterator it = ((p.h) bVar.entrySet()).iterator();
        while (true) {
            p.i iVar = (p.i) it;
            if (!iVar.hasNext()) {
                return;
            }
            iVar.next();
            View view = (View) iVar.getValue();
            WeakHashMap weakHashMap = n0.a1.f9068a;
            if (!collection.contains(n0.o0.k(view))) {
                iVar.remove();
            }
        }
    }

    public final void b(SpecialEffectsController$Operation$State specialEffectsController$Operation$State, SpecialEffectsController$Operation$LifecycleImpact specialEffectsController$Operation$LifecycleImpact, x0 x0Var) {
        synchronized (this.f1775b) {
            try {
                j0.d dVar = new j0.d();
                n1 n1VarF = f(x0Var.f1876c);
                if (n1VarF != null) {
                    n1VarF.c(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact);
                    return;
                }
                n1 n1Var = new n1(specialEffectsController$Operation$State, specialEffectsController$Operation$LifecycleImpact, x0Var, dVar);
                this.f1775b.add(n1Var);
                n1Var.f1803d.add(new m1(this, n1Var, 0));
                n1Var.f1803d.add(new m1(this, n1Var, 1));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0593  */
    /* JADX WARN: Code duplicated, block: B:194:0x05b7  */
    /* JADX WARN: Code duplicated, block: B:195:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:197:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:199:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:203:0x05f0  */
    /* JADX WARN: Code duplicated, block: B:205:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:206:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:209:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:213:0x0641  */
    /* JADX WARN: Code duplicated, block: B:217:0x0659  */
    /* JADX WARN: Code duplicated, block: B:222:0x067b  */
    /* JADX WARN: Code duplicated, block: B:226:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:227:0x06b2  */
    /* JADX WARN: Code duplicated, block: B:231:0x06d8 A[LOOP:6: B:230:0x06d6->B:231:0x06d8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:263:0x0671 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x0651 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:265:0x0693 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:266:0x0673 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:199:0x05d3, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:217:0x0659, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:222:0x067b, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    public final void c(ArrayList arrayList, boolean z4) {
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State;
        int i3;
        int i6;
        ArrayList arrayList2;
        HashMap map;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State2;
        String str;
        int i7;
        p.k kVar;
        int i8;
        String str2;
        n1 n1Var;
        Object obj;
        View view;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State3;
        View view2;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State4;
        ArrayList arrayList3;
        int i9;
        Rect rect;
        ArrayList arrayList4;
        HashMap map2;
        View view3;
        int i10;
        Object obj2;
        View view4;
        boolean zContainsValue;
        Context context;
        ArrayList arrayList5;
        int size;
        int i11;
        int i12;
        ViewGroup viewGroup;
        ArrayList arrayList6;
        int size2;
        int i13;
        int size3;
        int i14;
        h hVar;
        n1 n1Var2;
        Fragment fragment;
        View view5;
        Animation animation;
        h hVar2;
        a0 a0VarC;
        Animator animator;
        n1 n1Var3;
        Fragment fragment2;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State5;
        boolean z6;
        ArrayList arrayList7;
        int size4 = arrayList.size();
        int i15 = 0;
        int i16 = 0;
        n1 n1Var4 = null;
        n1 n1Var5 = null;
        while (true) {
            specialEffectsController$Operation$State = SpecialEffectsController$Operation$State.f1685b;
            i3 = 2;
            i6 = 1;
            if (i16 >= size4) {
                break;
            }
            Object obj3 = arrayList.get(i16);
            i16++;
            n1 n1Var6 = (n1) obj3;
            SpecialEffectsController$Operation$State specialEffectsController$Operation$StateC = SpecialEffectsController$Operation$State.c(n1Var6.f1802c.mView);
            int iOrdinal = n1Var6.f1800a.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    if (iOrdinal == 2 || iOrdinal == 3) {
                    }
                } else if (specialEffectsController$Operation$StateC != specialEffectsController$Operation$State) {
                    n1Var5 = n1Var6;
                }
            }
            if (specialEffectsController$Operation$StateC == specialEffectsController$Operation$State && n1Var4 == null) {
                n1Var4 = n1Var6;
            }
        }
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList(arrayList);
        int size5 = arrayList.size();
        int i17 = 0;
        while (i17 < size5) {
            Object obj4 = arrayList.get(i17);
            i17++;
            n1 n1Var7 = (n1) obj4;
            int i18 = i3;
            j0.d dVar = new j0.d();
            n1Var7.d();
            int i19 = i6;
            HashSet hashSet = n1Var7.f1804e;
            hashSet.add(dVar);
            h hVar3 = new h(n1Var7, dVar);
            hVar3.f1758d = false;
            hVar3.f1757c = z4;
            arrayList8.add(hVar3);
            j0.d dVar2 = new j0.d();
            n1Var7.d();
            hashSet.add(dVar2);
            arrayList9.add(new j(n1Var7, dVar2, z4, (!z4 ? n1Var7 == n1Var5 : n1Var7 == n1Var4) ? 0 : i19));
            n1Var7.f1803d.add(new c(this, arrayList10, n1Var7, i15));
            i3 = i18;
            i6 = i19;
        }
        int i20 = i3;
        int i21 = i6;
        HashMap map3 = new HashMap();
        int size6 = arrayList9.size();
        int i22 = 0;
        j1 j1Var = null;
        while (i22 < size6) {
            Object obj5 = arrayList9.get(i22);
            i22++;
            j jVar = (j) obj5;
            boolean zB = jVar.b();
            Fragment fragment3 = jVar.f1761a.f1802c;
            Object obj6 = jVar.f1769c;
            if (!zB) {
                j1 j1VarC = jVar.c(obj6);
                int i23 = size6;
                Object obj7 = jVar.f1771e;
                j1 j1VarC2 = jVar.c(obj7);
                ArrayList arrayList11 = arrayList8;
                if (j1VarC != null && j1VarC2 != null && j1VarC != j1VarC2) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + fragment3 + " returned Transition " + obj6 + " which uses a different Transition  type than its shared element transition " + obj7);
                }
                if (j1VarC == null) {
                    j1VarC = j1VarC2;
                }
                if (j1Var == null) {
                    j1Var = j1VarC;
                } else if (j1VarC != null && j1Var != j1VarC) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + fragment3 + " returned Transition " + obj6 + " which uses a different Transition  type than other Fragments.");
                }
                size6 = i23;
                i22 = i22;
                arrayList8 = arrayList11;
            }
        }
        ArrayList arrayList12 = arrayList8;
        SpecialEffectsController$Operation$State specialEffectsController$Operation$State6 = SpecialEffectsController$Operation$State.f1686c;
        ViewGroup viewGroup2 = this.f1774a;
        if (j1Var != null) {
            View view6 = new View(viewGroup2.getContext());
            Rect rect2 = new Rect();
            ArrayList arrayList13 = new ArrayList();
            ArrayList arrayList14 = new ArrayList();
            p.b bVar = new p.b();
            String str3 = "FragmentManager";
            int size7 = arrayList9.size();
            SpecialEffectsController$Operation$State specialEffectsController$Operation$State7 = specialEffectsController$Operation$State;
            arrayList2 = arrayList10;
            int i24 = 0;
            Object obj8 = null;
            View view7 = null;
            boolean z7 = false;
            while (i24 < size7) {
                Object obj9 = arrayList9.get(i24);
                int i25 = i24 + 1;
                int i26 = size7;
                Object obj10 = ((j) obj9).f1771e;
                if (obj10 == null || n1Var4 == null) {
                    specialEffectsController$Operation$State4 = specialEffectsController$Operation$State6;
                    arrayList3 = arrayList9;
                    i9 = i25;
                    rect = rect2;
                    arrayList4 = arrayList14;
                    map2 = map3;
                    view3 = view6;
                } else {
                    i9 = i25;
                    Fragment fragment4 = n1Var4.f1802c;
                    if (n1Var5 != null) {
                        Fragment fragment5 = n1Var5.f1802c;
                        Object objR = j1Var.r(j1Var.f(obj10));
                        specialEffectsController$Operation$State4 = specialEffectsController$Operation$State6;
                        ArrayList<String> sharedElementSourceNames = fragment5.getSharedElementSourceNames();
                        arrayList3 = arrayList9;
                        ArrayList<String> sharedElementSourceNames2 = fragment4.getSharedElementSourceNames();
                        HashMap map4 = map3;
                        ArrayList<String> sharedElementTargetNames = fragment4.getSharedElementTargetNames();
                        View view8 = view6;
                        Rect rect3 = rect2;
                        int i27 = 0;
                        while (i27 < sharedElementTargetNames.size()) {
                            int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i27));
                            ArrayList<String> arrayList15 = sharedElementTargetNames;
                            if (iIndexOf != -1) {
                                sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i27));
                            }
                            i27++;
                            sharedElementTargetNames = arrayList15;
                        }
                        ArrayList<String> sharedElementTargetNames2 = fragment5.getSharedElementTargetNames();
                        if (z4) {
                            fragment4.getEnterTransitionCallback();
                            fragment5.getExitTransitionCallback();
                        } else {
                            fragment4.getExitTransitionCallback();
                            fragment5.getEnterTransitionCallback();
                        }
                        int i28 = 0;
                        for (int size8 = sharedElementSourceNames.size(); i28 < size8; size8 = size8) {
                            bVar.put(sharedElementSourceNames.get(i28), sharedElementTargetNames2.get(i28));
                            i28++;
                        }
                        p.b bVar2 = new p.b();
                        e(bVar2, fragment4.mView);
                        p.j.o(bVar2, sharedElementSourceNames);
                        p.j.o(bVar, bVar2.keySet());
                        p.b bVar3 = new p.b();
                        e(bVar3, fragment5.mView);
                        p.j.o(bVar3, sharedElementTargetNames2);
                        p.j.o(bVar3, bVar.values());
                        h1 h1Var = c1.f1723a;
                        int i29 = bVar.f9790c - 1;
                        while (i29 >= 0) {
                            ArrayList<String> arrayList16 = sharedElementTargetNames2;
                            if (!bVar3.containsKey((String) bVar.j(i29))) {
                                bVar.i(i29);
                            }
                            i29--;
                            sharedElementTargetNames2 = arrayList16;
                        }
                        ArrayList<String> arrayList17 = sharedElementTargetNames2;
                        k(bVar2, bVar.keySet());
                        k(bVar3, bVar.values());
                        if (bVar.isEmpty()) {
                            arrayList13.clear();
                            arrayList14.clear();
                            arrayList4 = arrayList14;
                            map2 = map4;
                            view3 = view8;
                            rect = rect3;
                            obj8 = null;
                        } else {
                            c1.a(fragment5, fragment4, z4);
                            n0.b0.a(viewGroup2, new g(n1Var5, n1Var4, z4, bVar3));
                            arrayList13.addAll(bVar2.values());
                            if (sharedElementSourceNames.isEmpty()) {
                                i10 = 0;
                                obj2 = null;
                            } else {
                                i10 = 0;
                                obj2 = null;
                                View view9 = (View) bVar2.getOrDefault(sharedElementSourceNames.get(0), null);
                                j1Var.m(view9, objR);
                                view7 = view9;
                            }
                            arrayList14.addAll(bVar3.values());
                            if (arrayList17.isEmpty() || (view4 = (View) bVar3.getOrDefault(arrayList17.get(i10), obj2)) == null) {
                                rect = rect3;
                            } else {
                                rect = rect3;
                                n0.b0.a(viewGroup2, new c(j1Var, view4, rect, i21));
                                z7 = true;
                            }
                            view3 = view8;
                            j1Var.p(objR, view3, arrayList13);
                            ArrayList arrayList18 = arrayList14;
                            j1Var.l(objR, null, null, null, null, objR, arrayList18);
                            arrayList4 = arrayList18;
                            Boolean bool = Boolean.TRUE;
                            map2 = map4;
                            map2.put(n1Var4, bool);
                            map2.put(n1Var5, bool);
                            obj8 = objR;
                        }
                    } else {
                        map2 = map3;
                        specialEffectsController$Operation$State4 = specialEffectsController$Operation$State6;
                        arrayList3 = arrayList9;
                        view3 = view6;
                        rect = rect2;
                        arrayList4 = arrayList14;
                    }
                }
                view6 = view3;
                arrayList14 = arrayList4;
                rect2 = rect;
                map3 = map2;
                size7 = i26;
                i24 = i9;
                specialEffectsController$Operation$State6 = specialEffectsController$Operation$State4;
                arrayList9 = arrayList3;
                i21 = 1;
            }
            map = map3;
            specialEffectsController$Operation$State2 = specialEffectsController$Operation$State6;
            ArrayList arrayList19 = arrayList9;
            View view10 = view6;
            Rect rect4 = rect2;
            ArrayList arrayList20 = arrayList14;
            ArrayList arrayList21 = new ArrayList();
            int size9 = arrayList19.size();
            int i30 = 0;
            Object objJ = null;
            Object objJ2 = null;
            while (i30 < size9) {
                size9 = size9;
                arrayList19 = arrayList19;
                i30++;
                j jVar2 = (j) arrayList19.get(i30);
                boolean zB2 = jVar2.b();
                bVar = bVar;
                n1 n1Var8 = jVar2.f1761a;
                if (zB2) {
                    map.put(n1Var8, Boolean.FALSE);
                    jVar2.a();
                } else {
                    Object objF = j1Var.f(jVar2.f1769c);
                    boolean z8 = obj8 != null && (n1Var8 == n1Var4 || n1Var8 == n1Var5);
                    if (objF == null) {
                        if (!z8) {
                            map.put(n1Var8, Boolean.FALSE);
                            jVar2.a();
                        }
                        view = view10;
                        n1Var = n1Var5;
                        obj = obj8;
                        view2 = view7;
                        specialEffectsController$Operation$State3 = specialEffectsController$Operation$State7;
                    } else {
                        n1Var = n1Var5;
                        ArrayList arrayList22 = new ArrayList();
                        obj = obj8;
                        Fragment fragment6 = n1Var8.f1802c;
                        Object obj11 = objJ2;
                        a(fragment6.mView, arrayList22);
                        if (z8) {
                            if (n1Var8 == n1Var4) {
                                arrayList22.removeAll(arrayList13);
                            } else {
                                arrayList22.removeAll(arrayList20);
                            }
                        }
                        if (arrayList22.isEmpty()) {
                            j1Var.a(view10, objF);
                            view = view10;
                        } else {
                            j1Var.b(arrayList22, objF);
                            j1Var.l(objF, objF, arrayList22, null, null, null, null);
                            view = view10;
                            SpecialEffectsController$Operation$State specialEffectsController$Operation$State8 = specialEffectsController$Operation$State2;
                            if (n1Var8.f1800a == specialEffectsController$Operation$State8) {
                                arrayList2.remove(n1Var8);
                                ArrayList arrayList23 = new ArrayList(arrayList22);
                                specialEffectsController$Operation$State2 = specialEffectsController$Operation$State8;
                                arrayList23.remove(fragment6.mView);
                                j1Var.k(objF, fragment6.mView, arrayList23);
                                n0.b0.a(viewGroup2, new e(1, arrayList22));
                            } else {
                                specialEffectsController$Operation$State2 = specialEffectsController$Operation$State8;
                            }
                        }
                        specialEffectsController$Operation$State3 = specialEffectsController$Operation$State7;
                        if (n1Var8.f1800a == specialEffectsController$Operation$State3) {
                            arrayList21.addAll(arrayList22);
                            if (z7) {
                                j1Var.n(objF, rect4);
                            }
                            view2 = view7;
                        } else {
                            view2 = view7;
                            j1Var.m(view2, objF);
                        }
                        map.put(n1Var8, Boolean.TRUE);
                        if (jVar2.f1770d) {
                            objJ = j1Var.j(objJ, objF, null);
                            objJ2 = obj11;
                        } else {
                            objJ2 = j1Var.j(obj11, objF, null);
                        }
                    }
                    view7 = view2;
                    specialEffectsController$Operation$State7 = specialEffectsController$Operation$State3;
                    view10 = view;
                    n1Var5 = n1Var;
                    obj8 = obj;
                }
            }
            p.k kVar2 = bVar;
            n1 n1Var9 = n1Var5;
            Object obj12 = obj8;
            Object objI = j1Var.i(objJ, objJ2, obj12);
            int size10 = arrayList19.size();
            int i31 = 0;
            while (i31 < size10) {
                arrayList19 = arrayList19;
                Object obj13 = arrayList19.get(i31);
                i31++;
                j jVar3 = (j) obj13;
                boolean zB3 = jVar3.b();
                n1 n1Var10 = jVar3.f1761a;
                if (!zB3) {
                    Object obj14 = jVar3.f1769c;
                    n1 n1Var11 = n1Var9;
                    boolean z9 = obj12 != null && (n1Var10 == n1Var4 || n1Var10 == n1Var11);
                    if (obj14 != null || z9) {
                        WeakHashMap weakHashMap = n0.a1.f9068a;
                        if (n0.l0.c(viewGroup2)) {
                            str2 = str3;
                            size10 = size10;
                            j1Var.o(objI, new e(i20, jVar3));
                        } else {
                            if (s0.B(i20)) {
                                str2 = str3;
                                Log.v(str2, "SpecialEffectsController: Container " + viewGroup2 + " has not been laid out. Completing operation " + n1Var10);
                            } else {
                                str2 = str3;
                            }
                            jVar3.a();
                        }
                    } else {
                        str2 = str3;
                        size10 = size10;
                    }
                    size10 = size10;
                    str3 = str2;
                    n1Var9 = n1Var11;
                    i20 = 2;
                }
            }
            str = str3;
            WeakHashMap weakHashMap2 = n0.a1.f9068a;
            if (n0.l0.c(viewGroup2)) {
                c1.b(4, arrayList21);
                ArrayList arrayList24 = new ArrayList();
                int size11 = arrayList20.size();
                for (int i32 = 0; i32 < size11; i32++) {
                    View view11 = (View) arrayList20.get(i32);
                    WeakHashMap weakHashMap3 = n0.a1.f9068a;
                    arrayList24.add(n0.o0.k(view11));
                    n0.o0.v(view11, null);
                }
                j1Var.c(viewGroup2, objI);
                int size12 = arrayList20.size();
                ArrayList arrayList25 = new ArrayList();
                int i33 = 0;
                while (i33 < size12) {
                    View view12 = (View) arrayList13.get(i33);
                    WeakHashMap weakHashMap4 = n0.a1.f9068a;
                    String strK = n0.o0.k(view12);
                    arrayList25.add(strK);
                    if (strK == null) {
                        i8 = size12;
                        kVar = kVar2;
                    } else {
                        n0.o0.v(view12, null);
                        kVar = kVar2;
                        String str4 = (String) kVar.getOrDefault(strK, null);
                        int i34 = 0;
                        while (true) {
                            i8 = size12;
                            if (i34 >= size12) {
                                break;
                            }
                            if (str4.equals(arrayList24.get(i34))) {
                                n0.o0.v((View) arrayList20.get(i34), strK);
                                break;
                            } else {
                                i34++;
                                size12 = i8;
                            }
                        }
                    }
                    i33++;
                    kVar2 = kVar;
                    size12 = i8;
                }
                n0.b0.a(viewGroup2, new i1(size12, arrayList20, arrayList24, arrayList13, arrayList25));
                i7 = 0;
                c1.b(0, arrayList21);
                j1Var.q(obj12, arrayList13, arrayList20);
            }
            zContainsValue = map.containsValue(Boolean.TRUE);
            context = viewGroup2.getContext();
            arrayList5 = new ArrayList();
            size = arrayList12.size();
            i11 = i7;
            i12 = i11;
            while (i12 < size) {
                arrayList12 = arrayList12;
                Object obj15 = arrayList12.get(i12);
                i12++;
                hVar2 = (h) obj15;
                if (hVar2.b() && (a0VarC = hVar2.c(context)) != null) {
                    animator = (Animator) a0VarC.f1693b;
                    if (animator == null) {
                        arrayList5.add(hVar2);
                    } else {
                        n1Var3 = hVar2.f1761a;
                        fragment2 = n1Var3.f1802c;
                        if (Boolean.TRUE.equals(map.get(n1Var3))) {
                            if (s0.B(2)) {
                                Log.v(str, "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                            }
                            hVar2.a();
                        } else {
                            specialEffectsController$Operation$State5 = specialEffectsController$Operation$State2;
                            if (n1Var3.f1800a == specialEffectsController$Operation$State5) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            arrayList7 = arrayList2;
                            if (z6) {
                                arrayList7.remove(n1Var3);
                            }
                            View view13 = fragment2.mView;
                            viewGroup2.startViewTransition(view13);
                            ViewGroup viewGroup3 = viewGroup2;
                            animator.addListener(new d(viewGroup3, view13, z6, n1Var3, hVar2));
                            animator.setTarget(view13);
                            animator.start();
                            hVar2.f1762b.a(new r(1, animator));
                            arrayList2 = arrayList7;
                            i11 = 1;
                            viewGroup2 = viewGroup3;
                            specialEffectsController$Operation$State2 = specialEffectsController$Operation$State5;
                        }
                    }
                } else {
                    hVar2.a();
                }
            }
            viewGroup = viewGroup2;
            arrayList6 = arrayList2;
            size2 = arrayList5.size();
            i13 = 0;
            while (i13 < size2) {
                Object obj16 = arrayList5.get(i13);
                i13++;
                hVar = (h) obj16;
                n1Var2 = hVar.f1761a;
                fragment = n1Var2.f1802c;
                if (zContainsValue) {
                    if (s0.B(2)) {
                        Log.v(str, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                    }
                    hVar.a();
                } else if (i11 != 0) {
                    if (s0.B(2)) {
                        Log.v(str, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
                    }
                    hVar.a();
                } else {
                    view5 = fragment.mView;
                    a0 a0VarC2 = hVar.c(context);
                    a0VarC2.getClass();
                    animation = (Animation) a0VarC2.f1692a;
                    animation.getClass();
                    if (n1Var2.f1800a != SpecialEffectsController$Operation$State.f1684a) {
                        view5.startAnimation(animation);
                        hVar.a();
                    } else {
                        viewGroup.startViewTransition(view5);
                        b0 b0Var = new b0(animation, viewGroup, view5);
                        b0Var.setAnimationListener(new f(view5, viewGroup, hVar));
                        view5.startAnimation(b0Var);
                    }
                    hVar.f1762b.a(new y0(view5, viewGroup, hVar));
                }
            }
            size3 = arrayList6.size();
            i14 = 0;
            while (i14 < size3) {
                Object obj17 = arrayList6.get(i14);
                i14++;
                n1 n1Var12 = (n1) obj17;
                n1Var12.f1800a.a(n1Var12.f1802c.mView);
            }
            arrayList6.clear();
        }
        int size13 = arrayList9.size();
        int i35 = 0;
        while (i35 < size13) {
            Object obj18 = arrayList9.get(i35);
            i35++;
            j jVar4 = (j) obj18;
            map3.put(jVar4.f1761a, Boolean.FALSE);
            jVar4.a();
        }
        map = map3;
        specialEffectsController$Operation$State2 = specialEffectsController$Operation$State6;
        arrayList2 = arrayList10;
        str = "FragmentManager";
        i7 = 0;
        zContainsValue = map.containsValue(Boolean.TRUE);
        context = viewGroup2.getContext();
        arrayList5 = new ArrayList();
        size = arrayList12.size();
        i11 = i7;
        i12 = i11;
        while (i12 < size) {
            arrayList12 = arrayList12;
            Object obj19 = arrayList12.get(i12);
            i12++;
            hVar2 = (h) obj19;
            if (hVar2.b()) {
                hVar2.a();
            } else {
                animator = (Animator) a0VarC.f1693b;
                if (animator == null) {
                    arrayList5.add(hVar2);
                } else {
                    n1Var3 = hVar2.f1761a;
                    fragment2 = n1Var3.f1802c;
                    if (Boolean.TRUE.equals(map.get(n1Var3))) {
                        if (s0.B(2)) {
                            Log.v(str, "Ignoring Animator set on " + fragment2 + " as this Fragment was involved in a Transition.");
                        }
                        hVar2.a();
                    } else {
                        specialEffectsController$Operation$State5 = specialEffectsController$Operation$State2;
                        if (n1Var3.f1800a == specialEffectsController$Operation$State5) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        arrayList7 = arrayList2;
                        if (z6) {
                            arrayList7.remove(n1Var3);
                        }
                        View view14 = fragment2.mView;
                        viewGroup2.startViewTransition(view14);
                        ViewGroup viewGroup4 = viewGroup2;
                        animator.addListener(new d(viewGroup4, view14, z6, n1Var3, hVar2));
                        animator.setTarget(view14);
                        animator.start();
                        hVar2.f1762b.a(new r(1, animator));
                        arrayList2 = arrayList7;
                        i11 = 1;
                        viewGroup2 = viewGroup4;
                        specialEffectsController$Operation$State2 = specialEffectsController$Operation$State5;
                    }
                }
            }
        }
        viewGroup = viewGroup2;
        arrayList6 = arrayList2;
        size2 = arrayList5.size();
        i13 = 0;
        while (i13 < size2) {
            Object obj110 = arrayList5.get(i13);
            i13++;
            hVar = (h) obj110;
            n1Var2 = hVar.f1761a;
            fragment = n1Var2.f1802c;
            if (zContainsValue) {
                if (s0.B(2)) {
                    Log.v(str, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Transitions.");
                }
                hVar.a();
            } else if (i11 != 0) {
                if (s0.B(2)) {
                    Log.v(str, "Ignoring Animation set on " + fragment + " as Animations cannot run alongside Animators.");
                }
                hVar.a();
            } else {
                view5 = fragment.mView;
                a0 a0VarC3 = hVar.c(context);
                a0VarC3.getClass();
                animation = (Animation) a0VarC3.f1692a;
                animation.getClass();
                if (n1Var2.f1800a != SpecialEffectsController$Operation$State.f1684a) {
                    view5.startAnimation(animation);
                    hVar.a();
                } else {
                    viewGroup.startViewTransition(view5);
                    b0 b0Var2 = new b0(animation, viewGroup, view5);
                    b0Var2.setAnimationListener(new f(view5, viewGroup, hVar));
                    view5.startAnimation(b0Var2);
                }
                hVar.f1762b.a(new y0(view5, viewGroup, hVar));
            }
        }
        size3 = arrayList6.size();
        i14 = 0;
        while (i14 < size3) {
            Object obj111 = arrayList6.get(i14);
            i14++;
            n1 n1Var13 = (n1) obj111;
            n1Var13.f1800a.a(n1Var13.f1802c.mView);
        }
        arrayList6.clear();
    }

    public final void d() {
        if (this.f1778e) {
            return;
        }
        ViewGroup viewGroup = this.f1774a;
        WeakHashMap weakHashMap = n0.a1.f9068a;
        if (!n0.l0.b(viewGroup)) {
            g();
            this.f1777d = false;
            return;
        }
        synchronized (this.f1775b) {
            try {
                if (!this.f1775b.isEmpty()) {
                    ArrayList arrayList = new ArrayList(this.f1776c);
                    this.f1776c.clear();
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        n1 n1Var = (n1) obj;
                        if (s0.B(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Cancelling operation " + n1Var);
                        }
                        n1Var.a();
                        if (!n1Var.f1805g) {
                            this.f1776c.add(n1Var);
                        }
                    }
                    l();
                    ArrayList arrayList2 = new ArrayList(this.f1775b);
                    this.f1775b.clear();
                    this.f1776c.addAll(arrayList2);
                    int size2 = arrayList2.size();
                    int i6 = 0;
                    while (i6 < size2) {
                        Object obj2 = arrayList2.get(i6);
                        i6++;
                        ((n1) obj2).d();
                    }
                    c(arrayList2, this.f1777d);
                    this.f1777d = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final n1 f(Fragment fragment) {
        ArrayList arrayList = this.f1775b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            n1 n1Var = (n1) obj;
            if (n1Var.f1802c.equals(fragment) && !n1Var.f) {
                return n1Var;
            }
        }
        return null;
    }

    public final void g() {
        String str;
        String str2;
        ViewGroup viewGroup = this.f1774a;
        WeakHashMap weakHashMap = n0.a1.f9068a;
        boolean zB = n0.l0.b(viewGroup);
        synchronized (this.f1775b) {
            try {
                l();
                ArrayList arrayList = this.f1775b;
                int size = arrayList.size();
                int i3 = 0;
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ((n1) obj).d();
                }
                ArrayList arrayList2 = new ArrayList(this.f1776c);
                int size2 = arrayList2.size();
                int i7 = 0;
                while (i7 < size2) {
                    Object obj2 = arrayList2.get(i7);
                    i7++;
                    n1 n1Var = (n1) obj2;
                    if (s0.B(2)) {
                        StringBuilder sb = new StringBuilder();
                        sb.append("SpecialEffectsController: ");
                        if (zB) {
                            str2 = "";
                        } else {
                            str2 = "Container " + this.f1774a + " is not attached to window. ";
                        }
                        sb.append(str2);
                        sb.append("Cancelling running operation ");
                        sb.append(n1Var);
                        Log.v("FragmentManager", sb.toString());
                    }
                    n1Var.a();
                }
                ArrayList arrayList3 = new ArrayList(this.f1775b);
                int size3 = arrayList3.size();
                while (i3 < size3) {
                    Object obj3 = arrayList3.get(i3);
                    i3++;
                    n1 n1Var2 = (n1) obj3;
                    if (s0.B(2)) {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("SpecialEffectsController: ");
                        if (zB) {
                            str = "";
                        } else {
                            str = "Container " + this.f1774a + " is not attached to window. ";
                        }
                        sb2.append(str);
                        sb2.append("Cancelling pending operation ");
                        sb2.append(n1Var2);
                        Log.v("FragmentManager", sb2.toString());
                    }
                    n1Var2.a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void j() {
        synchronized (this.f1775b) {
            try {
                l();
                this.f1778e = false;
                for (int size = this.f1775b.size() - 1; size >= 0; size--) {
                    n1 n1Var = (n1) this.f1775b.get(size);
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$StateC = SpecialEffectsController$Operation$State.c(n1Var.f1802c.mView);
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State = n1Var.f1800a;
                    SpecialEffectsController$Operation$State specialEffectsController$Operation$State2 = SpecialEffectsController$Operation$State.f1685b;
                    if (specialEffectsController$Operation$State == specialEffectsController$Operation$State2 && specialEffectsController$Operation$StateC != specialEffectsController$Operation$State2) {
                        this.f1778e = n1Var.f1802c.isPostponed();
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void l() {
        ArrayList arrayList = this.f1775b;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            n1 n1Var = (n1) obj;
            if (n1Var.f1801b == SpecialEffectsController$Operation$LifecycleImpact.f1681b) {
                n1Var.c(SpecialEffectsController$Operation$State.b(n1Var.f1802c.requireView().getVisibility()), SpecialEffectsController$Operation$LifecycleImpact.f1680a);
            }
        }
    }
}
