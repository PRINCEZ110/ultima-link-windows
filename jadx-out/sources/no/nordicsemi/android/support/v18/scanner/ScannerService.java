package no.nordicsemi.android.support.v18.scanner;

import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.util.Log;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class ScannerService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9302a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public HashMap f9303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Handler f9304c;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.f9303b = new HashMap();
        this.f9304c = new Handler();
    }

    @Override // android.app.Service
    public final void onDestroy() {
        b bVarH = b.H();
        Iterator it = this.f9303b.values().iterator();
        while (it.hasNext()) {
            try {
                bVarH.q0((j) it.next());
            } catch (Exception unused) {
            }
        }
        this.f9303b.clear();
        this.f9303b = null;
        this.f9304c = null;
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i3, int i6) {
        boolean zContainsKey;
        j jVar;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        if (intent != null) {
            PendingIntent pendingIntent = (PendingIntent) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_PENDING_INTENT");
            int intExtra = intent.getIntExtra("no.nordicsemi.android.support.v18.REQUEST_CODE", 0);
            boolean booleanExtra = intent.getBooleanExtra("no.nordicsemi.android.support.v18.EXTRA_START", false);
            if (pendingIntent == null) {
                synchronized (this.f9302a) {
                    zIsEmpty2 = this.f9303b.isEmpty();
                }
                if (zIsEmpty2) {
                    stopSelf();
                    return 2;
                }
            } else {
                synchronized (this.f9302a) {
                    zContainsKey = this.f9303b.containsKey(Integer.valueOf(intExtra));
                }
                if (booleanExtra && !zContainsKey) {
                    List parcelableArrayListExtra = intent.getParcelableArrayListExtra("no.nordicsemi.android.support.v18.EXTRA_FILTERS");
                    ScanSettings scanSettings = (ScanSettings) intent.getParcelableExtra("no.nordicsemi.android.support.v18.EXTRA_SETTINGS");
                    if (parcelableArrayListExtra == null) {
                        parcelableArrayListExtra = Collections.EMPTY_LIST;
                    }
                    if (scanSettings == null) {
                        scanSettings = new ScanSettings(0, 1, 0L, 1, 3, true, 255, true, true, true, JL_BluetoothManager.f5191i, JL_BluetoothManager.f5191i, 500L, 4500L);
                    }
                    i iVar = new i(pendingIntent, scanSettings, this);
                    synchronized (this.f9302a) {
                        this.f9303b.put(Integer.valueOf(intExtra), iVar);
                    }
                    try {
                        b.H().p0(parcelableArrayListExtra, scanSettings, iVar, this.f9304c);
                    } catch (Exception e7) {
                        Log.w("ScannerService", "Starting scanning failed", e7);
                    }
                } else if (!booleanExtra && zContainsKey) {
                    synchronized (this.f9302a) {
                        jVar = (j) this.f9303b.remove(Integer.valueOf(intExtra));
                        zIsEmpty = this.f9303b.isEmpty();
                    }
                    if (jVar != null) {
                        try {
                            b.H().q0(jVar);
                        } catch (Exception e8) {
                            Log.w("ScannerService", "Stopping scanning failed", e8);
                        }
                        if (zIsEmpty) {
                            stopSelf();
                        }
                    }
                }
            }
        }
        return 2;
    }
}
