package androidx.appcompat.app;

import android.content.Context;
import android.content.IntentFilter;
import android.location.Location;
import android.location.LocationManager;
import android.os.PowerManager;
import android.util.Log;
import com.tencent.bugly.crashreport.crash.BuglyBroadcastRecevier;
import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public final class a0 extends c0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f276c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f277d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f278e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(g0 g0Var, u0 u0Var) {
        super(g0Var);
        this.f277d = g0Var;
        this.f278e = u0Var;
    }

    @Override // androidx.appcompat.app.c0
    public final IntentFilter d() {
        switch (this.f276c) {
            case 0:
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.os.action.POWER_SAVE_MODE_CHANGED");
                return intentFilter;
            default:
                IntentFilter intentFilter2 = new IntentFilter();
                intentFilter2.addAction("android.intent.action.TIME_SET");
                intentFilter2.addAction("android.intent.action.TIMEZONE_CHANGED");
                intentFilter2.addAction("android.intent.action.TIME_TICK");
                return intentFilter2;
        }
    }

    @Override // androidx.appcompat.app.c0
    public final int e() {
        Location location;
        boolean z4;
        long j2;
        Location lastKnownLocation;
        switch (this.f276c) {
            case 0:
                return ((PowerManager) this.f278e).isPowerSaveMode() ? 2 : 1;
            default:
                u0 u0Var = (u0) this.f278e;
                t0 t0Var = (t0) u0Var.f424d;
                LocationManager locationManager = (LocationManager) u0Var.f423c;
                if (t0Var.f417b <= System.currentTimeMillis()) {
                    Context context = (Context) u0Var.f422b;
                    Location lastKnownLocation2 = null;
                    if (c0.e.b(context, "android.permission.ACCESS_COARSE_LOCATION") == 0) {
                        try {
                            lastKnownLocation = locationManager.isProviderEnabled("network") ? locationManager.getLastKnownLocation("network") : null;
                        } catch (Exception e7) {
                            Log.d("TwilightManager", "Failed to get last known location", e7);
                        }
                        location = lastKnownLocation;
                    } else {
                        location = null;
                    }
                    if (c0.e.b(context, "android.permission.ACCESS_FINE_LOCATION") == 0) {
                        try {
                            if (locationManager.isProviderEnabled("gps")) {
                                lastKnownLocation2 = locationManager.getLastKnownLocation("gps");
                            }
                        } catch (Exception e8) {
                            Log.d("TwilightManager", "Failed to get last known location", e8);
                        }
                    }
                    if (lastKnownLocation2 == null || location == null ? lastKnownLocation2 != null : lastKnownLocation2.getTime() > location.getTime()) {
                        location = lastKnownLocation2;
                    }
                    z4 = false;
                    if (location != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (s0.f411d == null) {
                            s0.f411d = new s0();
                        }
                        s0 s0Var = s0.f411d;
                        s0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis - 86400000);
                        s0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis);
                        z4 = s0Var.f414c == 1;
                        long j5 = s0Var.f413b;
                        long j6 = s0Var.f412a;
                        s0Var.a(location.getLatitude(), location.getLongitude(), jCurrentTimeMillis + 86400000);
                        long j7 = s0Var.f413b;
                        if (j5 == -1 || j6 == -1) {
                            j2 = jCurrentTimeMillis + 43200000;
                        } else {
                            if (jCurrentTimeMillis > j6) {
                                j5 = j7;
                            } else if (jCurrentTimeMillis > j5) {
                                j5 = j6;
                            }
                            j2 = j5 + BuglyBroadcastRecevier.UPLOADLIMITED;
                        }
                        t0Var.f416a = z4;
                        t0Var.f417b = j2;
                    } else {
                        Log.i("TwilightManager", "Could not get last known location. This is probably because the app does not have any location permissions. Falling back to hardcoded sunrise/sunset values.");
                        int i3 = Calendar.getInstance().get(11);
                        if (i3 < 6 || i3 >= 22) {
                            z4 = true;
                        }
                    }
                    break;
                } else {
                    z4 = t0Var.f416a;
                }
                return z4 ? 2 : 1;
        }
    }

    @Override // androidx.appcompat.app.c0
    public final void g() throws IllegalAccessException {
        switch (this.f276c) {
            case 0:
                this.f277d.p(true, true);
                break;
            default:
                this.f277d.p(true, true);
                break;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(g0 g0Var, Context context) {
        super(g0Var);
        this.f277d = g0Var;
        this.f278e = (PowerManager) context.getApplicationContext().getSystemService("power");
    }
}
