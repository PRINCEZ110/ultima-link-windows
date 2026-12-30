package com.yscoco.kanha.util;

import a0.u;
import a3.x;
import android.annotation.SuppressLint;
import android.app.Application;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import com.blankj.utilcode.util.b;
import com.blankj.utilcode.util.e;
import com.google.android.gms.common.Feature;
import com.google.android.gms.internal.location.d;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.jieli.bluetooth.impl.callback.h;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.lib.util.LogUtil;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import s3.c;
import y3.j;
import y4.f;

/* JADX INFO: loaded from: classes.dex */
public class LocationUtils {
    private static final ExecutorService geocodeExecutor = Executors.newSingleThreadExecutor();
    private static LocationUtils locationUtils;
    String classicsAddress;
    s3.a fusedLocationClient;

    public static LocationUtils getInstance() {
        if (locationUtils == null) {
            locationUtils = new LocationUtils();
        }
        return locationUtils;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startLocation$0(double d3, double d7, String str) {
        try {
            List<Address> fromLocation = new Geocoder(b.c(), Locale.getDefault()).getFromLocation(d3, d7, 1);
            DeviceInfo deviceInfo = DeviceManager.getInstance().getDeviceInfo(str);
            if (deviceInfo != null && fromLocation != null && !fromLocation.isEmpty()) {
                String addressLine = fromLocation.get(0).getAddressLine(0);
                if (addressLine != null) {
                    deviceInfo.setLocation(addressLine);
                }
                deviceInfo.setLongitude(String.valueOf(d7));
                deviceInfo.setLatitude(String.valueOf(d3));
                deviceInfo.setLastRecordTime(System.currentTimeMillis());
                DeviceManager.getInstance().saveDevice(deviceInfo);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        } finally {
            stopLocation();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startLocation$1(String str, y3.b bVar) {
        if (!bVar.b() || bVar.a() == null) {
            e.b("Failed to get location.");
            return;
        }
        Location location = (Location) bVar.a();
        if (DeviceManager.getInstance().getDeviceInfo(str) == null) {
            stopLocation();
            return;
        }
        final double latitude = location.getLatitude();
        final double longitude = location.getLongitude();
        final String str2 = this.classicsAddress;
        geocodeExecutor.execute(new Runnable() { // from class: com.yscoco.kanha.util.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f8239a.lambda$startLocation$0(latitude, longitude, str2);
            }
        });
    }

    private void stopLocation() {
        s3.a aVar = this.fusedLocationClient;
        if (aVar != null) {
            ((d) aVar).c(new s3.b() { // from class: com.yscoco.kanha.util.LocationUtils.1
                public void onLocationAvailability(LocationAvailability locationAvailability) {
                }

                public void onLocationResult(LocationResult locationResult) {
                }
            });
        }
    }

    @SuppressLint({"MissingPermission"})
    public void startLocation(String str) {
        this.classicsAddress = str;
        if (c0.e.a(b.c(), "android.permission.ACCESS_FINE_LOCATION") == 0 || c0.e.a(b.c(), "android.permission.ACCESS_COARSE_LOCATION") == 0) {
            if (this.fusedLocationClient == null) {
                Application applicationC = b.c();
                int i3 = c.f10132a;
                this.fusedLocationClient = new d(applicationC, null, d.f3567i, com.google.android.gms.common.api.b.W, com.google.android.gms.common.api.d.f3404b);
            }
            try {
                LogUtil.info("321321", "开始定位");
                d dVar = (d) this.fusedLocationClient;
                dVar.getClass();
                u uVar = new u(1, false);
                uVar.f38b = f.f10913b;
                j jVarB = dVar.b(0, new x(uVar, (Feature[]) uVar.f39c, true, 2414));
                h hVar = new h(25, this, str);
                jVarB.getClass();
                jVarB.f10905b.a(new y3.f(y3.d.f10895a, hVar));
                jVarB.g();
            } catch (SecurityException e7) {
                e.b("Exception: %s", e7.getMessage(), e7);
            }
        }
    }
}
