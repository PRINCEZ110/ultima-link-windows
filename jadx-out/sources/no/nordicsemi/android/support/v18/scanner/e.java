package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.os.Handler;
import android.os.ParcelUuid;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class e extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a2.b f9324g = new a2.b(23);

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void p0(List list, ScanSettings scanSettings, j jVar, Handler handler) {
        boolean z4;
        d dVar;
        ArrayList arrayList;
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        BluetoothLeScanner bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner();
        if (bluetoothLeScanner == null) {
            throw new IllegalStateException("BT le scanner not available");
        }
        boolean zIsOffloadedScanBatchingSupported = defaultAdapter.isOffloadedScanBatchingSupported();
        boolean zIsOffloadedFilteringSupported = defaultAdapter.isOffloadedFilteringSupported();
        synchronized (this.f9324g) {
            Iterator it = ((HashSet) this.f9324g.f65b).iterator();
            while (true) {
                if (!it.hasNext()) {
                    z4 = false;
                    break;
                }
                j jVar2 = ((a) it.next()).f9311h;
                if (jVar2 != jVar && (!(jVar2 instanceof m) || ((j) ((m) jVar2).f9348a.get()) != jVar)) {
                }
                z4 = true;
                break;
            }
            if (z4) {
                throw new IllegalArgumentException("scanner already started with given callback");
            }
            dVar = new d(zIsOffloadedScanBatchingSupported, zIsOffloadedFilteringSupported, list, scanSettings, new m(jVar), handler);
            ((HashSet) this.f9324g.f65b).add(dVar);
        }
        android.bluetooth.le.ScanSettings scanSettingsY0 = y0(defaultAdapter, scanSettings);
        if (!list.isEmpty() && zIsOffloadedFilteringSupported && scanSettings.f9296h) {
            arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ScanFilter scanFilter = (ScanFilter) it2.next();
                android.bluetooth.le.ScanFilter.Builder builder = new android.bluetooth.le.ScanFilter.Builder();
                builder.setServiceUuid(scanFilter.f9274c, scanFilter.f9275d).setManufacturerData(scanFilter.f9278h, scanFilter.f9279i, scanFilter.f9280j);
                String str = scanFilter.f9273b;
                if (str != null) {
                    builder.setDeviceAddress(str);
                }
                String str2 = scanFilter.f9272a;
                if (str2 != null) {
                    builder.setDeviceName(str2);
                }
                ParcelUuid parcelUuid = scanFilter.f9276e;
                if (parcelUuid != null) {
                    builder.setServiceData(parcelUuid, scanFilter.f, scanFilter.f9277g);
                }
                arrayList.add(builder.build());
            }
        } else {
            arrayList = null;
        }
        bluetoothLeScanner.startScan(arrayList, scanSettingsY0, dVar.f9323n);
    }

    public ScanResult x0(android.bluetooth.le.ScanResult scanResult) {
        return new ScanResult(scanResult.getDevice(), l.a(scanResult.getScanRecord() != null ? scanResult.getScanRecord().getBytes() : null), scanResult.getRssi(), scanResult.getTimestampNanos());
    }

    public android.bluetooth.le.ScanSettings y0(BluetoothAdapter bluetoothAdapter, ScanSettings scanSettings) {
        android.bluetooth.le.ScanSettings.Builder builder = new android.bluetooth.le.ScanSettings.Builder();
        if (bluetoothAdapter.isOffloadedScanBatchingSupported() && scanSettings.f9297i) {
            builder.setReportDelay(scanSettings.f9294e);
        }
        if (scanSettings.f9298j) {
            builder.setCallbackType(scanSettings.f9293d).setMatchMode(scanSettings.f).setNumOfMatches(scanSettings.f9295g);
        }
        builder.setScanMode(scanSettings.f9292c);
        return builder.build();
    }
}
