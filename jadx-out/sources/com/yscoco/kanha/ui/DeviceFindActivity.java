package com.yscoco.kanha.ui;

import a3.x;
import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.location.Location;
import android.location.LocationManager;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.u0;
import androidx.emoji2.text.u;
import c3.m;
import com.google.android.gms.common.Feature;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationResult;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.protocol.DeviceFindState;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.databinding.ActivityDeviceFindBinding;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.ui.dialog.MsgDialogFragment;
import com.yscoco.kanha.viewmodel.DeviceFindViewModel;
import com.yscoco.kanha.viewmodel.DeviceViewModel;
import com.yscoco.lib.util.DateUtil;
import com.yscoco.lib.util.ImageUtil;
import com.yscoco.lib.util.LocationUtil;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceFindActivity extends BaseActivity<ActivityDeviceFindBinding> implements t3.c {
    private static final float DEFAULT_ZOOM = 12.0f;
    private static final double EARTH_RADIUS = 6378137.0d;
    DeviceInfo currentShowDevice;
    private DeviceFindViewModel deviceFindModel;
    private s3.a fusedLocationClient;
    private Location lastKnownLocation;
    private LatLng latLng2;
    private t3.a mMap;
    private DeviceViewModel viewModel;

    public static double GetDistance(double d3, double d7, double d8, double d9) {
        double dRad = rad(d7);
        double dRad2 = rad(d9);
        return Math.round(((Math.asin(Math.sqrt((Math.pow(Math.sin((rad(d3) - rad(d8)) / 2.0d), 2.0d) * (Math.cos(dRad2) * Math.cos(dRad))) + Math.pow(Math.sin((dRad - dRad2) / 2.0d), 2.0d))) * 2.0d) * EARTH_RADIUS) * 10000.0d) / JL_BluetoothManager.f5191i;
    }

    @SuppressLint({"MissingPermission"})
    private void UISetting() {
        u3.e eVar;
        t3.a aVar = this.mMap;
        if (aVar == null) {
            return;
        }
        try {
            if (aVar.f10332b == null) {
                u3.h hVar = aVar.f10331a;
                Parcel parcelB = hVar.b(hVar.f(), 25);
                IBinder strongBinder = parcelB.readStrongBinder();
                if (strongBinder == null) {
                    eVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = strongBinder.queryLocalInterface("com.google.android.gms.maps.internal.IUiSettingsDelegate");
                    eVar = iInterfaceQueryLocalInterface instanceof u3.e ? (u3.e) iInterfaceQueryLocalInterface : new u3.e(strongBinder, "com.google.android.gms.maps.internal.IUiSettingsDelegate", 1);
                }
                parcelB.recycle();
                aVar.f10332b = new a2.c(26, eVar);
            }
            a2.c cVar = aVar.f10332b;
            cVar.getClass();
            u3.e eVar2 = (u3.e) cVar.f68b;
            try {
                Parcel parcelF = eVar2.f();
                int i3 = com.google.android.gms.internal.maps.g.f3630a;
                parcelF.writeInt(0);
                eVar2.g(parcelF, 3);
                try {
                    Parcel parcelF2 = eVar2.f();
                    parcelF2.writeInt(0);
                    eVar2.g(parcelF2, 2);
                    try {
                        Parcel parcelF3 = eVar2.f();
                        parcelF3.writeInt(0);
                        eVar2.g(parcelF3, 18);
                        t3.a aVar2 = this.mMap;
                        aVar2.getClass();
                        try {
                            u3.h hVar2 = aVar2.f10331a;
                            Parcel parcelF4 = hVar2.f();
                            parcelF4.writeInt(1);
                            hVar2.g(parcelF4, 22);
                        } catch (RemoteException e7) {
                            throw new RuntimeRemoteException(e7);
                        }
                    } catch (RemoteException e8) {
                        throw new RuntimeRemoteException(e8);
                    }
                } catch (RemoteException e9) {
                    throw new RuntimeRemoteException(e9);
                }
            } catch (RemoteException e10) {
                throw new RuntimeRemoteException(e10);
            }
        } catch (RemoteException e11) {
            throw new RuntimeRemoteException(e11);
        }
    }

    private void initLocation() {
        u uVar = new u(this);
        uVar.h("android.permission.ACCESS_FINE_LOCATION");
        uVar.m(new g5.g() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.6
            @Override // g5.g
            public /* bridge */ /* synthetic */ void onDenied(List list, boolean z4) {
            }

            @Override // g5.g
            public void onGranted(List<String> list, boolean z4) {
                if (DeviceFindActivity.this.isOpenLocationInfo()) {
                    DeviceFindActivity.this.startLocation();
                    return;
                }
                MsgDialogFragment msgDialogFragment = new MsgDialogFragment();
                msgDialogFragment.setMsg(DeviceFindActivity.this.getString(R.string.location_services));
                msgDialogFragment.setTitle(DeviceFindActivity.this.getString(R.string.tips));
                msgDialogFragment.show(DeviceFindActivity.this.getSupportFragmentManager(), "msgDialogFragment");
                msgDialogFragment.setOnDialogClick(new MsgDialogFragment.OnDialogClick() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.6.1
                    @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
                    public void onCancel() {
                        DeviceFindActivity.this.finish();
                    }

                    @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
                    public void onConfirm() {
                        LocationUtil.jumpLocationSetting(DeviceFindActivity.this);
                    }
                });
            }
        });
    }

    private boolean isDeviceDisconnected() {
        return !Boolean.TRUE.equals(this.viewModel.getConnectStateLiveData().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isOpenLocationInfo() {
        LocationManager locationManager = (LocationManager) getApplication().getSystemService("location");
        return locationManager.isProviderEnabled("gps") || locationManager.isProviderEnabled("network");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowDisconnected() {
        if (!isDeviceDisconnected()) {
            return false;
        }
        Toast.makeText(this, R.string.no_device, 0).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$startLocation$0(y3.b bVar) {
        if (!bVar.b() || bVar.a() == null) {
            Log.e(this.TAG, "Failed to get location.");
            return;
        }
        Location location = (Location) bVar.a();
        this.lastKnownLocation = location;
        LatLng latLng = new LatLng(location.getLatitude(), this.lastKnownLocation.getLongitude());
        showLastLocation();
        t3.a aVar = this.mMap;
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.f3822a = latLng;
        markerOptions.f3828h = false;
        aVar.a(markerOptions);
        t3.a aVar2 = this.mMap;
        try {
            u3.b bVar2 = t3.b.f10335c;
            m.e(bVar2, "CameraUpdateFactory is not initialized");
            Parcel parcelF = bVar2.f();
            com.google.android.gms.internal.maps.g.a(parcelF, latLng);
            parcelF.writeFloat(DEFAULT_ZOOM);
            Parcel parcelB = bVar2.b(parcelF, 9);
            n3.b bVarG = n3.d.g(parcelB.readStrongBinder());
            parcelB.recycle();
            m.d(bVarG);
            aVar2.getClass();
            try {
                u3.h hVar = aVar2.f10331a;
                Parcel parcelF2 = hVar.f();
                com.google.android.gms.internal.maps.g.b(parcelF2, bVarG);
                hVar.g(parcelF2, 5);
                stopLocation();
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } catch (RemoteException e8) {
            throw new RuntimeRemoteException(e8);
        }
    }

    private static double rad(double d3) {
        return (d3 * 3.141592653589793d) / 180.0d;
    }

    private void showDevice(double d3, double d7) {
        View viewInflate = View.inflate(getBaseContext(), R.layout.view_map_marker, null);
        ((ImageView) viewInflate.findViewById(R.id.iv_device_image)).setImageResource(this.currentShowDevice.getImageResId());
        Bitmap bitmapView2Bitmap = ImageUtil.view2Bitmap(viewInflate);
        m.e(bitmapView2Bitmap, "image must not be null");
        try {
            com.google.android.gms.internal.maps.j jVar = no.nordicsemi.android.support.v18.scanner.b.f;
            m.e(jVar, "IBitmapDescriptorFactory is not initialized");
            com.google.android.gms.internal.maps.h hVar = (com.google.android.gms.internal.maps.h) jVar;
            Parcel parcelF = hVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, bitmapView2Bitmap);
            Parcel parcelB = hVar.b(parcelF, 6);
            n3.b bVarG = n3.d.g(parcelB.readStrongBinder());
            parcelB.recycle();
            t4.b bVar = new t4.b(bVarG);
            if (d3 == 0.0d || d7 == 0.0d) {
                return;
            }
            LatLng latLng = new LatLng(d3, d7);
            t3.a aVar = this.mMap;
            MarkerOptions markerOptions = new MarkerOptions();
            markerOptions.f3822a = latLng;
            markerOptions.f3825d = bVar;
            aVar.a(markerOptions);
        } catch (RemoteException e7) {
            throw new RuntimeRemoteException(e7);
        }
    }

    private void showLastLocation() {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        this.currentShowDevice = currentDeviceInfo;
        if (currentDeviceInfo != null) {
            ((ActivityDeviceFindBinding) this.binding).tvTime.setText(DateUtil.convertAbsoluteTime(currentDeviceInfo.getLastRecordTime()));
            ((ActivityDeviceFindBinding) this.binding).tvLocation.setText(this.currentShowDevice.getLocation());
            Log.i("999888999", (String) ((ActivityDeviceFindBinding) this.binding).tvLocation.getText());
            Log.i("999888999", (String) ((ActivityDeviceFindBinding) this.binding).tvTime.getText());
            if (TextUtils.isEmpty(this.currentShowDevice.getLatitude()) || this.mMap == null) {
                return;
            }
            showDevice(Double.parseDouble(this.currentShowDevice.getLatitude()), Double.parseDouble(this.currentShowDevice.getLongitude()));
            double dGetDistance = GetDistance(this.lastKnownLocation.getLatitude(), this.lastKnownLocation.getLongitude(), Double.parseDouble(this.currentShowDevice.getLatitude()), Double.parseDouble(this.currentShowDevice.getLongitude()));
            ((ActivityDeviceFindBinding) this.binding).tvDistance.setText(String.valueOf(Math.round(dGetDistance)) + getString(R.string.distance_m));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startLocation() {
        DeviceFindActivity deviceFindActivity;
        if (this.fusedLocationClient == null) {
            int i3 = s3.c.f10132a;
            deviceFindActivity = this;
            deviceFindActivity.fusedLocationClient = new com.google.android.gms.internal.location.d(deviceFindActivity, this, com.google.android.gms.internal.location.d.f3567i, com.google.android.gms.common.api.b.W, com.google.android.gms.common.api.d.f3404b);
        } else {
            deviceFindActivity = this;
        }
        try {
            com.google.android.gms.internal.location.d dVar = (com.google.android.gms.internal.location.d) deviceFindActivity.fusedLocationClient;
            dVar.getClass();
            a0.u uVar = new a0.u(1, false);
            uVar.f38b = y4.f.f10913b;
            dVar.b(0, new x(uVar, (Feature[]) uVar.f39c, true, 2414)).c(this, new a(this));
        } catch (SecurityException e7) {
            Log.e(deviceFindActivity.TAG, "Exception: %s" + e7.getMessage(), e7);
        }
    }

    private void stopLocation() {
        s3.a aVar = this.fusedLocationClient;
        if (aVar != null) {
            ((com.google.android.gms.internal.location.d) aVar).c(new s3.b() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.7
                public void onLocationAvailability(LocationAvailability locationAvailability) {
                }

                public void onLocationResult(LocationResult locationResult) {
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConnectStateUI(Boolean bool) {
        if (bool.booleanValue()) {
            return;
        }
        ((ActivityDeviceFindBinding) this.binding).swNearFind.setChecked(false);
        this.deviceFindModel.setDeviceFindRing(DeviceFindState.NORMAL);
        finish();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        DeviceManager.getInstance().getCurrentDeviceInfo();
        this.viewModel = (DeviceViewModel) new u0(this).s(DeviceViewModel.class);
        this.deviceFindModel = (DeviceFindViewModel) new u0(this).s(DeviceFindViewModel.class);
        this.viewModel.getConnectStateLiveData().e(this, new a(this));
        initLocation();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityDeviceFindBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DeviceFindActivity.this.finish();
            }
        });
        ((ActivityDeviceFindBinding) this.binding).clRemoteFind.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DeviceFindActivity.this.lastKnownLocation == null) {
                    Toast.makeText(DeviceFindActivity.this, R.string.map_wrong, 0).show();
                    return;
                }
                Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(String.format(Locale.ENGLISH, "geo:%f,%f", Double.valueOf(DeviceFindActivity.this.lastKnownLocation.getLatitude()), Double.valueOf(DeviceFindActivity.this.lastKnownLocation.getLongitude()))));
                if (intent.resolveActivity(DeviceFindActivity.this.getPackageManager()) != null) {
                    DeviceFindActivity.this.startActivity(intent);
                } else {
                    Toast.makeText(DeviceFindActivity.this, "没有可用的地图应用", 0).show();
                }
            }
        });
        ((ActivityDeviceFindBinding) this.binding).ivLocation.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DeviceFindActivity.this.mMap != null) {
                    t3.a aVar = DeviceFindActivity.this.mMap;
                    aVar.getClass();
                    try {
                        u3.h hVar = aVar.f10331a;
                        hVar.g(hVar.f(), 14);
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
                DeviceFindActivity.this.startLocation();
            }
        });
        ((ActivityDeviceFindBinding) this.binding).ivPositioning.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DeviceFindActivity.this.mMap != null) {
                    t3.a aVar = DeviceFindActivity.this.mMap;
                    aVar.getClass();
                    try {
                        u3.h hVar = aVar.f10331a;
                        hVar.g(hVar.f(), 14);
                    } catch (RemoteException e7) {
                        throw new RuntimeRemoteException(e7);
                    }
                }
                DeviceFindActivity.this.startLocation();
            }
        });
        ((ActivityDeviceFindBinding) this.binding).swNearFind.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.5
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                if (!LocationUtil.isLocationOpen(DeviceFindActivity.this)) {
                    Toast.makeText(DeviceFindActivity.this, R.string.location_services, 0).show();
                    DeviceFindActivity.this.finish();
                }
                if (!DeviceFindActivity.this.isShowDisconnected() && compoundButton.isPressed()) {
                    if (!z4) {
                        DeviceFindActivity.this.deviceFindModel.setDeviceFindRing(DeviceFindState.NORMAL);
                        return;
                    }
                    MsgDialogFragment msgDialogFragment = new MsgDialogFragment();
                    msgDialogFragment.setMsg(DeviceFindActivity.this.getString(R.string.warming));
                    msgDialogFragment.setIconResId(R.mipmap.ic_warming);
                    msgDialogFragment.setTitle(DeviceFindActivity.this.getString(R.string.play_sound_hint_title));
                    msgDialogFragment.show(DeviceFindActivity.this.getSupportFragmentManager(), ((BaseActivity) DeviceFindActivity.this).TAG);
                    msgDialogFragment.setOnDialogClick(new MsgDialogFragment.OnDialogClick() { // from class: com.yscoco.kanha.ui.DeviceFindActivity.5.1
                        @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
                        public void onCancel() {
                            ((ActivityDeviceFindBinding) ((BaseActivity) DeviceFindActivity.this).binding).swNearFind.setChecked(false);
                            DeviceFindActivity.this.viewModel.setVoice(30);
                        }

                        @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
                        public void onConfirm() {
                            DeviceFindActivity.this.deviceFindModel.setDeviceFindRing(DeviceFindState.RINGING);
                        }
                    });
                }
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        SupportMapFragment supportMapFragment = (SupportMapFragment) getSupportFragmentManager().v(R.id.bmap);
        supportMapFragment.getClass();
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("getMapAsync must be called on the main thread.");
        }
        t3.j jVar = supportMapFragment.f3782a;
        n3.c cVar = jVar.f9246a;
        if (cVar != null) {
            ((t3.k) cVar).i(this);
        } else {
            jVar.f10350g.add(this);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // t3.c
    @SuppressLint({"MissingPermission"})
    public void onMapReady(t3.a aVar) {
        this.mMap = aVar;
        UISetting();
    }

    public void showCurrentLocation(double d3, double d7) {
        if (d3 == 0.0d || d7 == 0.0d) {
            return;
        }
        LatLng latLng = new LatLng(d3, d7);
        t3.a aVar = this.mMap;
        MarkerOptions markerOptions = new MarkerOptions();
        markerOptions.f3822a = latLng;
        markerOptions.f3828h = false;
        aVar.a(markerOptions);
        t3.a aVar2 = this.mMap;
        try {
            u3.b bVar = t3.b.f10335c;
            m.e(bVar, "CameraUpdateFactory is not initialized");
            Parcel parcelF = bVar.f();
            com.google.android.gms.internal.maps.g.a(parcelF, latLng);
            Parcel parcelB = bVar.b(parcelF, 8);
            n3.b bVarG = n3.d.g(parcelB.readStrongBinder());
            parcelB.recycle();
            m.d(bVarG);
            aVar2.getClass();
            try {
                u3.h hVar = aVar2.f10331a;
                Parcel parcelF2 = hVar.f();
                com.google.android.gms.internal.maps.g.b(parcelF2, bVarG);
                hVar.g(parcelF2, 4);
            } catch (RemoteException e7) {
                throw new RuntimeRemoteException(e7);
            }
        } catch (RemoteException e8) {
            throw new RuntimeRemoteException(e8);
        }
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityDeviceFindBinding getViewBinding() {
        return ActivityDeviceFindBinding.inflate(getLayoutInflater());
    }
}
