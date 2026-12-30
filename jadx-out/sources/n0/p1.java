package n0;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class p1 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f9122a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f9123b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ArrayList f9124c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashMap f9125d;

    public p1(h hVar) {
        super(0);
        this.f9125d = new HashMap();
        this.f9122a = hVar;
    }

    public final s1 a(WindowInsetsAnimation windowInsetsAnimation) {
        s1 s1Var = (s1) this.f9125d.get(windowInsetsAnimation);
        if (s1Var == null) {
            s1Var = new s1(0, null, 0L);
            if (Build.VERSION.SDK_INT >= 30) {
                s1Var.f9136a = new q1(windowInsetsAnimation);
            }
            this.f9125d.put(windowInsetsAnimation, s1Var);
        }
        return s1Var;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        ((View) this.f9122a.f9101e).setTranslationY(0.0f);
        this.f9125d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        a(windowInsetsAnimation);
        h hVar = this.f9122a;
        View view = (View) hVar.f9101e;
        int[] iArr = (int[]) hVar.f;
        view.getLocationOnScreen(iArr);
        hVar.f9099c = iArr[1];
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f9124c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f9124c = arrayList2;
            this.f9123b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimation = (WindowInsetsAnimation) list.get(size);
            s1 s1VarA = a(windowInsetsAnimation);
            s1VarA.f9136a.d(windowInsetsAnimation.getFraction());
            this.f9124c.add(s1VarA);
        }
        g2 g2VarH = g2.h(null, windowInsets);
        this.f9122a.g(g2VarH, this.f9123b);
        return g2VarH.g();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        a(windowInsetsAnimation);
        e0.c cVarF = q1.f(bounds);
        e0.c cVarE = q1.e(bounds);
        h hVar = this.f9122a;
        View view = (View) hVar.f9101e;
        int[] iArr = (int[]) hVar.f;
        view.getLocationOnScreen(iArr);
        int i3 = hVar.f9099c - iArr[1];
        hVar.f9100d = i3;
        view.setTranslationY(i3);
        o1.c();
        return o1.a(cVarF.d(), cVarE.d());
    }
}
