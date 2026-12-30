package com.jieli.bluetooth.bean.auracast.state;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DeviceStateData implements IDataOp, Parcelable {
    public static final Parcelable.Creator<DeviceStateData> CREATOR = new Parcelable.Creator<DeviceStateData>() { // from class: com.jieli.bluetooth.bean.auracast.state.DeviceStateData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceStateData createFromParcel(Parcel parcel) {
            return new DeviceStateData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DeviceStateData[] newArray(int i3) {
            return new DeviceStateData[i3];
        }
    };
    public static final int TYPE_LOGIN_STATE = 1;
    private int loginState;

    public DeviceStateData() {
        this(-1);
    }

    public DeviceStateData cloneObject() {
        return new DeviceStateData(this.loginState);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getLoginState() {
        return this.loginState;
    }

    public int[] getTypeArray() {
        ArrayList arrayList = new ArrayList();
        if (this.loginState != -1) {
            arrayList.add(1);
        }
        int size = arrayList.size();
        int[] iArr = new int[size];
        for (int i3 = 0; i3 < size; i3++) {
            iArr[i3] = ((Integer) arrayList.get(i3)).intValue();
        }
        return iArr;
    }

    public void merge(DeviceStateData deviceStateData) {
        if (deviceStateData == null || deviceStateData.getLoginState() == -1 || deviceStateData.getLoginState() == this.loginState) {
            return;
        }
        this.loginState = deviceStateData.getLoginState();
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferOrder = ByteBuffer.wrap(bArr).order(ByteOrder.LITTLE_ENDIAN);
        int iByteToInt = CHexConver.byteToInt(byteBufferOrder.get());
        if (iByteToInt > byteBufferOrder.remaining()) {
            return 0;
        }
        byte[] bArr2 = new byte[iByteToInt];
        ByteBuffer byteBuffer = byteBufferOrder.get(bArr2);
        List<LtvData> lTVData = LtvData.parseLTVData(bArr2);
        if (!lTVData.isEmpty()) {
            for (LtvData ltvData : lTVData) {
                byte[] data = ltvData.getData();
                if (ltvData.getType() == 1) {
                    if (data == null || data.length < 1) {
                        return 0;
                    }
                    this.loginState = CHexConver.byteToInt(data[0]);
                }
            }
        }
        return byteBuffer.position();
    }

    public DeviceStateData setLoginState(int i3) {
        this.loginState = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            int i3 = this.loginState;
            if (i3 != -1) {
                byteArrayOutputStream.write(new LtvData(1, new byte[]{CHexConver.intToByte(i3)}).toData());
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return n.k(new StringBuilder("StatusInfo{loginState="), this.loginState, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.loginState);
    }

    public DeviceStateData(int i3) {
        this.loginState = i3;
    }

    public DeviceStateData(Parcel parcel) {
        this.loginState = parcel.readInt();
    }
}
