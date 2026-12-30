package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.ParcelUuid;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class PendingIntentReceiver extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        PendingIntent pendingIntent;
        f fVarA0;
        if (context == null || intent == null || (pendingIntent = (PendingIntent) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_PENDING_INTENT")) == null) {
            return;
        }
        ArrayList parcelableArrayListExtra = intent.getParcelableArrayListExtra("no.nordicsemi.android.support.v18.EXTRA_FILTERS");
        android.bluetooth.le.ScanSettings scanSettings = (android.bluetooth.le.ScanSettings) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_SETTINGS");
        if (parcelableArrayListExtra == null || scanSettings == null) {
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_USE_HARDWARE_BATCHING", true);
        boolean booleanExtra2 = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_USE_HARDWARE_FILTERING", true);
        boolean booleanExtra3 = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_USE_HARDWARE_CALLBACK_TYPES", true);
        long longExtra = intent.getLongExtra("no.nordicsemi.android.support.v18.EXTRA_MATCH_LOST_TIMEOUT", JL_BluetoothManager.f5191i);
        long longExtra2 = intent.getLongExtra("no.nordicsemi.android.support.v18.EXTRA_MATCH_LOST_INTERVAL", JL_BluetoothManager.f5191i);
        int intExtra = intent.getIntExtra("no.nordicsemi.android.support.v18.EXTRA_MATCH_MODE", 1);
        int intExtra2 = intent.getIntExtra("no.nordicsemi.android.support.v18.EXTRA_NUM_OF_MATCHES", 3);
        b bVarH = b.H();
        g gVar = (g) bVarH;
        ArrayList arrayList = new ArrayList();
        int size = parcelableArrayListExtra.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = parcelableArrayListExtra.get(i3);
            int i6 = i3 + 1;
            android.bluetooth.le.ScanFilter scanFilter = (android.bluetooth.le.ScanFilter) obj;
            int i7 = size;
            k kVar = new k();
            String deviceAddress = scanFilter.getDeviceAddress();
            if (deviceAddress != null && !BluetoothAdapter.checkBluetoothAddress(deviceAddress)) {
                throw new IllegalArgumentException("invalid device address ".concat(deviceAddress));
            }
            kVar.f9334b = deviceAddress;
            kVar.f9333a = scanFilter.getDeviceName();
            ParcelUuid serviceUuid = scanFilter.getServiceUuid();
            ArrayList arrayList2 = parcelableArrayListExtra;
            ParcelUuid serviceUuidMask = scanFilter.getServiceUuidMask();
            if (serviceUuidMask != null && serviceUuid == null) {
                throw new IllegalArgumentException("uuid is null while uuidMask is not null!");
            }
            kVar.f9335c = serviceUuid;
            kVar.f9336d = serviceUuidMask;
            android.bluetooth.le.ScanSettings scanSettings2 = scanSettings;
            kVar.a(scanFilter.getManufacturerId(), scanFilter.getManufacturerData(), scanFilter.getManufacturerDataMask());
            if (scanFilter.getServiceDataUuid() != null) {
                kVar.b(scanFilter.getServiceDataUuid(), scanFilter.getServiceData(), scanFilter.getServiceDataMask());
            }
            arrayList.add(new ScanFilter(kVar.f9333a, kVar.f9334b, kVar.f9335c, kVar.f9336d, kVar.f9337e, kVar.f, kVar.f9338g, kVar.f9339h, kVar.f9340i, kVar.f9341j));
            size = i7;
            i3 = i6;
            parcelableArrayListExtra = arrayList2;
            scanSettings = scanSettings2;
        }
        ScanSettings scanSettingsZ0 = g.z0(scanSettings, booleanExtra, booleanExtra2, booleanExtra3, longExtra, longExtra2, intExtra, intExtra2);
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        boolean zIsOffloadedScanBatchingSupported = defaultAdapter.isOffloadedScanBatchingSupported();
        boolean zIsOffloadedFilteringSupported = defaultAdapter.isOffloadedFilteringSupported();
        synchronized (bVarH) {
            try {
                try {
                    fVarA0 = gVar.A0(pendingIntent);
                    if (fVarA0 == null) {
                        fVarA0 = new f(zIsOffloadedScanBatchingSupported, zIsOffloadedFilteringSupported, arrayList, scanSettingsZ0, new i(pendingIntent, scanSettingsZ0));
                        scanSettingsZ0 = scanSettingsZ0;
                        synchronized (gVar.f9326h) {
                            gVar.f9326h.put(pendingIntent, fVarA0);
                        }
                    }
                } catch (IllegalStateException unused) {
                    return;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        fVarA0.f9325n.f9329b = context;
        ArrayList parcelableArrayListExtra2 = intent.getParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT");
        if (parcelableArrayListExtra2 != null) {
            ArrayList arrayList3 = new ArrayList();
            int size2 = parcelableArrayListExtra2.size();
            int i8 = 0;
            while (i8 < size2) {
                Object obj2 = parcelableArrayListExtra2.get(i8);
                i8++;
                arrayList3.add(gVar.x0((android.bluetooth.le.ScanResult) obj2));
            }
            if (scanSettingsZ0.f9294e > 0) {
                fVarA0.b(arrayList3);
            } else if (!arrayList3.isEmpty()) {
                fVarA0.a(intent.getIntExtra("android.bluetooth.le.extra.CALLBACK_TYPE", 1), (ScanResult) arrayList3.get(0));
            }
        } else {
            int intExtra3 = intent.getIntExtra("android.bluetooth.le.extra.ERROR_CODE", 0);
            if (intExtra3 != 0) {
                fVarA0.f9311h.onScanFailed(intExtra3);
            }
        }
        fVarA0.f9325n.f9329b = null;
    }
}
