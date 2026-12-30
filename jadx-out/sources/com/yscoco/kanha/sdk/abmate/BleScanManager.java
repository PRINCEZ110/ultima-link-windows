package com.yscoco.kanha.sdk.abmate;

import android.os.Handler;
import android.os.Looper;
import android.os.ParcelUuid;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import java.util.ArrayList;
import java.util.UUID;
import no.nordicsemi.android.support.v18.scanner.ScanFilter;
import no.nordicsemi.android.support.v18.scanner.ScanSettings;
import no.nordicsemi.android.support.v18.scanner.j;

/* JADX INFO: loaded from: classes.dex */
public class BleScanManager {
    public static void startScan(UUID uuid, j jVar) {
        ScanSettings scanSettings = new ScanSettings(2, 1, 0L, 1, 3, true, 255, false, true, true, JL_BluetoothManager.f5191i, JL_BluetoothManager.f5191i, 0L, 0L);
        ArrayList arrayList = new ArrayList();
        if (uuid != null) {
            arrayList.add(new ScanFilter(null, null, new ParcelUuid(uuid), null, null, null, null, -1, null, null));
        }
        no.nordicsemi.android.support.v18.scanner.b bVarH = no.nordicsemi.android.support.v18.scanner.b.H();
        if (jVar == null) {
            throw new IllegalArgumentException("callback is null");
        }
        bVarH.p0(arrayList, scanSettings, jVar, new Handler(Looper.getMainLooper()));
    }

    public static void stopScan(j jVar) {
        no.nordicsemi.android.support.v18.scanner.b.H().q0(jVar);
    }
}
