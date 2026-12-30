package no.nordicsemi.android.support.v18.scanner;

import java.lang.ref.WeakReference;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class m extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference f9348a;

    public m(j jVar) {
        this.f9348a = new WeakReference(jVar);
    }

    @Override // no.nordicsemi.android.support.v18.scanner.j
    public final void onBatchScanResults(List list) {
        j jVar = (j) this.f9348a.get();
        if (jVar != null) {
            jVar.onBatchScanResults(list);
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.j
    public final void onScanFailed(int i3) {
        j jVar = (j) this.f9348a.get();
        if (jVar != null) {
            jVar.onScanFailed(i3);
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.j
    public final void onScanResult(int i3, ScanResult scanResult) {
        j jVar = (j) this.f9348a.get();
        if (jVar != null) {
            jVar.onScanResult(i3, scanResult);
        }
    }
}
