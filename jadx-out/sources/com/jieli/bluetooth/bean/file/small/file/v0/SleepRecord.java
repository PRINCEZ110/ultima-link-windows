package com.jieli.bluetooth.bean.file.small.file.v0;

import android.os.Parcel;
import android.os.Parcelable;
import com.jieli.bluetooth.bean.file.small.RecordData;
import com.jieli.bluetooth.utils.CHexConver;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SleepRecord implements Parcelable {
    public static final Parcelable.Creator<SleepRecord> CREATOR = new Parcelable.Creator<SleepRecord>() { // from class: com.jieli.bluetooth.bean.file.small.file.v0.SleepRecord.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SleepRecord createFromParcel(Parcel parcel) {
            return new SleepRecord(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SleepRecord[] newArray(int i3) {
            return new SleepRecord[i3];
        }
    };
    public static final int EVALUATE_HIGH = 3;
    public static final int EVALUATE_LOW = 1;
    public static final int EVALUATE_NORMAL = 2;
    public static final int EVALUATE_NOT_UPDATED = 0;
    public static final int EVALUATE_UNKNOWN = -1;
    public static final int TYPE_CLEAR = 255;
    public static final int TYPE_DEEP_SLEEP = 2;
    public static final int TYPE_LIGHT_SLEEP = 1;
    public static final int TYPE_REM = 3;
    public static final int TYPE_SNOOZE = 4;
    private final RecordData recordData;
    private final List<Record> recordList;

    public SleepRecord(RecordData recordData) {
        this.recordData = recordData;
        this.recordList = new ArrayList();
        parseSleep(recordData);
    }

    private void parseSleep(RecordData recordData) {
        boolean z4;
        int i3;
        byte[] bArr;
        if (recordData.getFileType() == 5 && recordData.getVersion() == 0) {
            byte[] data = recordData.getData();
            long startTime = recordData.getStartTime();
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(startTime);
            this.recordList.clear();
            int i6 = 0;
            if (recordData.getHour() == 255 && recordData.getMinute() == 255) {
                z4 = true;
                i3 = 0;
            } else {
                z4 = false;
                i3 = 0;
            }
            while (i6 < data.length) {
                if (z4) {
                    if (i6 + 7 > data.length) {
                        return;
                    }
                } else if (i6 + 2 > data.length) {
                    return;
                }
                if (i3 > 0) {
                    calendar.add(12, recordData.getInterval() * i3);
                }
                if (z4) {
                    int iByteToInt = CHexConver.byteToInt(data[i6]);
                    int iByteToInt2 = CHexConver.byteToInt(data[i6 + 1]);
                    int iByteToInt3 = CHexConver.byteToInt(data[i6 + 2]);
                    int iByteToInt4 = CHexConver.byteToInt(data[i6 + 3]);
                    int iByteToInt5 = CHexConver.byteToInt(data[i6 + 4]);
                    int iByteToInt6 = CHexConver.byteToInt(data[i6 + 5]);
                    int iByteToInt7 = CHexConver.byteToInt(data[i6 + 6]);
                    i6 += 7;
                    bArr = data;
                    this.recordList.add(new Record(calendar.getTimeInMillis(), iByteToInt, iByteToInt2, iByteToInt3, iByteToInt4, iByteToInt5, iByteToInt6, iByteToInt7));
                } else {
                    bArr = data;
                    int iByteToInt8 = CHexConver.byteToInt(bArr[i6]);
                    int iByteToInt9 = CHexConver.byteToInt(bArr[i6 + 1]);
                    i6 += 2;
                    this.recordList.add(new Record(calendar.getTimeInMillis(), iByteToInt8, iByteToInt9));
                }
                i3++;
                data = bArr;
                z4 = z4;
            }
        }
    }

    private int sleepEvaluate(Record record, int i3) {
        if (record == null || !isAnalyzeData() || record.getValue().length < 7) {
            return -1;
        }
        return (record.getValue()[4] >> (i3 * 2)) & 3;
    }

    public int deepSleepEvaluate(Record record) {
        return sleepEvaluate(record, 1);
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

    public boolean isAnalyzeData() {
        return this.recordData.getHour() == 255 && this.recordData.getMinute() == 255;
    }

    public int lightSleepEvaluate(Record record) {
        return sleepEvaluate(record, 2);
    }

    public int remEvaluate(Record record) {
        return sleepEvaluate(record, 3);
    }

    public int sleepDurationEvaluate(Record record) {
        return sleepEvaluate(record, 0);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeParcelable(this.recordData, i3);
        parcel.writeTypedList(this.recordList);
    }

    public SleepRecord(Parcel parcel) {
        this.recordData = (RecordData) parcel.readParcelable(RecordData.class.getClassLoader());
        this.recordList = parcel.createTypedArrayList(Record.CREATOR);
    }
}
