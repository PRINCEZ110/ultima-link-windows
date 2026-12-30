package com.jieli.bluetooth.bean.file.small;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CommonUtil;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class SmallFileData implements IDataOp, Parcelable {
    public static final Parcelable.Creator<SmallFileData> CREATOR = new Parcelable.Creator<SmallFileData>() { // from class: com.jieli.bluetooth.bean.file.small.SmallFileData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SmallFileData createFromParcel(Parcel parcel) {
            return new SmallFileData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SmallFileData[] newArray(int i3) {
            return new SmallFileData[i3];
        }
    };
    public static final int TYPE_BLOOD_OXYGEN = 4;
    public static final int TYPE_CALL_LOGS = 8;
    public static final int TYPE_CONTACTS = 1;
    public static final int TYPE_HEART_RATE = 3;
    public static final int TYPE_MESSAGE = 6;
    public static final int TYPE_SLEEP = 5;
    public static final int TYPE_SPORT_RECORD = 2;
    public static final int TYPE_STEP_DATA = 9;
    public static final int TYPE_UNKNOWN = 0;
    public static final int TYPE_WEATHER = 7;
    public static final int TYPE_WEIGHT = 255;
    private byte[] fileData;
    private final int fileType;

    public SmallFileData(int i3) {
        this(i3, new byte[0]);
    }

    public static String printSmallFileType(int i3) {
        if (i3 == 255) {
            return "TYPE_WEIGHT(-1)";
        }
        switch (i3) {
            case 0:
                return "TYPE_UNKNOWN(0)";
            case 1:
                return "TYPE_CONTACTS(1)";
            case 2:
                return "TYPE_SPORT_RECORD(2)";
            case 3:
                return "TYPE_HEART_RATE(3)";
            case 4:
                return "TYPE_BLOOD_OXYGEN(4)";
            case 5:
                return "TYPE_SLEEP(5)";
            case 6:
                return "TYPE_MESSAGE(6)";
            case 7:
                return "TYPE_WEATHER(7)";
            case 8:
                return "TYPE_CALL_LOGS(8)";
            case 9:
                return "TYPE_STEP_DATA(9)";
            default:
                return CommonUtil.formatString("UNKNOWN_FILE_TYPE(%d)", Integer.valueOf(i3));
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getFileData() {
        return this.fileData;
    }

    public int getFileType() {
        return this.fileType;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null) {
            return 0;
        }
        this.fileData = bArr;
        return bArr.length;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        return this.fileData;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SmallFileData{fileType=");
        sb.append(this.fileType);
        sb.append(", fileData=");
        return n.o(this.fileData, sb, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.fileType);
        parcel.writeByteArray(this.fileData);
    }

    public SmallFileData(int i3, byte[] bArr) {
        this.fileType = i3;
        this.fileData = bArr;
    }

    public SmallFileData(Parcel parcel) {
        this.fileType = parcel.readInt();
        byte[] bArrCreateByteArray = parcel.createByteArray();
        Objects.requireNonNull(bArrCreateByteArray);
        this.fileData = bArrCreateByteArray;
    }
}
