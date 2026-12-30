package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.databinding.n;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class ScanResult implements Parcelable {
    public static final Parcelable.Creator<ScanResult> CREATOR = new n(28);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothDevice f9281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f9282b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9283c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f9284d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9285e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f9286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9287h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9288i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f9289j;

    public ScanResult(BluetoothDevice bluetoothDevice, l lVar, int i3, long j2) {
        this.f9281a = bluetoothDevice;
        this.f9282b = lVar;
        this.f9283c = i3;
        this.f9284d = j2;
        this.f9285e = 17;
        this.f = 1;
        this.f9286g = 0;
        this.f9287h = 255;
        this.f9288i = 127;
        this.f9289j = 0;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && ScanResult.class == obj.getClass()) {
            ScanResult scanResult = (ScanResult) obj;
            if (o3.e.e(this.f9281a, scanResult.f9281a) && this.f9283c == scanResult.f9283c && o3.e.e(this.f9282b, scanResult.f9282b) && this.f9284d == scanResult.f9284d && this.f9285e == scanResult.f9285e && this.f == scanResult.f && this.f9286g == scanResult.f9286g && this.f9287h == scanResult.f9287h && this.f9288i == scanResult.f9288i && this.f9289j == scanResult.f9289j) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f9281a, Integer.valueOf(this.f9283c), this.f9282b, Long.valueOf(this.f9284d), Integer.valueOf(this.f9285e), Integer.valueOf(this.f), Integer.valueOf(this.f9286g), Integer.valueOf(this.f9287h), Integer.valueOf(this.f9288i), Integer.valueOf(this.f9289j)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ScanResult{device=");
        sb.append(this.f9281a);
        sb.append(", scanRecord=");
        l lVar = this.f9282b;
        sb.append(lVar == null ? "null" : lVar.toString());
        sb.append(", rssi=");
        sb.append(this.f9283c);
        sb.append(", timestampNanos=");
        sb.append(this.f9284d);
        sb.append(", eventType=");
        sb.append(this.f9285e);
        sb.append(", primaryPhy=");
        sb.append(this.f);
        sb.append(", secondaryPhy=");
        sb.append(this.f9286g);
        sb.append(", advertisingSid=");
        sb.append(this.f9287h);
        sb.append(", txPower=");
        sb.append(this.f9288i);
        sb.append(", periodicAdvertisingInterval=");
        return a3.n.k(sb, this.f9289j, '}');
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        this.f9281a.writeToParcel(parcel, i3);
        l lVar = this.f9282b;
        if (lVar != null) {
            parcel.writeInt(1);
            parcel.writeByteArray(lVar.f9347g);
        } else {
            parcel.writeInt(0);
        }
        parcel.writeInt(this.f9283c);
        parcel.writeLong(this.f9284d);
        parcel.writeInt(this.f9285e);
        parcel.writeInt(this.f);
        parcel.writeInt(this.f9286g);
        parcel.writeInt(this.f9287h);
        parcel.writeInt(this.f9288i);
        parcel.writeInt(this.f9289j);
    }

    public ScanResult(BluetoothDevice bluetoothDevice, int i3, int i6, int i7, int i8, int i9, int i10, int i11, l lVar, long j2) {
        this.f9281a = bluetoothDevice;
        this.f9285e = i3;
        this.f = i6;
        this.f9286g = i7;
        this.f9287h = i8;
        this.f9288i = i9;
        this.f9283c = i10;
        this.f9289j = i11;
        this.f9282b = lVar;
        this.f9284d = j2;
    }

    public ScanResult(Parcel parcel) {
        this.f9281a = (BluetoothDevice) BluetoothDevice.CREATOR.createFromParcel(parcel);
        if (parcel.readInt() == 1) {
            this.f9282b = l.a(parcel.createByteArray());
        }
        this.f9283c = parcel.readInt();
        this.f9284d = parcel.readLong();
        this.f9285e = parcel.readInt();
        this.f = parcel.readInt();
        this.f9286g = parcel.readInt();
        this.f9287h = parcel.readInt();
        this.f9288i = parcel.readInt();
        this.f9289j = parcel.readInt();
    }
}
