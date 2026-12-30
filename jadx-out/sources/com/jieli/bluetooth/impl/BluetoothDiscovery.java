package com.jieli.bluetooth.impl;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Message;
import android.text.TextUtils;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.callback.OnBtDiscoveryListenerHelper;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.bluetooth.utils.ParseDataUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothDiscovery extends BluetoothBase implements IBluetoothDiscovery {
    public static final int m = 1011;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f5124n = 1022;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List<BluetoothDevice> f5125a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<BluetoothDevice> f5126b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Map<String, BleScanMessage> f5127c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBtDiscoveryListenerHelper f5128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final BluetoothAdapter f5129e;
    public BluetoothReceiver f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public BluetoothDiscoveryReceiver f5130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public BluetoothLeScanner f5131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5132i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile boolean f5133j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BluetoothAdapter.LeScanCallback f5134k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ScanCallback f5135l;

    public class BluetoothDiscoveryReceiver extends BroadcastReceiver {
        public BluetoothDiscoveryReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        @SuppressLint({"MissingPermission"})
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            action.getClass();
            switch (action) {
                case "android.bluetooth.adapter.action.DISCOVERY_FINISHED":
                    JL_Log.d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_FINISHED", "stop.");
                    BluetoothDiscovery.this.a(false, false);
                    break;
                case "android.bluetooth.adapter.action.DISCOVERY_STARTED":
                    JL_Log.d(BluetoothDiscovery.this.TAG, "ACTION_DISCOVERY_STARTED", "start.");
                    BluetoothDiscovery.this.a(false, true);
                    break;
                case "android.bluetooth.device.action.FOUND":
                    BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    short shortExtra = intent.getShortExtra("android.bluetooth.device.extra.RSSI", (short) -1);
                    if (bluetoothDevice != null && bluetoothDevice.getType() != 2) {
                        BleScanMessage rssi = new BleScanMessage().setEnableConnect(true).setRssi(shortExtra);
                        if (!BluetoothDiscovery.this.f5126b.contains(bluetoothDevice)) {
                            BluetoothDiscovery.this.f5126b.add(bluetoothDevice);
                            BluetoothDiscovery.this.a(bluetoothDevice, rssi);
                        } else {
                            BluetoothDiscovery.this.f5127c.put(bluetoothDevice.getAddress(), rssi);
                        }
                        break;
                    }
                    break;
            }
        }
    }

    public class BluetoothReceiver extends BroadcastReceiver {
        public BluetoothReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            int intExtra;
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (!TextUtils.isEmpty(action) && "android.bluetooth.adapter.action.STATE_CHANGED".equals(action) && (intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1)) != -1 && intExtra == 10) {
                BluetoothDiscovery.this.f5125a.clear();
                BluetoothDiscovery.this.f5126b.clear();
                BluetoothDiscovery.this.f5128d.onDiscoveryError(new BaseError(4099));
                BluetoothDiscovery bluetoothDiscovery = BluetoothDiscovery.this;
                bluetoothDiscovery.a(bluetoothDiscovery.getScanType() == 0, false);
            }
        }
    }

    public BluetoothDiscovery(Context context, BluetoothOption bluetoothOption) {
        super(context, bluetoothOption);
        this.f5125a = new ArrayList();
        this.f5126b = new ArrayList();
        this.f5127c = new HashMap();
        this.f5134k = new BluetoothAdapter.LeScanCallback() { // from class: com.jieli.bluetooth.impl.b
            @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
            public final void onLeScan(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
                this.f5218a.a(bluetoothDevice, i3, bArr);
            }
        };
        this.f5135l = new ScanCallback() { // from class: com.jieli.bluetooth.impl.BluetoothDiscovery.1
            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(List<ScanResult> list) {
                super.onBatchScanResults(list);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i3) {
                super.onScanFailed(i3);
                JL_Log.i(BluetoothDiscovery.this.TAG, "filterDevice", "onScanFailed : " + i3);
                if (i3 != 1) {
                    BluetoothDiscovery.this.f5128d.onDiscoveryError(new BaseError(5, i3, "scan ble error."));
                    BluetoothDiscovery.this.a(true, false);
                }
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
        this.f5128d = new OnBtDiscoveryListenerHelper();
        BluetoothManager bluetoothManager = (BluetoothManager) getContext().getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        BluetoothAdapter adapter = bluetoothManager != null ? bluetoothManager.getAdapter() : null;
        this.f5129e = adapter == null ? BluetoothAdapter.getDefaultAdapter() : adapter;
        a();
        b();
    }

    private void e() {
        if (this.f5130g != null) {
            getContext().unregisterReceiver(this.f5130g);
            this.f5130g = null;
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public void addOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.f5128d.addListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public void destroy() {
        super.destroy();
        this.f5126b.clear();
        this.f5125a.clear();
        this.f5127c.clear();
        this.f5128d.release();
        this.mHandler.removeCallbacksAndMessages(null);
        stopDeviceScan();
        stopBLEScan();
        e();
        d();
    }

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        return this.f5132i == 1 ? new ArrayList<>(this.f5126b) : new ArrayList<>(this.f5125a);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.DISCOVERY_FUNCTION;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public int getScanType() {
        return this.f5132i;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public boolean handleTaskMessage(Message message) {
        int i3 = message.what;
        if (i3 == 1011) {
            JL_Log.d(this.TAG, "MSG_DISCOVERY_BLE_TIMEOUT", "isBleScanning : " + isBleScanning());
            stopBLEScan();
        } else if (i3 == 1022) {
            JL_Log.d(this.TAG, "MSG_DISCOVERY_EDR_TIMEOUT", "isDeviceScanning : " + isDeviceScanning());
            stopDeviceScan();
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public boolean isBleScanning() {
        return this.f5133j;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public boolean isDeviceScanning() {
        BluetoothAdapter bluetoothAdapter;
        return (a("isDeviceScanning") || (bluetoothAdapter = this.f5129e) == null || !bluetoothAdapter.isDiscovering()) ? false : true;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public boolean isScanning() {
        return isBleScanning() || isDeviceScanning();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public void removeOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.f5128d.removeListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public /* bridge */ /* synthetic */ void setBluetoothOption(BluetoothOption bluetoothOption) {
        super.setBluetoothOption(bluetoothOption);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public int startBLEScan(long j2) {
        if (a("startBLEScan")) {
            return 4113;
        }
        this.f5132i = 0;
        if (j2 <= 0) {
            j2 = 8000;
        }
        BluetoothLeScanner bluetoothLeScannerA = a();
        if (isBleScanning()) {
            JL_Log.d(this.TAG, "startBLEScan", "BLE is scanning. timeout = " + j2);
            if (bluetoothLeScannerA != null) {
                bluetoothLeScannerA.flushPendingScanResults(this.f5135l);
            }
            startTimeoutTask(m, null, j2);
            a(true, true);
            return 0;
        }
        if (isDeviceScanning()) {
            stopDeviceScan();
        }
        startTimeoutTask(m, null, j2);
        a(true, true);
        if (bluetoothLeScannerA != null) {
            bluetoothLeScannerA.startScan(new ArrayList(), new ScanSettings.Builder().setScanMode(this.mBluetoothOption.getBleScanMode()).setMatchMode(1).setNumOfMatches(3).build(), this.f5135l);
            JL_Log.d(this.TAG, "startBLEScan", "startScan success. timeout = " + j2);
        } else {
            boolean zStartLeScan = this.f5129e.startLeScan(this.f5134k);
            JL_Log.d(this.TAG, "startBLEScan", "startLeScan : " + zStartLeScan + ", timeout = " + j2);
            if (!zStartLeScan) {
                a(true, false);
                return ErrorCode.SUB_ERR_REFLECT_WAY;
            }
        }
        return 0;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public int startDeviceScan(long j2) {
        if (a("startDeviceScan")) {
            return 4113;
        }
        this.f5132i = 1;
        if (j2 <= 0) {
            j2 = 8000;
        }
        if (isDeviceScanning()) {
            startTimeoutTask(f5124n, null, j2);
            a(false, true);
            return 0;
        }
        if (isBleScanning()) {
            JL_Log.d(this.TAG, "startDeviceScan", "BLE is scanning, so it needs to be stopped first.");
            stopBLEScan();
        }
        c();
        boolean zStartDiscovery = this.f5129e.startDiscovery();
        n.v("startDiscovery : ", zStartDiscovery, this.TAG, "startDeviceScan");
        if (zStartDiscovery) {
            startTimeoutTask(f5124n, null, j2);
            return 0;
        }
        a(false, false);
        return ErrorCode.SUB_ERR_REFLECT_WAY;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public int stopBLEScan() {
        if (a("stopBLEScan", true)) {
            return 4113;
        }
        if (!isBleScanning()) {
            JL_Log.d(this.TAG, "stopBLEScan", "Not in search device state");
            a(true, false);
            return 0;
        }
        try {
            BluetoothLeScanner bluetoothLeScannerA = a();
            if (bluetoothLeScannerA != null) {
                bluetoothLeScannerA.stopScan(this.f5135l);
                JL_Log.d(this.TAG, "stopBLEScan", "stopScan success.");
            } else {
                BluetoothAdapter bluetoothAdapter = this.f5129e;
                if (bluetoothAdapter != null) {
                    bluetoothAdapter.stopLeScan(this.f5134k);
                    JL_Log.d(this.TAG, "stopBLEScan", "stopLeScan success.");
                }
            }
        } catch (Exception unused) {
        }
        a(true, false);
        return 0;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    @SuppressLint({"MissingPermission"})
    public int stopDeviceScan() {
        if (a("stopDeviceScan", true)) {
            return 4113;
        }
        if (!isDeviceScanning()) {
            JL_Log.d(this.TAG, "stopDeviceScan", "Not in search device state");
            a(false, false);
            return 0;
        }
        boolean zCancelDiscovery = this.f5129e.cancelDiscovery();
        n.v("cancelDiscovery : ", zCancelDiscovery, this.TAG, "stopDeviceScan");
        if (!zCancelDiscovery) {
            return ErrorCode.SUB_ERR_REFLECT_WAY;
        }
        a(false, false);
        return 0;
    }

    private void c() {
        if (this.f5130g == null) {
            this.f5130g = new BluetoothDiscoveryReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_STARTED");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            getContext().registerReceiver(this.f5130g, intentFilter);
        }
    }

    public final void b() {
        if (this.f == null) {
            this.f = new BluetoothReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            getContext().registerReceiver(this.f, intentFilter);
        }
    }

    public final void d() {
        if (this.f != null) {
            getContext().unregisterReceiver(this.f);
            this.f = null;
        }
    }

    public final BluetoothLeScanner a() {
        BluetoothAdapter bluetoothAdapter = this.f5129e;
        if (bluetoothAdapter != null && this.f5131h == null) {
            this.f5131h = bluetoothAdapter.getBluetoothLeScanner();
        }
        return this.f5131h;
    }

    public final boolean a(String str) {
        return a(str, false);
    }

    public final boolean a(String str, boolean z4) {
        if (isBtScanPermissionDenied()) {
            JL_Log.w(this.TAG, str, "Missing Bluetooth Scan Permission.");
            return true;
        }
        if (!BluetoothUtil.isBluetoothEnable()) {
            JL_Log.w(this.TAG, str, "Bluetooth is off.");
            return true;
        }
        if (!z4 && !CommonUtil.isHasLocationPermission(getContext())) {
            JL_Log.w(this.TAG, str, "Missing location permission.");
            return true;
        }
        if (this.f5129e != null) {
            return false;
        }
        JL_Log.w(this.TAG, str, "The device is not supported bluetooth.");
        return true;
    }

    public final void a(boolean z4) {
        this.f5133j = z4;
    }

    public final void a(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
        if (bluetoothDevice == null) {
            return;
        }
        if (bleScanMessage != null) {
            this.f5127c.put(bluetoothDevice.getAddress(), bleScanMessage);
        }
        JL_Log.d(this.TAG, "onDiscovery", "device : " + printDeviceInfo(bluetoothDevice) + ", " + bleScanMessage);
        this.f5128d.onDiscoveryDevice(bluetoothDevice, bleScanMessage);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final void a(boolean z4, boolean z6) {
        List<BluetoothDevice> list;
        BleScanMessage bleScanMessage;
        int i3 = this.f5132i;
        if (i3 != 0 || z4) {
            boolean z7 = true;
            if (i3 == 1 && z4) {
                return;
            }
            JL_Log.d(this.TAG, "notifyDiscoveryStatus", "isBle : " + z4 + ", isStart : " + z6 + ", scanType = " + i3);
            boolean zIsBleScanning = z4 ? isBleScanning() : isDeviceScanning();
            a(z6);
            if (!z6) {
                this.f5132i = 0;
                if (z4) {
                    removeTimeTask(m);
                } else {
                    e();
                    removeTimeTask(f5124n);
                }
            } else {
                if (!zIsBleScanning) {
                    if (z4) {
                        for (BluetoothDevice bluetoothDevice : this.f5125a) {
                            if (bluetoothDevice != null) {
                                this.f5127c.remove(bluetoothDevice.getAddress());
                            }
                        }
                        this.f5125a.clear();
                    } else {
                        for (BluetoothDevice bluetoothDevice2 : this.f5126b) {
                            if (bluetoothDevice2 != null) {
                                this.f5127c.remove(bluetoothDevice2.getAddress());
                            }
                        }
                        this.f5126b.clear();
                    }
                }
                this.f5128d.onDiscoveryStatusChange(z4, z6);
                n.v("isNeedCbCache : ", z7, this.TAG, "notifyDiscoveryStatus");
                if (z7) {
                    if (z4) {
                        list = this.f5125a;
                    } else {
                        list = this.f5126b;
                    }
                    for (BluetoothDevice bluetoothDevice3 : list) {
                        if (bluetoothDevice3 != null && (bleScanMessage = this.f5127c.get(bluetoothDevice3.getAddress())) != null) {
                            JL_Log.d(this.TAG, "onDiscoveryDevice", "device : " + printDeviceInfo(bluetoothDevice3) + ", " + bleScanMessage);
                            this.f5128d.onDiscoveryDevice(bluetoothDevice3, bleScanMessage);
                        }
                    }
                }
            }
            z7 = false;
            this.f5128d.onDiscoveryStatusChange(z4, z6);
            n.v("isNeedCbCache : ", z7, this.TAG, "notifyDiscoveryStatus");
            if (z7) {
                if (z4) {
                    list = this.f5125a;
                } else {
                    list = this.f5126b;
                }
                while (r6.hasNext()) {
                    if (bluetoothDevice3 != null) {
                        JL_Log.d(this.TAG, "onDiscoveryDevice", "device : " + printDeviceInfo(bluetoothDevice3) + ", " + bleScanMessage);
                        this.f5128d.onDiscoveryDevice(bluetoothDevice3, bleScanMessage);
                    }
                }
            }
        }
    }

    @SuppressLint({"MissingPermission"})
    public final void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr, boolean z4) {
        BleScanMessage enableConnect;
        if (bluetoothDevice == null || a("filterDevice", true)) {
            return;
        }
        if (this.mBluetoothOption.isSkipNoNameDev() && TextUtils.isEmpty(bluetoothDevice.getName())) {
            return;
        }
        if (this.mBluetoothOption.getBleScanStrategy() == 0) {
            enableConnect = new BleScanMessage().setRawData(bArr).setRssi(i3).setEnableConnect(z4);
        } else {
            BleScanMessage bleScanMessageIsFilterBleDevice = ParseDataUtil.isFilterBleDevice(this.mBluetoothOption, bArr);
            if (bleScanMessageIsFilterBleDevice != null) {
                if (bleScanMessageIsFilterBleDevice.isEnableConnect() && !z4) {
                    bleScanMessageIsFilterBleDevice.setEnableConnect(false);
                }
                bleScanMessageIsFilterBleDevice.setRawData(bArr).setRssi(i3);
            }
            enableConnect = bleScanMessageIsFilterBleDevice;
        }
        if (enableConnect == null) {
            return;
        }
        if (enableConnect.isShowDialog()) {
            this.f5128d.onShowProductDialog(bluetoothDevice, enableConnect);
        }
        if (!this.f5125a.contains(bluetoothDevice)) {
            this.f5125a.add(bluetoothDevice);
            a(bluetoothDevice, enableConnect);
        } else {
            this.f5127c.put(bluetoothDevice.getAddress(), enableConnect);
        }
    }

    public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, int i3, byte[] bArr) {
        a(bluetoothDevice, i3, bArr, true);
    }
}
