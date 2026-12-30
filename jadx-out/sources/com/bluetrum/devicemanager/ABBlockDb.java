package com.bluetrum.devicemanager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.room.n;
import androidx.room.p;
import com.bluetrum.devicemanager.db.BlockRecord;
import com.bluetrum.devicemanager.db.BlockRecordDao;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
abstract class ABBlockDb extends p {
    private static volatile ABBlockDb INSTANCE;
    private static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    private final Handler callbackHandler = new Handler(Looper.getMainLooper());

    public interface Callback<T> {
        void onComplete(T t6);
    }

    public static ABBlockDb getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (ABBlockDb.class) {
                try {
                    if (INSTANCE == null) {
                        n nVarN = m2.a.n(context.getApplicationContext(), ABBlockDb.class, "ab_block_database.db");
                        ExecutorService executorService = databaseWriteExecutor;
                        s5.d.e(executorService, "executor");
                        nVarN.f2403g = executorService;
                        INSTANCE = (ABBlockDb) nVarN.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteBlockRecord$3(BlockRecord blockRecord) {
        blockRecordDao().deleteBlockRecord(blockRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deleteBlockRecord$4(String str) {
        blockRecordDao().deleteBlockRecord(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getBlockRecordAsync$6(String str, Callback callback) {
        this.callbackHandler.post(new d(0, callback, blockRecordDao().getBlockRecord(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertBlockRecord$0(String str, long j2) {
        blockRecordDao().insertBlockRecord(new BlockRecord(str, j2));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateBlockRecord$1(BlockRecord blockRecord) {
        blockRecordDao().updateBlockRecord(blockRecord);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateBlockRecord$2(String str, long j2) {
        blockRecordDao().updateBlockTime(str, j2);
    }

    public abstract BlockRecordDao blockRecordDao();

    public void deleteBlockRecord(BlockRecord blockRecord) {
        databaseWriteExecutor.execute(new b(this, blockRecord, 0));
    }

    @Deprecated
    public BlockRecord getBlockRecord(String str) {
        return blockRecordDao().getBlockRecord(str);
    }

    public void getBlockRecordAsync(String str, Callback<BlockRecord> callback) {
        databaseWriteExecutor.execute(new a(this, str, callback, 0));
    }

    public void insertBlockRecord(String str, long j2) {
        databaseWriteExecutor.execute(new c(this, str, j2, 0));
    }

    public void updateBlockRecord(BlockRecord blockRecord) {
        databaseWriteExecutor.execute(new b(this, blockRecord, 1));
    }

    public void deleteBlockRecord(String str) {
        databaseWriteExecutor.execute(new d(1, this, str));
    }

    public void updateBlockRecord(String str, long j2) {
        databaseWriteExecutor.execute(new c(this, str, j2, 1));
    }
}
