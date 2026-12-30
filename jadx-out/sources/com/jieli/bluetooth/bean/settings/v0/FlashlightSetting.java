package com.jieli.bluetooth.bean.settings.v0;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class FlashlightSetting extends SettingFunction {
    public static final Parcelable.Creator<FlashlightSetting> CREATOR = new Parcelable.Creator<FlashlightSetting>() { // from class: com.jieli.bluetooth.bean.settings.v0.FlashlightSetting.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlashlightSetting createFromParcel(Parcel parcel) {
            return new FlashlightSetting(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public FlashlightSetting[] newArray(int i3) {
            return new FlashlightSetting[i3];
        }
    };
    public static final int FUNCTION_OFF = 0;
    public static final int FUNCTION_ON = 1;
    private int value;

    public FlashlightSetting(byte[] bArr) {
        super(bArr);
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getValue() {
        return this.value;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data != 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                this.value = CHexConver.byteToInt(payload[0]);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData
    public String toString() {
        return n.k(new StringBuilder("FlashlightSetting{value="), this.value, '}');
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.value);
    }

    public FlashlightSetting(int i3, Integer num) {
        super(2, 0, i3, num == null ? new byte[0] : new byte[]{CHexConver.intToByte(num.intValue())});
        if (num != null) {
            this.value = num.intValue();
        }
    }

    public FlashlightSetting(Parcel parcel) {
        super(parcel);
        this.value = parcel.readInt();
    }
}
