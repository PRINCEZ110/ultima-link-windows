package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PendingIntent f9328a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f9329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ScannerService f9330c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9331d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f9332e;

    public i(PendingIntent pendingIntent, ScanSettings scanSettings) {
        this.f9328a = pendingIntent;
        this.f9332e = scanSettings.f9294e;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.j
    public final void onBatchScanResults(List list) {
        Context context = this.f9329b;
        if (context == null) {
            context = this.f9330c;
        }
        if (context == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (this.f9331d > (jElapsedRealtime - this.f9332e) + 5) {
            return;
        }
        this.f9331d = jElapsedRealtime;
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", 1);
            intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(list));
            intent.setExtrasClassLoader(ScanResult.class.getClassLoader());
            this.f9328a.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.j
    public final void onScanFailed(int i3) {
        Context context = this.f9329b;
        if (context == null) {
            context = this.f9330c;
        }
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.ERROR_CODE", i3);
            this.f9328a.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.j
    public final void onScanResult(int i3, ScanResult scanResult) {
        Context context = this.f9329b;
        if (context == null) {
            context = this.f9330c;
        }
        if (context == null) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.putExtra("android.bluetooth.le.extra.CALLBACK_TYPE", i3);
            intent.putParcelableArrayListExtra("android.bluetooth.le.extra.LIST_SCAN_RESULT", new ArrayList<>(Collections.singletonList(scanResult)));
            this.f9328a.send(context, 0, intent);
        } catch (PendingIntent.CanceledException unused) {
        }
    }

    public i(PendingIntent pendingIntent, ScanSettings scanSettings, ScannerService scannerService) {
        this.f9328a = pendingIntent;
        this.f9332e = scanSettings.f9294e;
        this.f9330c = scannerService;
    }
}
