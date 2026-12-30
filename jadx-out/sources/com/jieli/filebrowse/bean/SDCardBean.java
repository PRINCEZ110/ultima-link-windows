package com.jieli.filebrowse.bean;

import android.bluetooth.BluetoothDevice;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class SDCardBean implements Parcelable {
    public static final Parcelable.Creator<SDCardBean> CREATOR = new Parcelable.Creator<SDCardBean>() { // from class: com.jieli.filebrowse.bean.SDCardBean.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SDCardBean createFromParcel(Parcel parcel) {
            return new SDCardBean(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SDCardBean[] newArray(int i3) {
            return new SDCardBean[i3];
        }
    };
    public static final int FLASH = 2;
    public static final int INDEX_FLASH = 3;
    public static final int INDEX_FLASH2 = 5;
    public static final int INDEX_FLASH3 = 6;
    public static final int INDEX_LINE_IN = 4;
    public static final int INDEX_RESERVED_AREA = 7;
    public static final int INDEX_SD0 = 1;
    public static final int INDEX_SD1 = 2;
    public static final int INDEX_USB = 0;
    public static final int LINEIN = 3;
    public static final int OTHER = 4;
    public static final int SD = 0;
    public static final int USB = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6090a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f6091b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f6092c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f6093d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6094e;
    public BluetoothDevice f;

    public SDCardBean() {
        this.f6093d = -1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            SDCardBean sDCardBean = (SDCardBean) obj;
            if (this.f6090a == sDCardBean.f6090a && this.f6093d == sDCardBean.f6093d && Objects.equals(this.f, sDCardBean.f)) {
                return true;
            }
        }
        return false;
    }

    public int getDevHandler() {
        return this.f6093d;
    }

    public BluetoothDevice getDevice() {
        return this.f;
    }

    public int getIndex() {
        return this.f6090a;
    }

    public String getName() {
        return this.f6092c;
    }

    public int getType() {
        return this.f6091b;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.f6090a), Integer.valueOf(this.f6093d), this.f);
    }

    public boolean isFlash() {
        return this.f6090a == 3;
    }

    public boolean isOnline() {
        return this.f6094e;
    }

    public SDCardBean setDevHandler(int i3) {
        this.f6093d = i3;
        return this;
    }

    public SDCardBean setDevice(BluetoothDevice bluetoothDevice) {
        this.f = bluetoothDevice;
        return this;
    }

    public SDCardBean setIndex(int i3) {
        this.f6090a = i3;
        return this;
    }

    public SDCardBean setName(String str) {
        this.f6092c = str;
        return this;
    }

    public SDCardBean setOnline(boolean z4) {
        this.f6094e = z4;
        return this;
    }

    public SDCardBean setType(int i3) {
        this.f6091b = i3;
        return this;
    }

    public String toString() {
        return "SDCardBean{index=" + this.f6090a + ", type=" + this.f6091b + ", name='" + this.f6092c + "', devHandler=" + this.f6093d + ", online=" + this.f6094e + ", device='" + this.f + "'}";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f6090a);
        parcel.writeInt(this.f6091b);
        parcel.writeString(this.f6092c);
        parcel.writeInt(this.f6093d);
        parcel.writeByte(this.f6094e ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.f, i3);
    }

    public SDCardBean(Parcel parcel) {
        this.f6093d = -1;
        this.f6090a = parcel.readInt();
        this.f6091b = parcel.readInt();
        this.f6092c = parcel.readString();
        this.f6093d = parcel.readInt();
        this.f6094e = parcel.readByte() != 0;
        this.f = (BluetoothDevice) parcel.readParcelable(BluetoothDevice.class.getClassLoader());
    }
}
