package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class AIPlatform implements IDataOp, Parcelable {
    public static final Parcelable.Creator<AIPlatform> CREATOR = new Parcelable.Creator<AIPlatform>() { // from class: com.jieli.bluetooth.bean.device.AIPlatform.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIPlatform createFromParcel(Parcel parcel) {
            return new AIPlatform(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AIPlatform[] newArray(int i3) {
            return new AIPlatform[i3];
        }
    };
    private String license;
    private int platform;

    public AIPlatform() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getLicense() {
        return this.license;
    }

    public int getPlatform() {
        return this.platform;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.platform = CHexConver.byteToInt(byteBufferWrap.get());
        if (byteBufferWrap.hasRemaining()) {
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2);
            try {
                this.license = new String(bArr2);
            } catch (Exception e7) {
                e7.printStackTrace();
            }
        }
        return bArr.length;
    }

    public AIPlatform setLicense(String str) {
        this.license = str;
        return this;
    }

    public AIPlatform setPlatform(int i3) {
        this.platform = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.platform);
            String str = this.license;
            if (str != null) {
                byteArrayOutputStream.write(str.getBytes());
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AIPlatform{platform=");
        sb.append(this.platform);
        sb.append(", license='");
        return n.m(sb, this.license, "'}");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.platform);
        parcel.writeString(this.license);
    }

    public AIPlatform(Parcel parcel) {
        this.platform = parcel.readInt();
        this.license = parcel.readString();
    }
}
