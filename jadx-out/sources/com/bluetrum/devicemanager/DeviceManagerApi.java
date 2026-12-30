package com.bluetrum.devicemanager;

import android.content.Context;
import androidx.lifecycle.x;
import com.bluetrum.devicemanager.db.BaseDevice;
import com.bluetrum.devicemanager.db.BaseDeviceDao;
import com.bluetrum.devicemanager.db.BlockRecord;
import com.bluetrum.devicemanager.db.BlockRecordDao;
import com.bluetrum.devicemanager.models.ABDevice;

/* JADX INFO: loaded from: classes.dex */
public class DeviceManagerApi {
    private static final String TAG = "DeviceManagerApi";
    private ABBlockDb mAbBlockDb;
    private ABDeviceDb mAbDeviceDb;
    private BaseDeviceDao mBaseDeviceDao;
    private BlockRecordDao mBlockRecordDao;
    private Context mContext;

    public DeviceManagerApi(Context context) {
        this.mContext = context;
        initDb(context);
    }

    private void initDb(Context context) {
        ABDeviceDb database = ABDeviceDb.getDatabase(context);
        this.mAbDeviceDb = database;
        this.mBaseDeviceDao = database.baseDeviceDao();
        ABBlockDb database2 = ABBlockDb.getDatabase(context);
        this.mAbBlockDb = database2;
        this.mBlockRecordDao = database2.blockRecordDao();
    }

    public void deleteBlockRecord(String str) {
        this.mAbBlockDb.deleteBlockRecord(str);
    }

    public void deleteBtDevice(ABDevice aBDevice) {
    }

    public BaseDevice getBaseDevice(String str) {
        return this.mBaseDeviceDao.getBaseDevice(str);
    }

    public x getBaseDevices() {
        return this.mBaseDeviceDao.getBaseDevices();
    }

    @Deprecated
    public long getBlockTime(String str) {
        BlockRecord blockRecord = this.mAbBlockDb.getBlockRecord(str);
        if (blockRecord != null) {
            return blockRecord.getBlockTime();
        }
        return 0L;
    }

    public void getBlockTimeAsync(String str, final ABBlockDb.Callback<Long> callback) {
        this.mAbBlockDb.getBlockRecordAsync(str, new ABBlockDb.Callback<BlockRecord>() { // from class: com.bluetrum.devicemanager.DeviceManagerApi.1
            @Override // com.bluetrum.devicemanager.ABBlockDb.Callback
            public void onComplete(BlockRecord blockRecord) {
                callback.onComplete(Long.valueOf(blockRecord != null ? blockRecord.getBlockTime() : 0L));
            }
        });
    }

    public void insertBlockRecord(String str, long j2) {
        this.mAbBlockDb.insertBlockRecord(str, j2);
    }

    public void insertBtDevice(ABDevice aBDevice) {
    }

    public void updateBlockRecord(String str, long j2) {
        this.mAbBlockDb.updateBlockRecord(str, j2);
    }

    public void updatePodDevice(ABDevice aBDevice) {
    }
}
