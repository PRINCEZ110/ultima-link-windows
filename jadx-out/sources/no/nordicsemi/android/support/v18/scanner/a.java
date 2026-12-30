package no.nordicsemi.android.support.v18.scanner;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.ParcelUuid;
import android.util.SparseArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9306b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f9307c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f9308d;
    public final List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ScanSettings f9310g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final j f9311h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Handler f9312i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9305a = new Object();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final ArrayList f9313j = new ArrayList();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final HashSet f9314k = new HashSet();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final HashMap f9315l = new HashMap();
    public final a3.l m = new a3.l(14, this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9309e = false;

    public a(boolean z4, boolean z6, List list, ScanSettings scanSettings, j jVar, Handler handler) {
        this.f = Collections.unmodifiableList(list);
        this.f9310g = scanSettings;
        this.f9311h = jVar;
        this.f9312i = handler;
        boolean z7 = false;
        this.f9308d = (scanSettings.f9293d == 1 || scanSettings.f9298j) ? false : true;
        this.f9306b = (list.isEmpty() || (z6 && scanSettings.f9296h)) ? false : true;
        long j2 = scanSettings.f9294e;
        if (j2 > 0 && (!z4 || !scanSettings.f9297i)) {
            z7 = true;
        }
        this.f9307c = z7;
        if (z7) {
            handler.postDelayed(new a0.g(10, this, handler, false), j2);
        }
    }

    public final void a(int i3, ScanResult scanResult) {
        boolean zIsEmpty;
        ScanResult scanResult2;
        if (this.f9309e) {
            return;
        }
        if (this.f.isEmpty() || c(scanResult)) {
            String address = scanResult.f9281a.getAddress();
            if (!this.f9308d) {
                if (!this.f9307c) {
                    this.f9311h.onScanResult(i3, scanResult);
                    return;
                }
                synchronized (this.f9305a) {
                    try {
                        if (!this.f9314k.contains(address)) {
                            this.f9313j.add(scanResult);
                            this.f9314k.add(address);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return;
            }
            synchronized (this.f9315l) {
                zIsEmpty = this.f9315l.isEmpty();
                scanResult2 = (ScanResult) this.f9315l.put(address, scanResult);
            }
            if (scanResult2 == null && (this.f9310g.f9293d & 2) > 0) {
                this.f9311h.onScanResult(2, scanResult);
            }
            if (!zIsEmpty || (this.f9310g.f9293d & 4) <= 0) {
                return;
            }
            this.f9312i.removeCallbacks(this.m);
            this.f9312i.postDelayed(this.m, this.f9310g.f9300l);
        }
    }

    public final void b(ArrayList arrayList) {
        if (this.f9309e) {
            return;
        }
        if (this.f9306b) {
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                ScanResult scanResult = (ScanResult) obj;
                if (c(scanResult)) {
                    arrayList2.add(scanResult);
                }
            }
            arrayList = arrayList2;
        }
        this.f9311h.onBatchScanResults(arrayList);
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00da A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:69:0x00f1  */
    public final boolean c(ScanResult scanResult) {
        boolean z4;
        l lVar;
        ParcelUuid parcelUuid;
        int i3;
        boolean zEquals;
        boolean z6;
        Iterator it = this.f.iterator();
        do {
            z4 = false;
            if (!it.hasNext()) {
                return false;
            }
            ScanFilter scanFilter = (ScanFilter) it.next();
            byte[] bArr = scanFilter.f;
            byte[] bArr2 = scanFilter.f9279i;
            ParcelUuid parcelUuid2 = scanFilter.f9274c;
            String str = scanFilter.f9272a;
            if (scanResult != null) {
                BluetoothDevice bluetoothDevice = scanResult.f9281a;
                String str2 = scanFilter.f9273b;
                if ((str2 == null || str2.equals(bluetoothDevice.getAddress())) && (((lVar = scanResult.f9282b) != null || (str == null && parcelUuid2 == null && bArr2 == null && bArr == null)) && (str == null || str.equals(lVar.f)))) {
                    if (parcelUuid2 != null) {
                        ParcelUuid parcelUuid3 = scanFilter.f9275d;
                        List list = lVar.f9343b;
                        if (list != null) {
                            Iterator it2 = list.iterator();
                            while (true) {
                                if (!it2.hasNext()) {
                                    z6 = false;
                                    break;
                                }
                                ParcelUuid parcelUuid4 = (ParcelUuid) it2.next();
                                UUID uuid = parcelUuid3 == null ? null : parcelUuid3.getUuid();
                                UUID uuid2 = parcelUuid2.getUuid();
                                UUID uuid3 = parcelUuid4.getUuid();
                                if (uuid == null) {
                                    zEquals = uuid2.equals(uuid3);
                                } else {
                                    zEquals = (uuid2.getLeastSignificantBits() & uuid.getLeastSignificantBits()) == (uuid3.getLeastSignificantBits() & uuid.getLeastSignificantBits()) && (uuid2.getMostSignificantBits() & uuid.getMostSignificantBits()) == (uuid3.getMostSignificantBits() & uuid.getMostSignificantBits());
                                }
                                if (zEquals) {
                                    z6 = true;
                                    break;
                                }
                            }
                        } else {
                            z6 = false;
                            break;
                        }
                        if (z6) {
                            parcelUuid = scanFilter.f9276e;
                            if (parcelUuid != null || lVar == null) {
                                i3 = scanFilter.f9278h;
                                if (i3 >= 0 || lVar == null) {
                                    z4 = true;
                                } else {
                                    byte[] bArr3 = scanFilter.f9280j;
                                    SparseArray sparseArray = lVar.f9344c;
                                    if (ScanFilter.a(bArr2, bArr3, sparseArray != null ? (byte[]) sparseArray.get(i3) : null)) {
                                        z4 = true;
                                    }
                                }
                            } else {
                                byte[] bArr4 = scanFilter.f9277g;
                                Map map = lVar.f9345d;
                                if (ScanFilter.a(bArr, bArr4, map == null ? null : (byte[]) map.get(parcelUuid))) {
                                    i3 = scanFilter.f9278h;
                                    if (i3 >= 0) {
                                        z4 = true;
                                    } else {
                                        z4 = true;
                                    }
                                }
                            }
                        }
                    } else {
                        parcelUuid = scanFilter.f9276e;
                        if (parcelUuid != null) {
                            i3 = scanFilter.f9278h;
                            if (i3 >= 0) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                        } else {
                            i3 = scanFilter.f9278h;
                            if (i3 >= 0) {
                                z4 = true;
                            } else {
                                z4 = true;
                            }
                        }
                    }
                }
            }
        } while (!z4);
        return true;
    }
}
