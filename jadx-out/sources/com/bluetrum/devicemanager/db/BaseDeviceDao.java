package com.bluetrum.devicemanager.db;

import androidx.lifecycle.x;

/* JADX INFO: loaded from: classes.dex */
public interface BaseDeviceDao {
    void deleteAll();

    void deleteBaseDevice(BaseDevice baseDevice);

    void deleteBaseDevice(String str);

    BaseDevice getBaseDevice(String str);

    x getBaseDevices();

    void insertBaseDevice(BaseDevice baseDevice);

    void updateBaseDevice(BaseDevice baseDevice);
}
