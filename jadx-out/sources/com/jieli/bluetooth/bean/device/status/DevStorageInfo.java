package com.jieli.bluetooth.bean.device.status;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.base.LtvData;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.filebrowse.FileBrowseUtil;
import com.jieli.filebrowse.bean.SDCardBean;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class DevStorageInfo implements IDataOp, Parcelable {
    public static final Parcelable.Creator<DevStorageInfo> CREATOR = new Parcelable.Creator<DevStorageInfo>() { // from class: com.jieli.bluetooth.bean.device.status.DevStorageInfo.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DevStorageInfo createFromParcel(Parcel parcel) {
            return new DevStorageInfo(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public DevStorageInfo[] newArray(int i3) {
            return new DevStorageInfo[i3];
        }
    };
    private static final int TYPE_REUSE_STORAGE = 2;
    private static final int TYPE_STORAGE_INFO = 1;
    private boolean isDeviceReuse;
    private final List<SDCardBean> storageStates;
    private int version;

    public DevStorageInfo() {
        this(new ArrayList(), false);
    }

    private int getStorageType(int i3) {
        switch (i3) {
            case 0:
                return 1;
            case 1:
            case 2:
                return 0;
            case 3:
            case 5:
            case 6:
                return 2;
            case 4:
                return 3;
            default:
                return 4;
        }
    }

    private int parseNewStorageInfo(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        if (byteBufferWrap.get() != -1) {
            return 0;
        }
        this.storageStates.clear();
        if (!byteBufferWrap.hasRemaining()) {
            return byteBufferWrap.position();
        }
        this.version = CHexConver.byteToInt(byteBufferWrap.get());
        if (!byteBufferWrap.hasRemaining()) {
            return byteBufferWrap.position();
        }
        if (this.version == 0) {
            byte[] bArr2 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr2);
            parseNewStorageInfoByV0(bArr2);
        }
        return bArr.length;
    }

    private void parseNewStorageInfoByV0(byte[] bArr) {
        for (LtvData ltvData : LtvData.parseLTVData(bArr)) {
            byte[] data = ltvData.getData();
            if (data != null && data.length != 0) {
                int type = ltvData.getType();
                if (type == 1) {
                    int i3 = 0;
                    while (i3 < data.length) {
                        int length = data.length - i3;
                        byte[] bArr2 = new byte[length];
                        System.arraycopy(data, i3, bArr2, 0, length);
                        int newStorageState = parseNewStorageState(bArr2, this.storageStates);
                        if (newStorageState <= 0) {
                            break;
                        } else {
                            i3 += newStorageState;
                        }
                    }
                } else if (type == 2) {
                    this.isDeviceReuse = CHexConver.byteToInt(data[0]) == 1;
                }
            }
        }
    }

    private int parseNewStorageState(byte[] bArr, List<SDCardBean> list) {
        if (bArr == null || bArr.length < 2 || list == null) {
            return 0;
        }
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        boolean z4 = CHexConver.byteToInt(byteBufferWrap.get()) == 1;
        int iByteToInt = CHexConver.byteToInt(byteBufferWrap.get());
        SDCardBean online = new SDCardBean().setIndex(iByteToInt).setType(getStorageType(iByteToInt)).setName(FileBrowseUtil.getDevName(iByteToInt)).setOnline(z4);
        if (z4 && byteBufferWrap.remaining() >= 4) {
            online.setDevHandler(byteBufferWrap.getInt());
        }
        list.add(online);
        return byteBufferWrap.position();
    }

    private int parseOldStorageInfo(byte[] bArr) {
        byte b3;
        if (bArr == null || bArr.length < 1 || (b3 = bArr[0]) == -1) {
            return 0;
        }
        this.storageStates.clear();
        int i3 = 1;
        for (int i6 = 0; i6 < 6; i6++) {
            SDCardBean online = new SDCardBean().setIndex(i6).setType(getStorageType(i6)).setName(FileBrowseUtil.getDevName(i6)).setOnline(CHexConver.checkBitValue(b3, i6));
            this.storageStates.add(online);
            if (i6 != 4) {
                int i7 = i3 + 4;
                if (i7 > bArr.length) {
                    break;
                }
                online.setDevHandler(CHexConver.bytesToInt(bArr, i3, 4));
                i3 = i7;
            }
        }
        if (i3 >= bArr.length) {
            return i3;
        }
        this.isDeviceReuse = CHexConver.byteToInt(bArr[i3]) == 1;
        return i3 + 1;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<SDCardBean> getStorageStates() {
        return new ArrayList(this.storageStates);
    }

    public boolean isDeviceReuse() {
        return this.isDeviceReuse;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 1) {
            return 0;
        }
        return CHexConver.byteToInt(bArr[0]) == 255 ? parseNewStorageInfo(bArr) : parseOldStorageInfo(bArr);
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            byte bitValue = 0;
            for (SDCardBean sDCardBean : this.storageStates) {
                bitValue = CHexConver.setBitValue(bitValue, sDCardBean.getType(), sDCardBean.isOnline());
                if (sDCardBean.getIndex() != 4) {
                    byteArrayOutputStream2.write(CHexConver.intToBigBytes(sDCardBean.getDevHandler()));
                }
            }
            byteArrayOutputStream.write(bitValue);
            byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
            byteArrayOutputStream.write(this.isDeviceReuse ? 1 : 0);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("StorageInfo{version=");
        sb.append(this.version);
        sb.append(", storageStates=");
        sb.append(this.storageStates);
        sb.append(", isDeviceReuse=");
        return n.n(sb, this.isDeviceReuse, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeTypedList(this.storageStates);
        parcel.writeByte(this.isDeviceReuse ? (byte) 1 : (byte) 0);
    }

    public DevStorageInfo(List<SDCardBean> list, boolean z4) {
        this.storageStates = list;
        this.isDeviceReuse = z4;
    }

    public DevStorageInfo(Parcel parcel) {
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(SDCardBean.CREATOR);
        Objects.requireNonNull(arrayListCreateTypedArrayList);
        this.storageStates = arrayListCreateTypedArrayList;
        this.isDeviceReuse = parcel.readByte() != 0;
    }
}
