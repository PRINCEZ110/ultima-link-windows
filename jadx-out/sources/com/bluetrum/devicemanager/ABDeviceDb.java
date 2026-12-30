package com.bluetrum.devicemanager;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import androidx.room.n;
import androidx.room.p;
import com.bluetrum.devicemanager.db.BaseDevice;
import com.bluetrum.devicemanager.db.BaseDeviceDao;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
abstract class ABDeviceDb extends p {
    private static volatile ABDeviceDb INSTANCE;
    private static final ExecutorService databaseWriteExecutor = Executors.newFixedThreadPool(Runtime.getRuntime().availableProcessors());
    private final Handler callbackHandler = new Handler(Looper.getMainLooper());

    public interface Callback<T> {
        void onComplete(T t6);
    }

    public static ABDeviceDb getDatabase(Context context) {
        if (INSTANCE == null) {
            synchronized (ABDeviceDb.class) {
                try {
                    if (INSTANCE == null) {
                        n nVarN = m2.a.n(context.getApplicationContext(), ABDeviceDb.class, "ab_device_database.db");
                        nVarN.f2405i = true;
                        INSTANCE = (ABDeviceDb) nVarN.a();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deletePodDevice$2(BaseDevice baseDevice) {
        baseDeviceDao().deleteBaseDevice(baseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$deletePodDevice$3(String str) {
        baseDeviceDao().deleteBaseDevice(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getPodDevice$5(String str, Callback callback) {
        this.callbackHandler.post(new d(3, callback, baseDeviceDao().getBaseDevice(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$insertBaseDevice$0(BaseDevice baseDevice) {
        baseDeviceDao().insertBaseDevice(baseDevice);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updatePodDevice$1(BaseDevice baseDevice) {
        baseDeviceDao().updateBaseDevice(baseDevice);
    }

    public abstract BaseDeviceDao baseDeviceDao();

    public void deletePodDevice(BaseDevice baseDevice) {
        databaseWriteExecutor.execute(new e(this, baseDevice, 0));
    }

    public void getPodDevice(String str, Callback<BaseDevice> callback) {
        databaseWriteExecutor.execute(new a(this, str, callback, 1));
    }

    public void insertBaseDevice(BaseDevice baseDevice) {
        databaseWriteExecutor.execute(new e(this, baseDevice, 1));
    }

    public void updatePodDevice(BaseDevice baseDevice) {
        databaseWriteExecutor.execute(new e(this, baseDevice, 2));
    }

    public void deletePodDevice(String str) {
        databaseWriteExecutor.execute(new d(2, this, str));
    }
}
