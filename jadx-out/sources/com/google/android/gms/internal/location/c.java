package com.google.android.gms.internal.location;

import a3.o;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.appcompat.widget.z;

/* JADX INFO: loaded from: classes.dex */
public final class c extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f3566g;

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public com.google.android.gms.common.api.c a(Context context, Looper looper, z zVar, Object obj, com.google.android.gms.common.api.f fVar, com.google.android.gms.common.api.g gVar) {
        switch (this.f3566g) {
            case 2:
                zVar.getClass();
                Integer num = (Integer) zVar.f;
                Bundle bundle = new Bundle();
                bundle.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", null);
                if (num != null) {
                    bundle.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", num.intValue());
                }
                bundle.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", false);
                bundle.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", false);
                bundle.putString("com.google.android.gms.signin.internal.serverClientId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
                bundle.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", false);
                bundle.putString("com.google.android.gms.signin.internal.hostedDomain", null);
                bundle.putString("com.google.android.gms.signin.internal.logSessionId", null);
                bundle.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", false);
                return new x3.a(context, looper, zVar, bundle, fVar, gVar);
            case 3:
                obj.getClass();
                throw new ClassCastException();
            default:
                return super.a(context, looper, zVar, obj, fVar, gVar);
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public /* synthetic */ com.google.android.gms.common.api.c b(Context context, Looper looper, z zVar, Object obj, o oVar, o oVar2) {
        switch (this.f3566g) {
            case 0:
                return new g(context, looper, zVar, oVar, oVar2);
            case 1:
                return new e3.c(context, looper, zVar, (c3.f) obj, oVar, oVar2);
            default:
                return super.b(context, looper, zVar, obj, oVar, oVar2);
        }
    }
}
