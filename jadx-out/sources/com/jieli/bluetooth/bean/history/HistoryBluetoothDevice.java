package com.jieli.bluetooth.bean.history;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.tool.DeviceAddrManager;
import com.jieli.bluetooth.utils.CHexConver;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class HistoryBluetoothDevice implements Parcelable {
    public static final Parcelable.Creator<HistoryBluetoothDevice> CREATOR = new Parcelable.Creator<HistoryBluetoothDevice>() { // from class: com.jieli.bluetooth.bean.history.HistoryBluetoothDevice.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryBluetoothDevice createFromParcel(Parcel parcel) {
            return new HistoryBluetoothDevice(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HistoryBluetoothDevice[] newArray(int i3) {
            return new HistoryBluetoothDevice[i3];
        }
    };
    private String address;
    private int advVersion;
    private int chipType;
    private int deviceType;
    private boolean isSupportLeAudio;
    private double leftDevLatitude;
    private double leftDevLongitude;
    private long leftDevUpdateTime;
    private String mappedAddress;
    private String name;
    private String otaAddress;
    private int pid;
    private double rightDevLatitude;
    private double rightDevLongitude;
    private long rightDevUpdateTime;
    private int type;
    private int uid;
    private int vid;

    public HistoryBluetoothDevice() {
        this.deviceType = -1;
        this.advVersion = -1;
    }

    private String getMac() {
        String classicAddress = getClassicAddress();
        return !CHexConver.checkBluetoothAddress(classicAddress) ? this.address : classicAddress;
    }

    public HistoryBluetoothDevice cloneObject() {
        return new HistoryBluetoothDevice().setName(this.name).setType(this.type).setAddress(this.address).setMappedAddress(this.mappedAddress).setOtaAddress(this.otaAddress).setChipType(this.chipType).setDeviceType(this.deviceType).setAdvVersion(this.advVersion).setVid(this.vid).setUid(this.uid).setPid(this.pid).setSupportLeAudio(this.isSupportLeAudio).updateLeftDevGpsInfo(this.leftDevLatitude, this.leftDevLongitude, this.leftDevUpdateTime).updateRightDevGpsInfo(this.rightDevLatitude, this.rightDevLongitude, this.rightDevUpdateTime);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof HistoryBluetoothDevice)) {
            return ((HistoryBluetoothDevice) obj).getMac().equals(getMac());
        }
        return false;
    }

    public String getAddress() {
        return this.address;
    }

    public int getAdvVersion() {
        return this.advVersion;
    }

    public String getBleAddress() {
        int i3 = this.type;
        if (i3 != 1 && i3 != 2) {
            return this.address;
        }
        String str = this.mappedAddress;
        if (CHexConver.checkBluetoothAddress(str)) {
            return str;
        }
        if (DeviceAddrManager.isInit()) {
            return DeviceAddrManager.getInstance().getDeviceAddr(this.address);
        }
        return null;
    }

    public int getChipType() {
        return this.chipType;
    }

    public String getClassicAddress() {
        int i3 = this.type;
        if (i3 == 1 || i3 == 2) {
            return this.address;
        }
        String str = this.mappedAddress;
        if (CHexConver.checkBluetoothAddress(str)) {
            return str;
        }
        if (DeviceAddrManager.isInit()) {
            return DeviceAddrManager.getInstance().getDeviceAddr(this.address);
        }
        return null;
    }

    public int getDeviceType() {
        return this.deviceType;
    }

    public double getLeftDevLatitude() {
        return this.leftDevLatitude;
    }

    public double getLeftDevLongitude() {
        return this.leftDevLongitude;
    }

    public long getLeftDevUpdateTime() {
        return this.leftDevUpdateTime;
    }

    public String getMappedAddress() {
        return this.mappedAddress;
    }

    public String getName() {
        return this.name;
    }

    public String getOtaAddress() {
        return this.otaAddress;
    }

    public int getPid() {
        return this.pid;
    }

    public double getRightDevLatitude() {
        return this.rightDevLatitude;
    }

    public double getRightDevLongitude() {
        return this.rightDevLongitude;
    }

    public long getRightDevUpdateTime() {
        return this.rightDevUpdateTime;
    }

    public int getType() {
        return this.type;
    }

    public int getUid() {
        return this.uid;
    }

    public int getVid() {
        return this.vid;
    }

    public int hashCode() {
        return getMac().hashCode();
    }

    public boolean isConnectGattOverBrEdr() {
        return this.type == 2;
    }

    public boolean isSupportLeAudio() {
        return this.isSupportLeAudio;
    }

    public HistoryBluetoothDevice setAddress(String str) {
        this.address = str;
        return this;
    }

    public HistoryBluetoothDevice setAdvVersion(int i3) {
        this.advVersion = i3;
        return this;
    }

    public HistoryBluetoothDevice setChipType(int i3) {
        this.chipType = i3;
        return this;
    }

    public HistoryBluetoothDevice setDeviceType(int i3) {
        this.deviceType = i3;
        return this;
    }

    public HistoryBluetoothDevice setMappedAddress(String str) {
        this.mappedAddress = str;
        return this;
    }

    public HistoryBluetoothDevice setName(String str) {
        this.name = str;
        return this;
    }

    public HistoryBluetoothDevice setOtaAddress(String str) {
        this.otaAddress = str;
        return this;
    }

    public HistoryBluetoothDevice setPid(int i3) {
        this.pid = i3;
        return this;
    }

    public HistoryBluetoothDevice setSupportLeAudio(boolean z4) {
        this.isSupportLeAudio = z4;
        return this;
    }

    public HistoryBluetoothDevice setType(int i3) {
        this.type = i3;
        return this;
    }

    public HistoryBluetoothDevice setUid(int i3) {
        this.uid = i3;
        return this;
    }

    public HistoryBluetoothDevice setVid(int i3) {
        this.vid = i3;
        return this;
    }

    public String toString() {
        return DeviceAddrManager.gson.toJson(this);
    }

    public HistoryBluetoothDevice updateLeftDevGpsInfo(double d3, double d7, long j2) {
        this.leftDevLatitude = d3;
        this.leftDevLongitude = d7;
        this.leftDevUpdateTime = j2;
        return this;
    }

    public HistoryBluetoothDevice updateRightDevGpsInfo(double d3, double d7, long j2) {
        this.rightDevLatitude = d3;
        this.rightDevLongitude = d7;
        this.rightDevUpdateTime = j2;
        return this;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.name);
        parcel.writeInt(this.type);
        parcel.writeString(this.address);
        parcel.writeString(this.mappedAddress);
        parcel.writeString(this.otaAddress);
        parcel.writeInt(this.chipType);
        parcel.writeInt(this.deviceType);
        parcel.writeInt(this.advVersion);
        parcel.writeInt(this.vid);
        parcel.writeInt(this.uid);
        parcel.writeInt(this.pid);
        parcel.writeByte(this.isSupportLeAudio ? (byte) 1 : (byte) 0);
        parcel.writeDouble(this.leftDevLatitude);
        parcel.writeDouble(this.leftDevLongitude);
        parcel.writeLong(this.leftDevUpdateTime);
        parcel.writeDouble(this.rightDevLatitude);
        parcel.writeDouble(this.rightDevLongitude);
        parcel.writeLong(this.rightDevUpdateTime);
    }

    public HistoryBluetoothDevice(Parcel parcel) {
        this.name = parcel.readString();
        this.type = parcel.readInt();
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.address = string;
        this.mappedAddress = parcel.readString();
        this.otaAddress = parcel.readString();
        this.chipType = parcel.readInt();
        this.deviceType = parcel.readInt();
        this.advVersion = parcel.readInt();
        this.vid = parcel.readInt();
        this.uid = parcel.readInt();
        this.pid = parcel.readInt();
        this.isSupportLeAudio = parcel.readByte() == 1;
        this.leftDevLatitude = parcel.readDouble();
        this.leftDevLongitude = parcel.readDouble();
        this.leftDevUpdateTime = parcel.readLong();
        this.rightDevLatitude = parcel.readDouble();
        this.rightDevLongitude = parcel.readDouble();
        this.rightDevUpdateTime = parcel.readLong();
    }
}
