package no.nordicsemi.android.support.v18.scanner;

import android.os.Parcel;
import android.os.ParcelUuid;
import android.os.Parcelable;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ScanFilter implements Parcelable {
    public static final Parcelable.Creator<ScanFilter> CREATOR = new v3.a(27);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9272a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9273b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ParcelUuid f9274c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ParcelUuid f9275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ParcelUuid f9276e;
    public final byte[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final byte[] f9277g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9278h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final byte[] f9279i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final byte[] f9280j;

    public ScanFilter(String str, String str2, ParcelUuid parcelUuid, ParcelUuid parcelUuid2, ParcelUuid parcelUuid3, byte[] bArr, byte[] bArr2, int i3, byte[] bArr3, byte[] bArr4) {
        this.f9272a = str;
        this.f9274c = parcelUuid;
        this.f9275d = parcelUuid2;
        this.f9273b = str2;
        this.f9276e = parcelUuid3;
        this.f = bArr;
        this.f9277g = bArr2;
        this.f9278h = i3;
        this.f9279i = bArr3;
        this.f9280j = bArr4;
    }

    public static boolean a(byte[] bArr, byte[] bArr2, byte[] bArr3) {
        if (bArr == null) {
            if (bArr3 != null) {
                return true;
            }
        } else if (bArr3 != null && bArr3.length >= bArr.length) {
            if (bArr2 == null) {
                for (int i3 = 0; i3 < bArr.length; i3++) {
                    if (bArr3[i3] == bArr[i3]) {
                    }
                }
                return true;
            }
            for (int i6 = 0; i6 < bArr.length; i6++) {
                byte b3 = bArr2[i6];
                if ((bArr3[i6] & b3) == (b3 & bArr[i6])) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ScanFilter.class == obj.getClass()) {
            ScanFilter scanFilter = (ScanFilter) obj;
            if (o3.e.e(this.f9272a, scanFilter.f9272a) && o3.e.e(this.f9273b, scanFilter.f9273b) && this.f9278h == scanFilter.f9278h && o3.e.d(this.f9279i, scanFilter.f9279i) && o3.e.d(this.f9280j, scanFilter.f9280j) && o3.e.e(this.f9276e, scanFilter.f9276e) && o3.e.d(this.f, scanFilter.f) && o3.e.d(this.f9277g, scanFilter.f9277g) && o3.e.e(this.f9274c, scanFilter.f9274c) && o3.e.e(this.f9275d, scanFilter.f9275d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9272a, this.f9273b, Integer.valueOf(this.f9278h), Integer.valueOf(Arrays.hashCode(this.f9279i)), Integer.valueOf(Arrays.hashCode(this.f9280j)), this.f9276e, Integer.valueOf(Arrays.hashCode(this.f)), Integer.valueOf(Arrays.hashCode(this.f9277g)), this.f9274c, this.f9275d});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BluetoothLeScanFilter [deviceName=");
        sb.append(this.f9272a);
        sb.append(", deviceAddress=");
        sb.append(this.f9273b);
        sb.append(", mUuid=");
        sb.append(this.f9274c);
        sb.append(", uuidMask=");
        sb.append(this.f9275d);
        sb.append(", serviceDataUuid=");
        ParcelUuid parcelUuid = this.f9276e;
        sb.append(parcelUuid == null ? "null" : parcelUuid.toString());
        sb.append(", serviceData=");
        sb.append(Arrays.toString(this.f));
        sb.append(", serviceDataMask=");
        sb.append(Arrays.toString(this.f9277g));
        sb.append(", manufacturerId=");
        sb.append(this.f9278h);
        sb.append(", manufacturerData=");
        sb.append(Arrays.toString(this.f9279i));
        sb.append(", manufacturerDataMask=");
        sb.append(Arrays.toString(this.f9280j));
        sb.append("]");
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        String str = this.f9272a;
        parcel.writeInt(str == null ? 0 : 1);
        if (str != null) {
            parcel.writeString(str);
        }
        String str2 = this.f9273b;
        parcel.writeInt(str2 == null ? 0 : 1);
        if (str2 != null) {
            parcel.writeString(str2);
        }
        ParcelUuid parcelUuid = this.f9274c;
        parcel.writeInt(parcelUuid == null ? 0 : 1);
        if (parcelUuid != null) {
            parcel.writeParcelable(parcelUuid, i3);
            ParcelUuid parcelUuid2 = this.f9275d;
            parcel.writeInt(parcelUuid2 == null ? 0 : 1);
            if (parcelUuid2 != null) {
                parcel.writeParcelable(parcelUuid2, i3);
            }
        }
        ParcelUuid parcelUuid3 = this.f9276e;
        parcel.writeInt(parcelUuid3 == null ? 0 : 1);
        if (parcelUuid3 != null) {
            parcel.writeParcelable(parcelUuid3, i3);
            byte[] bArr = this.f;
            parcel.writeInt(bArr == null ? 0 : 1);
            if (bArr != null) {
                parcel.writeInt(bArr.length);
                parcel.writeByteArray(bArr);
                byte[] bArr2 = this.f9277g;
                parcel.writeInt(bArr2 == null ? 0 : 1);
                if (bArr2 != null) {
                    parcel.writeInt(bArr2.length);
                    parcel.writeByteArray(bArr2);
                }
            }
        }
        parcel.writeInt(this.f9278h);
        byte[] bArr3 = this.f9279i;
        parcel.writeInt(bArr3 == null ? 0 : 1);
        if (bArr3 != null) {
            parcel.writeInt(bArr3.length);
            parcel.writeByteArray(bArr3);
            byte[] bArr4 = this.f9280j;
            parcel.writeInt(bArr4 == null ? 0 : 1);
            if (bArr4 != null) {
                parcel.writeInt(bArr4.length);
                parcel.writeByteArray(bArr4);
            }
        }
    }
}
