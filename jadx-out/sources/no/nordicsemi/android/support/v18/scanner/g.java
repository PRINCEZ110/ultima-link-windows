package no.nordicsemi.android.support.v18.scanner;

import a3.n;
import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import com.jieli.bluetooth.tool.DeviceReconnectManagerModify;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class g extends e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final HashMap f9326h = new HashMap();

    public static ScanSettings z0(android.bluetooth.le.ScanSettings scanSettings, boolean z4, boolean z6, boolean z7, long j2, long j5, int i3, int i6) {
        long j6;
        long j7;
        long j8;
        boolean legacy = scanSettings.getLegacy();
        int phy = scanSettings.getPhy();
        int callbackType = scanSettings.getCallbackType();
        if (callbackType != 1 && callbackType != 2 && callbackType != 4 && callbackType != 6) {
            throw new IllegalArgumentException(n.e(callbackType, "invalid callback type - "));
        }
        int scanMode = scanSettings.getScanMode();
        if (scanMode < -1 || scanMode > 2) {
            throw new IllegalArgumentException(n.e(scanMode, "invalid scan mode "));
        }
        long reportDelayMillis = scanSettings.getReportDelayMillis();
        long j9 = 0;
        if (reportDelayMillis < 0) {
            throw new IllegalArgumentException("reportDelay must be > 0");
        }
        if (j2 <= 0 || j5 <= 0) {
            throw new IllegalArgumentException("maxDeviceAgeMillis and taskIntervalMillis must be > 0");
        }
        if (i3 < 1 || i3 > 2) {
            throw new IllegalArgumentException(n.e(i3, "invalid matchMode "));
        }
        if (i6 < 1 || i6 > 3) {
            throw new IllegalArgumentException(n.e(i6, "invalid numOfMatches "));
        }
        if (0 == 0 && 0 == 0) {
            if (scanMode == 1) {
                j9 = DeviceReconnectManagerModify.f5836l;
                j8 = 3000;
            } else if (scanMode != 2) {
                j9 = 500;
                j8 = 4500;
            } else {
                j8 = 0;
            }
            j7 = j8;
            j6 = j9;
        } else {
            j6 = 0;
            j7 = 0;
        }
        return new ScanSettings(scanMode, callbackType, reportDelayMillis, i3, i6, legacy, phy, z6, z4, z7, j2, j5, j6, j7);
    }

    public final f A0(PendingIntent pendingIntent) {
        synchronized (this.f9326h) {
            try {
                if (!this.f9326h.containsKey(pendingIntent)) {
                    return null;
                }
                f fVar = (f) this.f9326h.get(pendingIntent);
                if (fVar != null) {
                    return fVar;
                }
                throw new IllegalStateException("Scanning has been stopped");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.e
    public final ScanResult x0(android.bluetooth.le.ScanResult scanResult) {
        return new ScanResult(scanResult.getDevice(), (((scanResult.getDataStatus() << 5) | (scanResult.isLegacy() ? 16 : 0)) | (scanResult.isConnectable() ? 1 : 0)) == true ? 1 : 0, scanResult.getPrimaryPhy(), scanResult.getSecondaryPhy(), scanResult.getAdvertisingSid(), scanResult.getTxPower(), scanResult.getRssi(), scanResult.getPeriodicAdvertisingInterval(), l.a(scanResult.getScanRecord() != null ? scanResult.getScanRecord().getBytes() : null), scanResult.getTimestampNanos());
    }

    @Override // no.nordicsemi.android.support.v18.scanner.e
    public final android.bluetooth.le.ScanSettings y0(BluetoothAdapter bluetoothAdapter, ScanSettings scanSettings) {
        android.bluetooth.le.ScanSettings.Builder builder = new android.bluetooth.le.ScanSettings.Builder();
        if (bluetoothAdapter.isOffloadedScanBatchingSupported() && scanSettings.f9297i) {
            builder.setReportDelay(scanSettings.f9294e);
        }
        if (scanSettings.f9298j) {
            builder.setCallbackType(scanSettings.f9293d).setMatchMode(scanSettings.f).setNumOfMatches(scanSettings.f9295g);
        }
        builder.setScanMode(scanSettings.f9292c).setLegacy(scanSettings.m).setPhy(scanSettings.f9301n);
        return builder.build();
    }
}
