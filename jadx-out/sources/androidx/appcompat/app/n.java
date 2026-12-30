package androidx.appcompat.app;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.profileinstaller.ProfileInstallerInitializer;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.yscoco.lib.util.LicenseUtil;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Random;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f388a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f389b;

    public /* synthetic */ n(Context context, int i3) {
        this.f388a = i3;
        this.f389b = context;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00c8  */
    @Override // java.lang.Runnable
    public final void run() {
        j0.i iVar;
        Object systemService;
        Context context;
        switch (this.f388a) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    Context context2 = this.f389b;
                    ComponentName componentName = new ComponentName(context2, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context2.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (no.nordicsemi.android.support.v18.scanner.b.L()) {
                            Iterator it = q.f396g.iterator();
                            while (true) {
                                p.g gVar = (p.g) it;
                                if (gVar.hasNext()) {
                                    q qVar = (q) ((WeakReference) gVar.next()).get();
                                    if (qVar != null && (context = ((g0) qVar).f324k) != null) {
                                        systemService = context.getSystemService("locale");
                                    }
                                } else {
                                    systemService = null;
                                }
                            }
                            if (systemService != null) {
                                iVar = new j0.i(new j0.j(p.a(systemService)));
                            } else {
                                iVar = j0.i.f8838b;
                            }
                        } else {
                            iVar = q.f393c;
                            if (iVar == null) {
                                iVar = j0.i.f8838b;
                            }
                        }
                        if (iVar.f8839a.f8840a.isEmpty()) {
                            String strB = o3.e.B(context2);
                            Object systemService2 = context2.getSystemService("locale");
                            if (systemService2 != null) {
                                p.b(systemService2, o.a(strB));
                            }
                        }
                        context2.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                q.f = true;
                break;
            case 1:
                (Build.VERSION.SDK_INT >= 28 ? d1.h.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new n(this.f389b, 2), new Random().nextInt(Math.max(LicenseUtil.VALIDATE_LINE, 1)) + BluetoothConstant.FAST_BOND_LIMIT_TIME);
                break;
            case 2:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new n(this.f389b, 3));
                break;
            default:
                d1.e.g(this.f389b, new d1.c(0), d1.e.f8306a, false);
                break;
        }
    }

    public /* synthetic */ n(ProfileInstallerInitializer profileInstallerInitializer, Context context) {
        this.f388a = 1;
        this.f389b = context;
    }
}
