package com.google.android.gms.internal.location;

import a0.u;
import a3.v;
import a3.z;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes.dex */
public final class d extends com.google.android.gms.common.api.e implements s3.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final u f3567i = new u("LocationServices.API", new c(0), new z2.e(10));

    public final y3.j c(s3.b bVar) {
        String simpleName = s3.b.class.getSimpleName();
        if (TextUtils.isEmpty(simpleName)) {
            throw new IllegalArgumentException("Listener type must not be empty");
        }
        a3.f fVar = new a3.f(bVar, simpleName);
        a3.c cVar = this.f3412h;
        cVar.getClass();
        y3.c cVar2 = new y3.c();
        cVar.f(cVar2, 2418, this);
        v vVar = new v(new z(fVar, cVar2), cVar.f95i.get(), this);
        p3.e eVar = cVar.f99n;
        eVar.sendMessage(eVar.obtainMessage(13, vVar));
        y3.j jVar = cVar2.f10894a;
        jVar.getClass();
        y3.j jVar2 = new y3.j();
        jVar.f10905b.a(new y3.e(jVar2));
        jVar.g();
        return jVar2;
    }
}
