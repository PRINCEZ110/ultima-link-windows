package j3;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.server.converter.zaa;
import com.google.android.gms.common.server.response.FastJsonResponse$Field;
import no.nordicsemi.android.support.v18.scanner.b;

/* JADX INFO: loaded from: classes.dex */
public final class a implements Parcelable.Creator {
    @Override // android.os.Parcelable.Creator
    public final Object createFromParcel(Parcel parcel) {
        int iR0 = b.r0(parcel);
        String strT = null;
        String strT2 = null;
        zaa zaaVar = null;
        int iB0 = 0;
        int iB1 = 0;
        boolean zT = false;
        int iB2 = 0;
        boolean zT2 = false;
        int iB3 = 0;
        while (parcel.dataPosition() < iR0) {
            int i3 = parcel.readInt();
            switch ((char) i3) {
                case 1:
                    iB0 = b.b0(parcel, i3);
                    break;
                case 2:
                    iB1 = b.b0(parcel, i3);
                    break;
                case 3:
                    zT = b.T(parcel, i3);
                    break;
                case 4:
                    iB2 = b.b0(parcel, i3);
                    break;
                case 5:
                    zT2 = b.T(parcel, i3);
                    break;
                case 6:
                    strT = b.t(parcel, i3);
                    break;
                case 7:
                    iB3 = b.b0(parcel, i3);
                    break;
                case '\b':
                    strT2 = b.t(parcel, i3);
                    break;
                case '\t':
                    zaaVar = (zaa) b.s(parcel, i3, zaa.CREATOR);
                    break;
                default:
                    b.o0(parcel, i3);
                    break;
            }
        }
        b.C(parcel, iR0);
        return new FastJsonResponse$Field(iB0, iB1, zT, iB2, zT2, strT, iB3, strT2, zaaVar);
    }

    @Override // android.os.Parcelable.Creator
    public final /* synthetic */ Object[] newArray(int i3) {
        return new FastJsonResponse$Field[i3];
    }
}
