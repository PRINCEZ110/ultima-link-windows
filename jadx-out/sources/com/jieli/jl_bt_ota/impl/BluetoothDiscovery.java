package com.jieli.jl_bt_ota.impl;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bluetrum.devicemanager.g;
import com.jieli.jl_bt_ota.model.BleScanMessage;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.util.BluetoothUtil;
import com.jieli.jl_bt_ota.util.CommonUtil;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class BluetoothDiscovery extends BluetoothBase {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final int f6124o = 4660;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final int f6125p = 4661;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<BluetoothDevice> f6126e;
    private final List<BluetoothDevice> f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private BluetoothDiscoveryReceiver f6127g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private BluetoothLeScanner f6128h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private volatile int f6129i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private volatile boolean f6130j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private volatile boolean f6131k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final Handler f6132l;
    private final BluetoothAdapter.LeScanCallback m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ScanCallback f6133n;

    public class BluetoothDiscoveryReceiver extends BroadcastReceiver {
        private BluetoothDiscoveryReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action == null) {
                return;
            }
            switch (action) {
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    JL_Log.d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_FINISHED", "---->");
                    BluetoothDiscovery.this.a(false);
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    JL_Log.d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_STARTED", "---->");
                    if (!BluetoothDiscovery.this.isDeviceScanning()) {
                        BluetoothDiscovery.this.a(true);
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.FOUND":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice != null && !BluetoothDiscovery.this.a("ACTION_FOUND", true)) {
                        boolean z4 = (BluetoothDiscovery.this.f6129i == 1 && bluetoothDevice.getType() != 2) || (BluetoothDiscovery.this.f6129i == 0 && bluetoothDevice.getType() != 1) || BluetoothDiscovery.this.f6129i == 2;
                        short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) 0);
                        if (z4 && !BluetoothDiscovery.this.f.contains(bluetoothDevice)) {
                            BluetoothDiscovery.this.f.add(bluetoothDevice);
                            BluetoothDiscovery.this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage().setRssi(shortExtra).setEnableConnect(true));
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public BluetoothDiscovery(Context context) {
        super(context);
        this.f6126e = new ArrayList();
        this.f = new ArrayList();
        this.f6130j = false;
        this.f6131k = false;
        this.f6132l = new Handler(Looper.getMainLooper(), new g(6, this));
        this.m = new BluetoothAdapter.LeScanCallback() { // from class: com.jieli.jl_bt_ota.impl.a
            @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
            public final void onLeScan(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
                this.f6176a.a(bluetoothDevice, i3, bArr);
            }
        };
        this.f6133n = new ScanCallback() { // from class: com.jieli.jl_bt_ota.impl.BluetoothDiscovery.1
            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(List<ScanResult> list) {
                super.onBatchScanResults(list);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i3) {
                super.onScanFailed(i3);
                BluetoothDiscovery.this.onError(OTAError.buildError(8194, i3, "Scan ble error."));
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i3, ScanResult scanResult) {
                super.onScanResult(i3, scanResult);
                if (scanResult == null || scanResult.getScanRecord() == null) {
                    return;
                }
                BluetoothDiscovery.this.a(scanResult.getDevice(), scanResult.getRssi(), scanResult.getScanRecord().getBytes(), Build.VERSION.SDK_INT >= 26 ? scanResult.isConnectable() : true);
            }
        };
        BluetoothAdapter bluetoothAdapter = this.mBluetoothAdapter;
        if (bluetoothAdapter != null) {
            this.f6128h = bluetoothAdapter.getBluetoothLeScanner();
        }
    }

    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        return this.f6129i == 0 ? new ArrayList<>(this.f6126e) : new ArrayList<>(this.f);
    }

    public int getScanType() {
        return this.f6129i;
    }

    public boolean isBleScanning() {
        return this.f6130j;
    }

    public boolean isDeviceScanning() {
        return this.f6131k;
    }

    public boolean isScanning() {
        return this.f6131k || this.f6130j;
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase
    public void onAdapterStatus(boolean z4, boolean z6) {
        super.onAdapterStatus(z4, z6);
        if (z4) {
            return;
        }
        if (isScanning()) {
            a(false);
        }
        d();
    }

    @Override // com.jieli.jl_bt_ota.impl.BluetoothBase, com.jieli.jl_bt_ota.interfaces.IUpgradeManager
    public void release() {
        super.release();
        b();
        stopDeviceScan();
        stopBLEScan();
        d();
        this.f6132l.removeCallbacksAndMessages(null);
    }

    @SuppressLint({"MissingPermission"})
    public int startBLEScan(long j2) {
        if (a("startBLEScan")) {
            return 4113;
        }
        if (isDeviceScanning()) {
            JL_Log.d(this.TAG, "startBLEScan", "stopDeviceScan");
            if (stopDeviceScan() == 0) {
                int i3 = 0;
                do {
                    SystemClock.sleep(30L);
                    i3 += 30;
                    if (i3 > 300) {
                        break;
                    }
                } while (this.mBluetoothAdapter.isDiscovering());
            }
        }
        a(0);
        if (j2 <= 0) {
            j2 = 8000;
        }
        if (isBleScanning()) {
            JL_Log.i(this.TAG, "startBLEScan", "scanning ble ..... timeout = " + j2);
            BluetoothLeScanner bluetoothLeScanner = this.f6128h;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.flushPendingScanResults(this.f6133n);
            }
            this.f6132l.removeMessages(f6125p);
            this.f6132l.sendEmptyMessageDelayed(f6125p, j2);
            a(true);
            return 0;
        }
        if (this.f6128h != null) {
            this.f6128h.startScan(new ArrayList(), new ScanSettings.Builder().setScanMode(this.mBluetoothOption.getBleScanMode()).setMatchMode(1).build(), this.f6133n);
            JL_Log.d(this.TAG, "startBLEScan", "startScan : true");
        } else {
            boolean zStartLeScan = this.mBluetoothAdapter.startLeScan(this.m);
            JL_Log.d(this.TAG, "startBLEScan", "startLeScan : " + zStartLeScan);
            if (!zStartLeScan) {
                return 8194;
            }
        }
        JL_Log.i(this.TAG, "startBLEScan", "Ready to scan, timeout : " + j2);
        this.f6132l.removeMessages(f6125p);
        this.f6132l.sendEmptyMessageDelayed(f6125p, j2);
        a(true);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int startDeviceScan(long j2, int i3) {
        if (i3 == 0) {
            return startBLEScan(j2);
        }
        if (a("startDeviceScan")) {
            return 4113;
        }
        if (isBleScanning()) {
            stopBLEScan();
            JL_Log.i(this.TAG, "startDeviceScan", "stopBLEScan.");
            SystemClock.sleep(100L);
        }
        a(i3);
        long j5 = j2 <= 0 ? 8000L : j2;
        if (isDeviceScanning()) {
            JL_Log.d(this.TAG, "startDeviceScan", "scanning br/edr ..... timeout = " + j2);
            this.f6132l.removeMessages(f6124o);
            this.f6132l.sendEmptyMessageDelayed(f6124o, j5);
            a(true);
            return 0;
        }
        a();
        boolean zStartDiscovery = this.mBluetoothAdapter.startDiscovery();
        JL_Log.d(this.TAG, "startDeviceScan", "startDiscovery : " + zStartDiscovery);
        if (!zStartDiscovery) {
            b();
            return 8194;
        }
        this.f6132l.removeMessages(f6124o);
        this.f6132l.sendEmptyMessageDelayed(f6124o, j5);
        a(true);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int stopBLEScan() {
        if (a("stopBLEScan", true)) {
            return 4113;
        }
        if (!isBleScanning()) {
            this.mBtEventCbHelper.onDiscoveryStatus(true, false);
            return 0;
        }
        try {
            BluetoothLeScanner bluetoothLeScanner = this.f6128h;
            if (bluetoothLeScanner != null) {
                bluetoothLeScanner.stopScan(this.f6133n);
                JL_Log.d(this.TAG, "stopBLEScan", "stopScan");
            } else {
                this.mBluetoothAdapter.stopLeScan(this.m);
                JL_Log.d(this.TAG, "stopBLEScan", "stopLeScan");
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        this.f6132l.removeMessages(f6125p);
        a(false);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    public int stopDeviceScan() {
        if (a("stopDeviceScan", true)) {
            return 4113;
        }
        if (!isDeviceScanning()) {
            this.mBtEventCbHelper.onDiscoveryStatus(false, false);
            return 0;
        }
        boolean zCancelDiscovery = this.mBluetoothAdapter.cancelDiscovery();
        JL_Log.w(this.TAG, "stopDeviceScan", "cancelDiscovery = " + zCancelDiscovery);
        if (!zCancelDiscovery) {
            return 8194;
        }
        this.f6132l.removeMessages(f6124o);
        return 0;
    }

    @SuppressLint({"MissingPermission"})
    private boolean b(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(this.context)) {
            return false;
        }
        return bluetoothDevice.getType() == 2 || bluetoothDevice.getType() == 3;
    }

    private boolean c() {
        return BluetoothUtil.isBluetoothEnable();
    }

    private void d() {
        a(0);
        this.f6130j = false;
        this.f6131k = false;
        this.f6126e.clear();
        this.f.clear();
    }

    private void b(boolean z4) {
        List<BluetoothDevice> systemConnectedBtDeviceList = BluetoothUtil.getSystemConnectedBtDeviceList(this.context);
        if (systemConnectedBtDeviceList == null || systemConnectedBtDeviceList.isEmpty()) {
            return;
        }
        for (BluetoothDevice bluetoothDevice : systemConnectedBtDeviceList) {
            if (z4 && b(bluetoothDevice)) {
                if (!this.f6126e.contains(bluetoothDevice)) {
                    this.f6126e.add(bluetoothDevice);
                    this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage());
                }
            } else if (!z4 && !b(bluetoothDevice) && !this.f.contains(bluetoothDevice)) {
                this.f.add(bluetoothDevice);
                this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean a(Message message) {
        int i3 = message.what;
        if (i3 == f6124o) {
            JL_Log.i(this.TAG, "MSG_STOP_EDR", "stopDeviceScan");
            stopDeviceScan();
            return false;
        }
        if (i3 != f6125p) {
            return false;
        }
        JL_Log.i(this.TAG, "MSG_STOP_BLE", "stopBLEScan");
        stopBLEScan();
        return false;
    }

    private void a(int i3) {
        this.f6129i = i3;
    }

    private boolean a(String str) {
        return a(str, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, boolean z4) {
        if (!CommonUtil.checkHasScanPermission(this.context)) {
            JL_Log.w(this.TAG, str, "Missing bluetooth scan permissions.");
            return true;
        }
        if (!z4 && !CommonUtil.checkHasLocationPermission(this.context)) {
            JL_Log.w(this.TAG, str, "Missing location permissions.");
            return true;
        }
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.w(this.TAG, str, "Bluetooth is off.");
            return true;
        }
        if (this.mBluetoothAdapter != null) {
            return false;
        }
        JL_Log.w(this.TAG, str, "The device is not supported bluetooth.");
        return true;
    }

    private void b() {
        Context context;
        BluetoothDiscoveryReceiver bluetoothDiscoveryReceiver = this.f6127g;
        if (bluetoothDiscoveryReceiver == null || (context = this.context) == null) {
            return;
        }
        context.unregisterReceiver(bluetoothDiscoveryReceiver);
        this.f6127g = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        a(bluetoothDevice, i3, bArr, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, boolean z4) {
        if (bluetoothDevice == null || a("filterDevice", true) || this.f6126e.contains(bluetoothDevice)) {
            return;
        }
        this.f6126e.add(bluetoothDevice);
        this.mBtEventCbHelper.onDiscovery(bluetoothDevice, new BleScanMessage().setRawData(bArr).setRssi(i3).setEnableConnect(z4));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(boolean z4) {
        boolean z6 = this.f6129i == 0;
        JL_Log.i(this.TAG, "notifyDiscoveryStatus", "scanType : " + this.f6129i + ", bStart : " + z4);
        if (z4) {
            if (z6) {
                this.f6130j = true;
                this.f6126e.clear();
            } else {
                this.f6131k = true;
                this.f.clear();
            }
        } else if (z6) {
            this.f6130j = false;
        } else {
            this.f6131k = false;
            this.f6132l.removeMessages(f6124o);
            b();
        }
        this.mBtEventCbHelper.onDiscoveryStatus(z6, z4);
        if (!z4) {
            a(0);
        } else {
            b(z6);
        }
    }

    private void a() {
        if (this.f6127g != null || this.context == null) {
            return;
        }
        this.f6127g = new BluetoothDiscoveryReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
        intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        this.context.registerReceiver(this.f6127g, intentFilter);
    }
}
