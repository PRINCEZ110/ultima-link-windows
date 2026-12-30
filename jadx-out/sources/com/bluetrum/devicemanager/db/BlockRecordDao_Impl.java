package com.bluetrum.devicemanager.db;

import android.database.Cursor;
import androidx.room.d;
import androidx.room.e;
import androidx.room.p;
import androidx.room.t;
import androidx.room.y;
import java.util.Collections;
import java.util.List;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class BlockRecordDao_Impl implements BlockRecordDao {
    private final p __db;
    private final d __deletionAdapterOfBlockRecord;
    private final e __insertionAdapterOfBlockRecord;
    private final y __preparedStmtOfDeleteAll;
    private final y __preparedStmtOfDeleteBlockRecord;
    private final y __preparedStmtOfUpdateBlockTime;
    private final d __updateAdapterOfBlockRecord;

    public BlockRecordDao_Impl(p pVar) {
        this.__db = pVar;
        this.__insertionAdapterOfBlockRecord = new e(pVar) { // from class: com.bluetrum.devicemanager.db.BlockRecordDao_Impl.1
            @Override // androidx.room.y
            public String createQuery() {
                return "INSERT OR REPLACE INTO `block_record` (`address`,`block_time`) VALUES (?,?)";
            }

            @Override // androidx.room.e
            public void bind(i1.e eVar, BlockRecord blockRecord) {
                if (blockRecord.getAddress() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, blockRecord.getAddress());
                }
                eVar.D(2, blockRecord.getBlockTime());
            }
        };
        this.__deletionAdapterOfBlockRecord = new d(pVar) { // from class: com.bluetrum.devicemanager.db.BlockRecordDao_Impl.2
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM `block_record` WHERE `address` = ?";
            }

            @Override // androidx.room.d
            public void bind(i1.e eVar, BlockRecord blockRecord) {
                if (blockRecord.getAddress() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, blockRecord.getAddress());
                }
            }
        };
        this.__updateAdapterOfBlockRecord = new d(pVar) { // from class: com.bluetrum.devicemanager.db.BlockRecordDao_Impl.3
            @Override // androidx.room.y
            public String createQuery() {
                return "UPDATE OR REPLACE `block_record` SET `address` = ?,`block_time` = ? WHERE `address` = ?";
            }

            @Override // androidx.room.d
            public void bind(i1.e eVar, BlockRecord blockRecord) {
                if (blockRecord.getAddress() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, blockRecord.getAddress());
                }
                eVar.D(2, blockRecord.getBlockTime());
                if (blockRecord.getAddress() == null) {
                    eVar.s(3);
                } else {
                    eVar.c(3, blockRecord.getAddress());
                }
            }
        };
        this.__preparedStmtOfDeleteBlockRecord = new y(pVar) { // from class: com.bluetrum.devicemanager.db.BlockRecordDao_Impl.4
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM block_record WHERE address = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new y(pVar) { // from class: com.bluetrum.devicemanager.db.BlockRecordDao_Impl.5
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM block_record";
            }
        };
        this.__preparedStmtOfUpdateBlockTime = new y(pVar) { // from class: com.bluetrum.devicemanager.db.BlockRecordDao_Impl.6
            @Override // androidx.room.y
            public String createQuery() {
                return "UPDATE block_record SET block_time = ? WHERE address = ?";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void deleteAll() {
        this.__db.assertNotSuspendingTransaction();
        i1.e eVarAcquire = this.__preparedStmtOfDeleteAll.acquire();
        this.__db.beginTransaction();
        try {
            eVarAcquire.p();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteAll.release(eVarAcquire);
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void deleteBlockRecord(BlockRecord blockRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfBlockRecord.handle(blockRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public BlockRecord getBlockRecord(String str) {
        t tVarB = t.b(1, "SELECT * FROM block_record WHERE address = ?");
        if (str == null) {
            tVarB.s(1);
        } else {
            tVarB.c(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorN = f.N(this.__db, tVarB);
        try {
            int i3 = o3.e.i(cursorN, "address");
            int i6 = o3.e.i(cursorN, "block_time");
            BlockRecord blockRecord = null;
            String string = null;
            if (cursorN.moveToFirst()) {
                if (!cursorN.isNull(i3)) {
                    string = cursorN.getString(i3);
                }
                blockRecord = new BlockRecord(string, cursorN.getLong(i6));
            }
            return blockRecord;
        } finally {
            cursorN.close();
            tVarB.n();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void insertBlockRecord(BlockRecord blockRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfBlockRecord.insert(blockRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void updateBlockRecord(BlockRecord blockRecord) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfBlockRecord.handle(blockRecord);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public int updateBlockTime(String str, long j2) {
        this.__db.assertNotSuspendingTransaction();
        i1.e eVarAcquire = this.__preparedStmtOfUpdateBlockTime.acquire();
        eVarAcquire.D(1, j2);
        if (str == null) {
            eVarAcquire.s(2);
        } else {
            eVarAcquire.c(2, str);
        }
        this.__db.beginTransaction();
        try {
            int iP = eVarAcquire.p();
            this.__db.setTransactionSuccessful();
            return iP;
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfUpdateBlockTime.release(eVarAcquire);
        }
    }

    @Override // com.bluetrum.devicemanager.db.BlockRecordDao
    public void deleteBlockRecord(String str) {
        this.__db.assertNotSuspendingTransaction();
        i1.e eVarAcquire = this.__preparedStmtOfDeleteBlockRecord.acquire();
        if (str == null) {
            eVarAcquire.s(1);
        } else {
            eVarAcquire.c(1, str);
        }
        this.__db.beginTransaction();
        try {
            eVarAcquire.p();
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
            this.__preparedStmtOfDeleteBlockRecord.release(eVarAcquire);
        }
    }
}
