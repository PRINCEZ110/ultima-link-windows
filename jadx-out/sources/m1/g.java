package m1;

import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends n {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String[] f8980y = {"android:visibility:visibility", "android:visibility:parent"};

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final int f8981x;

    public g(int i3) {
        this();
        this.f8981x = i3;
    }

    public static void H(u uVar) {
        View view = uVar.f9030b;
        int visibility = view.getVisibility();
        HashMap map = uVar.f9029a;
        map.put("android:visibility:visibility", Integer.valueOf(visibility));
        map.put("android:visibility:parent", view.getParent());
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        map.put("android:visibility:screenLocation", iArr);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0052  */
    /* JADX WARN: Code duplicated, block: B:7:0x002f  */
    public static b0 J(u uVar, u uVar2) {
        b0 b0Var = new b0();
        b0Var.f8961a = false;
        b0Var.f8962b = false;
        if (uVar != null) {
            HashMap map = uVar.f9029a;
            if (map.containsKey("android:visibility:visibility")) {
                b0Var.f8963c = ((Integer) map.get("android:visibility:visibility")).intValue();
                b0Var.f8965e = (ViewGroup) map.get("android:visibility:parent");
            } else {
                b0Var.f8963c = -1;
                b0Var.f8965e = null;
            }
        } else {
            b0Var.f8963c = -1;
            b0Var.f8965e = null;
        }
        if (uVar2 != null) {
            HashMap map2 = uVar2.f9029a;
            if (map2.containsKey("android:visibility:visibility")) {
                b0Var.f8964d = ((Integer) map2.get("android:visibility:visibility")).intValue();
                b0Var.f = (ViewGroup) map2.get("android:visibility:parent");
            } else {
                b0Var.f8964d = -1;
                b0Var.f = null;
            }
        } else {
            b0Var.f8964d = -1;
            b0Var.f = null;
        }
        if (uVar != null && uVar2 != null) {
            int i3 = b0Var.f8963c;
            int i6 = b0Var.f8964d;
            if (i3 != i6 || b0Var.f8965e != b0Var.f) {
                if (i3 != i6) {
                    if (i3 == 0) {
                        b0Var.f8962b = false;
                        b0Var.f8961a = true;
                        return b0Var;
                    }
                    if (i6 == 0) {
                        b0Var.f8962b = true;
                        b0Var.f8961a = true;
                        return b0Var;
                    }
                } else {
                    if (b0Var.f == null) {
                        b0Var.f8962b = false;
                        b0Var.f8961a = true;
                        return b0Var;
                    }
                    if (b0Var.f8965e == null) {
                        b0Var.f8962b = true;
                        b0Var.f8961a = true;
                        return b0Var;
                    }
                }
            }
        } else {
            if (uVar == null && b0Var.f8964d == 0) {
                b0Var.f8962b = true;
                b0Var.f8961a = true;
                return b0Var;
            }
            if (uVar2 == null && b0Var.f8963c == 0) {
                b0Var.f8962b = false;
                b0Var.f8961a = true;
            }
        }
        return b0Var;
    }

    public final ObjectAnimator I(View view, float f, float f3) {
        if (f == f3) {
            return null;
        }
        v.f9032a.g0(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, v.f9033b, f3);
        objectAnimatorOfFloat.addListener(new f5.e(view));
        a(new f(0, view));
        return objectAnimatorOfFloat;
    }

    @Override // m1.n
    public final void d(u uVar) {
        H(uVar);
    }

    @Override // m1.n
    public final void g(u uVar) {
        H(uVar);
        uVar.f9029a.put("android:fade:transitionAlpha", Float.valueOf(v.f9032a.f0(uVar.f9030b)));
    }

    /* JADX WARN: Code duplicated, block: B:58:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f1  */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (J(n(r3, false), q(r3, false)).f8961a != false) goto L9;
     */
    @Override // m1.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.animation.Animator k(android.view.ViewGroup r18, m1.u r19, m1.u r20) {
        /*
            Method dump skipped, instruction units count: 397
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: m1.g.k(android.view.ViewGroup, m1.u, m1.u):android.animation.Animator");
    }

    @Override // m1.n
    public final String[] p() {
        return f8980y;
    }

    @Override // m1.n
    public final boolean r(u uVar, u uVar2) {
        if (uVar == null && uVar2 == null) {
            return false;
        }
        if (uVar != null && uVar2 != null && uVar2.f9029a.containsKey("android:visibility:visibility") != uVar.f9029a.containsKey("android:visibility:visibility")) {
            return false;
        }
        b0 b0VarJ = J(uVar, uVar2);
        if (b0VarJ.f8961a) {
            return b0VarJ.f8963c == 0 || b0VarJ.f8964d == 0;
        }
        return false;
    }

    public g() {
        this.f8981x = 3;
    }
}
