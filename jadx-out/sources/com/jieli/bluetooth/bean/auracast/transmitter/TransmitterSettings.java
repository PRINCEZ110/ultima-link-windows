package com.jieli.bluetooth.bean.auracast.transmitter;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class TransmitterSettings implements IDataOp, Parcelable {
    public static final Parcelable.Creator<TransmitterSettings> CREATOR = new Parcelable.Creator<TransmitterSettings>() { // from class: com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransmitterSettings createFromParcel(Parcel parcel) {
            return new TransmitterSettings(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TransmitterSettings[] newArray(int i3) {
            return new TransmitterSettings[i3];
        }
    };
    public static final int TYPE_AUDIO_FORMAT = 2;
    public static final int TYPE_BROADCAST_NAME = 1;
    public static final int TYPE_ENCRYPTION_SETTINGS = 3;
    public static final int TYPE_TRANSMIT_POWER = 4;
    public static final int TYPE_UNKNOWN = 0;
    private int audioFormat;
    private String broadcastName;
    private EncryptionSettings encryptionSettings;
    private int transmitPower;

    @Retention(RetentionPolicy.CLASS)
    public @interface SettingType {
    }

    public TransmitterSettings() {
        this(null, 0, null, 0);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAudioFormat() {
        return this.audioFormat;
    }

    public String getBroadcastName() {
        return this.broadcastName;
    }

    public EncryptionSettings getEncryptionSettings() {
        return this.encryptionSettings;
    }

    public int getTransmitPower() {
        return this.transmitPower;
    }

    public int[] getTypeMask() {
        ArrayList arrayList = new ArrayList();
        if (this.broadcastName != null) {
            arrayList.add(1);
        }
        if (this.audioFormat != 0) {
            arrayList.add(2);
        }
        if (this.encryptionSettings != null) {
            arrayList.add(3);
        }
        if (this.transmitPower != 0) {
            arrayList.add(4);
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        return iArr;
    }

    public boolean hasType(int i3) {
        return CommonUtil.hasType(getTypeMask(), i3);
    }

    public boolean isEncryption() {
        EncryptionSettings encryptionSettings = this.encryptionSettings;
        if (encryptionSettings == null) {
            return false;
        }
        return encryptionSettings.isEnable();
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        List<LtvData> lTVData = LtvData.parseLTVData(bArr);
        if (lTVData.isEmpty()) {
            return 0;
        }
        int length = 0;
        for (LtvData ltvData : lTVData) {
            byte[] data = ltvData.getData();
            int type = ltvData.getType();
            if (type == 1) {
                try {
                    this.broadcastName = new String(data);
                } catch (Exception unused) {
                    return 0;
                }
            } else if (type == 2) {
                if (data == null || data.length < 1) {
                    return 0;
                }
                this.audioFormat = CHexConver.byteToInt(data[0]);
            } else if (type == 3) {
                if (this.encryptionSettings == null) {
                    this.encryptionSettings = new EncryptionSettings();
                }
                if (this.encryptionSettings.parseData(data) > 0) {
                }
            } else if (type != 4) {
                continue;
            } else {
                if (data == null || data.length < 1) {
                    return 0;
                }
                this.transmitPower = CHexConver.byteToInt(data[0]);
            }
            length += data == null ? 0 : data.length;
        }
        return length;
    }

    public TransmitterSettings setAudioFormat(int i3) {
        this.audioFormat = i3;
        return this;
    }

    public TransmitterSettings setBroadcastName(String str) {
        this.broadcastName = str;
        return this;
    }

    public TransmitterSettings setEncryptionSettings(EncryptionSettings encryptionSettings) {
        this.encryptionSettings = encryptionSettings;
        return this;
    }

    public TransmitterSettings setTransmitPower(int i3) {
        this.transmitPower = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            String str = this.broadcastName;
            if (str != null) {
                byteArrayOutputStream.write(new LtvData(1, str.getBytes()).toData());
            }
            int i3 = this.audioFormat;
            if (i3 != 0) {
                byteArrayOutputStream.write(new LtvData(2, new byte[]{CHexConver.intToByte(i3)}).toData());
            }
            EncryptionSettings encryptionSettings = this.encryptionSettings;
            if (encryptionSettings != null) {
                byteArrayOutputStream.write(new LtvData(3, encryptionSettings.toData()).toData());
            }
            int i6 = this.transmitPower;
            if (i6 != 0) {
                byteArrayOutputStream.write(new LtvData(4, new byte[]{CHexConver.intToByte(i6)}).toData());
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("TransmitterSettings{broadcastName='");
        sb.append(this.broadcastName);
        sb.append("', audioFormat=");
        sb.append(this.audioFormat);
        sb.append(", encryptionSettings=");
        sb.append(this.encryptionSettings);
        sb.append(", transmitPower=");
        return n.k(sb, this.transmitPower, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.broadcastName);
        parcel.writeInt(this.audioFormat);
        parcel.writeParcelable(this.encryptionSettings, i3);
        parcel.writeInt(this.transmitPower);
    }

    public TransmitterSettings(String str, int i3, EncryptionSettings encryptionSettings, int i6) {
        this.broadcastName = str;
        this.audioFormat = i3;
        this.encryptionSettings = encryptionSettings;
        this.transmitPower = i6;
    }

    public TransmitterSettings(Parcel parcel) {
        this.broadcastName = parcel.readString();
        this.audioFormat = parcel.readInt();
        this.encryptionSettings = (EncryptionSettings) parcel.readParcelable(EncryptionSettings.class.getClassLoader());
        this.transmitPower = parcel.readInt();
    }
}
