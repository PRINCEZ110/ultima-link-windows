package com.yscoco.kanha.database;

import androidx.room.p;
import com.yscoco.kanha.database.dao.DeviceInfoDao;
import com.yscoco.kanha.database.dao.EqInfoDao;

/* JADX INFO: loaded from: classes.dex */
public abstract class AppDatabase extends p {
    public abstract DeviceInfoDao deviceInfoDao();

    public abstract EqInfoDao eqInfoDao();
}
