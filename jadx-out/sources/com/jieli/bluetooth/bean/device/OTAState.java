package com.jieli.bluetooth.bean.device;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes.dex */
public class OTAState implements IDataOp, Parcelable {
    public static final Parcelable.Creator<OTAState> CREATOR = new Parcelable.Creator<OTAState>() { // from class: com.jieli.bluetooth.bean.device.OTAState.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OTAState createFromParcel(Parcel parcel) {
            return new OTAState(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public OTAState[] newArray(int i3) {
            return new OTAState[i3];
        }
    };
    public static final int EXPAND_MODE_NONE = 0;
    public static final int EXPAND_MODE_REUSE_SPACE_OTA_ONLY_CODE = 3;
    public static final int EXPAND_MODE_REUSE_SPACE_OTA_ONLY_RESOURCE = 2;
    public static final int EXPAND_MODE_UPDATE_RESOURCE = 1;
    private int expandMode;
    private int mandatoryUpgradeFlag;
    private int requestOtaFlag;

    public OTAState() {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getExpandMode() {
        return this.expandMode;
    }

    public int getMandatoryUpgradeFlag() {
        return this.mandatoryUpgradeFlag;
    }

    public int getRequestOtaFlag() {
        return this.requestOtaFlag;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        this.mandatoryUpgradeFlag = CHexConver.byteToInt(byteBufferWrap.get());
        if (byteBufferWrap.hasRemaining()) {
            this.requestOtaFlag = CHexConver.byteToInt(byteBufferWrap.get());
        }
        if (byteBufferWrap.hasRemaining()) {
            this.expandMode = CHexConver.byteToInt(byteBufferWrap.get());
        }
        return byteBufferWrap.position();
    }

    public OTAState setExpandMode(int i3) {
        this.expandMode = i3;
        return this;
    }

    public OTAState setMandatoryUpgradeFlag(int i3) {
        this.mandatoryUpgradeFlag = i3;
        return this;
    }

    public OTAState setRequestOtaFlag(int i3) {
        this.requestOtaFlag = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.mandatoryUpgradeFlag);
        byteArrayOutputStream.write(this.requestOtaFlag);
        byteArrayOutputStream.write(this.expandMode);
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("OTAState{mandatoryUpgradeFlag=");
        sb.append(this.mandatoryUpgradeFlag);
        sb.append(", requestOtaFlag=");
        sb.append(this.requestOtaFlag);
        sb.append(", expandMode=");
        return n.k(sb, this.expandMode, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.mandatoryUpgradeFlag);
        parcel.writeInt(this.requestOtaFlag);
        parcel.writeInt(this.expandMode);
    }

    public OTAState(Parcel parcel) {
        this.mandatoryUpgradeFlag = parcel.readInt();
        this.requestOtaFlag = parcel.readInt();
        this.expandMode = parcel.readInt();
    }
}
