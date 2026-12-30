package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class ProtocolMTU implements IDataOp, Parcelable {
    public static final Parcelable.Creator<ProtocolMTU> CREATOR = new Parcelable.Creator<ProtocolMTU>() { // from class: com.jieli.bluetooth.bean.device.ProtocolMTU.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProtocolMTU createFromParcel(Parcel parcel) {
            return new ProtocolMTU(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ProtocolMTU[] newArray(int i3) {
            return new ProtocolMTU[i3];
        }
    };
    private int receiveMtu;
    private int sendMtu;

    public ProtocolMTU() {
        this.sendMtu = 530;
        this.receiveMtu = 530;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getReceiveMtu() {
        return this.receiveMtu;
    }

    public int getSendMtu() {
        return this.sendMtu;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (bArr.length == 2) {
            short s4 = byteBufferWrap.getShort();
            setSendMtu(s4).setReceiveMtu(s4);
        } else {
            setSendMtu(byteBufferWrap.getShort()).setReceiveMtu(byteBufferWrap.getShort());
        }
        return byteBufferWrap.position();
    }

    public ProtocolMTU setReceiveMtu(int i3) {
        this.receiveMtu = i3;
        return this;
    }

    public ProtocolMTU setSendMtu(int i3) {
        this.sendMtu = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.int2byte2(this.sendMtu));
            byteArrayOutputStream.write(CHexConver.int2byte2(this.receiveMtu));
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ProtocolMTU{sendMtu=");
        sb.append(this.sendMtu);
        sb.append(", receiveMtu=");
        return n.k(sb, this.receiveMtu, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.sendMtu);
        parcel.writeInt(this.receiveMtu);
    }

    public ProtocolMTU(Parcel parcel) {
        this.sendMtu = 530;
        this.receiveMtu = 530;
        this.sendMtu = parcel.readInt();
        this.receiveMtu = parcel.readInt();
    }
}
