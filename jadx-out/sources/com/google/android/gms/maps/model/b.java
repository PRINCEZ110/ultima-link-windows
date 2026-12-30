package com.google.android.gms.maps.model;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iR0 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
        PinConfig.Glyph glyph = null;
        int iB0 = 0;
        int iB1 = 0;
        while (parcel.dataPosition() < iR0) {
            int i3 = parcel.readInt();
            char c2 = (char) i3;
            if (c2 == 2) {
                iB0 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
            } else if (c2 == 3) {
                iB1 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
            } else if (c2 != 4) {
                no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i3);
            } else {
                glyph = (PinConfig.Glyph) no.nordicsemi.android.support.v18.scanner.b.s(parcel, i3, PinConfig.Glyph.CREATOR);
            }
        }
        no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR0);
        return new PinConfig(iB0, iB1, glyph);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new PinConfig[i3];
    }
}
