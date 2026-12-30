package com.jieli.bluetooth.bean.file.small.file.v0;

import com.jieli.bluetooth.bean.file.small.RecordData;
import com.jieli.bluetooth.utils.CHexConver;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BloodOxygenRecord {
    private final RecordData recordData;
    private final List<Record> recordList = new ArrayList();

    public BloodOxygenRecord(RecordData recordData) {
        this.recordData = recordData;
        parseBloodOxygen(recordData);
    }

    private void parseBloodOxygen(RecordData recordData) {
        if (recordData.getFileType() == 4 && recordData.getVersion() == 0) {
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

    public RecordData getRecordData() {
        return this.recordData;
    }

    public List<Record> getRecordList() {
        return this.recordList;
    }
}
