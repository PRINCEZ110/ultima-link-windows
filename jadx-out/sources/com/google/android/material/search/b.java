package com.google.android.material.search;

import android.view.View;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityManager;
import j.c0;
import java.util.WeakHashMap;
import n0.a1;
import n0.l0;

/* JADX INFO: loaded from: classes.dex */
public final class b implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4716b;

    public /* synthetic */ b(int i3, Object obj) {
        this.f4715a = i3;
        this.f4716b = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i3 = this.f4715a;
        Object obj = this.f4716b;
        switch (i3) {
            case 0:
                SearchBar searchBar = (SearchBar) obj;
                o0.c.a(searchBar.f4678l0, searchBar.f4679m0);
                break;
            case 1:
                com.google.android.material.textfield.n nVar = (com.google.android.material.textfield.n) obj;
                AccessibilityManager accessibilityManager = nVar.f4981t;
                if (nVar.f4982u != null && accessibilityManager != null) {
                    WeakHashMap weakHashMap = a1.f9068a;
                    if (l0.b(nVar)) {
                        o0.c.a(accessibilityManager, nVar.f4982u);
                    }
                    break;
                }
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        AccessibilityManager accessibilityManager;
        switch (this.f4715a) {
            case 0:
                SearchBar searchBar = (SearchBar) this.f4716b;
                o0.c.b(searchBar.f4678l0, searchBar.f4679m0);
                break;
            case 1:
                com.google.android.material.textfield.n nVar = (com.google.android.material.textfield.n) this.f4716b;
                o0.d dVar = nVar.f4982u;
                if (dVar != null && (accessibilityManager = nVar.f4981t) != null) {
                    o0.c.b(accessibilityManager, dVar);
                    break;
                }
                break;
            case 2:
                j.e eVar = (j.e) this.f4716b;
                ViewTreeObserver viewTreeObserver = eVar.f8745x;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        eVar.f8745x = view.getViewTreeObserver();
                    }
                    eVar.f8745x.removeGlobalOnLayoutListener(eVar.f8731i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            default:
                c0 c0Var = (c0) this.f4716b;
                ViewTreeObserver viewTreeObserver2 = c0Var.f8715o;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        c0Var.f8715o = view.getViewTreeObserver();
                    }
                    c0Var.f8715o.removeGlobalOnLayoutListener(c0Var.f8710i);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }
}
