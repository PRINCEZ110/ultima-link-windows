package com.jieli.bluetooth.bean.settings.v0;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class BoundDeviceState extends SettingFunction {
    public static final Parcelable.Creator<BoundDeviceState> CREATOR = new Parcelable.Creator<BoundDeviceState>() { // from class: com.jieli.bluetooth.bean.settings.v0.BoundDeviceState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoundDeviceState createFromParcel(Parcel parcel) {
            return new BoundDeviceState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BoundDeviceState[] newArray(int i3) {
            return new BoundDeviceState[i3];
        }
    };
    public static final int STATE_CONNECTED = 1;
    public static final int STATE_CONNECTING = 2;
    public static final int STATE_DISCONNECTED = 0;
    public static final int STATE_UNCONNECTABLE = 255;
    public static final int TYPE_CHARGING_CASE = 2;
    public static final int TYPE_TWS_HEADSET = 1;
    private DeviceState state;

    public BoundDeviceState(byte[] bArr) {
        super(bArr);
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public DeviceState getState() {
        return this.state;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        int data = super.parseData(bArr);
        if (data != 0) {
            byte[] payload = getPayload();
            if (payload.length != 0) {
                this.state = new DeviceState(payload);
                return data;
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData
    public String toString() {
        return "BoundDeviceState{state=" + this.state + '}';
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.SettingFunction, com.jieli.bluetooth.bean.settings.SettingData, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeParcelable(this.state, i3);
    }

    public BoundDeviceState(int i3, DeviceState deviceState) {
        super(3, 0, i3, deviceState == null ? new byte[0] : deviceState.toData());
    }

    public BoundDeviceState(Parcel parcel) {
        super(parcel);
        this.state = (DeviceState) parcel.readParcelable(DeviceState.class.getClassLoader());
    }
}
