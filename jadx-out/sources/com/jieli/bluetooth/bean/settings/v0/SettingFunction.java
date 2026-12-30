package com.jieli.bluetooth.bean.settings.v0;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.settings.SettingData;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class SettingFunction extends SettingData {
    public static final Parcelable.Creator<SettingFunction> CREATOR = new Parcelable.Creator<SettingFunction>() { // from class: com.jieli.bluetooth.bean.settings.v0.SettingFunction.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SettingFunction createFromParcel(Parcel parcel) {
            return new SettingFunction(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SettingFunction[] newArray(int i3) {
            return new SettingFunction[i3];
        }
    };
    public static final int FUNC_4G_NETWORK_FUNCTION = 5;
    public static final int FUNC_BOUND_DEVICE_STATE = 3;
    public static final int FUNC_BRIGHTNESS = 1;
    public static final int FUNC_FLASHLIGHT = 2;
    public static final int FUNC_REPLACE_TONE_FILE = 6;
    public static final int FUNC_SCREEN_INFO = 7;
    public static final int FUNC_SDK_MESSAGE = 8;
    public static final int FUNC_USING_RESOURCE = 4;
    public static final int OP_NOTIFY = 2;
    public static final int OP_READ = 0;
    public static final int OP_SET = 1;
    private int funcVersion;
    private int function;
    private int op;
    private byte[] payload;

    public SettingFunction(byte[] bArr) {
        super(bArr);
    }

    private static byte[] convertData(int i3, int i6, int i7, byte[] bArr) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(i3));
            byteArrayOutputStream.write(i6);
            byteArrayOutputStream.write(i7);
            byteArrayOutputStream.write(bArr);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    @Override // com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getFuncVersion() {
        return this.funcVersion;
    }

    public int getFunction() {
        return this.function;
    }

    public int getOp() {
        return this.op;
    }

    public byte[] getPayload() {
        return this.payload;
    }

    @Override // com.jieli.bluetooth.bean.settings.SettingData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data > 0) {
            byte[] data2 = getData();
            if (data2.length >= 4) {
                this.function = CHexConver.bytesToInt(data2, 0, 2);
                this.funcVersion = CHexConver.byteToInt(data2[2]);
                this.op = CHexConver.byteToInt(data2[3]);
                if (4 >= data2.length) {
                    this.payload = new byte[0];
                    return data;
                }
                int length = data2.length - 4;
                byte[] bArr2 = new byte[length];
                this.payload = bArr2;
                System.arraycopy(data2, 4, bArr2, 0, length);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.settings.SettingData
    public String toString() {
        StringBuilder sb = new StringBuilder("SettingFunction{function=");
        sb.append(this.function);
        sb.append(", funcVersion=");
        sb.append(this.funcVersion);
        sb.append(", op=");
        sb.append(this.op);
        sb.append(", payload=");
        return n.o(this.payload, sb, '}');
    }

    @Override // com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.function);
        parcel.writeInt(this.funcVersion);
        parcel.writeInt(this.op);
        parcel.writeByteArray(this.payload);
    }

    public SettingFunction(int i3, int i6, int i7, byte[] bArr) {
        super(0, convertData(i3, i6, i7, bArr));
        this.function = i3;
        this.funcVersion = i6;
        this.op = i7;
        this.payload = bArr;
    }

    public SettingFunction(Parcel parcel) {
        super(parcel);
        this.function = parcel.readInt();
        this.funcVersion = parcel.readInt();
        this.op = parcel.readInt();
        this.payload = parcel.createByteArray();
    }
}
