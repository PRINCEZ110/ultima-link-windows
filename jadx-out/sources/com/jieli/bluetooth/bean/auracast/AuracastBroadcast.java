package com.jieli.bluetooth.bean.auracast;

import android.bluetooth.BluetoothAdapter;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.annotation.SyncState;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.constant.StateCode;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class AuracastBroadcast implements IDataOp, Parcelable {
    public static final Parcelable.Creator<AuracastBroadcast> CREATOR = new Parcelable.Creator<AuracastBroadcast>() { // from class: com.jieli.bluetooth.bean.auracast.AuracastBroadcast.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuracastBroadcast createFromParcel(Parcel parcel) {
            return new AuracastBroadcast(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public AuracastBroadcast[] newArray(int i3) {
            return new AuracastBroadcast[i3];
        }
    };
    public static final int TYPE_BROADCAST_ADDRESS = 4;
    public static final int TYPE_BROADCAST_CODE = 6;
    public static final int TYPE_BROADCAST_ID = 2;
    public static final int TYPE_BROADCAST_NAME = 1;
    public static final int TYPE_BROADCAST_STATE = 5;
    public static final int TYPE_PUBLIC_BROADCAST_FEATURES = 3;
    private String address;
    private String broadcastCode;
    private int broadcastID;
    private String broadcastName;
    private int errorCode;
    private boolean isEncrypted;

    @SyncState
    private int syncState;

    public AuracastBroadcast() {
        this.broadcastID = -1;
        this.isEncrypted = false;
        this.syncState = -1;
        this.errorCode = -1;
    }

    public static int syncError2SdkError(int i3) {
        if (i3 == 0) {
            return 0;
        }
        if (i3 == 1) {
            return ErrorCode.SUB_ERR_BROADCAST_NAME;
        }
        if (i3 == 2) {
            return ErrorCode.SUB_ERR_BROADCAST_ADDRESS;
        }
        if (i3 == 3) {
            return ErrorCode.SUB_ERR_BROADCAST_ID;
        }
        if (i3 == 4) {
            return ErrorCode.SUB_ERR_BAD_CODE;
        }
        if (i3 != 6) {
            return i3 != 7 ? ErrorCode.SUB_ERR_SYNC_FAILED : ErrorCode.SUB_ERR_PA_NOT_SYNC;
        }
        return ErrorCode.SUB_ERR_SYNC_TIMEOUT;
    }

    public AuracastBroadcast cloneObject() {
        return new AuracastBroadcast().setBroadcastName(this.broadcastName).setBroadcastID(this.broadcastID).setEncrypted(this.isEncrypted).setAddress(this.address).setSyncState(this.syncState).setErrorCode(this.errorCode).setBroadcastCode(getBroadcastCode());
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Objects.equals(this.address, ((AuracastBroadcast) obj).address);
    }

    public String getAddress() {
        return this.address;
    }

    public byte[] getBroadcastCode() {
        return CHexConver.hexStr2Bytes(this.broadcastCode);
    }

    public String getBroadcastCodeContent() {
        byte[] broadcastCode = getBroadcastCode();
        if (broadcastCode == null) {
            return "";
        }
        try {
            return new String(broadcastCode);
        } catch (Exception unused) {
            return "";
        }
    }

    public int getBroadcastID() {
        return this.broadcastID;
    }

    public String getBroadcastName() {
        return this.broadcastName;
    }

    public int getErrorCode() {
        return this.errorCode;
    }

    @SyncState
    public int getSyncState() {
        return this.syncState;
    }

    public int hashCode() {
        return Objects.hashCode(this.address);
    }

    public boolean isEncrypted() {
        return this.isEncrypted;
    }

    public boolean isSyncOk() {
        return this.syncState == 2;
    }

    public boolean isValid() {
        String str = this.broadcastName;
        return str != null && str.getBytes().length >= 4 && this.broadcastID != -1 && BluetoothAdapter.checkBluetoothAddress(this.address);
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length == 0) {
            return 0;
        }
        List<LtvData> lTVData = LtvData.parseLTVData(bArr);
        if (lTVData.isEmpty()) {
            return 0;
        }
        int length = 0;
        for (LtvData ltvData : lTVData) {
            byte[] data = ltvData.getData();
            switch (ltvData.getType()) {
                case 1:
                    if (data != null && data.length >= 4) {
                        try {
                            setBroadcastName(new String(data, 0, Math.min(data.length, 32)));
                            break;
                        } catch (Exception unused) {
                        }
                    }
                    return 0;
                case 2:
                    if (data == null || data.length < 3) {
                        return 0;
                    }
                    byte[] bArr2 = new byte[4];
                    ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN).get(bArr2, 0, 3);
                    setBroadcastID(CHexConver.bytesLittleToInt(bArr2));
                    break;
                    break;
                case 3:
                    if (data == null || data.length < 1) {
                        return 0;
                    }
                    setEncrypted(CHexConver.checkBitValue(ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN).get(), 0));
                    break;
                    break;
                case 4:
                    if (data == null || data.length < 6) {
                        return 0;
                    }
                    byte[] bArr3 = new byte[6];
                    ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN).get(bArr3);
                    setAddress(CHexConver.hexDataCovetToAddress(bArr3));
                    break;
                    break;
                case 5:
                    if (data == null || data.length < 2) {
                        return 0;
                    }
                    ByteBuffer byteBufferOrder = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN);
                    setSyncState(CHexConver.byteToInt(byteBufferOrder.get())).setErrorCode(CHexConver.byteToInt(byteBufferOrder.get()));
                    break;
                    break;
                case 6:
                    if (data == null || data.length < 16) {
                        return 0;
                    }
                    byte[] bArr4 = new byte[16];
                    ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN).get(bArr4);
                    setBroadcastCode(bArr4);
                    break;
                    break;
                default:
                    continue;
            }
            length += data.length;
        }
        return length;
    }

    public AuracastBroadcast setAddress(String str) {
        this.address = str;
        return this;
    }

    public AuracastBroadcast setBroadcastCode(byte[] bArr) {
        byte[] bArr2;
        if (bArr == null) {
            bArr2 = new byte[0];
        } else {
            byte[] bArr3 = new byte[16];
            System.arraycopy(bArr, 0, bArr3, 0, Math.min(16, bArr.length));
            bArr2 = bArr3;
        }
        this.broadcastCode = CHexConver.byte2HexStr(bArr2);
        return this;
    }

    public AuracastBroadcast setBroadcastID(int i3) {
        this.broadcastID = i3;
        return this;
    }

    public AuracastBroadcast setBroadcastName(String str) {
        this.broadcastName = str;
        return this;
    }

    public AuracastBroadcast setEncrypted(boolean z4) {
        this.isEncrypted = z4;
        return this;
    }

    public AuracastBroadcast setErrorCode(int i3) {
        this.errorCode = i3;
        return this;
    }

    public AuracastBroadcast setSyncState(@SyncState int i3) {
        this.syncState = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            String str = this.broadcastName;
            if (str != null && str.getBytes().length >= 4) {
                byteArrayOutputStream.write(new LtvData(1, this.broadcastName.getBytes()).toData());
            }
            int i3 = this.broadcastID;
            if (i3 != -1) {
                byteArrayOutputStream.write(new LtvData(2, Arrays.copyOfRange(CHexConver.intToLittleBytes(i3), 0, 3)).toData());
            }
            if (isValid()) {
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                byteArrayOutputStream2.write(CHexConver.setBitValue((byte) 0, 0, this.isEncrypted));
                byteArrayOutputStream.write(new LtvData(3, byteArrayOutputStream2.toByteArray()).toData());
            }
            if (BluetoothAdapter.checkBluetoothAddress(this.address)) {
                byteArrayOutputStream.write(new LtvData(4, CHexConver.addressCovertToByteArray(this.address)).toData());
            }
            if (this.syncState > -1) {
                ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
                byteArrayOutputStream3.write(this.syncState);
                byteArrayOutputStream3.write(this.errorCode);
                byteArrayOutputStream.write(new LtvData(5, byteArrayOutputStream3.toByteArray()).toData());
            }
            byte[] broadcastCode = getBroadcastCode();
            if (broadcastCode != null && broadcastCode.length == 16) {
                byteArrayOutputStream.write(new LtvData(6, broadcastCode).toData());
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public String toString() {
        return "AuracastBroadcast{broadcastName='" + this.broadcastName + "', broadcastID=" + this.broadcastID + ", isEncrypted=" + this.isEncrypted + ", address='" + this.address + "', syncState=" + StateCode.printSyncState(this.syncState) + ", errorCode=" + this.errorCode + ", \nbroadcastCode=" + this.broadcastCode + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.broadcastName);
        parcel.writeInt(this.broadcastID);
        parcel.writeByte(this.isEncrypted ? (byte) 1 : (byte) 0);
        parcel.writeString(this.address);
        parcel.writeInt(this.syncState);
        parcel.writeInt(this.errorCode);
        parcel.writeString(this.broadcastCode);
    }

    public AuracastBroadcast(Parcel parcel) {
        this.broadcastName = parcel.readString();
        this.broadcastID = parcel.readInt();
        this.isEncrypted = parcel.readByte() != 0;
        this.address = parcel.readString();
        this.syncState = parcel.readInt();
        this.errorCode = parcel.readInt();
        this.broadcastCode = parcel.readString();
    }
}
