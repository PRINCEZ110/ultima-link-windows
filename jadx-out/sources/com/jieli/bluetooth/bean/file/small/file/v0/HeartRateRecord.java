package com.jieli.bluetooth.bean.file.small.file.v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.file.small.RecordData;
import com.jieli.bluetooth.utils.CHexConver;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class HeartRateRecord implements Parcelable {
    public static final Parcelable.Creator<HeartRateRecord> CREATOR = new Parcelable.Creator<HeartRateRecord>() { // from class: com.jieli.bluetooth.bean.file.small.file.v0.HeartRateRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeartRateRecord createFromParcel(Parcel parcel) {
            return new HeartRateRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public HeartRateRecord[] newArray(int i3) {
            return new HeartRateRecord[i3];
        }
    };
    private final RecordData recordData;
    private final List<Record> recordList;

    public HeartRateRecord(RecordData recordData) {
        this.recordData = recordData;
        this.recordList = new ArrayList();
        parseHeartRate(recordData);
    }

    private void parseHeartRate(RecordData recordData) {
        if (recordData.getFileType() == 3 && recordData.getVersion() == 0) {
            byte[] data = recordData.getData();
            long startTime = recordData.getStartTime();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(startTime);
            this.recordList.clear();
            for (int i3 = 0; i3 < data.length; i3++) {
                if (i3 > 0) {
                    calendar.add(12, recordData.getInterval() * i3);
                }
                this.recordList.add(new Record(calendar.getTimeInMillis(), CHexConver.byteToInt(data[i3])));
            }
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public RecordData getRecordData() {
        return this.recordData;
    }

    public List<Record> getRecordList() {
        return this.recordList;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.recordData, i3);
        parcel.writeTypedList(this.recordList);
    }

    public HeartRateRecord(Parcel parcel) {
        RecordData recordData = (RecordData) parcel.readParcelable(RecordData.class.getClassLoader());
        Objects.requireNonNull(recordData);
        this.recordData = recordData;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Record.CREATOR);
        Objects.requireNonNull(arrayListCreateTypedArrayList);
        this.recordList = arrayListCreateTypedArrayList;
    }
}
