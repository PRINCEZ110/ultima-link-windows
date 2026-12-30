package com.bluetrum.devicemanager;

import android.content.Context;
import androidx.appcompat.app.u0;
import androidx.room.k;
import androidx.room.p;
import androidx.room.q;
import androidx.room.r;
import androidx.room.s;
import com.bluetrum.devicemanager.db.BlockRecordDao;
import com.bluetrum.devicemanager.db.BlockRecordDao_Impl;
import java.io.IOException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class ABBlockDb_Impl extends ABBlockDb {
    private volatile BlockRecordDao _blockRecordDao;

    @Override // com.bluetrum.devicemanager.ABBlockDb
    public BlockRecordDao blockRecordDao() {
        BlockRecordDao blockRecordDao;
        if (this._blockRecordDao != null) {
            return this._blockRecordDao;
        }
        synchronized (this) {
            try {
                if (this._blockRecordDao == null) {
                    this._blockRecordDao = new BlockRecordDao_Impl(this);
                }
                blockRecordDao = this._blockRecordDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return blockRecordDao;
    }

    @Override // androidx.room.p
    public void clearAllTables() {
        super.assertNotMainThread();
        i1.a aVarB = ((androidx.sqlite.db.framework.f) super.getOpenHelper()).b();
        try {
            super.beginTransaction();
            aVarB.l("DELETE FROM `block_record`");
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
        return new k(this, new HashMap(0), new HashMap(0), "block_record");
    }

    @Override // androidx.room.p
    public i1.b createOpenHelper(androidx.room.c cVar) {
        s sVar = new s(cVar, new q(1) { // from class: com.bluetrum.devicemanager.ABBlockDb_Impl.1
            @Override // androidx.room.q
            public void createAllTables(i1.a aVar) {
                aVar.l("CREATE TABLE IF NOT EXISTS `block_record` (`address` TEXT NOT NULL, `block_time` INTEGER NOT NULL, PRIMARY KEY(`address`))");
                aVar.l("CREATE INDEX IF NOT EXISTS `index_block_record_address` ON `block_record` (`address`)");
                aVar.l("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
                aVar.l("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '957358835a3d7330cca6470b33503d14')");
            }

            @Override // androidx.room.q
            public void dropAllTables(i1.a aVar) {
                aVar.l("DROP TABLE IF EXISTS `block_record`");
                if (((p) ABBlockDb_Impl.this).mCallbacks == null || ((p) ABBlockDb_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) ABBlockDb_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onCreate(i1.a aVar) {
                if (((p) ABBlockDb_Impl.this).mCallbacks == null || ((p) ABBlockDb_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) ABBlockDb_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onOpen(i1.a aVar) {
                ((p) ABBlockDb_Impl.this).mDatabase = aVar;
                ABBlockDb_Impl.this.internalInitInvalidationTracker(aVar);
                if (((p) ABBlockDb_Impl.this).mCallbacks == null || ((p) ABBlockDb_Impl.this).mCallbacks.size() <= 0) {
                    return;
                }
                ((p) ABBlockDb_Impl.this).mCallbacks.get(0).getClass();
                throw new ClassCastException();
            }

            @Override // androidx.room.q
            public void onPreMigrate(i1.a aVar) throws IOException {
                u3.f.l(aVar);
            }

            @Override // androidx.room.q
            public r onValidateSchema(i1.a aVar) throws IOException {
                HashMap map = new HashMap(2);
                map.put("address", new g1.a("address", "TEXT", true, 1, null, 1));
                map.put("block_time", new g1.a("block_time", "INTEGER", true, 0, null, 1));
                HashSet hashSet = new HashSet(0);
                HashSet hashSet2 = new HashSet(1);
                hashSet2.add(new g1.d("index_block_record_address", false, Arrays.asList("address"), Arrays.asList("ASC")));
                g1.e eVar = new g1.e("block_record", map, hashSet, hashSet2);
                g1.e eVarA = g1.e.a(aVar, "block_record");
                if (eVar.equals(eVarA)) {
                    return new r(true, null);
                }
                return new r(false, "block_record(com.bluetrum.devicemanager.db.BlockRecord).\n Expected:\n" + eVar + "\n Found:\n" + eVarA);
            }

            @Override // androidx.room.q
            public void onPostMigrate(i1.a aVar) {
            }
        }, "957358835a3d7330cca6470b33503d14", "2340104d4e419b1576c385c64dfa3721");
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
        map.put(BlockRecordDao.class, BlockRecordDao_Impl.getRequiredConverters());
        return map;
    }
}
