package com.jieli.bluetooth.bean.settings.v0;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SDKConfigure implements IDataOp, Parcelable {
    public static final Parcelable.Creator<SDKConfigure> CREATOR = new Parcelable.Creator<SDKConfigure>() { // from class: com.jieli.bluetooth.bean.settings.v0.SDKConfigure.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SDKConfigure createFromParcel(Parcel parcel) {
            return new SDKConfigure(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SDKConfigure[] newArray(int i3) {
            return new SDKConfigure[i3];
        }
    };
    public static final int TYPE_SUPPORT_GIF = 0;
    private boolean isSupportGif;

    public SDKConfigure() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean isSupportGif() {
        return this.isSupportGif;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        this.isSupportGif = CHexConver.checkBitValue(bArr[0], 0);
        return 1;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(CHexConver.setBitValue((byte) 0, 0, this.isSupportGif));
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return n.n(new StringBuilder("SDKConfigure{isSupportGif="), this.isSupportGif, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.isSupportGif ? (byte) 1 : (byte) 0);
    }

    public SDKConfigure(Parcel parcel) {
        this.isSupportGif = parcel.readByte() != 0;
    }
}
