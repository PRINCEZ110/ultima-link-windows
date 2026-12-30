package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import java.util.Arrays;
import o3.e;
import s3.d;

/* JADX INFO: loaded from: classes.dex */
public class DeviceOrientation extends AbstractSafeParcelable {
    public static final Parcelable.Creator<DeviceOrientation> CREATOR = new d(10);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float[] f3674a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3675b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3676c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f3677d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final byte f3678e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float f3679g;

    public DeviceOrientation(float[] fArr, float f, float f3, long j2, byte b3, float f7, float f8) {
        if (!(fArr != null && fArr.length == 4)) {
            throw new IllegalArgumentException("Input attitude array should be of length 4.");
        }
        if (!((Float.isNaN(fArr[0]) || Float.isNaN(fArr[1]) || Float.isNaN(fArr[2]) || Float.isNaN(fArr[3])) ? false : true)) {
            throw new IllegalArgumentException("Input attitude cannot contain NaNs.");
        }
        if (f < 0.0f || f >= 360.0f) {
            throw new IllegalArgumentException();
        }
        if (f3 < 0.0f || f3 > 180.0f) {
            throw new IllegalArgumentException();
        }
        if (f8 < 0.0f || f8 > 180.0f) {
            throw new IllegalArgumentException();
        }
        if (j2 < 0) {
            throw new IllegalArgumentException();
        }
        this.f3674a = fArr;
        this.f3675b = f;
        this.f3676c = f3;
        this.f = f7;
        this.f3679g = f8;
        this.f3677d = j2;
        this.f3678e = (byte) (((byte) (((byte) (b3 | 16)) | 4)) | 8);
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof DeviceOrientation) {
                DeviceOrientation deviceOrientation = (DeviceOrientation) obj;
                byte b3 = deviceOrientation.f3678e;
                byte b5 = this.f3678e;
                boolean z4 = ((b5 & 32) != 0) == ((b3 & 32) != 0) && ((b5 & 32) == 0 || Float.compare(this.f, deviceOrientation.f) == 0);
                boolean z6 = ((b5 & 64) != 0) == ((b3 & 64) != 0) && ((b5 & 64) == 0 || Float.compare(this.f3679g, deviceOrientation.f3679g) == 0);
                if (Float.compare(this.f3675b, deviceOrientation.f3675b) != 0 || Float.compare(this.f3676c, deviceOrientation.f3676c) != 0 || !z4 || !z6 || this.f3677d != deviceOrientation.f3677d || !Arrays.equals(this.f3674a, deviceOrientation.f3674a)) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f3675b), Float.valueOf(this.f3676c), Float.valueOf(this.f3679g), Long.valueOf(this.f3677d), this.f3674a, Byte.valueOf(this.f3678e)});
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DeviceOrientation[attitude=");
        sb.append(Arrays.toString(this.f3674a));
        sb.append(", headingDegrees=");
        sb.append(this.f3675b);
        sb.append(", headingErrorDegrees=");
        sb.append(this.f3676c);
        if ((this.f3678e & 64) != 0) {
            sb.append(", conservativeHeadingErrorDegrees=");
            sb.append(this.f3679g);
        }
        sb.append(", elapsedRealtimeNs=");
        sb.append(this.f3677d);
        sb.append(']');
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        int iT = e.T(parcel, 20293);
        float[] fArr = (float[]) this.f3674a.clone();
        int iT2 = e.T(parcel, 1);
        parcel.writeFloatArray(fArr);
        e.V(parcel, iT2);
        e.X(parcel, 4, 4);
        parcel.writeFloat(this.f3675b);
        e.X(parcel, 5, 4);
        parcel.writeFloat(this.f3676c);
        e.X(parcel, 6, 8);
        parcel.writeLong(this.f3677d);
        e.X(parcel, 7, 4);
        parcel.writeInt(this.f3678e);
        e.X(parcel, 8, 4);
        parcel.writeFloat(this.f);
        e.X(parcel, 9, 4);
        parcel.writeFloat(this.f3679g);
        e.V(parcel, iT);
    }
}
