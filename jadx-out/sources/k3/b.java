package k3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.stats.WakeLockEvent;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iR0 = no.nordicsemi.android.support.v18.scanner.b.r0(parcel);
        int iB0 = 0;
        int iB1 = 0;
        int iB2 = 0;
        int iB3 = 0;
        boolean zT = false;
        String strT = null;
        ArrayList arrayListU = null;
        String strT2 = null;
        String strT3 = null;
        String strT4 = null;
        String strT5 = null;
        long jD0 = 0;
        long jD1 = 0;
        long jD2 = 0;
        float fW = 0.0f;
        while (parcel.dataPosition() < iR0) {
            int i3 = parcel.readInt();
            switch ((char) i3) {
                case 1:
                    iB0 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
                    break;
                case 2:
                    jD0 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i3);
                    break;
                case 3:
                case 7:
                case '\t':
                default:
                    no.nordicsemi.android.support.v18.scanner.b.o0(parcel, i3);
                    break;
                case 4:
                    strT = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i3);
                    break;
                case 5:
                    iB2 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
                    break;
                case 6:
                    arrayListU = no.nordicsemi.android.support.v18.scanner.b.u(parcel, i3);
                    break;
                case '\b':
                    jD1 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i3);
                    break;
                case '\n':
                    strT3 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i3);
                    break;
                case 11:
                    iB1 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
                    break;
                case '\f':
                    strT2 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i3);
                    break;
                case '\r':
                    strT4 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i3);
                    break;
                case 14:
                    iB3 = no.nordicsemi.android.support.v18.scanner.b.b0(parcel, i3);
                    break;
                case 15:
                    fW = no.nordicsemi.android.support.v18.scanner.b.W(parcel, i3);
                    break;
                case 16:
                    jD2 = no.nordicsemi.android.support.v18.scanner.b.d0(parcel, i3);
                    break;
                case 17:
                    strT5 = no.nordicsemi.android.support.v18.scanner.b.t(parcel, i3);
                    break;
                case 18:
                    zT = no.nordicsemi.android.support.v18.scanner.b.T(parcel, i3);
                    break;
            }
        }
        no.nordicsemi.android.support.v18.scanner.b.C(parcel, iR0);
        return new WakeLockEvent(iB0, jD0, iB1, strT, iB2, arrayListU, strT2, jD1, iB3, strT3, strT4, fW, jD2, strT5, zT);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new WakeLockEvent[i3];
    }
}
