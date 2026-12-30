package com.google.android.gms.common.api.internal;

import a3.c0;
import a3.d;
import a3.d0;
import a3.e;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.a;
import androidx.fragment.app.s0;
import c3.m;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class LifecycleCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3413a;

    public LifecycleCallback(e eVar) {
        this.f3413a = eVar;
    }

    public static e b(Activity activity) {
        c0 c0Var;
        d0 d0Var;
        m.e(activity, "Activity must not be null");
        if (!(activity instanceof FragmentActivity)) {
            WeakHashMap weakHashMap = c0.f101d;
            WeakReference weakReference = (WeakReference) weakHashMap.get(activity);
            if (weakReference != null && (c0Var = (c0) weakReference.get()) != null) {
                return c0Var;
            }
            try {
                c0 c0Var2 = (c0) activity.getFragmentManager().findFragmentByTag("LifecycleFragmentImpl");
                if (c0Var2 == null || c0Var2.isRemoving()) {
                    c0Var2 = new c0();
                    activity.getFragmentManager().beginTransaction().add(c0Var2, "LifecycleFragmentImpl").commitAllowingStateLoss();
                }
                weakHashMap.put(activity, new WeakReference(c0Var2));
                return c0Var2;
            } catch (ClassCastException e7) {
                throw new IllegalStateException("Fragment with tag LifecycleFragmentImpl is not a LifecycleFragmentImpl", e7);
            }
        }
        FragmentActivity fragmentActivity = (FragmentActivity) activity;
        WeakHashMap weakHashMap2 = d0.f105d;
        WeakReference weakReference2 = (WeakReference) weakHashMap2.get(fragmentActivity);
        if (weakReference2 != null && (d0Var = (d0) weakReference2.get()) != null) {
            return d0Var;
        }
        try {
            d0 d0Var2 = (d0) fragmentActivity.getSupportFragmentManager().w("SupportLifecycleFragmentImpl");
            if (d0Var2 == null || d0Var2.isRemoving()) {
                d0Var2 = new d0();
                s0 supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                a aVar = new a(supportFragmentManager);
                aVar.c(0, d0Var2, "SupportLifecycleFragmentImpl", 1);
                aVar.e(true);
            }
            weakHashMap2.put(fragmentActivity, new WeakReference(d0Var2));
            return d0Var2;
        } catch (ClassCastException e8) {
            throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", e8);
        }
    }

    @Keep
    private static e getChimeraLifecycleFragmentImpl(d dVar) {
        throw new IllegalStateException("Method not available in SDK.");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [a3.e, java.lang.Object] */
    public final Activity a() {
        Activity activityC = this.f3413a.c();
        m.d(activityC);
        return activityC;
    }

    public void c(int i3, int i6, Intent intent) {
    }

    public void d(Bundle bundle) {
    }

    public void e() {
    }

    public void f(Bundle bundle) {
    }

    public void g() {
    }

    public void h() {
    }
}
