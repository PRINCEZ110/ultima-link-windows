package com.yscoco.kanha.database.dao;

import com.yscoco.kanha.database.entity.DeviceInfoEntity;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface DeviceInfoDao {
    void addDevice(DeviceInfoEntity deviceInfoEntity);

    DeviceInfoEntity getDeviceInfo(String str);

    List<DeviceInfoEntity> getDeviceInfoList();

    void removeDevice(DeviceInfoEntity deviceInfoEntity);
}
