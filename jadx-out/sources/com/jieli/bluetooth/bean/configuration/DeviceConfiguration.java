package com.jieli.bluetooth.bean.configuration;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class DeviceConfiguration implements IDataOp, Parcelable {
    public static final Parcelable.Creator<DeviceConfiguration> CREATOR = new Parcelable.Creator<DeviceConfiguration>() { // from class: com.jieli.bluetooth.bean.configuration.DeviceConfiguration.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceConfiguration createFromParcel(Parcel parcel) {
            return new DeviceConfiguration(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceConfiguration[] newArray(int i3) {
            return new DeviceConfiguration[i3];
        }
    };
    public static final int FLAG_DONGLE = 3;
    public static final int FLAG_SOUND_BOX = 2;
    public static final int FLAG_TWS_HEADSET = 1;
    public static final int FLAG_WATCH = 0;
    private byte[] data;
    private int type;
    private int version;

    public DeviceConfiguration() {
        this(-1, 0, new byte[0]);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getType() {
        return this.type;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int iPosition = 0;
        this.data = new byte[0];
        if (bArr != null && bArr.length >= 2) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            this.type = CHexConver.byteToInt(byteBufferWrap.get());
            this.version = CHexConver.byteToInt(byteBufferWrap.get());
            iPosition = byteBufferWrap.position();
            if (byteBufferWrap.hasRemaining()) {
                byte[] bArr2 = new byte[byteBufferWrap.remaining()];
                this.data = bArr2;
                byteBufferWrap.get(bArr2);
                return parsePayload(this.data) + iPosition;
            }
        }
        return iPosition;
    }

    public int parsePayload(byte[] bArr) {
        return 0;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(this.version);
            byte[] bArr = this.data;
            if (bArr != null && bArr.length > 0) {
                byteArrayOutputStream.write(bArr);
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.version);
        parcel.writeByteArray(this.data);
    }

    public DeviceConfiguration(int i3, int i6, byte[] bArr) {
        this.type = i3;
        this.version = i6;
        this.data = bArr;
    }

    public DeviceConfiguration(Parcel parcel) {
        this.type = parcel.readInt();
        this.version = parcel.readInt();
        this.data = parcel.createByteArray();
    }
}
