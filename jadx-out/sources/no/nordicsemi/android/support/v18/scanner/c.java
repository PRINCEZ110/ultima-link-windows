package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.le.ScanCallback;
import androidx.appcompat.app.l0;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class c extends ScanCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f9321a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ d f9322b;

    public c(d dVar) {
        this.f9322b = dVar;
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onBatchScanResults(List list) {
        this.f9322b.f9312i.post(new l0(15, this, list));
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanFailed(int i3) {
        this.f9322b.f9312i.post(new com.yscoco.kanha.ui.d(i3, 2, this));
    }

    @Override // android.bluetooth.le.ScanCallback
    public final void onScanResult(int i3, android.bluetooth.le.ScanResult scanResult) {
        this.f9322b.f9312i.post(new com.jieli.bluetooth.impl.rcsp.task.d(this, scanResult, i3, 4));
    }
}
