package z2;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.versionedparcelable.ParcelImpl;
import com.google.android.gms.common.zzs;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Parcelable.Creator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11159a;

    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        switch (this.f11159a) {
            case 0:
                int iR0 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
                boolean zT = false;
                String strT = null;
                IBinder iBinderZ = null;
                boolean zT2 = false;
                while (parcel.dataPosition() < iR0) {
                    int i3 = parcel.readInt();
                    char c2 = (char) i3;
                    if (c2 == 1) {
                        strT = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i3);
                    } else if (c2 == 2) {
                        iBinderZ = no.nordicsemi.android.support.v18.scanner.b.Z(parcel, i3);
                    } else if (c2 == 3) {
                        zT = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i3);
                    } else if (c2 != 4) {
                        no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i3);
                    } else {
                        zT2 = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i3);
                    }
                }
                no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR0);
                return new zzs(strT, iBinderZ, zT, zT2);
            default:
                return new ParcelImpl(parcel);
        }
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i3) {
        switch (this.f11159a) {
            case 0:
                return new zzs[i3];
            default:
                return new ParcelImpl[i3];
        }
    }
}
