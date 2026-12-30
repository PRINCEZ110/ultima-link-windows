package com.yscoco.kanha.sdk;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import androidx.appcompat.app.l0;
import androidx.lifecycle.y;
import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.DeviceManagerApi;
import com.bluetrum.devicemanager.cmd.payloadhandler.MtuPayloadHandler;
import com.bluetrum.devicemanager.cmd.request.DeviceInfoRequest;
import com.bluetrum.devicemanager.models.ABDevice;
import com.bluetrum.utils.ThreadUtils;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.sdk.abmate.ABEarbuds;
import com.yscoco.kanha.sdk.abmate.BleScanManager;
import com.yscoco.kanha.sdk.abmate.DefaultDeviceCommManager;
import com.yscoco.lib.util.ContextUtil;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import no.nordicsemi.android.support.v18.scanner.ScanResult;
import no.nordicsemi.android.support.v18.scanner.j;
import no.nordicsemi.android.support.v18.scanner.l;

/* JADX INFO: loaded from: classes.dex */
public class SDKUtils {
    private static final String TAG = "SDKUtils";
    public static SDKUtils instance;
    private int abc;
    private final y deviceMaxPacketSize;
    private Handler handler = new Handler(Looper.getMainLooper());
    private boolean isConnected;
    j mABMateScanCallback;
    private final BroadcastReceiver mBluetoothBondStateBroadcastReceiver;
    private final BroadcastReceiver mBluetoothHeadsetStateBroadcastReceiver;
    private ConnectListener mConnectListener;
    private DefaultDeviceCommManager mDeviceCommManager;
    private DeviceInfo mDeviceInfo;
    private DeviceManagerApi mDeviceManagerApi;
    private boolean mIsConnecting;
    private boolean mIsScanning;
    private ScanListener mScanListener;

    /* JADX INFO: renamed from: com.yscoco.kanha.sdk.SDKUtils$2, reason: invalid class name */
    public class AnonymousClass2 extends BroadcastReceiver {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$0() {
            SDKUtils sDKUtils = SDKUtils.this;
            sDKUtils.connect(sDKUtils.mDeviceInfo, null);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice;
            if (!"android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(intent.getAction()) || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null) {
                return;
            }
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.PREVIOUS_STATE", 0);
            int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 0);
            com.blankj.utilcode.util.e.e("Headset connection Status", bluetoothDevice.getAddress(), Integer.valueOf(intExtra), Integer.valueOf(intExtra2));
            if (intExtra != 1 || intExtra2 != 2) {
                if ((intExtra == 3 || intExtra == 2) && intExtra2 == 0 && SDKUtils.this.mDeviceInfo != null && SDKUtils.this.mDeviceInfo.isConnected() && SDKUtils.this.mDeviceInfo.getMac().equals(bluetoothDevice.getAddress())) {
                    SDKUtils.this.disconnect();
                    return;
                }
                return;
            }
            if (SDKUtils.this.mDeviceInfo == null || SDKUtils.this.mDeviceInfo.isConnected() || !SDKUtils.this.mDeviceInfo.getMac().equals(bluetoothDevice.getAddress())) {
                return;
            }
            if (SDKUtils.this.abc == 1) {
                if (DeviceManager.getInstance().getDeviceInfo(SDKUtils.this.mDeviceInfo.getMac()) != null) {
                    SDKUtils.this.handler.post(new d(2, this));
                }
            } else {
                SDKUtils sDKUtils = SDKUtils.this;
                sDKUtils.connect(sDKUtils.mDeviceInfo, SDKUtils.this.mConnectListener);
                SDKUtils.this.abc = 1;
            }
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.sdk.SDKUtils$4, reason: invalid class name */
    public class AnonymousClass4 implements ABDevice.ConnectionStateCallback {
        final /* synthetic */ String val$classicsAddress;
        final /* synthetic */ DeviceInfo val$deviceInfo;

        public AnonymousClass4(DeviceInfo deviceInfo, String str) {
            this.val$deviceInfo = deviceInfo;
            this.val$classicsAddress = str;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$onConnected$0(int i3) {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceiveAuthResult$1() {
            SDKUtils.this.mDeviceCommManager.sendRequest(DeviceInfoRequest.defaultInfoRequest());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceiveAuthResult$2() {
            SDKUtils.this.onConnectFailed();
        }

        @Override // com.bluetrum.devicemanager.models.ABDevice.ConnectionStateCallback
        public void onConnected(BluetoothDevice bluetoothDevice) {
            com.blankj.utilcode.util.e.a(SDKUtils.TAG, "onConnected", bluetoothDevice.getAddress());
            SDKUtils.this.mDeviceCommManager.setCommDelegate(this.val$deviceInfo.abDevice);
            SDKUtils.this.mDeviceCommManager.setResponseErrorHandler(new e());
            ThreadUtils.postOnMainThread(new c(SDKUtils.this, 1));
            SDKUtils.this.registerMaxPacketSizeCallable();
            SDKUtils.this.mDeviceCommManager.sendRequest(new DeviceInfoRequest((byte) -1));
        }

        @Override // com.bluetrum.devicemanager.models.ABDevice.ConnectionStateCallback
        public void onDisconnected() {
            SDKUtils.this.onDisconnect(this.val$classicsAddress);
        }

        @Override // com.bluetrum.devicemanager.models.ABDevice.ConnectionStateCallback
        public void onReceiveAuthResult(ABDevice aBDevice, boolean z4) {
            if (z4) {
                ThreadUtils.postOnMainThread(new d(0, this));
            } else {
                aBDevice.release();
                ThreadUtils.postOnMainThread(new d(1, this));
            }
        }
    }

    public interface ConnectListener {
        void onConnectFailed();

        void onConnected();
    }

    public interface DataListener<T> {
        void onError(String str);

        void onSuccess(T t6);
    }

    public interface ScanListener {
        void onEndScan();

        void onScan(DeviceInfo deviceInfo);

        void onStartScan();
    }

    public interface SettingListener {
        void onError(String str);

        void onSuccess();
    }

    public SDKUtils() {
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.yscoco.kanha.sdk.SDKUtils.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                BluetoothDevice bluetoothDevice;
                if (!"android.bluetooth.device.action.BOND_STATE_CHANGED".equals(intent.getAction()) || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null || SDKUtils.this.mDeviceInfo == null || !SDKUtils.this.mDeviceInfo.getBleMac().equals(bluetoothDevice.getAddress())) {
                    return;
                }
                int intExtra = intent.getIntExtra("android.bluetooth.device.extra.PREVIOUS_BOND_STATE", 10);
                int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 10);
                com.blankj.utilcode.util.e.e("Device Bond Status", bluetoothDevice.getAddress(), Integer.valueOf(intExtra), Integer.valueOf(intExtra2));
                if (intExtra == 10 && intExtra2 == 11) {
                    return;
                }
                if (intExtra == 11 && intExtra2 == 10) {
                    SDKUtils.this.onConnectFailed();
                    return;
                }
                if (!(intExtra == 12 && intExtra2 == 11) && intExtra == 11 && intExtra2 == 12) {
                    SDKUtils sDKUtils = SDKUtils.this;
                    sDKUtils.connect(sDKUtils.mDeviceInfo, SDKUtils.this.mConnectListener);
                }
            }
        };
        this.mBluetoothBondStateBroadcastReceiver = broadcastReceiver;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        this.mBluetoothHeadsetStateBroadcastReceiver = anonymousClass2;
        this.deviceMaxPacketSize = new y(0);
        this.mABMateScanCallback = new j() { // from class: com.yscoco.kanha.sdk.SDKUtils.3
            @Override // no.nordicsemi.android.support.v18.scanner.j
            public void onBatchScanResults(List<ScanResult> list) {
            }

            @Override // no.nordicsemi.android.support.v18.scanner.j
            public void onScanFailed(int i3) {
                SDKUtils.this.mIsScanning = false;
            }

            @Override // no.nordicsemi.android.support.v18.scanner.j
            @SuppressLint({"MissingPermission"})
            public void onScanResult(int i3, ScanResult scanResult) {
                SparseArray sparseArray;
                try {
                    l lVar = scanResult.f9282b;
                    if (lVar == null || lVar.f9347g == null || (sparseArray = lVar.f9344c) == null) {
                        return;
                    }
                } catch (Exception unused) {
                }
            }
        };
        this.mDeviceManagerApi = new DeviceManagerApi(ContextUtil.getAppContext());
        this.mDeviceCommManager = new DefaultDeviceCommManager();
        com.blankj.utilcode.util.b.c().registerReceiver(broadcastReceiver, new IntentFilter("android.bluetooth.device.action.BOND_STATE_CHANGED"));
        com.blankj.utilcode.util.b.c().registerReceiver(anonymousClass2, new IntentFilter("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED"));
    }

    public static synchronized SDKUtils getInstance() {
        try {
            if (instance == null) {
                instance = new SDKUtils();
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    public static BluetoothDevice getRemoteDevice(String str) {
        BluetoothAdapter defaultAdapter;
        if (!BluetoothAdapter.checkBluetoothAddress(str) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return null;
        }
        try {
            return defaultAdapter.getRemoteDevice(str);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }

    public static boolean isBTConnected(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        try {
            Method declaredMethod = BluetoothDevice.class.getDeclaredMethod("isConnected", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(bluetoothDevice, null)).booleanValue();
        } catch (Exception e7) {
            e7.printStackTrace();
            return false;
        }
    }

    public static boolean isBondedDevice(String str) {
        Iterator<BluetoothDevice> it = ((BluetoothManager) com.blankj.utilcode.util.b.c().getSystemService(BluetoothConstant.BLUETOOTH_MANAGER)).getAdapter().getBondedDevices().iterator();
        while (it.hasNext()) {
            if (it.next().getAddress().equals(str)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$connect$1(DeviceInfo deviceInfo) {
        if (!isBondedDevice(deviceInfo.getMac())) {
            final ABDevice aBDevice = deviceInfo.abDevice;
            if (aBDevice != null) {
                final int i3 = 1;
                ThreadUtils.postOnBackgroundThread(new Runnable() { // from class: com.yscoco.kanha.sdk.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        switch (i3) {
                            case 0:
                                aBDevice.connect();
                                break;
                            default:
                                aBDevice.createBond();
                                break;
                        }
                    }
                });
                return;
            }
            return;
        }
        String mac = deviceInfo.getMac();
        BluetoothDevice remoteDevice = getRemoteDevice(deviceInfo.getBleMac());
        if (deviceInfo.abDevice == null) {
            deviceInfo.abDevice = new ABEarbuds(remoteDevice, isBTConnected(getRemoteDevice(mac)), mac);
        }
        deviceInfo.abDevice.setConnectionStateCallback(new AnonymousClass4(deviceInfo, mac));
        deviceInfo.abDevice.setDataDelegate(new ABDevice.DataDelegate() { // from class: com.yscoco.kanha.sdk.SDKUtils.5
            @Override // com.bluetrum.devicemanager.models.ABDevice.DataDelegate
            public void onReceiveData(byte[] bArr) {
                SDKUtils.this.mDeviceCommManager.handleData(bArr);
                com.blankj.utilcode.util.e.a(SDKUtils.TAG, "onReceiveData", bArr);
            }

            @Override // com.bluetrum.devicemanager.models.ABDevice.DataDelegate
            public void onWriteData(byte[] bArr) {
                com.blankj.utilcode.util.e.a(SDKUtils.TAG, "onWriteData", bArr);
            }
        });
        final ABDevice aBDevice2 = deviceInfo.abDevice;
        Objects.requireNonNull(aBDevice2);
        final int i6 = 0;
        ThreadUtils.postOnBackgroundThread(new Runnable() { // from class: com.yscoco.kanha.sdk.b
            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        aBDevice2.connect();
                        break;
                    default:
                        aBDevice2.createBond();
                        break;
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onDisconnect$0() {
        this.mConnectListener.onConnectFailed();
        this.mConnectListener = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$registerMaxPacketSizeCallable$2(Integer num) {
        ABDevice aBDevice;
        if (num != null) {
            this.mDeviceCommManager.unregisterDeviceInfoCallback((byte) -1);
            this.deviceMaxPacketSize.k(Short.valueOf(num.shortValue()));
            this.mDeviceCommManager.setMaxPacketSize(num.intValue());
            DeviceInfo deviceInfo = this.mDeviceInfo;
            if (deviceInfo == null || (aBDevice = deviceInfo.abDevice) == null) {
                return;
            }
            aBDevice.startAuth();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onConnectFailed() {
        this.mIsConnecting = false;
        ConnectListener connectListener = this.mConnectListener;
        if (connectListener != null) {
            connectListener.onConnectFailed();
            this.mConnectListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisconnect(String str) {
        this.isConnected = false;
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo != null && str.equals(deviceInfo.getMac())) {
            this.mDeviceInfo.setConnected(false);
            DeviceManager.getInstance().getLocation(this.mDeviceInfo.getMac());
            if (this.mConnectListener != null) {
                this.handler.post(new c(this, 0));
            }
            ABDevice aBDevice = this.mDeviceInfo.abDevice;
            if (aBDevice != null) {
                aBDevice.setConnectionStateCallback(null);
            }
        }
        DeviceManager.getInstance().notifyBlueTurnConnectionChange(this.mDeviceInfo, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void registerMaxPacketSizeCallable() {
        this.mDeviceCommManager.registerDeviceInfoCallback((byte) -1, MtuPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                this.f8178a.lambda$registerMaxPacketSizeCallable$2((Integer) obj);
            }
        });
    }

    public void connect(DeviceInfo deviceInfo, ConnectListener connectListener) {
        this.mConnectListener = connectListener;
        boolean z4 = true;
        this.mIsConnecting = true;
        stopScan();
        if (isConnect() && this.mDeviceInfo.getMac().equals(deviceInfo.getMac())) {
            onConnected();
            return;
        }
        if (isConnect()) {
            disconnect();
        } else {
            z4 = false;
        }
        this.mDeviceInfo = deviceInfo;
        this.handler.postDelayed(new l0(9, this, deviceInfo), z4 ? 300L : 0L);
    }

    public void disconnect() {
        DeviceInfo deviceInfo = this.mDeviceInfo;
        if (deviceInfo != null) {
            deviceInfo.setConnected(false);
            ABDevice aBDevice = this.mDeviceInfo.abDevice;
            if (aBDevice != null) {
                aBDevice.setConnectionStateCallback(null);
                this.mDeviceInfo.abDevice.setDataDelegate(null);
                this.mDeviceInfo.abDevice.release();
                this.mDeviceInfo.abDevice = null;
            }
            this.mDeviceCommManager.setCommDelegate(null);
            this.mDeviceCommManager.setResponseErrorHandler(null);
            this.mDeviceCommManager.reset();
            this.mDeviceCommManager.resetDeviceStatus();
            this.deviceMaxPacketSize.i(null);
            onDisconnect(this.mDeviceInfo.getMac());
        }
    }

    public DefaultDeviceCommManager getDeviceCommManager() {
        return this.mDeviceCommManager;
    }

    public DeviceInfo getDeviceInfo() {
        if (this.mDeviceInfo == null) {
            this.mDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        }
        return this.mDeviceInfo;
    }

    public String getDeviceLastRecordTime(DeviceInfo deviceInfo) {
        String str = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(deviceInfo.getLastRecordTime()));
        Log.i("7789", str);
        return str;
    }

    public boolean isConnect() {
        return this.isConnected;
    }

    public boolean isIsConnecting() {
        return this.mIsConnecting;
    }

    public void onConnected() {
        com.blankj.utilcode.util.e.a("onConnected1", this.mDeviceInfo);
        this.mIsConnecting = false;
        this.isConnected = true;
        try {
            DeviceInfo deviceInfo = this.mDeviceInfo;
            if (deviceInfo != null) {
                deviceInfo.setConnected(true);
                DeviceInfo deviceInfo2 = DeviceManager.getInstance().getDeviceInfo(this.mDeviceInfo.getBleMac());
                if (deviceInfo2 != null) {
                    this.mDeviceInfo.setIconResId(deviceInfo2.getIconResId());
                }
                DeviceManager.getInstance().saveDevice(this.mDeviceInfo);
                DeviceManager.getInstance().setCurrentMac(this.mDeviceInfo.getMac());
                DeviceManager.getInstance().getLocation(this.mDeviceInfo.getMac());
            }
            ConnectListener connectListener = this.mConnectListener;
            if (connectListener != null) {
                connectListener.onConnected();
                this.mConnectListener = null;
            }
            DeviceManager.getInstance().notifyBlueTurnConnectionChange(this.mDeviceInfo, 2);
        } catch (Exception e7) {
            e7.printStackTrace();
        }
    }

    public void onDestroy() {
        com.blankj.utilcode.util.b.c().unregisterReceiver(this.mBluetoothBondStateBroadcastReceiver);
        com.blankj.utilcode.util.b.c().unregisterReceiver(this.mBluetoothHeadsetStateBroadcastReceiver);
    }

    public void onScanDevice(DeviceInfo deviceInfo) {
        ScanListener scanListener = this.mScanListener;
        if (scanListener != null) {
            scanListener.onScan(deviceInfo);
        }
    }

    public void setAbc(int i3) {
        this.abc = i3;
    }

    public void setIsConnecting(boolean z4) {
        this.mIsConnecting = z4;
    }

    public void startScan(ScanListener scanListener) {
        this.mScanListener = scanListener;
        stopScan();
        BleScanManager.startScan(null, this.mABMateScanCallback);
        this.mIsScanning = true;
        ScanListener scanListener2 = this.mScanListener;
        if (scanListener2 != null) {
            scanListener2.onStartScan();
        }
    }

    public void stopScan() {
        if (this.mIsScanning) {
            BleScanManager.stopScan(this.mABMateScanCallback);
        }
        this.mIsScanning = false;
    }

    public boolean isConnect(String str) {
        if (!isConnect() || TextUtils.isEmpty(str)) {
            return false;
        }
        return str.equals(this.mDeviceInfo.getBleMac()) || str.equals(this.mDeviceInfo.getMac());
    }
}
