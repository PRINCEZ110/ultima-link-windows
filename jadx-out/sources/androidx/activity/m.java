package androidx.activity;

import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.fragment.app.k0;
import androidx.fragment.app.s0;
import androidx.lifecycle.Lifecycle$State;
import androidx.lifecycle.r;
import androidx.lifecycle.t;
import java.util.ArrayDeque;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Runnable f240a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBackInvokedCallback f243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OnBackInvokedDispatcher f244e;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f241b = new ArrayDeque();
    public boolean f = false;

    public m(Runnable runnable) {
        this.f240a = runnable;
        if (no.nordicsemi.android.support.v18.scanner.b.L()) {
            this.f242c = new i(this);
            this.f243d = k.a(new a0.a(3, this));
        }
    }

    public final void a(r rVar, k0 k0Var) {
        androidx.lifecycle.m lifecycle = rVar.getLifecycle();
        if (((t) lifecycle).f1953c == Lifecycle$State.f1889a) {
            return;
        }
        k0Var.f1780b.add(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, k0Var));
        if (no.nordicsemi.android.support.v18.scanner.b.L()) {
            c();
            k0Var.f1781c = this.f242c;
        }
    }

    public final void b() {
        Iterator itDescendingIterator = this.f241b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            k0 k0Var = (k0) itDescendingIterator.next();
            if (k0Var.f1779a) {
                s0 s0Var = k0Var.f1782d;
                s0Var.s(true);
                if (s0Var.f1827h.f1779a) {
                    s0Var.H();
                    return;
                } else {
                    s0Var.f1826g.b();
                    return;
                }
            }
        }
        Runnable runnable = this.f240a;
        if (runnable != null) {
            runnable.run();
        }
    }

    public final void c() {
        boolean z4;
        Iterator itDescendingIterator = this.f241b.descendingIterator();
        while (true) {
            if (!itDescendingIterator.hasNext()) {
                z4 = false;
                break;
            } else if (((k0) itDescendingIterator.next()).f1779a) {
                z4 = true;
                break;
            }
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.f244e;
        if (onBackInvokedDispatcher != null) {
            if (z4 && !this.f) {
                k.b(onBackInvokedDispatcher, 0, this.f243d);
                this.f = true;
            } else {
                if (z4 || !this.f) {
                    return;
                }
                k.c(onBackInvokedDispatcher, this.f243d);
                this.f = false;
            }
        }
    }
}
