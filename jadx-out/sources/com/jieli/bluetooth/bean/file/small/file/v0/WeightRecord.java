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
public class WeightRecord implements Parcelable {
    public static final Parcelable.Creator<WeightRecord> CREATOR = new Parcelable.Creator<WeightRecord>() { // from class: com.jieli.bluetooth.bean.file.small.file.v0.WeightRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WeightRecord createFromParcel(Parcel parcel) {
            return new WeightRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public WeightRecord[] newArray(int i3) {
            return new WeightRecord[i3];
        }
    };
    private final RecordData recordData;
    private final List<Record> recordList;

    public WeightRecord(RecordData recordData) {
        this.recordData = recordData;
        this.recordList = new ArrayList();
        parseWeight(recordData);
    }

    private void parseWeight(RecordData recordData) {
        if (recordData.getFileType() != 255 || recordData.getVersion() != 0) {
            return;
        }
        byte[] data = recordData.getData();
        long startTime = recordData.getStartTime();
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(startTime);
        this.recordList.clear();
        int i3 = 0;
        int i6 = 0;
        while (true) {
            int i7 = i3 + 2;
            if (i7 > data.length) {
                return;
            }
            if (i6 > 0) {
                calendar.add(12, recordData.getInterval() * i6);
            }
            this.recordList.add(new Record(calendar.getTimeInMillis(), CHexConver.byteToInt(data[i3]), CHexConver.byteToInt(data[i3 + 1]) % 100));
            i6++;
            i3 = i7;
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

    public float getWeightRecord(Record record) {
        if (record == null || record.getValue().length == 0) {
            return 0.0f;
        }
        if (record.getValue().length < 2) {
            return record.getValue()[0];
        }
        return (record.getValue()[1] / 100.0f) + record.getValue()[0];
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.recordData, i3);
        parcel.writeTypedList(this.recordList);
    }

    public WeightRecord(Parcel parcel) {
        RecordData recordData = (RecordData) parcel.readParcelable(RecordData.class.getClassLoader());
        Objects.requireNonNull(recordData);
        this.recordData = recordData;
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(Record.CREATOR);
        Objects.requireNonNull(arrayListCreateTypedArrayList);
        this.recordList = arrayListCreateTypedArrayList;
    }
}
