package com.google.android.gms.internal.location;

import a3.o;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import androidx.appcompat.widget.z;
import com.google.android.gms.common.Feature;

/* JADX INFO: loaded from: classes.dex */
public final class g extends c3.c {
    public final p.k A;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final p.k f3570y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final p.k f3571z;

    public g(Context context, Looper looper, z zVar, o oVar, o oVar2) {
        super(context, looper, 23, zVar, oVar, oVar2);
        this.f3570y = new p.k();
        this.f3571z = new p.k();
        this.A = new p.k();
    }

    @Override // com.google.android.gms.common.api.c
    public final int f() {
        return 11717000;
    }

    @Override // c3.c
    public final IInterface l(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.location.internal.IGoogleLocationManagerService");
        return iInterfaceQueryLocalInterface instanceof l ? (l) iInterfaceQueryLocalInterface : new l(iBinder, "com.google.android.gms.location.internal.IGoogleLocationManagerService", 0);
    }

    @Override // c3.c
    public final Feature[] m() {
        return s3.b.f10131c;
    }

    @Override // c3.c
    public final String p() {
        return "com.google.android.gms.location.internal.IGoogleLocationManagerService";
    }

    @Override // c3.c
    public final String q() {
        return "com.google.android.location.internal.GoogleLocationManagerService.START";
    }

    @Override // c3.c
    public final void s() {
        System.currentTimeMillis();
        synchronized (this.f3570y) {
            this.f3570y.clear();
        }
        synchronized (this.f3571z) {
            this.f3571z.clear();
        }
        synchronized (this.A) {
            this.A.clear();
        }
    }

    public final boolean v(Feature feature) {
        Feature feature2;
        Feature[] featureArrH = h();
        if (featureArrH != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= featureArrH.length) {
                    feature2 = null;
                    break;
                }
                feature2 = featureArrH[i3];
                if (feature.f3389a.equals(feature2.f3389a)) {
                    break;
                }
                i3++;
            }
            if (feature2 != null && feature2.R() >= feature.R()) {
                return true;
            }
        }
        return false;
    }
}
