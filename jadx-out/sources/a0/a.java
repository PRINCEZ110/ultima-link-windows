package a0;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.d0;
import com.airbnb.lottie.c0;
import com.bluetrum.fota.OtaManager;
import com.google.android.material.sidesheet.SideSheetBehavior;
import com.jieli.bluetooth.bean.data.SendDataInfo;
import com.jieli.bluetooth.impl.rcsp.task.CreateFileTask;
import com.jieli.bluetooth.tool.DataHandler;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.manager.BluetoothManager;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.model.DeviceScanModelImpl;
import com.yscoco.kanha.sdk.abmate.ABEarbuds;
import com.yscoco.kanha.ui.SplashActivity;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f2b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f1a = i3;
        this.f2b = obj;
    }

    private final void a() {
        c0 c0Var = (c0) this.f2b;
        com.airbnb.lottie.a0 a0Var = c0Var.f2974d;
        if (a0Var == null) {
            return;
        }
        Object obj = a0Var.f2966a;
        int i3 = 0;
        if (obj != null) {
            synchronized (c0Var) {
                ArrayList arrayList = new ArrayList(c0Var.f2971a);
                int size = arrayList.size();
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    ((com.airbnb.lottie.y) obj2).onResult(obj);
                }
            }
            return;
        }
        Throwable th = a0Var.f2967b;
        synchronized (c0Var) {
            ArrayList arrayList2 = new ArrayList(c0Var.f2972b);
            if (arrayList2.isEmpty()) {
                d2.c.c("Lottie encountered an error but no failure listener was added:", th);
                return;
            }
            int size2 = arrayList2.size();
            while (i3 < size2) {
                Object obj3 = arrayList2.get(i3);
                i3++;
                ((com.airbnb.lottie.y) obj3).onResult(th);
            }
        }
    }

    private final void b() {
        long j2;
        y5.f fVar = (y5.f) this.f2b;
        while (true) {
            long jNanoTime = System.nanoTime();
            synchronized (fVar) {
                try {
                    y5.e eVar = null;
                    long j5 = Long.MIN_VALUE;
                    int i3 = 0;
                    int i6 = 0;
                    for (y5.e eVar2 : fVar.f11055d) {
                        if (fVar.b(eVar2, jNanoTime) > 0) {
                            i6++;
                        } else {
                            i3++;
                            long j6 = jNanoTime - eVar2.f11050q;
                            if (j6 > j5) {
                                eVar = eVar2;
                                j5 = j6;
                            }
                        }
                    }
                    j2 = fVar.f11053b;
                    if (j5 >= j2 || i3 > fVar.f11052a) {
                        fVar.f11055d.remove(eVar);
                        w5.c.d(eVar.f11040e);
                        j2 = 0;
                    } else if (i3 > 0) {
                        j2 -= j5;
                    } else if (i6 <= 0) {
                        fVar.f = false;
                        j2 = -1;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            if (j2 == -1) {
                return;
            }
            if (j2 > 0) {
                long j7 = j2 / 1000000;
                long j8 = j2 - (1000000 * j7);
                synchronized (fVar) {
                    try {
                        fVar.wait(j7, (int) j8);
                    } catch (InterruptedException unused) {
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        ?? r7;
        ?? r6;
        int i3 = 1;
        int i6 = 0;
        switch (this.f1a) {
            case 0:
                Activity activity = (Activity) this.f2b;
                if (activity.isFinishing()) {
                    return;
                }
                Handler handler = i.f18g;
                Method method = i.f;
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 28) {
                    activity.recreate();
                    return;
                }
                h hVar = 27;
                if (((i7 != 26 && i7 != 27) || method != null) && (i.f17e != null || i.f16d != null)) {
                    try {
                        Object obj2 = i.f15c.get(activity);
                        if (obj2 != null && (obj = i.f14b.get(activity)) != null) {
                            Application application = activity.getApplication();
                            hVar = new h(activity);
                            application.registerActivityLifecycleCallbacks(hVar);
                            handler.post(new g(i6, hVar, obj2));
                            application = (i7 == 26 || i7 == 27) ? 1 : 0;
                            try {
                                if (application != 0) {
                                    try {
                                        Boolean bool = Boolean.FALSE;
                                        method.invoke(obj, obj2, null, null, 0, bool, null, null, bool, bool);
                                    } catch (Throwable th) {
                                        th = th;
                                        r6 = application;
                                        r7 = hVar;
                                        handler.post(new g(i3, r6, r7, false ? 1 : 0));
                                        throw th;
                                    }
                                } else {
                                    activity.recreate();
                                }
                                handler.post(new g(i3, application, hVar, false ? 1 : 0));
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r6 = application;
                                r7 = hVar;
                            }
                        }
                    } catch (Throwable unused) {
                    }
                }
                activity.recreate();
                return;
            case 1:
                ((ComponentActivity) this.f2b).invalidateMenu();
                return;
            case 2:
                androidx.activity.h.a((androidx.activity.h) this.f2b);
                return;
            case 3:
                ((androidx.activity.m) this.f2b).b();
                return;
            case 4:
                androidx.emoji2.text.r rVar = (androidx.emoji2.text.r) this.f2b;
                synchronized (rVar.f1617d) {
                    try {
                        if (rVar.f1620h == null) {
                            return;
                        }
                        try {
                            k0.g gVarC = rVar.c();
                            int i8 = gVarC.f8878e;
                            if (i8 == 2) {
                                synchronized (rVar.f1617d) {
                                }
                            }
                            if (i8 != 0) {
                                throw new RuntimeException("fetchFonts result is not OK. (" + i8 + ")");
                            }
                            try {
                                int i9 = j0.l.f8841a;
                                j0.k.a("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                                z2.e eVar = rVar.f1616c;
                                Context context = rVar.f1614a;
                                eVar.getClass();
                                Typeface typefaceK = e0.g.f8380a.k(context, new k0.g[]{gVarC}, 0);
                                MappedByteBuffer mappedByteBufferN = no.nordicsemi.android.support.v18.scanner.b.N(rVar.f1614a, gVarC.f8874a);
                                if (mappedByteBufferN == null || typefaceK == null) {
                                    throw new RuntimeException("Unable to open file.");
                                }
                                try {
                                    j0.k.a("EmojiCompat.MetadataRepo.create");
                                    androidx.emoji2.text.u uVar = new androidx.emoji2.text.u(typefaceK, o3.e.A(mappedByteBufferN));
                                    j0.k.b();
                                    j0.k.b();
                                    synchronized (rVar.f1617d) {
                                        try {
                                            no.nordicsemi.android.support.v18.scanner.b bVar = rVar.f1620h;
                                            if (bVar != null) {
                                                bVar.P(uVar);
                                            }
                                        } catch (Throwable th3) {
                                            throw th3;
                                        }
                                        break;
                                    }
                                    rVar.b();
                                    return;
                                } catch (Throwable th4) {
                                    int i10 = j0.l.f8841a;
                                    j0.k.b();
                                    throw th4;
                                }
                            } catch (Throwable th5) {
                                int i11 = j0.l.f8841a;
                                j0.k.b();
                                throw th5;
                            }
                            break;
                        } catch (Throwable th6) {
                            synchronized (rVar.f1617d) {
                                try {
                                    no.nordicsemi.android.support.v18.scanner.b bVar2 = rVar.f1620h;
                                    if (bVar2 != null) {
                                        bVar2.O(th6);
                                    }
                                    rVar.b();
                                    return;
                                } catch (Throwable th7) {
                                    throw th7;
                                }
                            }
                        }
                    } catch (Throwable th8) {
                        throw th8;
                    }
                }
            case 5:
                d0 d0Var = (d0) this.f2b;
                androidx.lifecycle.t tVar = d0Var.f;
                if (d0Var.f1912b == 0) {
                    d0Var.f1913c = true;
                    tVar.e(Lifecycle$Event.ON_PAUSE);
                }
                if (d0Var.f1911a == 0 && d0Var.f1913c) {
                    tVar.e(Lifecycle$Event.ON_STOP);
                    d0Var.f1914d = true;
                    return;
                }
                return;
            case 6:
                a();
                return;
            case 7:
                ((OtaManager) this.f2b).handleTimeout();
                return;
            case 8:
                ((com.google.android.material.textfield.d) this.f2b).s(true);
                return;
            case 9:
                com.google.android.material.textfield.j jVar = (com.google.android.material.textfield.j) this.f2b;
                boolean zIsPopupShowing = jVar.f4948h.isPopupShowing();
                jVar.s(zIsPopupShowing);
                jVar.m = zIsPopupShowing;
                return;
            case 10:
                ((com.google.android.material.timepicker.e) this.f2b).e();
                return;
            case 11:
                ((CreateFileTask) this.f2b).e();
                return;
            case 12:
                DataHandler.b((SendDataInfo) this.f2b);
                return;
            case 13:
                ((BluetoothManager) this.f2b).stopLeScan();
                return;
            case 14:
                DeviceManager.lambda$removeDevice$1((String) this.f2b);
                return;
            case 15:
                ((DeviceManager) this.f2b).lambda$getDatabaseDeviceInfoList$2();
                return;
            case 16:
                DeviceManager.lambda$saveDevice$0((DeviceInfo) this.f2b);
                return;
            case 17:
                ((DeviceScanModelImpl) this.f2b).fetchConnectedDevice();
                return;
            case 18:
                ((ABEarbuds) this.f2b).lambda$postDelaySend$0();
                return;
            case 19:
                ((SplashActivity) this.f2b).jumpHomePage();
                return;
            case 20:
                b();
                return;
            default:
                a3.x xVar = (a3.x) this.f2b;
                xVar.f164c = false;
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) xVar.f166e;
                s0.d dVar = sideSheetBehavior.f4753i;
                if (dVar != null && dVar.g()) {
                    xVar.a(xVar.f163b);
                    return;
                } else {
                    if (sideSheetBehavior.f4752h == 2) {
                        sideSheetBehavior.s(xVar.f163b);
                        return;
                    }
                    return;
                }
        }
    }
}
