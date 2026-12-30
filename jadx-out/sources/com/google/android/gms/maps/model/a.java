package com.google.android.gms.maps.model;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import n3.d;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iR0 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
        int iB0 = 0;
        int iB1 = 0;
        String strT = null;
        IBinder iBinderZ = null;
        while (parcel.dataPosition() < iR0) {
            int i3 = parcel.readInt();
            char c2 = (char) i3;
            if (c2 == 2) {
                strT = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i3);
            } else if (c2 == 3) {
                iBinderZ = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i3);
            } else if (c2 == 4) {
                iB0 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
            } else if (c2 != 5) {
                no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i3);
            } else {
                iB1 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
            }
        }
        no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR0);
        PinConfig.Glyph glyph = new PinConfig.Glyph();
        glyph.f3846c = -5041134;
        glyph.f3847d = -16777216;
        glyph.f3844a = strT;
        glyph.f3845b = iBinderZ != null ? new t4.b(d.g(iBinderZ)) : null;
        glyph.f3846c = iB0;
        glyph.f3847d = iB1;
        return glyph;
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new PinConfig.Glyph[i3];
    }
}
