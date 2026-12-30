package com.bluetrum.devicemanager;

import android.content.Context;
import androidx.appcompat.app.u0;
import androidx.room.k;
import androidx.room.p;
import androidx.room.q;
import androidx.room.r;
import androidx.room.s;
import com.bluetrum.devicemanager.db.BaseDeviceDao;
import com.bluetrum.devicemanager.db.BaseDeviceDao_Impl;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ABDeviceDb_Impl extends ABDeviceDb {
    private volatile BaseDeviceDao _baseDeviceDao;

    @Override // com.bluetrum.devicemanager.ABDeviceDb
    public BaseDeviceDao baseDeviceDao() {
        BaseDeviceDao baseDeviceDao;
        if (this._baseDeviceDao != null) {
            return this._baseDeviceDao;
        }
        synchronized (this) {
            try {
                if (this._baseDeviceDao == null) {
                    this._baseDeviceDao = new BaseDeviceDao_Impl(this);
                }
                baseDeviceDao = this._baseDeviceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return baseDeviceDao;
    }

    @Override // androidx.room.p
    public void clearAllTables() {
        super.assertNotMainThread();
        i1.a aVarB = ((androidx.sqlite.db.framework.f) super.getOpenHelper()).b();
        try {
            super.beginTransaction();
            aVarB.l("DELETE FROM `base_device`");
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
        return new k(this, new HashMap(0), new HashMap(0), "base_device");
    }

    @Override // androidx.room.p
    public i1.b createOpenHelper(androidx.room.c cVar) {
        s sVar = new s(cVar, new q(1) { // from class: com.bluetrum.devicemanager.ABDeviceDb_Impl.1
            @Override // androidx.room.q
            public void createAllTables(i1.a aVar) {
                aVar.l("CREATE TABLE IF NOT EXISTS `base_device` (`address` TEXT NOT NULL, `name` TEXT NOT NULL, `random` BLOB NOT NULL, PRIMARY KEY(`address`))");
                aVar.l("CREATE INDEX IF NOT EXISTS `index_base_device_address` ON `base_device` (`address`)");
                aVar.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                aVar.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'aceb51004628f9518e316da307c8bc22')");
            }

            @Override // androidx.room.q
            public void dropAllTables(i1.a aVar) {
                aVar.l("DROP TABLE IF EXISTS `base_device`");
                if (((p) ABDeviceDb_Impl.this).mCallbacks == null || ((p) ABDeviceDb_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) ABDeviceDb_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onCreate(i1.a aVar) {
                if (((p) ABDeviceDb_Impl.this).mCallbacks == null || ((p) ABDeviceDb_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) ABDeviceDb_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onOpen(i1.a aVar) {
                ((p) ABDeviceDb_Impl.this).mDatabase = aVar;
                ABDeviceDb_Impl.this.internalInitInvalidationTracker(aVar);
                if (((p) ABDeviceDb_Impl.this).mCallbacks == null || ((p) ABDeviceDb_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) ABDeviceDb_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onPreMigrate(i1.a aVar) throws IOException {
                u3.f.l(aVar);
            }

            @Override // androidx.room.q
            public r onValidateSchema(i1.a aVar) throws IOException {
                HashMap map = new HashMap(3);
                map.put("address", new g1.a("address", "TEXT", true, 1, null, 1));
                map.put("name", new g1.a("name", "TEXT", true, 0, null, 1));
                map.put("random", new g1.a("random", "BLOB", true, 0, null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new g1.d("index_base_device_address", false, Arrays.asList("address"), Arrays.asList("ASC")));
                g1.e eVar = new g1.e("base_device", map, hashSet, hashSet2);
                g1.e eVarA = g1.e.a(aVar, "base_device");
                if (eVar.equals(eVarA)) {
                    return new r(true, null);
                }
                return new r(false, "base_device(com.bluetrum.devicemanager.db.BaseDevice).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
            }

            @Override // androidx.room.q
            public void onPostMigrate(i1.a aVar) {
            }
        }, "aceb51004628f9518e316da307c8bc22", "74b7307df40bbc080504be55ac21eeb5");
        Context context = cVar.f2358a;
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        return cVar.f2360c.f(new u0(context, cVar.f2359b, sVar));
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
        map.put(BaseDeviceDao.class, BaseDeviceDao_Impl.getRequiredConverters());
        return map;
    }
}
