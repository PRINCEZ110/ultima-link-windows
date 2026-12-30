package com.jieli.bluetooth.bean.command.auracast.response;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public class SetResult implements IDataOp, Parcelable {
    public static final Parcelable.Creator<SetResult> CREATOR = new Parcelable.Creator<SetResult>() { // from class: com.jieli.bluetooth.bean.command.auracast.response.SetResult.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SetResult createFromParcel(Parcel parcel) {
            return new SetResult(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SetResult[] newArray(int i3) {
            return new SetResult[i3];
        }
    };
    private int result;

    @TransmitterSettings.SettingType
    private int type;

    public SetResult() {
        this(0, -1);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getResult() {
        return this.result;
    }

    @TransmitterSettings.SettingType
    public int getType() {
        return this.type;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 2) {
            return 0;
        }
        this.type = CHexConver.byteToInt(bArr[0]);
        this.result = CHexConver.byteToInt(bArr[1]);
        return 2;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(this.type);
        byteArrayOutputStream.write(this.result);
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SetResult{type=");
        sb.append(this.type);
        sb.append(", result=");
        return n.k(sb, this.result, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.type);
        parcel.writeInt(this.result);
    }

    public SetResult(@TransmitterSettings.SettingType int i3, int i6) {
        this.type = i3;
        this.result = i6;
    }

    public SetResult(Parcel parcel) {
        this.type = parcel.readInt();
        this.result = parcel.readInt();
    }
}
