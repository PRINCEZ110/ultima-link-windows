package com.jieli.bluetooth.bean.audio;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class AudioFormat implements Parcelable {
    public static final Parcelable.Creator<AudioFormat> CREATOR = new Parcelable.Creator<AudioFormat>() { // from class: com.jieli.bluetooth.bean.audio.AudioFormat.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioFormat createFromParcel(Parcel parcel) {
            return new AudioFormat(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AudioFormat[] newArray(int i3) {
            return new AudioFormat[i3];
        }
    };
    private final int SDUInterval;
    private final double codeRate;
    private final int id;
    private final int maxTransportLatency;
    private final String name;
    private final int packetLength;
    private final int presentationLatency;
    private final int reSend;
    private final long sampleRate;

    public AudioFormat(int i3, String str, long j2, int i6, int i7, double d3, int i8, int i9, int i10) {
        this.id = i3;
        this.name = str;
        this.sampleRate = j2;
        this.SDUInterval = i6;
        this.packetLength = i7;
        this.codeRate = d3;
        this.reSend = i8;
        this.maxTransportLatency = i9;
        this.presentationLatency = i10;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getCodeRate() {
        return this.codeRate;
    }

    public int getId() {
        return this.id;
    }

    public int getMaxTransportLatency() {
        return this.maxTransportLatency;
    }

    public String getName() {
        return this.name;
    }

    public int getPacketLength() {
        return this.packetLength;
    }

    public int getPresentationLatency() {
        return this.presentationLatency;
    }

    public int getReSend() {
        return this.reSend;
    }

    public int getSDUInterval() {
        return this.SDUInterval;
    }

    public long getSampleRate() {
        return this.sampleRate;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("AudioFormat{id=");
        sb.append(this.id);
        sb.append(", name='");
        sb.append(this.name);
        sb.append("', sampleRate=");
        sb.append(this.sampleRate);
        sb.append(", SDUInterval=");
        sb.append(this.SDUInterval);
        sb.append(", packetLength=");
        sb.append(this.packetLength);
        sb.append(", codeRate=");
        sb.append(this.codeRate);
        sb.append(", reSend=");
        sb.append(this.reSend);
        sb.append(", maxTransportLatency=");
        sb.append(this.maxTransportLatency);
        sb.append(", presentationLatency=");
        return n.k(sb, this.presentationLatency, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.id);
        parcel.writeString(this.name);
        parcel.writeLong(this.sampleRate);
        parcel.writeInt(this.SDUInterval);
        parcel.writeInt(this.packetLength);
        parcel.writeDouble(this.codeRate);
        parcel.writeInt(this.reSend);
        parcel.writeInt(this.maxTransportLatency);
        parcel.writeInt(this.presentationLatency);
    }

    public AudioFormat(Parcel parcel) {
        this.id = parcel.readInt();
        this.name = parcel.readString();
        this.sampleRate = parcel.readLong();
        this.SDUInterval = parcel.readInt();
        this.packetLength = parcel.readInt();
        this.codeRate = parcel.readDouble();
        this.reSend = parcel.readInt();
        this.maxTransportLatency = parcel.readInt();
        this.presentationLatency = parcel.readInt();
    }
}
