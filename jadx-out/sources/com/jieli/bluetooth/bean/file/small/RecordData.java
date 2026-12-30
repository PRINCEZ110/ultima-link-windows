package com.jieli.bluetooth.bean.file.small;

import a3.n;
import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.interfaces.IDataOp;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class RecordData implements IDataOp, Parcelable {
    public static final Parcelable.Creator<RecordData> CREATOR = new Parcelable.Creator<RecordData>() { // from class: com.jieli.bluetooth.bean.file.small.RecordData.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecordData createFromParcel(Parcel parcel) {
            return new RecordData(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public RecordData[] newArray(int i3) {
            return new RecordData[i3];
        }
    };
    private byte[] data;
    private final long date;
    private final int fileType;
    private int hour;
    private final int interval;
    private int minute;
    private final int version;

    public RecordData(int i3, long j2, int i6, int i7) {
        this(i3, j2, i6, i7, 0, 0, new byte[0]);
    }

    public static byte[] convertDataByRecordList(List<RecordData> list) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Iterator<RecordData> it = list.iterator();
            while (it.hasNext()) {
                byteArrayOutputStream.write(it.next().toData());
            }
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static int parseRecordDataList(int i3, long j2, int i6, int i7, byte[] bArr, int i8, List<RecordData> list) {
        int i9 = i8;
        while (true) {
            int i10 = i9 + 4;
            if (i10 > bArr.length) {
                break;
            }
            int length = bArr.length - i9;
            byte[] bArr2 = new byte[length];
            System.arraycopy(bArr, i9, bArr2, 0, length);
            RecordData recordData = new RecordData(i3, j2, i6, i7);
            if (recordData.parseData(bArr2) <= 0) {
                break;
            }
            list.add(recordData);
            i9 = i10;
        }
        return i9;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public byte[] getData() {
        return this.data;
    }

    public long getDate() {
        return this.date;
    }

    public int getFileType() {
        return this.fileType;
    }

    public int getHour() {
        return this.hour;
    }

    public int getInterval() {
        return this.interval;
    }

    public int getMinute() {
        return this.minute;
    }

    public long getStartTime() {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(this.date);
        calendar.set(11, this.hour);
        calendar.set(12, this.minute);
        return calendar.getTimeInMillis();
    }

    public int getVersion() {
        return this.version;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (bArr == null || bArr.length < 4) {
            return 0;
        }
        this.hour = CHexConver.byteToInt(bArr[0]);
        this.minute = CHexConver.byteToInt(bArr[1]);
        int iBytesToInt = CHexConver.bytesToInt(bArr, 2, 2);
        int i3 = iBytesToInt + 4;
        if (i3 > bArr.length) {
            return 4;
        }
        byte[] bArr2 = new byte[iBytesToInt];
        this.data = bArr2;
        System.arraycopy(bArr, 4, bArr2, 0, iBytesToInt);
        return i3;
    }

    @Override // com.jieli.bluetooth.interfaces.IDataOp
    public byte[] toData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(this.hour);
            byteArrayOutputStream.write(this.minute);
            byteArrayOutputStream.write(CHexConver.int2byte2(this.data.length));
            byteArrayOutputStream.write(this.data);
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e7) {
            throw new RuntimeException(e7);
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("RecordData{fileType=");
        sb.append(this.fileType);
        sb.append(", date=");
        sb.append(this.date);
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", interval=");
        sb.append(this.interval);
        sb.append(", hour=");
        sb.append(this.hour);
        sb.append(", minute=");
        sb.append(this.minute);
        sb.append(", data=");
        return n.o(this.data, sb, '}');
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.fileType);
        parcel.writeLong(this.date);
        parcel.writeInt(this.version);
        parcel.writeInt(this.interval);
        parcel.writeInt(this.hour);
        parcel.writeInt(this.minute);
        parcel.writeByteArray(this.data);
    }

    public RecordData(int i3, long j2, int i6, int i7, int i8, int i9, byte[] bArr) {
        this.fileType = i3;
        this.date = j2;
        this.version = i6;
        this.interval = i7;
        this.hour = i8;
        this.minute = i9;
        this.data = bArr;
    }

    public RecordData(Parcel parcel) {
        this.fileType = parcel.readInt();
        this.date = parcel.readLong();
        this.version = parcel.readInt();
        this.interval = parcel.readInt();
        this.hour = parcel.readInt();
        this.minute = parcel.readInt();
        this.data = parcel.createByteArray();
    }
}
