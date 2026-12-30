package com.google.android.gms.common.api;

import a0.u;
import a3.i;
import a3.v;
import a3.x;
import a3.y;
import android.content.Context;
import android.os.Build;
import android.os.Looper;
import androidx.appcompat.app.u0;
import c3.m;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.yscoco.kanha.ui.DeviceFindActivity;
import java.util.Collections;
import java.util.Set;
import y3.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f3406a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f3407b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f3408c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b f3409d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final a3.a f3410e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final z2.e f3411g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final a3.c f3412h;

    public e(Context context, DeviceFindActivity deviceFindActivity, u uVar, b bVar, d dVar) {
        m.e(context, "Null context is not permitted.");
        m.e(uVar, "Api must not be null.");
        m.e(dVar, "Settings must not be null; use Settings.DEFAULT_SETTINGS instead.");
        Context applicationContext = context.getApplicationContext();
        m.e(applicationContext, "The provided context did not have an application context.");
        this.f3406a = applicationContext;
        String attributionTag = Build.VERSION.SDK_INT >= 30 ? context.getAttributionTag() : null;
        this.f3407b = attributionTag;
        this.f3408c = uVar;
        this.f3409d = bVar;
        a3.a aVar = new a3.a(uVar, bVar, attributionTag);
        this.f3410e = aVar;
        a3.c cVarG = a3.c.g(applicationContext);
        this.f3412h = cVarG;
        this.f = cVarG.f94h.getAndIncrement();
        this.f3411g = dVar.f3405a;
        if (deviceFindActivity != null && Looper.myLooper() == Looper.getMainLooper()) {
            a3.e eVarB = LifecycleCallback.b(deviceFindActivity);
            i iVar = (i) eVarB.b(i.class, "ConnectionlessLifecycleHelper");
            if (iVar == null) {
                Object obj = z2.b.f11135c;
                iVar = new i(eVarB, cVarG);
            }
            iVar.f.add(aVar);
            cVarG.a(iVar);
        }
        p3.e eVar = cVarG.f99n;
        eVar.sendMessage(eVar.obtainMessage(7, this));
    }

    public final u0 a() {
        u0 u0Var = new u0(6, false);
        Set set = Collections.EMPTY_SET;
        if (((p.c) u0Var.f422b) == null) {
            u0Var.f422b = new p.c(0);
        }
        ((p.c) u0Var.f422b).addAll(set);
        Context context = this.f3406a;
        u0Var.f424d = context.getClass().getName();
        u0Var.f423c = context.getPackageName();
        return u0Var;
    }

    public final j b(int i3, x xVar) {
        y3.c cVar = new y3.c();
        a3.c cVar2 = this.f3412h;
        cVar2.getClass();
        cVar2.f(cVar, xVar.f163b, this);
        v vVar = new v(new y(i3, xVar, cVar, this.f3411g), cVar2.f95i.get(), this);
        p3.e eVar = cVar2.f99n;
        eVar.sendMessage(eVar.obtainMessage(4, vVar));
        return cVar.f10894a;
    }
}
