package com.yscoco.kanha.manager;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothProfile;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.yscoco.kanha.constant.Constant;
import com.yscoco.kanha.data.BleAdvMsg;
import com.yscoco.kanha.util.AnrDebugLog;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.LogUtil;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothManager {
    private static final int DEFAULT_VALUE_BLUETOOTH = 1000;
    private static final long SCAN_PERIOD = 20000;
    private static final String TAG = "BluetoothManager";
    private static final Set<IBluetoothEventListener> bluetoothEventListeners = new HashSet();
    private final BluetoothProfile.ServiceListener a2dpServiceListener;
    private BluetoothA2dp bluetoothA2dp;
    private BluetoothAdapter bluetoothAdapter;
    private BluetoothHeadset bluetoothHeadset;
    private BluetoothLeScanner bluetoothLeScanner;
    private final BluetoothReceiver bluetoothReceiver;
    private final Handler handler;
    private final BluetoothProfile.ServiceListener hfpServiceListener;
    private final ScanCallback leScanCallback;
    private boolean scanning;

    public class BluetoothReceiver extends BroadcastReceiver {
        public /* synthetic */ BluetoothReceiver(BluetoothManager bluetoothManager, int i3) {
            this();
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothManager.this.dealDeviceDiscovery(intent);
            BluetoothManager.this.dealConnectionReceive(intent);
        }

        private BluetoothReceiver() {
        }
    }

    public static abstract class IBluetoothEventListener {
        public void onA2dpStateChange(BluetoothDevice bluetoothDevice, int i3) {
        }

        public void onBleDiscovery(BluetoothDevice bluetoothDevice, BleAdvMsg bleAdvMsg) {
        }

        public void onBondChange(BluetoothDevice bluetoothDevice, int i3) {
        }

        public void onConnectionChange(BluetoothDevice bluetoothDevice, int i3) {
        }

        public void onDiscovery(BluetoothDevice bluetoothDevice) {
        }
    }

    public static final class SingleTon {
        public static final BluetoothManager instance = new BluetoothManager(0);

        private SingleTon() {
        }
    }

    public /* synthetic */ BluetoothManager(int i3) {
        this();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealConnectionReceive(Intent intent) {
        String action = intent.getAction();
        if ("android.bluetooth.adapter.action.STATE_CHANGED".equals(action)) {
            LogUtil.info(TAG, "蓝牙开关状态 ：" + intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 1000));
            return;
        }
        if ("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED".equals(action)) {
            LogUtil.info(TAG, "设备连接状态 ：mac = " + ((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")).getAddress() + " state = " + intent.getIntExtra("android.bluetooth.adapter.extra.CONNECTION_STATE", 1000));
            return;
        }
        if ("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
            int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 1000);
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            LogUtil.info(TAG, "A2dp连接状态 ：mac = " + bluetoothDevice.getAddress() + " state = " + intExtra);
            notifyA2dpStateChange(bluetoothDevice, intExtra);
            return;
        }
        if ("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED".equals(action)) {
            LogUtil.info(TAG, "Hfp连接状态 ：mac = " + ((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")).getAddress() + " state = " + intent.getIntExtra("android.bluetooth.profile.extra.STATE", 1000));
            return;
        }
        if ("android.bluetooth.device.action.ACL_CONNECTED".equals(action)) {
            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            LogUtil.info(TAG, "ACL已连接 ：mac = " + bluetoothDevice2.getAddress());
            notifyConnectionChange(bluetoothDevice2, 2);
            return;
        }
        if ("android.bluetooth.device.action.ACL_DISCONNECTED".equals(action)) {
            BluetoothDevice bluetoothDevice3 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            LogUtil.info(TAG, "ACL已断连 ：mac = " + bluetoothDevice3.getAddress());
            notifyConnectionChange(bluetoothDevice3, 0);
            return;
        }
        if ("android.bluetooth.device.action.BOND_STATE_CHANGED".equals(action)) {
            BluetoothDevice bluetoothDevice4 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            int intExtra2 = intent.getIntExtra("android.bluetooth.device.extra.BOND_STATE", 1000);
            LogUtil.info(TAG, "配对状态变化 ：mac = " + bluetoothDevice4.getAddress() + " state = " + intExtra2);
            notifyBondChange(bluetoothDevice4, intExtra2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"MissingPermission"})
    public void dealDeviceDiscovery(Intent intent) {
        if ("android.bluetooth.device.action.FOUND".equals(intent.getAction())) {
            BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
            LogUtil.info(TAG, "DeviceDiscovery name = " + bluetoothDevice.getName() + " mac = " + bluetoothDevice.getAddress());
            notifyDeviceDiscovery(bluetoothDevice);
        }
    }

    public static BluetoothManager getInstance() {
        return SingleTon.instance;
    }

    private void notifyA2dpStateChange(BluetoothDevice bluetoothDevice, int i3) {
        Iterator<IBluetoothEventListener> it = bluetoothEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onA2dpStateChange(bluetoothDevice, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyBleDeviceDiscovery(BluetoothDevice bluetoothDevice, BleAdvMsg bleAdvMsg) {
        Iterator<IBluetoothEventListener> it = bluetoothEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onBleDiscovery(bluetoothDevice, bleAdvMsg);
        }
    }

    private void notifyBondChange(BluetoothDevice bluetoothDevice, int i3) {
        Iterator<IBluetoothEventListener> it = bluetoothEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onBondChange(bluetoothDevice, i3);
        }
    }

    private void notifyConnectionChange(BluetoothDevice bluetoothDevice, int i3) {
        Iterator<IBluetoothEventListener> it = bluetoothEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onConnectionChange(bluetoothDevice, i3);
        }
    }

    private void notifyDeviceDiscovery(BluetoothDevice bluetoothDevice) {
        Iterator<IBluetoothEventListener> it = bluetoothEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onDiscovery(bluetoothDevice);
        }
    }

    public void addBluetoothEventListener(IBluetoothEventListener iBluetoothEventListener) {
        if (iBluetoothEventListener == null) {
            return;
        }
        bluetoothEventListeners.add(iBluetoothEventListener);
    }

    public boolean bondDevice(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        boolean zCreateBond = bluetoothDevice.createBond();
        LogUtil.info(TAG, "tryBondDevice = " + zCreateBond);
        return zCreateBond;
    }

    @SuppressLint({"MissingPermission"})
    public void cancelDiscovery() {
        if (this.bluetoothAdapter.isEnabled()) {
            this.bluetoothAdapter.cancelDiscovery();
        }
    }

    public void connect(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        connectA2dp(this.bluetoothA2dp, bluetoothDevice);
        connectHfp(this.bluetoothHeadset, bluetoothDevice);
    }

    public boolean connectA2dp(BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        try {
            Method declaredMethod = BluetoothA2dp.class.getDeclaredMethod("connect", BluetoothDevice.class);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(bluetoothA2dp, bluetoothDevice)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    public boolean connectHfp(BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        try {
            Method declaredMethod = BluetoothHeadset.class.getDeclaredMethod("connect", BluetoothDevice.class);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod.invoke(bluetoothHeadset, bluetoothDevice)).booleanValue();
        } catch (IllegalAccessException | NoSuchMethodException | InvocationTargetException e7) {
            e7.printStackTrace();
            return false;
        }
    }

    public void connectRcsp(String str) {
        RCSPController.getInstance().connectDevice(BluetoothUtil.getBluetoothDevice(str));
    }

    public void disconnectRcsp(String str) {
        RCSPController.getInstance().disconnectDevice(BluetoothUtil.getBluetoothDevice(str));
    }

    public boolean getA2dpProfileProxy(Context context, BluetoothProfile.ServiceListener serviceListener) {
        return BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, serviceListener, 2);
    }

    @SuppressLint({"MissingPermission"})
    public Set<BluetoothDevice> getBondedDevice() {
        return this.bluetoothAdapter.getBondedDevices();
    }

    public boolean getHfpProfileProxy(Context context, BluetoothProfile.ServiceListener serviceListener) {
        return BluetoothAdapter.getDefaultAdapter().getProfileProxy(context, serviceListener, 1);
    }

    public void init(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.adapter.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
        intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
        intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
        intentFilter.addAction("android.bluetooth.device.action.FOUND");
        context.registerReceiver(this.bluetoothReceiver, intentFilter);
        getA2dpProfileProxy(context, this.a2dpServiceListener);
        getHfpProfileProxy(context, this.hfpServiceListener);
    }

    @SuppressLint({"MissingPermission"})
    public boolean isBond(BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null && bluetoothDevice.getBondState() == 12;
    }

    public void removeBluetoothEventListener(IBluetoothEventListener iBluetoothEventListener) {
        if (iBluetoothEventListener == null) {
            return;
        }
        bluetoothEventListeners.remove(iBluetoothEventListener);
    }

    @SuppressLint({"MissingPermission"})
    public void scanLeDevice() {
        if (this.bluetoothAdapter == null) {
            this.bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        }
        BluetoothAdapter bluetoothAdapter = this.bluetoothAdapter;
        if (bluetoothAdapter == null) {
            return;
        }
        if (this.bluetoothLeScanner == null) {
            this.bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
        }
        if (this.bluetoothLeScanner == null) {
            return;
        }
        if (this.scanning) {
            stopLeScan();
            return;
        }
        LogUtil.info(TAG, "scanLeDevice...");
        this.handler.postDelayed(new a0.a(13, this), 20000L);
        this.scanning = true;
        this.bluetoothLeScanner.startScan(this.leScanCallback);
    }

    @SuppressLint({"MissingPermission"})
    public void startDiscovery() {
        if (this.bluetoothAdapter.isEnabled()) {
            this.bluetoothAdapter.startDiscovery();
        }
    }

    @SuppressLint({"MissingPermission"})
    public void stopLeScan() {
        if (this.bluetoothLeScanner != null) {
            long jStart = AnrDebugLog.start();
            AnrDebugLog.log(TAG, "stopLeScan start");
            this.scanning = false;
            this.bluetoothLeScanner.stopScan(this.leScanCallback);
            AnrDebugLog.logWithDuration(TAG, "stopLeScan end", jStart);
        }
    }

    private BluetoothManager() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        this.bluetoothAdapter = defaultAdapter;
        this.bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner();
        this.bluetoothReceiver = new BluetoothReceiver(this, 0);
        this.handler = new Handler();
        this.a2dpServiceListener = new BluetoothProfile.ServiceListener() { // from class: com.yscoco.kanha.manager.BluetoothManager.1
            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int i3, BluetoothProfile bluetoothProfile) {
                LogUtil.info(BluetoothManager.TAG, "onServiceConnected i = " + i3 + " profile =" + bluetoothProfile);
                BluetoothManager.this.bluetoothA2dp = (BluetoothA2dp) bluetoothProfile;
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int i3) {
                LogUtil.info(BluetoothManager.TAG, "onServiceDisconnected i = " + i3);
                BluetoothManager.this.bluetoothA2dp = null;
            }
        };
        this.hfpServiceListener = new BluetoothProfile.ServiceListener() { // from class: com.yscoco.kanha.manager.BluetoothManager.2
            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int i3, BluetoothProfile bluetoothProfile) {
                LogUtil.info(BluetoothManager.TAG, "onServiceConnected i = " + i3 + " profile =" + bluetoothProfile);
                BluetoothManager.this.bluetoothHeadset = (BluetoothHeadset) bluetoothProfile;
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int i3) {
                LogUtil.info(BluetoothManager.TAG, "onServiceDisconnected i = " + i3);
                BluetoothManager.this.bluetoothHeadset = null;
            }
        };
        this.leScanCallback = new ScanCallback() { // from class: com.yscoco.kanha.manager.BluetoothManager.3
            @Override // android.bluetooth.le.ScanCallback
            public void onBatchScanResults(List<ScanResult> list) {
                super.onBatchScanResults(list);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanFailed(int i3) {
                super.onScanFailed(i3);
                LogUtil.error(BluetoothManager.TAG, "onScanFailed : " + i3);
            }

            @Override // android.bluetooth.le.ScanCallback
            public void onScanResult(int i3, ScanResult scanResult) {
                super.onScanResult(i3, scanResult);
                byte[] manufacturerSpecificData = scanResult.getScanRecord().getManufacturerSpecificData(Constant.COMPANY_ID);
                if (manufacturerSpecificData == null) {
                    return;
                }
                long jStart = AnrDebugLog.start();
                BleAdvMsg bleAdvMsg = new BleAdvMsg(manufacturerSpecificData);
                LogUtil.info(BluetoothManager.TAG, "scan result " + bleAdvMsg);
                BluetoothManager.this.notifyBleDeviceDiscovery(scanResult.getDevice(), bleAdvMsg);
                AnrDebugLog.logWithDuration(BluetoothManager.TAG, "onScanResult notifyBleDeviceDiscovery", jStart);
            }
        };
    }
}
