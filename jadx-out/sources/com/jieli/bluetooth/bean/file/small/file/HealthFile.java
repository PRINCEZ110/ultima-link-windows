package com.jieli.bluetooth.bean.file.small.file;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.file.small.RecordData;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class HealthFile implements IDataOp, Parcelable {
    public static final Parcelable.Creator<HealthFile> CREATOR = new Parcelable.Creator<HealthFile>() { // from class: com.jieli.bluetooth.bean.file.small.file.HealthFile.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthFile createFromParcel(Parcel parcel) {
            return new HealthFile(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HealthFile[] newArray(int i3) {
            return new HealthFile[i3];
        }
    };
    private short crc;
    private long date;
    private int fileType;
    private int interval;
    private final List<RecordData> recordList;
    private byte[] reserve;
    private int version;

    public HealthFile() {
        this.recordList = new ArrayList();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public short getCrc() {
        return this.crc;
    }

    public long getDate() {
        return this.date;
    }

    public int getFileType() {
        return this.fileType;
    }

    public int getInterval() {
        return this.interval;
    }

    public List<RecordData> getRecordList() {
        return this.recordList;
    }

    public byte[] getReserve() {
        return this.reserve;
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 11) {
            return 0;
        }
        this.fileType = CHexConver.byteToInt(bArr[0]);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 1, 2);
        int iMax = Math.max(CHexConver.byteToInt(bArr[3]) - 1, 0);
        int iByteToInt = CHexConver.byteToInt(bArr[4]);
        Calendar calendar = Calendar.getInstance();
        calendar.set(iBytesToInt, iMax, iByteToInt);
        this.date = calendar.getTimeInMillis();
        this.crc = CHexConver.bytesToShort(bArr, 5);
        this.version = CHexConver.byteToInt(bArr[7]);
        this.interval = CHexConver.byteToInt(bArr[8]);
        byte[] bArr2 = new byte[2];
        this.reserve = bArr2;
        System.arraycopy(bArr, 9, bArr2, 0, 2);
        this.recordList.clear();
        if (11 >= bArr.length) {
            return 11;
        }
        int length = bArr.length - 11;
        byte[] bArr3 = new byte[length];
        System.arraycopy(bArr, 11, bArr3, 0, length);
        return RecordData.parseRecordDataList(this.fileType, this.date, this.version, this.interval, bArr3, 0, this.recordList) + 11;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.fileType);
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(this.date);
            int i3 = calendar.get(1);
            int i6 = calendar.get(2) + 1;
            int i7 = calendar.get(5);
            byteArrayOutputStream.write(CHexConver.int2byte2(i3));
            byteArrayOutputStream.write(i6);
            byteArrayOutputStream.write(i7);
            byteArrayOutputStream.write(CHexConver.int2byte2(this.crc));
            byteArrayOutputStream.write(this.version);
            byteArrayOutputStream.write(this.interval);
            byteArrayOutputStream.write(this.reserve);
            byteArrayOutputStream.write(RecordData.convertDataByRecordList(this.recordList));
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String toString() {
        return "HealthFile{fileType=" + this.fileType + ", date=" + this.date + ", crc=" + ((int) this.crc) + ", version=" + this.version + ", interval=" + this.interval + ", reserve=" + CHexConver.byte2HexStr(this.reserve) + ", recordList=" + this.recordList + '}';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.fileType);
        parcel.writeLong(this.date);
        parcel.writeInt(this.crc);
        parcel.writeInt(this.version);
        parcel.writeInt(this.interval);
        parcel.writeByteArray(this.reserve);
        parcel.writeTypedList(this.recordList);
    }

    public HealthFile(Parcel parcel) {
        this.fileType = parcel.readInt();
        this.date = parcel.readLong();
        this.crc = (short) parcel.readInt();
        this.version = parcel.readInt();
        this.interval = parcel.readInt();
        this.reserve = parcel.createByteArray();
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(RecordData.CREATOR);
        Objects.requireNonNull(arrayListCreateTypedArrayList);
        this.recordList = arrayListCreateTypedArrayList;
    }
}
