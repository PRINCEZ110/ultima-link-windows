package com.yscoco.kanha.database.dao;

import android.database.Cursor;
import androidx.room.d;
import androidx.room.e;
import androidx.room.p;
import androidx.room.t;
import com.umeng.analytics.pro.bc;
import com.yscoco.kanha.constant.BundleConstant;
import com.yscoco.kanha.database.entity.DeviceInfoEntity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceInfoDao_Impl implements DeviceInfoDao {
    private final p __db;
    private final d __deletionAdapterOfDeviceInfoEntity;
    private final e __insertionAdapterOfDeviceInfoEntity;

    public DeviceInfoDao_Impl(p pVar) {
        this.__db = pVar;
        this.__insertionAdapterOfDeviceInfoEntity = new e(pVar) { // from class: com.yscoco.kanha.database.dao.DeviceInfoDao_Impl.1
            @Override // androidx.room.y
            public String createQuery() {
                return "INSERT OR REPLACE INTO `device_info` (`mac`,`ble_mac`,`product_id`,`device_name`,`location`,`longitude`,`latitude`,`last_record_time`) VALUES (?,?,?,?,?,?,?,?)";
            }

            @Override // androidx.room.e
            public void bind(i1.e eVar, DeviceInfoEntity deviceInfoEntity) {
                if (deviceInfoEntity.getMac() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, deviceInfoEntity.getMac());
                }
                if (deviceInfoEntity.getBleMac() == null) {
                    eVar.s(2);
                } else {
                    eVar.c(2, deviceInfoEntity.getBleMac());
                }
                eVar.D(3, deviceInfoEntity.getProductId());
                if (deviceInfoEntity.getDeviceName() == null) {
                    eVar.s(4);
                } else {
                    eVar.c(4, deviceInfoEntity.getDeviceName());
                }
                if (deviceInfoEntity.getLocation() == null) {
                    eVar.s(5);
                } else {
                    eVar.c(5, deviceInfoEntity.getLocation());
                }
                if (deviceInfoEntity.getLongitude() == null) {
                    eVar.s(6);
                } else {
                    eVar.c(6, deviceInfoEntity.getLongitude());
                }
                if (deviceInfoEntity.getLatitude() == null) {
                    eVar.s(7);
                } else {
                    eVar.c(7, deviceInfoEntity.getLatitude());
                }
                eVar.D(8, deviceInfoEntity.getLastRecordTime());
            }
        };
        this.__deletionAdapterOfDeviceInfoEntity = new d(pVar) { // from class: com.yscoco.kanha.database.dao.DeviceInfoDao_Impl.2
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM `device_info` WHERE `mac` = ?";
            }

            @Override // androidx.room.d
            public void bind(i1.e eVar, DeviceInfoEntity deviceInfoEntity) {
                if (deviceInfoEntity.getMac() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, deviceInfoEntity.getMac());
                }
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.yscoco.kanha.database.dao.DeviceInfoDao
    public void addDevice(DeviceInfoEntity deviceInfoEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfDeviceInfoEntity.insert(deviceInfoEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.yscoco.kanha.database.dao.DeviceInfoDao
    public DeviceInfoEntity getDeviceInfo(String str) {
        t tVarB = t.b(1, "SELECT * FROM device_info WHERE mac = ?");
        if (str == null) {
            tVarB.s(1);
        } else {
            tVarB.c(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorN = f.N(this.__db, tVarB);
        try {
            int i3 = o3.e.i(cursorN, BundleConstant.MAC_KEY);
            int i6 = o3.e.i(cursorN, "ble_mac");
            int i7 = o3.e.i(cursorN, "product_id");
            int i8 = o3.e.i(cursorN, bc.J);
            int i9 = o3.e.i(cursorN, "location");
            int i10 = o3.e.i(cursorN, "longitude");
            int i11 = o3.e.i(cursorN, "latitude");
            int i12 = o3.e.i(cursorN, "last_record_time");
            DeviceInfoEntity deviceInfoEntity = null;
            String string = null;
            if (cursorN.moveToFirst()) {
                DeviceInfoEntity deviceInfoEntity2 = new DeviceInfoEntity();
                deviceInfoEntity2.setMac(cursorN.isNull(i3) ? null : cursorN.getString(i3));
                deviceInfoEntity2.setBleMac(cursorN.isNull(i6) ? null : cursorN.getString(i6));
                deviceInfoEntity2.setProductId(cursorN.getInt(i7));
                deviceInfoEntity2.setDeviceName(cursorN.isNull(i8) ? null : cursorN.getString(i8));
                deviceInfoEntity2.setLocation(cursorN.isNull(i9) ? null : cursorN.getString(i9));
                deviceInfoEntity2.setLongitude(cursorN.isNull(i10) ? null : cursorN.getString(i10));
                if (!cursorN.isNull(i11)) {
                    string = cursorN.getString(i11);
                }
                deviceInfoEntity2.setLatitude(string);
                deviceInfoEntity2.setLastRecordTime(cursorN.getLong(i12));
                deviceInfoEntity = deviceInfoEntity2;
            }
            return deviceInfoEntity;
        } finally {
            cursorN.close();
            tVarB.n();
        }
    }

    @Override // com.yscoco.kanha.database.dao.DeviceInfoDao
    public List<DeviceInfoEntity> getDeviceInfoList() {
        t tVarB = t.b(0, "SELECT * FROM device_info");
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorN = f.N(this.__db, tVarB);
        try {
            int i3 = o3.e.i(cursorN, BundleConstant.MAC_KEY);
            int i6 = o3.e.i(cursorN, "ble_mac");
            int i7 = o3.e.i(cursorN, "product_id");
            int i8 = o3.e.i(cursorN, bc.J);
            int i9 = o3.e.i(cursorN, "location");
            int i10 = o3.e.i(cursorN, "longitude");
            int i11 = o3.e.i(cursorN, "latitude");
            int i12 = o3.e.i(cursorN, "last_record_time");
            ArrayList arrayList = new ArrayList(cursorN.getCount());
            while (cursorN.moveToNext()) {
                DeviceInfoEntity deviceInfoEntity = new DeviceInfoEntity();
                String string = null;
                deviceInfoEntity.setMac(cursorN.isNull(i3) ? null : cursorN.getString(i3));
                deviceInfoEntity.setBleMac(cursorN.isNull(i6) ? null : cursorN.getString(i6));
                deviceInfoEntity.setProductId(cursorN.getInt(i7));
                deviceInfoEntity.setDeviceName(cursorN.isNull(i8) ? null : cursorN.getString(i8));
                deviceInfoEntity.setLocation(cursorN.isNull(i9) ? null : cursorN.getString(i9));
                deviceInfoEntity.setLongitude(cursorN.isNull(i10) ? null : cursorN.getString(i10));
                if (!cursorN.isNull(i11)) {
                    string = cursorN.getString(i11);
                }
                deviceInfoEntity.setLatitude(string);
                deviceInfoEntity.setLastRecordTime(cursorN.getLong(i12));
                arrayList.add(deviceInfoEntity);
            }
            return arrayList;
        } finally {
            cursorN.close();
            tVarB.n();
        }
    }

    @Override // com.yscoco.kanha.database.dao.DeviceInfoDao
    public void removeDevice(DeviceInfoEntity deviceInfoEntity) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfDeviceInfoEntity.handle(deviceInfoEntity);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }
}
