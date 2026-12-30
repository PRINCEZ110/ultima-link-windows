package com.jieli.bluetooth.bean.settings.v0.tone;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.utils.CHexConver;

/* JADX INFO: loaded from: classes.dex */
public class EndParam extends Param {
    public static final Parcelable.Creator<EndParam> CREATOR = new Parcelable.Creator<EndParam>() { // from class: com.jieli.bluetooth.bean.settings.v0.tone.EndParam.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EndParam createFromParcel(Parcel parcel) {
            return new EndParam(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public EndParam[] newArray(int i3) {
            return new EndParam[i3];
        }
    };
    private int reason;

    public EndParam(byte[] bArr) {
        super(0, bArr);
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getReason() {
        return this.reason;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        this.reason = CHexConver.byteToInt(bArr[0]);
        return 1;
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param
    public String toString() {
        return n.k(new StringBuilder("EndParam{reason="), this.reason, '}');
    }

    @Override // com.jieli.bluetooth.bean.settings.v0.tone.Param, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        super.writeToParcel(parcel, i3);
        parcel.writeInt(this.reason);
    }

    public EndParam(int i3) {
        super(0, new byte[]{(byte) i3});
        this.reason = i3;
    }

    public EndParam(Parcel parcel) {
        super(parcel);
        this.reason = parcel.readInt();
    }
}
