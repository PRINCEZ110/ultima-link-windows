package com.blankj.utilcode.util;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class NetworkUtils$NetworkChangedReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public NetworkUtils$NetworkType f3142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f3143b = new HashSet();

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
            p.f3196a.postDelayed(new a3.l(11, this), 1000L);
        }
    }
}
