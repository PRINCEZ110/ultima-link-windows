package com.jieli.bluetooth.bean.auracast;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.JsonSyntaxException;
import com.jieli.bluetooth.impl.rcsp.auracast.AuracastRecordHelper;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AuracastRecord implements Parcelable {
    public static final Parcelable.Creator<AuracastRecord> CREATOR = new Parcelable.Creator<AuracastRecord>() { // from class: com.jieli.bluetooth.bean.auracast.AuracastRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuracastRecord createFromParcel(Parcel parcel) {
            return new AuracastRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuracastRecord[] newArray(int i3) {
            return new AuracastRecord[i3];
        }
    };
    private String broadcastJson;
    private final String mac;
    private long updateTime;

    public AuracastRecord(String str) {
        this.mac = str;
        this.broadcastJson = "";
    }

    public static AuracastRecord buildRecord(String str, AuracastBroadcast auracastBroadcast, long j2) {
        try {
            return new AuracastRecord(str).setBroadcastJson(AuracastRecordHelper.gson.toJson(auracastBroadcast)).setUpdateTime(j2);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        AuracastBroadcast broadcast;
        AuracastBroadcast broadcast2;
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        AuracastRecord auracastRecord = (AuracastRecord) obj;
        if (!Objects.equals(this.mac, auracastRecord.mac) || (broadcast = getBroadcast()) == null || (broadcast2 = auracastRecord.getBroadcast()) == null) {
            return false;
        }
        return broadcast.equals(broadcast2);
    }

    public AuracastBroadcast getBroadcast() {
        try {
            AuracastBroadcast auracastBroadcast = (AuracastBroadcast) AuracastRecordHelper.gson.fromJson(this.broadcastJson, AuracastBroadcast.class);
            if (auracastBroadcast == null || auracastBroadcast.getSyncState() == -1) {
                return auracastBroadcast;
            }
            auracastBroadcast.setSyncState(-1);
            return auracastBroadcast;
        } catch (JsonSyntaxException e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public String getBroadcastJson() {
        return this.broadcastJson;
    }

    public String getMac() {
        return this.mac;
    }

    public long getUpdateTime() {
        return this.updateTime;
    }

    public int hashCode() {
        int iHashCode = this.mac.hashCode();
        AuracastBroadcast broadcast = getBroadcast();
        return (iHashCode * 31) + (broadcast == null ? 0 : broadcast.hashCode());
    }

    public AuracastRecord setBroadcastJson(String str) {
        this.broadcastJson = str;
        return this;
    }

    public AuracastRecord setUpdateTime(long j2) {
        this.updateTime = j2;
        return this;
    }

    public String toString() {
        return AuracastRecordHelper.gson.toJson(this);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.mac);
        parcel.writeString(this.broadcastJson);
        parcel.writeLong(this.updateTime);
    }

    public AuracastRecord(Parcel parcel) {
        String string = parcel.readString();
        Objects.requireNonNull(string);
        this.mac = string;
        String string2 = parcel.readString();
        Objects.requireNonNull(string2);
        this.broadcastJson = string2;
        this.updateTime = parcel.readLong();
    }
}
