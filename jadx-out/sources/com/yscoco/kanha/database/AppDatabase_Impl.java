package com.yscoco.kanha.database;

import android.content.Context;
import androidx.appcompat.app.u0;
import androidx.room.c;
import androidx.room.k;
import androidx.room.p;
import androidx.room.q;
import androidx.room.r;
import androidx.room.s;
import androidx.sqlite.db.framework.f;
import com.umeng.analytics.pro.bc;
import com.yscoco.kanha.constant.BundleConstant;
import com.yscoco.kanha.database.dao.DeviceInfoDao;
import com.yscoco.kanha.database.dao.DeviceInfoDao_Impl;
import com.yscoco.kanha.database.dao.EqInfoDao;
import com.yscoco.kanha.database.dao.EqInfoDao_Impl;
import g1.e;
import i1.a;
import i1.b;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
public final class AppDatabase_Impl extends AppDatabase {
    private volatile DeviceInfoDao _deviceInfoDao;
    private volatile EqInfoDao _eqInfoDao;

    @Override // androidx.room.p
    public void clearAllTables() {
        super.assertNotMainThread();
        a aVarB = ((f) super.getOpenHelper()).b();
        try {
            super.beginTransaction();
            aVarB.l("DELETE FROM `device_info`");
            aVarB.l("DELETE FROM `eq_info`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            aVarB.M("PRAGMA wal_checkpoint(FULL)").close();
            if (!aVarB.w()) {
                aVarB.l("VACUUM");
            }
        }
    }

    @Override // androidx.room.p
    public k createInvalidationTracker() {
        return new k(this, new HashMap(0), new HashMap(0), "device_info", "eq_info");
    }

    @Override // androidx.room.p
    public b createOpenHelper(c cVar) {
        s sVar = new s(cVar, new q(1) { // from class: com.yscoco.kanha.database.AppDatabase_Impl.1
            @Override // androidx.room.q
            public void createAllTables(a aVar) {
                aVar.l("CREATE TABLE IF NOT EXISTS `device_info` (`mac` TEXT NOT NULL, `ble_mac` TEXT, `product_id` INTEGER NOT NULL, `device_name` TEXT, `location` TEXT, `longitude` TEXT, `latitude` TEXT, `last_record_time` INTEGER NOT NULL, PRIMARY KEY(`mac`))");
                aVar.l("CREATE TABLE IF NOT EXISTS `eq_info` (`device_tag` TEXT NOT NULL, `name` TEXT NOT NULL, `is_custom` INTEGER NOT NULL, `custom_index` INTEGER NOT NULL, `freq` TEXT, `gain` TEXT, PRIMARY KEY(`device_tag`, `custom_index`))");
                aVar.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                aVar.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'fae408b3d20fa7c625932c46eb4cbeb1')");
            }

            @Override // androidx.room.q
            public void dropAllTables(a aVar) {
                aVar.l("DROP TABLE IF EXISTS `device_info`");
                aVar.l("DROP TABLE IF EXISTS `eq_info`");
                if (((p) AppDatabase_Impl.this).mCallbacks == null || ((p) AppDatabase_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) AppDatabase_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onCreate(a aVar) {
                if (((p) AppDatabase_Impl.this).mCallbacks == null || ((p) AppDatabase_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) AppDatabase_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onOpen(a aVar) {
                ((p) AppDatabase_Impl.this).mDatabase = aVar;
                AppDatabase_Impl.this.internalInitInvalidationTracker(aVar);
                if (((p) AppDatabase_Impl.this).mCallbacks == null || ((p) AppDatabase_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) AppDatabase_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onPreMigrate(a aVar) throws IOException {
                u3.f.l(aVar);
            }

            @Override // androidx.room.q
            public r onValidateSchema(a aVar) throws IOException {
                HashMap map = new HashMap(8);
                map.put(BundleConstant.MAC_KEY, new g1.a(BundleConstant.MAC_KEY, "TEXT", true, 1, null, 1));
                map.put("ble_mac", new g1.a("ble_mac", "TEXT", false, 0, null, 1));
                map.put("product_id", new g1.a("product_id", "INTEGER", true, 0, null, 1));
                map.put(bc.J, new g1.a(bc.J, "TEXT", false, 0, null, 1));
                map.put("location", new g1.a("location", "TEXT", false, 0, null, 1));
                map.put("longitude", new g1.a("longitude", "TEXT", false, 0, null, 1));
                map.put("latitude", new g1.a("latitude", "TEXT", false, 0, null, 1));
                map.put("last_record_time", new g1.a("last_record_time", "INTEGER", true, 0, null, 1));
                e eVar = new e("device_info", map, new HashSet(0), new HashSet(0));
                e eVarA = e.a(aVar, "device_info");
                if (!eVar.equals(eVarA)) {
                    return new r(false, "device_info(com.yscoco.kanha.database.entity.DeviceInfoEntity).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
                }
                HashMap map2 = new HashMap(6);
                map2.put("device_tag", new g1.a("device_tag", "TEXT", true, 1, null, 1));
                map2.put("name", new g1.a("name", "TEXT", true, 0, null, 1));
                map2.put("is_custom", new g1.a("is_custom", "INTEGER", true, 0, null, 1));
                map2.put("custom_index", new g1.a("custom_index", "INTEGER", true, 2, null, 1));
                map2.put("freq", new g1.a("freq", "TEXT", false, 0, null, 1));
                map2.put("gain", new g1.a("gain", "TEXT", false, 0, null, 1));
                e eVar2 = new e("eq_info", map2, new HashSet(0), new HashSet(0));
                e eVarA2 = e.a(aVar, "eq_info");
                if (eVar2.equals(eVarA2)) {
                    return new r(true, null);
                }
                return new r(false, "eq_info(com.yscoco.kanha.database.entity.EqInfoEntity).\n Expected:\n" + eVar2 + "\n Found:\n" + eVarA2);
            }

            @Override // androidx.room.q
            public void onPostMigrate(a aVar) {
            }
        }, "fae408b3d20fa7c625932c46eb4cbeb1", "8f62f19151c072683ab5fbb9170cde75");
        Context context = cVar.f2358a;
        d.e(context, com.umeng.analytics.pro.f.X);
        return cVar.f2360c.f(new u0(context, cVar.f2359b, sVar));
    }

    @Override // com.yscoco.kanha.database.AppDatabase
    public DeviceInfoDao deviceInfoDao() {
        DeviceInfoDao deviceInfoDao;
        if (this._deviceInfoDao != null) {
            return this._deviceInfoDao;
        }
        synchronized (this) {
            try {
                if (this._deviceInfoDao == null) {
                    this._deviceInfoDao = new DeviceInfoDao_Impl(this);
                }
                deviceInfoDao = this._deviceInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return deviceInfoDao;
    }

    @Override // com.yscoco.kanha.database.AppDatabase
    public EqInfoDao eqInfoDao() {
        EqInfoDao eqInfoDao;
        if (this._eqInfoDao != null) {
            return this._eqInfoDao;
        }
        synchronized (this) {
            try {
                if (this._eqInfoDao == null) {
                    this._eqInfoDao = new EqInfoDao_Impl(this);
                }
                eqInfoDao = this._eqInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return eqInfoDao;
    }

    @Override // androidx.room.p
    public List<no.nordicsemi.android.support.v18.scanner.b> getAutoMigrations(Map<Class<Object>, Object> map) {
        return Arrays.asList(new no.nordicsemi.android.support.v18.scanner.b[0]);
    }

    @Override // androidx.room.p
    public Set<Class<Object>> getRequiredAutoMigrationSpecs() {
        return new HashSet();
    }

    @Override // androidx.room.p
    public Map<Class<?>, List<Class<?>>> getRequiredTypeConverters() {
        HashMap map = new HashMap();
        map.put(DeviceInfoDao.class, DeviceInfoDao_Impl.getRequiredConverters());
        map.put(EqInfoDao.class, EqInfoDao_Impl.getRequiredConverters());
        return map;
    }
}
