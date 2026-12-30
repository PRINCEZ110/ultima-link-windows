package com.google.android.gms.common.api.internal;

import a0.g;
import a0.u;
import a3.i;
import android.app.AlertDialog;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import p3.e;

/* JADX INFO: loaded from: classes.dex */
public final class zabx extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f3414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final u f3415b;

    public zabx(u uVar) {
        this.f3415b = uVar;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        Uri data = intent.getData();
        if ("com.google.android.gms".equals(data != null ? data.getSchemeSpecificPart() : null)) {
            u uVar = this.f3415b;
            i iVar = (i) ((g) uVar.f39c).f7c;
            iVar.f112c.set(null);
            e eVar = iVar.f115g.f99n;
            eVar.sendMessage(eVar.obtainMessage(3));
            AlertDialog alertDialog = (AlertDialog) uVar.f38b;
            if (alertDialog.isShowing()) {
                alertDialog.dismiss();
            }
            synchronized (this) {
                try {
                    Context context2 = this.f3414a;
                    if (context2 != null) {
                        context2.unregisterReceiver(this);
                    }
                    this.f3414a = null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
