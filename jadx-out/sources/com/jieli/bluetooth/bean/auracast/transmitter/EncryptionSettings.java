package com.jieli.bluetooth.bean.auracast.transmitter;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class EncryptionSettings implements IDataOp, Parcelable {
    public static final Parcelable.Creator<EncryptionSettings> CREATOR = new Parcelable.Creator<EncryptionSettings>() { // from class: com.jieli.bluetooth.bean.auracast.transmitter.EncryptionSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EncryptionSettings createFromParcel(Parcel parcel) {
            return new EncryptionSettings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EncryptionSettings[] newArray(int i3) {
            return new EncryptionSettings[i3];
        }
    };
    private final byte[] broadcastCode;
    private boolean isEnable;

    public EncryptionSettings() {
        this(false, new byte[16]);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getBroadcastCode() {
        return this.broadcastCode;
    }

    public boolean isEnable() {
        return this.isEnable;
    }

    public boolean isInValidBroadcastCode() {
        byte[] bArr = this.broadcastCode;
        return bArr.length != 16 || Arrays.equals(bArr, new byte[16]);
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        this.isEnable = CHexConver.byteToInt(byteBufferOrder.get()) == 1;
        if (byteBufferOrder.remaining() >= 16) {
            byteBufferOrder = byteBufferOrder.get(this.broadcastCode);
        }
        return byteBufferOrder.position();
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.isEnable ? 1 : 0);
            if (!isInValidBroadcastCode()) {
                byteArrayOutputStream.write(this.broadcastCode);
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("EncryptionSettings{isEnable=");
        sb.append(this.isEnable);
        sb.append(", broadcastCode=");
        return n.o(this.broadcastCode, sb, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeByte(this.isEnable ? (byte) 1 : (byte) 0);
        parcel.writeByteArray(this.broadcastCode);
    }

    public EncryptionSettings(boolean z4, byte[] bArr) {
        this.isEnable = z4;
        byte[] bArr2 = new byte[16];
        System.arraycopy(bArr, 0, bArr2, 0, Math.min(bArr.length, 16));
        this.broadcastCode = bArr2;
    }

    public EncryptionSettings(Parcel parcel) {
        this.isEnable = parcel.readByte() != 0;
        byte[] bArrCreateByteArray = parcel.createByteArray();
        Objects.requireNonNull(bArrCreateByteArray);
        this.broadcastCode = bArrCreateByteArray;
    }
}
