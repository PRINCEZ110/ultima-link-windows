package com.yscoco.kanha.manager;

import android.bluetooth.BluetoothDevice;
import android.location.Location;
import android.util.Log;
import com.blankj.utilcode.util.e;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.custom.CustomCmd;
import com.jieli.bluetooth.bean.parameter.CustomParam;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.yscoco.kanha.constant.Constant;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.SpConstant;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.database.AppDatabase;
import com.yscoco.kanha.database.entity.DeviceInfoEntity;
import com.yscoco.kanha.sdk.SDKUtils;
import com.yscoco.kanha.util.LocationUtils;
import com.yscoco.lib.util.BluetoothUtil;
import com.yscoco.lib.util.ByteUtil;
import com.yscoco.lib.util.ContextUtil;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.SpUtil;
import com.yscoco.lib.util.StringUtil;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import z2.c;

/* JADX INFO: loaded from: classes.dex */
public class DeviceManager extends BluetoothManager.IBluetoothEventListener {
    private static final long GET_LOCATION_TIMEOUT = 2000;
    private static final String TAG = "DeviceManager";
    private final BTRcspEventCallback btRcspEventCallback;
    private String currentMac;
    private static final Map<String, DeviceInfo> deviceInfoMap = new HashMap();
    private static final Set<IDeviceEventListener> deviceEventListeners = new HashSet();

    public interface IDeviceEventListener {
        void deviceChange(DeviceInfo deviceInfo);

        void onBlueTurnConnectionChange(DeviceInfo deviceInfo, int i3);

        void onConnectionChange(DeviceInfo deviceInfo, int i3);

        void onCustomDataReceived(byte[] bArr);
    }

    public static final class Singleton {
        private static final DeviceManager instance = new DeviceManager(0);

        private Singleton() {
        }
    }

    public /* synthetic */ DeviceManager(int i3) {
        this();
    }

    private void getDatabaseDeviceInfoList() {
        new Thread(new a0.a(15, this)).start();
    }

    private int getDeviceImageIndex(String str) {
        return SpUtil.getInstance().getInt(SpConstant.getDeviceImageIndexSpKey(str), 0);
    }

    public static DeviceManager getInstance() {
        return Singleton.instance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getDatabaseDeviceInfoList$2() {
        AppDatabase appDatabase = (AppDatabase) m2.a.n(ContextUtil.getAppContext(), AppDatabase.class, Constant.APP_DATABASE_NAME).a();
        List<DeviceInfoEntity> deviceInfoList = appDatabase.deviceInfoDao().getDeviceInfoList();
        appDatabase.close();
        Iterator<DeviceInfoEntity> it = deviceInfoList.iterator();
        while (it.hasNext()) {
            DeviceInfo deviceInfo = new DeviceInfo(it.next());
            Product productById = Product.getProductById(deviceInfo.getProductId());
            if (productById == null) {
                return;
            }
            deviceInfo.setProductName(productById.getProductName());
            deviceInfo.setImageResId(productById.getProductImage());
            deviceInfo.setIconResId(productById.getProductIcon());
            deviceInfo.setDeviceName(deviceInfo.getDeviceName());
            deviceInfo.setConnected(BluetoothUtil.isConnectClassicBT(deviceInfo.getMac()));
            addDevice(deviceInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$removeDevice$1(String str) {
        AppDatabase appDatabase = (AppDatabase) m2.a.n(ContextUtil.getAppContext(), AppDatabase.class, Constant.APP_DATABASE_NAME).a();
        DeviceInfoEntity deviceInfoEntity = new DeviceInfoEntity();
        deviceInfoEntity.setMac(str);
        appDatabase.deviceInfoDao().removeDevice(deviceInfoEntity);
        appDatabase.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$saveDevice$0(DeviceInfo deviceInfo) {
        AppDatabase appDatabase = (AppDatabase) m2.a.n(ContextUtil.getAppContext(), AppDatabase.class, Constant.APP_DATABASE_NAME).a();
        appDatabase.deviceInfoDao().addDevice(new DeviceInfoEntity(deviceInfo));
        appDatabase.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyDataReceived(byte[] bArr) {
        Iterator<IDeviceEventListener> it = deviceEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onCustomDataReceived(bArr);
        }
    }

    private void notifyDeviceChange(DeviceInfo deviceInfo) {
        Iterator<IDeviceEventListener> it = deviceEventListeners.iterator();
        while (it.hasNext()) {
            it.next().deviceChange(deviceInfo);
        }
    }

    private void saveLocationToDevice(String str, Location location) {
        DeviceInfo deviceInfo = getDeviceInfo(str);
        if (deviceInfo != null) {
            deviceInfo.setLocation(String.valueOf(location));
            deviceInfo.setLongitude(String.valueOf(location.getLongitude()));
            deviceInfo.setLatitude(String.valueOf(location.getLatitude()));
            deviceInfo.setLastRecordTime(System.currentTimeMillis());
            getInstance().saveDevice(deviceInfo);
        }
    }

    public void addDevice(DeviceInfo deviceInfo) {
        if (deviceInfo == null || !BluetoothUtil.isBluetoothAddress(deviceInfo.getMac())) {
            return;
        }
        deviceInfoMap.put(deviceInfo.getMac(), deviceInfo);
        if (deviceInfo.isConnected()) {
            getLocation(deviceInfo.getMac());
        }
    }

    public void addDeviceEventListener(IDeviceEventListener iDeviceEventListener) {
        if (iDeviceEventListener == null) {
            return;
        }
        deviceEventListeners.add(iDeviceEventListener);
    }

    public DeviceInfo getCurrentDeviceInfo() {
        return deviceInfoMap.get(this.currentMac);
    }

    public String getCurrentMac() {
        return this.currentMac;
    }

    public Product getCurrentProduct() {
        return getProduct(getCurrentMac());
    }

    public DeviceInfo getDeviceInfo(String str) {
        return deviceInfoMap.get(str);
    }

    public List<DeviceInfo> getDeviceInfoList() {
        return new ArrayList(deviceInfoMap.values());
    }

    public void getLocation(String str) {
        getInstance().getCurrentDeviceInfo();
        if (z2.b.f11136d.b(ContextUtil.getAppContext(), c.f11137a) == 0) {
            LocationUtils.getInstance().startLocation(str);
        }
    }

    public Product getProduct(String str) {
        Product productById;
        DeviceInfo deviceInfo = getDeviceInfo(str);
        if (deviceInfo == null || (productById = Product.getProductById(deviceInfo.getProductId())) == null) {
            return null;
        }
        return productById;
    }

    public void init() {
        BluetoothManager.getInstance().addBluetoothEventListener(this);
        RCSPController.getInstance().addBTRcspEventCallback(this.btRcspEventCallback);
        getDatabaseDeviceInfoList();
    }

    public void notifyBlueTurnConnectionChange(DeviceInfo deviceInfo, int i3) {
        Iterator<IDeviceEventListener> it = deviceEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onBlueTurnConnectionChange(deviceInfo, i3);
        }
    }

    public void notifyConnectionChange(DeviceInfo deviceInfo, int i3) {
        Iterator<IDeviceEventListener> it = deviceEventListeners.iterator();
        while (it.hasNext()) {
            it.next().onConnectionChange(deviceInfo, i3);
        }
    }

    @Override // com.yscoco.kanha.manager.BluetoothManager.IBluetoothEventListener
    public void onA2dpStateChange(final BluetoothDevice bluetoothDevice, int i3) {
        final DeviceInfo deviceInfo = deviceInfoMap.get(bluetoothDevice.getAddress());
        if (deviceInfo == null) {
            return;
        }
        if (i3 == 2) {
            deviceInfo.setConnected(true);
            LogUtil.info(TAG, "connected");
            getInstance().setCurrentMac(deviceInfo.getMac());
            if (deviceInfo.getMac().equals(getCurrentMac())) {
                if (Product.getProductById(deviceInfo.getProductId()) == Product.BOOM_211) {
                    SDKUtils.getInstance().connect(deviceInfo, new SDKUtils.ConnectListener() { // from class: com.yscoco.kanha.manager.DeviceManager.2
                        @Override // com.yscoco.kanha.sdk.SDKUtils.ConnectListener
                        public void onConnectFailed() {
                            deviceInfo.setConnected(false);
                        }

                        @Override // com.yscoco.kanha.sdk.SDKUtils.ConnectListener
                        public void onConnected() {
                            DeviceManager.getInstance().setCurrentMac(bluetoothDevice.getAddress());
                        }
                    });
                } else {
                    BluetoothManager.getInstance().connectRcsp(bluetoothDevice.getAddress());
                }
            }
            getLocation(bluetoothDevice.getAddress());
        } else if (i3 == 0) {
            deviceInfo.setConnected(false);
            getLocation(bluetoothDevice.getAddress());
        }
        notifyConnectionChange(deviceInfo, i3);
    }

    public void onClean() {
        RCSPController rCSPController = RCSPController.getInstance();
        rCSPController.disconnectDevice(rCSPController.getUsingDevice());
        rCSPController.removeBTRcspEventCallback(this.btRcspEventCallback);
    }

    public void removeDevice(String str) {
        deviceInfoMap.remove(str);
        new Thread(new a0.a(14, str)).start();
    }

    public void removeDeviceEventListener(IDeviceEventListener iDeviceEventListener) {
        if (iDeviceEventListener == null) {
            return;
        }
        deviceEventListeners.remove(iDeviceEventListener);
    }

    public void saveDevice(DeviceInfo deviceInfo) {
        if (deviceInfo == null) {
            return;
        }
        new Thread(new a0.a(16, deviceInfo)).start();
    }

    public boolean saveDeviceName(String str, String str2) {
        DeviceInfo deviceInfo = getDeviceInfo(str);
        if (deviceInfo == null || StringUtil.isNullOrEmpty(str2) || str2.length() > 32) {
            return false;
        }
        deviceInfo.setDeviceName(str2);
        saveDevice(deviceInfo);
        return true;
    }

    public void setCurrentMac(String str) {
        if (BluetoothUtil.isBluetoothAddress(str)) {
            this.currentMac = str;
            DeviceInfo currentDeviceInfo = getCurrentDeviceInfo();
            if (currentDeviceInfo != null) {
                notifyDeviceChange(currentDeviceInfo);
            }
        }
    }

    public void stopAdvNotify(String str) {
        RCSPController.getInstance().controlAdvBroadcast(BluetoothUtil.getBluetoothDevice(str), false, new OnRcspActionCallback<Boolean>() { // from class: com.yscoco.kanha.manager.DeviceManager.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                LogUtil.info(DeviceManager.TAG, "stopAdvNotify onError");
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice, Boolean bool) {
                LogUtil.info(DeviceManager.TAG, "stopAdvNotify onSuccess");
            }
        });
    }

    private DeviceManager() {
        this.btRcspEventCallback = new BTRcspEventCallback() { // from class: com.yscoco.kanha.manager.DeviceManager.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
                super.onConnection(bluetoothDevice, i3);
                if (i3 != 1) {
                    return;
                }
                DeviceManager.getInstance().setCurrentMac(bluetoothDevice.getAddress());
                if (((DeviceInfo) DeviceManager.deviceInfoMap.get(bluetoothDevice.getAddress())) != null) {
                    DeviceManager.this.stopAdvNotify(bluetoothDevice.getAddress());
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.BTRcspEventCallback, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
            public void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase.getId() == 255) {
                    CustomCmd customCmd = (CustomCmd) commandBase;
                    CustomParam param = customCmd.getParam();
                    if (param == null) {
                        if (commandBase.getType() == 2) {
                            customCmd.setParam(new CustomParam(new byte[0]));
                            customCmd.setStatus(0);
                            RCSPController.getInstance().sendRcspResponse(bluetoothDevice, customCmd);
                            return;
                        }
                        return;
                    }
                    byte[] data = param.getData();
                    e.e("接收指令" + data);
                    DeviceManager.this.notifyDataReceived(data);
                    ByteUtil.bytesToHexString(data);
                    Log.i(DeviceManager.TAG, "onDeviceCommand: " + ByteUtil.bytesToHexString(data));
                    LogUtil.info(DeviceManager.TAG, "onDeviceCommand: " + ByteUtil.bytesToHexString(data));
                    if (commandBase.getType() == 2) {
                        customCmd.setParam(new CustomParam(new byte[0]));
                        customCmd.setStatus(0);
                        RCSPController.getInstance().sendRcspResponse(bluetoothDevice, customCmd);
                    }
                }
            }
        };
    }
}
