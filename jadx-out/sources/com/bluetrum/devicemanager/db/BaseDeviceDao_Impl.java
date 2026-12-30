package com.bluetrum.devicemanager.db;

import a0.u;
import android.database.Cursor;
import androidx.lifecycle.x;
import androidx.room.d;
import androidx.room.e;
import androidx.room.k;
import androidx.room.p;
import androidx.room.t;
import androidx.room.w;
import androidx.room.y;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import u3.f;

/* JADX INFO: loaded from: classes.dex */
public final class BaseDeviceDao_Impl implements BaseDeviceDao {
    private final p __db;
    private final d __deletionAdapterOfBaseDevice;
    private final e __insertionAdapterOfBaseDevice;
    private final y __preparedStmtOfDeleteAll;
    private final y __preparedStmtOfDeleteBaseDevice;
    private final d __updateAdapterOfBaseDevice;

    public BaseDeviceDao_Impl(p pVar) {
        this.__db = pVar;
        this.__insertionAdapterOfBaseDevice = new e(pVar) { // from class: com.bluetrum.devicemanager.db.BaseDeviceDao_Impl.1
            @Override // androidx.room.y
            public String createQuery() {
                return "INSERT OR REPLACE INTO `base_device` (`address`,`name`,`random`) VALUES (?,?,?)";
            }

            @Override // androidx.room.e
            public void bind(i1.e eVar, BaseDevice baseDevice) {
                if (baseDevice.getAddress() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, baseDevice.getAddress());
                }
                if (baseDevice.getName() == null) {
                    eVar.s(2);
                } else {
                    eVar.c(2, baseDevice.getName());
                }
                if (baseDevice.getRandom() == null) {
                    eVar.s(3);
                } else {
                    eVar.G(3, baseDevice.getRandom());
                }
            }
        };
        this.__deletionAdapterOfBaseDevice = new d(pVar) { // from class: com.bluetrum.devicemanager.db.BaseDeviceDao_Impl.2
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM `base_device` WHERE `address` = ?";
            }

            @Override // androidx.room.d
            public void bind(i1.e eVar, BaseDevice baseDevice) {
                if (baseDevice.getAddress() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, baseDevice.getAddress());
                }
            }
        };
        this.__updateAdapterOfBaseDevice = new d(pVar) { // from class: com.bluetrum.devicemanager.db.BaseDeviceDao_Impl.3
            @Override // androidx.room.y
            public String createQuery() {
                return "UPDATE OR REPLACE `base_device` SET `address` = ?,`name` = ?,`random` = ? WHERE `address` = ?";
            }

            @Override // androidx.room.d
            public void bind(i1.e eVar, BaseDevice baseDevice) {
                if (baseDevice.getAddress() == null) {
                    eVar.s(1);
                } else {
                    eVar.c(1, baseDevice.getAddress());
                }
                if (baseDevice.getName() == null) {
                    eVar.s(2);
                } else {
                    eVar.c(2, baseDevice.getName());
                }
                if (baseDevice.getRandom() == null) {
                    eVar.s(3);
                } else {
                    eVar.G(3, baseDevice.getRandom());
                }
                if (baseDevice.getAddress() == null) {
                    eVar.s(4);
                } else {
                    eVar.c(4, baseDevice.getAddress());
                }
            }
        };
        this.__preparedStmtOfDeleteBaseDevice = new y(pVar) { // from class: com.bluetrum.devicemanager.db.BaseDeviceDao_Impl.4
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM base_device WHERE address = ?";
            }
        };
        this.__preparedStmtOfDeleteAll = new y(pVar) { // from class: com.bluetrum.devicemanager.db.BaseDeviceDao_Impl.5
            @Override // androidx.room.y
            public String createQuery() {
                return "DELETE FROM base_device";
            }
        };
    }

    public static List<Class<?>> getRequiredConverters() {
        return Collections.EMPTY_LIST;
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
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

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void deleteBaseDevice(BaseDevice baseDevice) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__deletionAdapterOfBaseDevice.handle(baseDevice);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public BaseDevice getBaseDevice(String str) {
        t tVarB = t.b(1, "SELECT * FROM base_device WHERE address = ?");
        if (str == null) {
            tVarB.s(1);
        } else {
            tVarB.c(1, str);
        }
        this.__db.assertNotSuspendingTransaction();
        Cursor cursorN = f.N(this.__db, tVarB);
        try {
            int i3 = o3.e.i(cursorN, "address");
            int i6 = o3.e.i(cursorN, "name");
            int i7 = o3.e.i(cursorN, "random");
            BaseDevice baseDevice = null;
            byte[] blob = null;
            if (cursorN.moveToFirst()) {
                String string = cursorN.isNull(i3) ? null : cursorN.getString(i3);
                String string2 = cursorN.isNull(i6) ? null : cursorN.getString(i6);
                if (!cursorN.isNull(i7)) {
                    blob = cursorN.getBlob(i7);
                }
                baseDevice = new BaseDevice(string, string2, blob);
            }
            return baseDevice;
        } finally {
            cursorN.close();
            tVarB.n();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public x getBaseDevices() {
        final t tVarB = t.b(0, "SELECT * FROM base_device");
        k invalidationTracker = this.__db.getInvalidationTracker();
        Callable<List<BaseDevice>> callable = new Callable<List<BaseDevice>>() { // from class: com.bluetrum.devicemanager.db.BaseDeviceDao_Impl.6
            public void finalize() {
                tVarB.n();
            }

            @Override // java.util.concurrent.Callable
            public List<BaseDevice> call() throws Exception {
                Cursor cursorN = f.N(BaseDeviceDao_Impl.this.__db, tVarB);
                try {
                    int i3 = o3.e.i(cursorN, "address");
                    int i6 = o3.e.i(cursorN, "name");
                    int i7 = o3.e.i(cursorN, "random");
                    ArrayList arrayList = new ArrayList(cursorN.getCount());
                    while (cursorN.moveToNext()) {
                        byte[] blob = null;
                        String string = cursorN.isNull(i3) ? null : cursorN.getString(i3);
                        String string2 = cursorN.isNull(i6) ? null : cursorN.getString(i6);
                        if (!cursorN.isNull(i7)) {
                            blob = cursorN.getBlob(i7);
                        }
                        arrayList.add(new BaseDevice(string, string2, blob));
                    }
                    return arrayList;
                } finally {
                    cursorN.close();
                }
            }
        };
        invalidationTracker.getClass();
        u uVar = invalidationTracker.f2391j;
        String[] strArrB = invalidationTracker.b(new String[]{"base_device"});
        for (String str : strArrB) {
            LinkedHashMap linkedHashMap = invalidationTracker.f2386d;
            Locale locale = Locale.US;
            s5.d.d(locale, "US");
            String lowerCase = str.toLowerCase(locale);
            s5.d.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!linkedHashMap.containsKey(lowerCase)) {
                throw new IllegalArgumentException("There is no table with name ".concat(str).toString());
            }
        }
        uVar.getClass();
        return new w((p) uVar.f38b, uVar, callable, strArrB);
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void insertBaseDevice(BaseDevice baseDevice) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__insertionAdapterOfBaseDevice.insert(baseDevice);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void updateBaseDevice(BaseDevice baseDevice) {
        this.__db.assertNotSuspendingTransaction();
        this.__db.beginTransaction();
        try {
            this.__updateAdapterOfBaseDevice.handle(baseDevice);
            this.__db.setTransactionSuccessful();
        } finally {
            this.__db.endTransaction();
        }
    }

    @Override // com.bluetrum.devicemanager.db.BaseDeviceDao
    public void deleteBaseDevice(String str) {
        this.__db.assertNotSuspendingTransaction();
        i1.e eVarAcquire = this.__preparedStmtOfDeleteBaseDevice.acquire();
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
            this.__preparedStmtOfDeleteBaseDevice.release(eVarAcquire);
        }
    }
}
