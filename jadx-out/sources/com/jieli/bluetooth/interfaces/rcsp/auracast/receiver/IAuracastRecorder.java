package com.jieli.bluetooth.interfaces.rcsp.auracast.receiver;

import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.AuracastRecord;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IAuracastRecorder {
    void addAuracstRecord(AuracastRecord auracastRecord);

    void addOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener);

    void clearRecords();

    AuracastRecord findAuracastRecord(String str, AuracastBroadcast auracastBroadcast);

    List<AuracastRecord> getAuracastRecords(String str);

    void removeAuracastRecord(AuracastRecord auracastRecord);

    boolean removeAuracastRecords(String str);

    void removeOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener);
}
