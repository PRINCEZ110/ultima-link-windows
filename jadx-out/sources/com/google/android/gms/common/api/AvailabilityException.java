package com.google.android.gms.common.api;

import android.text.TextUtils;
import c3.m;
import com.google.android.gms.common.ConnectionResult;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class AvailabilityException extends Exception {
    private final p.b zaa;

    @Override // java.lang.Throwable
    public final String getMessage() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((p.h) this.zaa.keySet()).iterator();
        boolean z4 = true;
        while (true) {
            p.g gVar = (p.g) it;
            if (!gVar.hasNext()) {
                break;
            }
            a3.a aVar = (a3.a) gVar.next();
            ConnectionResult connectionResult = (ConnectionResult) this.zaa.getOrDefault(aVar, null);
            m.d(connectionResult);
            z4 &= !(connectionResult.f3386b == 0);
            arrayList.add(((String) aVar.f70b.f39c) + ": " + String.valueOf(connectionResult));
        }
        StringBuilder sb = new StringBuilder();
        if (z4) {
            sb.append("None of the queried APIs are available. ");
        } else {
            sb.append("Some of the queried APIs are unavailable. ");
        }
        sb.append(TextUtils.join("; ", arrayList));
        return sb.toString();
    }
}
