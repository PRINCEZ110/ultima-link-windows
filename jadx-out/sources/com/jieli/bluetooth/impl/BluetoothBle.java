package com.jieli.bluetooth.impl;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.os.ParcelUuid;
import android.os.SystemClock;
import androidx.emoji2.text.l;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.ble.BleCharacteristic;
import com.jieli.bluetooth.bean.ble.BleConnectParam;
import com.jieli.bluetooth.bean.ble.BleDevice;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.constant.GattError;
import com.jieli.bluetooth.impl.callback.OnBtBleListenerHelper;
import com.jieli.bluetooth.interfaces.OnThreadStateListener;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnWriteDataCallback;
import com.jieli.bluetooth.tool.DeviceReconnectManagerModify;
import com.jieli.bluetooth.tool.ble.SendBleDataThread;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import com.jieli.bluetooth.utils.UuidUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothBle extends BluetoothBase implements IBluetoothBle {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f5090l = 2000;
    public static final int m = 12289;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f5091n = 12290;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f5092o = 12291;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f5093p = 12292;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f5094q = 12293;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, BleDevice> f5095a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Queue<BleCharacteristic> f5096b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBluetoothPair f5097c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OnBtBleListenerHelper f5098d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f5099e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile BluetoothDevice f5100g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile ConnectBleParam f5101h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SendBleDataThread f5102i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final OnBtDevicePairListener f5103j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final BluetoothGattCallback f5104k;

    public static class ConnectBleParam {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final BluetoothDevice f5108a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BleConnectParam f5109b;

        public ConnectBleParam(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
            this.f5108a = bluetoothDevice;
            this.f5109b = bleConnectParam;
        }

        public BluetoothDevice getDevice() {
            return this.f5108a;
        }

        public BleConnectParam getParam() {
            return this.f5109b;
        }
    }

    public BluetoothBle(Context context, IBluetoothPair iBluetoothPair, BluetoothOption bluetoothOption) {
        super(context, bluetoothOption);
        this.f5095a = Collections.synchronizedMap(new HashMap());
        this.f5096b = new LinkedList();
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth.impl.BluetoothBle.2
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onAdapterStatus(boolean z4, boolean z6) {
                if (z4) {
                    return;
                }
                BluetoothBle.this.a();
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3) {
                if (BluetoothUtil.deviceEquals(BluetoothBle.this.f5100g, bluetoothDevice)) {
                    String str = BluetoothBle.this.TAG;
                    StringBuilder sbP = n.p(i3, "status : ", ", device : ");
                    sbP.append(BluetoothBle.this.printDeviceInfo(bluetoothDevice));
                    JL_Log.d(str, "onBondStatus", sbP.toString());
                    if (i3 == 12) {
                        BluetoothBle.this.b(bluetoothDevice, 12);
                        return;
                    }
                    if (i3 != 10) {
                        BluetoothBle.this.b(bluetoothDevice, i3);
                        return;
                    }
                    long jAbs = Math.abs(CommonUtil.getCurrentTime() - BluetoothBle.this.f5099e);
                    BluetoothBle.e(BluetoothBle.this);
                    if (jAbs < 5000 && BluetoothBle.this.f <= 3) {
                        SystemClock.sleep(500L);
                        if (BluetoothBle.this.f(bluetoothDevice)) {
                            JL_Log.d(BluetoothBle.this.TAG, "onBondStatus", "restart bond device. failedCount : " + BluetoothBle.this.f);
                            return;
                        }
                    }
                    BluetoothBle.this.b(bluetoothDevice, 10);
                    BluetoothBle.this.g(bluetoothDevice);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                if (BluetoothUtil.deviceEquals(BluetoothBle.this.f5100g, bluetoothDevice)) {
                    BluetoothBle.this.b(bluetoothDevice, 10);
                }
            }
        };
        this.f5103j = onBtDevicePairListener;
        this.f5104k = new BluetoothGattCallback() { // from class: com.jieli.bluetooth.impl.BluetoothBle.3
            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicChanged(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic) {
                super.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
                if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothGattService service = bluetoothGattCharacteristic.getService();
                if (device == null || service == null) {
                    return;
                }
                UUID uuid = service.getUuid();
                UUID uuid2 = bluetoothGattCharacteristic.getUuid();
                byte[] value = bluetoothGattCharacteristic.getValue();
                JL_Log.i(BluetoothBle.this.TAG, "onCharacteristicChanged", CommonUtil.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", device, UuidUtil.read16BitUUID(uuid), UuidUtil.read16BitUUID(uuid2), CHexConver.byte2HexStr(value)));
                BluetoothBle.this.f5098d.onCharacteristicChanged(bluetoothGatt, bluetoothGattCharacteristic);
                BluetoothBle.this.f5098d.onBleDataNotify(device, uuid, uuid2, value);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicRead(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
                super.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i3);
                if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothGattService service = bluetoothGattCharacteristic.getService();
                if (device == null || service == null) {
                    return;
                }
                JL_Log.i(BluetoothBle.this.TAG, "onCharacteristicRead", CommonUtil.formatString("<<< device = %s, service = %s, characteristic = %s,\n data = [%s].", device, UuidUtil.read16BitUUID(service.getUuid()), UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getUuid()), CHexConver.byte2HexStr(bluetoothGattCharacteristic.getValue())));
                BluetoothBle.this.f5098d.onCharacteristicRead(bluetoothGatt, bluetoothGattCharacteristic, i3);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onCharacteristicWrite(BluetoothGatt bluetoothGatt, BluetoothGattCharacteristic bluetoothGattCharacteristic, int i3) {
                super.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i3);
                if (bluetoothGatt == null || bluetoothGattCharacteristic == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothGattService service = bluetoothGattCharacteristic.getService();
                if (device == null || service == null) {
                    return;
                }
                BluetoothBle.this.f5098d.onCharacteristicWrite(bluetoothGatt, bluetoothGattCharacteristic, i3);
                UUID uuid = service.getUuid();
                UUID uuid2 = bluetoothGattCharacteristic.getUuid();
                byte[] value = bluetoothGattCharacteristic.getValue();
                JL_Log.i(BluetoothBle.this.TAG, "onCharacteristicWrite", CommonUtil.formatString(">>> device = %s, service = %s, characteristic = %s, status = %d,\n data : [%s].", device, UuidUtil.read16BitUUID(uuid), UuidUtil.read16BitUUID(uuid2), Integer.valueOf(i3), CHexConver.byte2HexStr(value)));
                BluetoothBle.this.a(device, uuid, uuid2, i3, value);
                BluetoothBle.this.f5098d.onBleWriteStatus(device, uuid, uuid2, value, i3);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onConnectionStateChange(BluetoothGatt bluetoothGatt, int i3, int i6) {
                BluetoothDevice device;
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) {
                    return;
                }
                BluetoothBle.this.f5098d.onConnectionStateChange(bluetoothGatt, i3, i6);
                BluetoothBle bluetoothBle = BluetoothBle.this;
                JL_Log.i(bluetoothBle.TAG, "onConnectionStateChange", CommonUtil.formatString("device : %s, status : %d, newState : %d.", bluetoothBle.printDeviceInfo(device), Integer.valueOf(i3), Integer.valueOf(i6)));
                BluetoothBle.this.a(bluetoothGatt, device, i3, i6);
            }

            public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8) {
                BluetoothDevice device;
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) {
                    return;
                }
                BluetoothBle bluetoothBle = BluetoothBle.this;
                JL_Log.w(bluetoothBle.TAG, "onConnectionUpdated", CommonUtil.formatString("device : %s, interval : %d, latency : %d, timeout : %d, status : %d.", bluetoothBle.printDeviceInfo(device), Integer.valueOf(i3), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8)));
                BluetoothBle.this.f5098d.onConnectionUpdatedCallback(bluetoothGatt, i3, i6, i7, i8);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onDescriptorWrite(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3) {
                super.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i3);
                if (bluetoothGatt == null || bluetoothGattDescriptor == null) {
                    return;
                }
                BluetoothDevice device = bluetoothGatt.getDevice();
                BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
                if (device == null || characteristic == null) {
                    return;
                }
                BluetoothBle.this.f5098d.onDescriptorWrite(bluetoothGatt, bluetoothGattDescriptor, i3);
                UUID uuid = characteristic.getUuid();
                BluetoothGattService service = characteristic.getService();
                UUID uuid2 = service != null ? service.getUuid() : null;
                JL_Log.d(BluetoothBle.this.TAG, "onDescriptorWrite", CommonUtil.formatString("device : %s, serviceUUID : %s, characteristicUuid : %s, status : %d.", device, UuidUtil.read16BitUUID(uuid2), UuidUtil.read16BitUUID(uuid), Integer.valueOf(i3)));
                BluetoothBle.this.a(device, uuid2, uuid, i3 == 0);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onMtuChanged(BluetoothGatt bluetoothGatt, int i3, int i6) {
                BluetoothDevice device;
                super.onMtuChanged(bluetoothGatt, i3, i6);
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) {
                    return;
                }
                BluetoothBle.this.f5098d.onMtuChanged(bluetoothGatt, i3, i6);
                int i7 = i3 - 3;
                JL_Log.i(BluetoothBle.this.TAG, "onMtuChanged", "device : " + BluetoothBle.this.printDeviceInfo(device) + ", real mtu = " + i7 + ", status = " + i6);
                BluetoothBle.this.a(device, i7, i6);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onPhyRead(BluetoothGatt bluetoothGatt, int i3, int i6, int i7) {
                BluetoothDevice device;
                super.onPhyRead(bluetoothGatt, i3, i6, i7);
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) {
                    return;
                }
                JL_Log.d(BluetoothBle.this.TAG, "onPhyRead", CommonUtil.formatString("device = %s, txPhy = %d, rxPhy = %d, status = %d", device, Integer.valueOf(i3), Integer.valueOf(i6), Integer.valueOf(i7)));
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onPhyUpdate(BluetoothGatt bluetoothGatt, int i3, int i6, int i7) {
                super.onPhyUpdate(bluetoothGatt, i3, i6, i7);
                JL_Log.d(BluetoothBle.this.TAG, "onPhyUpdate", CommonUtil.formatString("device =%s, txPhy = %d, rxPhy = %d, status = %d", bluetoothGatt.getDevice(), Integer.valueOf(i3), Integer.valueOf(i6), Integer.valueOf(i7)));
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onReliableWriteCompleted(BluetoothGatt bluetoothGatt, int i3) {
                BluetoothDevice device;
                super.onReliableWriteCompleted(bluetoothGatt, i3);
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) {
                    return;
                }
                JL_Log.v(BluetoothBle.this.TAG, "onReliableWriteCompleted", "device : " + device);
                BluetoothBle.this.f5098d.onReliableWriteCompleted(bluetoothGatt, i3);
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public void onServicesDiscovered(BluetoothGatt bluetoothGatt, int i3) {
                BluetoothDevice device;
                super.onServicesDiscovered(bluetoothGatt, i3);
                if (bluetoothGatt == null || (device = bluetoothGatt.getDevice()) == null) {
                    return;
                }
                BluetoothBle.this.removeTimeTask(12290);
                BluetoothUtil.printBleGattServices(device, bluetoothGatt, i3);
                BluetoothBle.this.a(bluetoothGatt, i3);
            }
        };
        IBluetoothPair iBluetoothPair2 = (IBluetoothPair) CommonUtil.checkNotNull(iBluetoothPair);
        this.f5097c = iBluetoothPair2;
        this.f5098d = new OnBtBleListenerHelper();
        iBluetoothPair2.addOnBtDevicePairListener(onBtDevicePairListener);
    }

    public static /* synthetic */ int e(BluetoothBle bluetoothBle) {
        int i3 = bluetoothBle.f;
        bluetoothBle.f = i3 + 1;
        return i3;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void addOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.f5098d.addListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public int connectBLEDevice(BluetoothDevice bluetoothDevice) {
        BluetoothOption bluetoothOption = getBluetoothOption();
        return connectBLEDevice(bluetoothDevice, new BleConnectParam().setMandatoryUseBLE(bluetoothOption.isMandatoryUseBLE()).setMtu(bluetoothOption.getMtu()).setReconnect(bluetoothOption.isReconnect()).setAutoConnectBle(bluetoothOption.isAutoConnectBle()).setMandatoryUseBLE(bluetoothOption.isMandatoryUseBLE()).setUseBleBondWay(bluetoothOption.isUseBleBondWay()).setReconnectDelay(bluetoothOption.getReconnectDelay()).setTransport(2).setPreferredPhy(1).setCommunicationUUID(bluetoothOption.getBleServiceUUID(), bluetoothOption.getBleWriteUUID(), bluetoothOption.getBleNotificationUUID()));
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public void destroy() {
        super.destroy();
        this.f5098d.release();
        a();
        this.f5097c.removeOnBtDevicePairListener(this.f5103j);
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("disconnectBLEDevice", false, bluetoothDevice)) {
            return false;
        }
        JL_Log.d(this.TAG, "disconnectBLEDevice", "device : " + BluetoothUtil.printBtDeviceInfo(bluetoothDevice));
        try {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (!BluetoothUtil.deviceEquals(getConnectingBleDevice(), bluetoothDevice)) {
                if (deviceGatt == null) {
                    return false;
                }
                if (BluetoothUtil.isBluetoothEnable()) {
                    JL_Log.d(this.TAG, "disconnectBLEDevice", "ble disconnect");
                    startTimeoutTask(12292, bluetoothDevice, 6000L);
                    deviceGatt.disconnect();
                } else {
                    JL_Log.d(this.TAG, "disconnectBLEDevice", "bluetooth is off, callback disconnected.");
                    a(bluetoothDevice, 0);
                }
                return true;
            }
            JL_Log.i(this.TAG, "disconnectBLEDevice", "Stop connecting deice. gatt = " + deviceGatt);
            if (deviceGatt != null && BluetoothUtil.isBluetoothEnable()) {
                deviceGatt.disconnect();
                a(deviceGatt);
            }
            a(bluetoothDevice, 0);
            return true;
        } catch (Exception e7) {
            e7.printStackTrace();
            return false;
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean enableBLEDeviceNotification(BluetoothGatt bluetoothGatt, BleCharacteristic bleCharacteristic) {
        BluetoothBle bluetoothBle;
        BluetoothGatt bluetoothGatt2;
        boolean zA = false;
        if (checkBtEnvIsInvalid("enableBLEDeviceNotification")) {
            return false;
        }
        if (bleCharacteristic == null) {
            JL_Log.w(this.TAG, "enableBLEDeviceNotification", "BleCharacteristic is null.");
            return false;
        }
        if (bluetoothGatt == null) {
            JL_Log.w(this.TAG, "enableBLEDeviceNotification", "BluetoothGatt is null.");
            return false;
        }
        BluetoothGattService service = bluetoothGatt.getService(bleCharacteristic.getServiceUUID());
        if (service == null) {
            JL_Log.w(this.TAG, "enableBLEDeviceNotification", "GattService is null.");
            return false;
        }
        BluetoothGattCharacteristic characteristic = service.getCharacteristic(bleCharacteristic.getCharacteristicUUID());
        if (characteristic == null) {
            JL_Log.w(this.TAG, "enableBLEDeviceNotification", "GattCharacteristic is null.");
            return false;
        }
        boolean characteristicNotification = bluetoothGatt.setCharacteristicNotification(characteristic, true);
        if (characteristicNotification) {
            List<BluetoothGattDescriptor> descriptors = characteristic.getDescriptors();
            if (descriptors != null) {
                for (BluetoothGattDescriptor bluetoothGattDescriptor : descriptors) {
                    if (bluetoothGattDescriptor == null || !BluetoothConstant.UUID_CLIENT_CHARACTERISTIC_CONFIG.equals(bluetoothGattDescriptor.getUuid())) {
                        bluetoothGatt2 = bluetoothGatt;
                    } else {
                        bluetoothGatt2 = bluetoothGatt;
                        zA = a(bluetoothGatt2, bluetoothGattDescriptor, bleCharacteristic.getRequiredProperty(), 0, false);
                        if (!zA) {
                            JL_Log.d(this.TAG, "enableBLEDeviceNotification", "tryToWriteDescriptor : failed.");
                        }
                    }
                    bluetoothGatt = bluetoothGatt2;
                }
            }
            bluetoothBle = this;
        } else {
            bluetoothBle = this;
            JL_Log.d(bluetoothBle.TAG, "enableBLEDeviceNotification", "setCharacteristicNotification is failed.");
            zA = characteristicNotification;
        }
        n.v("result : ", zA, bluetoothBle.TAG, "enableBLEDeviceNotification");
        return zA;
    }

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    public final void g(BluetoothDevice bluetoothDevice) {
        if (disconnectBLEDevice(bluetoothDevice)) {
            return;
        }
        a(bluetoothDevice, 2);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceC = c(bluetoothDevice);
        if (bleDeviceC == null) {
            return 0;
        }
        return bleDeviceC.getBleMtu();
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public BluetoothDevice getConnectedBleDevice() {
        for (BleDevice bleDevice : this.f5095a.values()) {
            if (bleDevice.isConnected() && bleDevice.isUsing()) {
                return bleDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public List<BluetoothDevice> getConnectedBleDevices() {
        ArrayList arrayList = new ArrayList();
        for (BleDevice bleDevice : this.f5095a.values()) {
            if (bleDevice.getConnection() == 1) {
                arrayList.add(bleDevice.getDevice());
            }
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public BluetoothDevice getConnectingBleDevice() {
        for (BleDevice bleDevice : this.f5095a.values()) {
            if (bleDevice.getConnection() == 3) {
                return bleDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceC = c(bluetoothDevice);
        if (bleDeviceC == null) {
            return null;
        }
        return bleDeviceC.getBluetoothGatt();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.BLE_FUNCTION;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public boolean handleTaskMessage(Message message) {
        BluetoothDevice bluetoothDevice;
        BleDevice bleDeviceC;
        BluetoothGatt bluetoothGatt;
        BluetoothDevice bluetoothDevice2;
        BluetoothGatt deviceGatt;
        boolean z4 = false;
        switch (message.what) {
            case 12289:
                Object obj = message.obj;
                if (!(obj instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice3 = (BluetoothDevice) obj;
                JL_Log.d(this.TAG, "MSG_CONNECT_BLE_TIMEOUT", "device : " + printDeviceInfo(bluetoothDevice3));
                g(bluetoothDevice3);
                break;
                break;
            case 12290:
                Object obj2 = message.obj;
                if (!(obj2 instanceof BluetoothDevice) || (bleDeviceC = c((bluetoothDevice = (BluetoothDevice) obj2))) == null || (bluetoothGatt = bleDeviceC.getBluetoothGatt()) == null) {
                    return false;
                }
                JL_Log.d(this.TAG, "MSG_DISCOVERY_SERVICE_TIMEOUT", "device : " + printDeviceInfo(bluetoothDevice));
                List<BluetoothGattService> services = bluetoothGatt.getServices();
                if (services == null || services.isEmpty()) {
                    z4 = true;
                } else {
                    a(bluetoothGatt, 0);
                }
                if (z4) {
                    JL_Log.d(this.TAG, "DISCOVER_SERVICES_TIMEOUT", "Ready to disconnect device.");
                    if (!bleDeviceC.isOverReconnectLimit()) {
                        c(bluetoothDevice, bleDeviceC.getParam());
                    } else {
                        g(bluetoothDevice);
                    }
                }
                break;
            case 12291:
                Object obj3 = message.obj;
                if (!(obj3 instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice4 = (BluetoothDevice) obj3;
                JL_Log.d(this.TAG, "MSG_ADJUST_BLE_MTU_TIMEOUT", "device: " + printDeviceInfo(bluetoothDevice4));
                a(bluetoothDevice4, 20, 0);
                break;
                break;
            case 12292:
                Object obj4 = message.obj;
                if (!(obj4 instanceof BluetoothDevice) || (deviceGatt = getDeviceGatt((bluetoothDevice2 = (BluetoothDevice) obj4))) == null) {
                    return false;
                }
                JL_Log.d(this.TAG, "MSG_DISCONNECT_BLE_TIMEOUT", "device: " + printDeviceInfo(bluetoothDevice2));
                a(deviceGatt);
                a(bluetoothDevice2, 0);
                break;
                break;
            case 12293:
                Object obj5 = message.obj;
                if (!(obj5 instanceof ConnectBleParam)) {
                    return false;
                }
                ConnectBleParam connectBleParam = (ConnectBleParam) obj5;
                BluetoothDevice device = connectBleParam.getDevice();
                BleConnectParam param = connectBleParam.getParam();
                JL_Log.d(this.TAG, "MSG_RECONNECT_BLE", "device: " + printDeviceInfo(device) + ", " + param);
                if ((param == null ? connectBLEDevice(device) : connectBLEDevice(device, param)) != 0) {
                    a(device, 0);
                }
                break;
                break;
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isBleConnecting() {
        return getConnectingBleDevice() != null;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceC = c(bluetoothDevice);
        return (bleDeviceC == null || bleDeviceC.isConnectGattOverBrEdr() || !bleDeviceC.isConnected()) ? false : true;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isConnectedGattDevice(BluetoothDevice bluetoothDevice) {
        return isConnectedBleDevice(bluetoothDevice) || isConnectedGattOverBrEdrDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isConnectedGattOverBrEdrDevice(BluetoothDevice bluetoothDevice) {
        BleDevice bleDeviceC = c(bluetoothDevice);
        return bleDeviceC != null && bleDeviceC.isConnectGattOverBrEdr() && bleDeviceC.isConnected();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void removeOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.f5098d.removeListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public boolean requestBleMtu(BluetoothDevice bluetoothDevice, int i3) {
        if (checkBtEnvIsInvalid("requestBleMtu", bluetoothDevice)) {
            return false;
        }
        BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
        if (deviceGatt == null) {
            JL_Log.w(this.TAG, "requestBleMtu", "BluetoothGatt is null.");
            return false;
        }
        JL_Log.d(this.TAG, "requestBleMtu", CommonUtil.formatString("Start requesting MTU[%d].", Integer.valueOf(i3 + 3)));
        if (!isConnectedGattOverBrEdrDevice(bluetoothDevice)) {
            return runInMainThread(new d(this, bluetoothDevice, deviceGatt, i3));
        }
        JL_Log.d(this.TAG, "requestBleMtu", "isConnectedGattOverBrEdrDevice");
        a(bluetoothDevice, i3, 0);
        return true;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public /* bridge */ /* synthetic */ void setBluetoothOption(BluetoothOption bluetoothOption) {
        super.setBluetoothOption(bluetoothOption);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void setConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice connectedBleDevice = getConnectedBleDevice();
        if (bluetoothDevice == null || BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice)) {
            return;
        }
        BleDevice bleDeviceC = c(connectedBleDevice);
        if (bleDeviceC != null) {
            bleDeviceC.setUsing(false);
        }
        BleDevice bleDeviceC2 = c(bluetoothDevice);
        if (bleDeviceC2 != null) {
            bleDeviceC2.setUsing(true);
            this.f5098d.onSwitchBleDevice(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        a(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    @SuppressLint({"MissingPermission"})
    public synchronized boolean writeDataByBleSync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        if (bluetoothDevice != null && uuid != null && uuid2 != null && bArr != null) {
            if (bArr.length != 0) {
                BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
                if (deviceGatt == null) {
                    JL_Log.i(this.TAG, "writeDataByBleSync", "Bluetooth gatt is close.");
                    return false;
                }
                BluetoothGattService service = deviceGatt.getService(uuid);
                if (service == null) {
                    JL_Log.i(this.TAG, "writeDataByBleSync", "Unable to find service");
                    return false;
                }
                BluetoothGattCharacteristic characteristic = service.getCharacteristic(uuid2);
                if (characteristic == null) {
                    JL_Log.i(this.TAG, "writeDataByBleSync", "Characteristic value not found.");
                    return false;
                }
                if ((characteristic.getProperties() & 12) == 0) {
                    JL_Log.i(this.TAG, "writeDataByBleSync", "No available feature values.");
                    return false;
                }
                try {
                    characteristic.setValue(bArr);
                    return deviceGatt.writeCharacteristic(characteristic);
                } catch (Exception e7) {
                    e7.printStackTrace();
                    JL_Log.w(this.TAG, "writeDataByBleSync", "IO Exception : " + e7);
                    return false;
                }
            }
        }
        JL_Log.i(this.TAG, "writeDataByBleSync", "Invalid Parameter.");
        return false;
    }

    public final void c() {
        SendBleDataThread sendBleDataThread = this.f5102i;
        if (sendBleDataThread != null) {
            sendBleDataThread.stopThread();
        }
    }

    public final boolean d(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || this.f5101h == null) {
            return false;
        }
        return BluetoothUtil.deviceEquals(bluetoothDevice, this.f5101h.getDevice());
    }

    @SuppressLint({"MissingPermission"})
    public final void e(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        BleDevice bleDeviceRemove = this.f5095a.remove(bluetoothDevice.getAddress());
        if (bleDeviceRemove != null) {
            BluetoothGatt bluetoothGatt = bleDeviceRemove.getBluetoothGatt();
            if (bluetoothGatt != null) {
                a(bluetoothGatt);
            }
            bleDeviceRemove.setBluetoothGatt(null).setBleMtu(20).setConnection(0).setReconnectCount(0);
        }
        this.f5096b.clear();
    }

    public final boolean f(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        boolean zIsPaired = this.f5097c.isPaired(bluetoothDevice);
        n.v("isPaired : ", zIsPaired, this.TAG, "startBleBond");
        if (zIsPaired) {
            b(bluetoothDevice, 12);
            return true;
        }
        boolean zTryToPair = this.f5097c.tryToPair(bluetoothDevice);
        n.v("isStartBond : ", zTryToPair, this.TAG, "startBleBond");
        if (!zTryToPair) {
            b(bluetoothDevice, 10);
            return zTryToPair;
        }
        this.f = 0;
        this.f5099e = CommonUtil.getCurrentTime();
        this.f5100g = bluetoothDevice;
        return zTryToPair;
    }

    public final void b() {
        if (this.f5102i == null) {
            SendBleDataThread sendBleDataThread = new SendBleDataThread(this, new OnThreadStateListener() { // from class: com.jieli.bluetooth.impl.BluetoothBle.1
                @Override // com.jieli.bluetooth.interfaces.OnThreadStateListener
                public void onEnd(long j2, String str) {
                    BluetoothBle.this.f5102i = null;
                }

                @Override // com.jieli.bluetooth.interfaces.OnThreadStateListener
                public void onStart(long j2, String str) {
                }
            });
            this.f5102i = sendBleDataThread;
            sendBleDataThread.start();
        }
    }

    public final void c(BluetoothDevice bluetoothDevice, int i3) {
        this.f5098d.onBleConnection(bluetoothDevice, i3);
    }

    public final BleDevice c(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f5095a.get(bluetoothDevice.getAddress());
    }

    @SuppressLint({"MissingPermission"})
    public final BluetoothGatt b(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        BluetoothGatt bluetoothGattConnectGatt;
        int transport = bleConnectParam.getTransport();
        int preferredPhy = bleConnectParam.getPreferredPhy();
        boolean zIsAutoConnectBle = bleConnectParam.isAutoConnectBle();
        JL_Log.d(this.TAG, "connectBluetoothGatt", "device : " + bluetoothDevice + ", " + bleConnectParam);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 > 26) {
            bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.mContext, zIsAutoConnectBle, this.f5104k, transport, preferredPhy, this.mHandler);
        } else if (i3 == 26) {
            bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.mContext, zIsAutoConnectBle, this.f5104k, transport, preferredPhy);
        } else {
            bluetoothGattConnectGatt = bluetoothDevice.connectGatt(this.mContext, zIsAutoConnectBle, this.f5104k, transport);
        }
        if (bluetoothGattConnectGatt == null) {
            JL_Log.i(this.TAG, "connectBluetoothGatt", "Failed to connect ble.");
            return null;
        }
        if (!this.mBluetoothOption.isAutoConnectBle() || bluetoothGattConnectGatt.connect()) {
            return bluetoothGattConnectGatt;
        }
        JL_Log.i(this.TAG, "connectBluetoothGatt", "Automatic connection failed.");
        return null;
    }

    public final void c(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        JL_Log.d(this.TAG, "tryToReconnectBleDevice", CommonUtil.formatString("Prepare to reconnect the device[%s].", printDeviceInfo(bluetoothDevice)));
        b(new ConnectBleParam(bluetoothDevice, bleConnectParam));
        g(bluetoothDevice);
    }

    public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i3) {
        startTimeoutTask(12291, bluetoothDevice, 6000L);
        boolean zRequestMtu = bluetoothGatt.requestMtu(i3 + 3);
        JL_Log.d(this.TAG, "requestBleMtu", CommonUtil.formatString("Request MTU operation result: %s", Boolean.valueOf(zRequestMtu)));
        if (zRequestMtu) {
            return;
        }
        removeTimeTask(12291);
        a(bluetoothDevice, 20, 0);
    }

    public final void a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        OnWriteDataCallback onWriteDataCallback2;
        boolean zAddSendTask;
        SendBleDataThread sendBleDataThread = this.f5102i;
        if (sendBleDataThread != null) {
            zAddSendTask = sendBleDataThread.addSendTask(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
            onWriteDataCallback2 = onWriteDataCallback;
        } else {
            onWriteDataCallback2 = onWriteDataCallback;
            zAddSendTask = false;
        }
        if (zAddSendTask) {
            return;
        }
        onWriteDataCallback2.onBleResult(bluetoothDevice, uuid, uuid2, false, bArr);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public int connectBLEDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        BluetoothDevice connectedBleDevice;
        if (checkBtEnvIsInvalid("connectBLEDevice", bluetoothDevice)) {
            return 4113;
        }
        JL_Log.d(this.TAG, "connectBLEDevice", "device : " + printDeviceInfo(bluetoothDevice) + ", " + bleConnectParam);
        if (isConnectedGattDevice(bluetoothDevice)) {
            JL_Log.i(this.TAG, "connectBLEDevice", "Device is connected.");
            c(bluetoothDevice, 1);
            return 0;
        }
        BluetoothDevice connectingBleDevice = getConnectingBleDevice();
        if (connectingBleDevice != null) {
            JL_Log.w(this.TAG, "connectBLEDevice", CommonUtil.formatString("Connecting BLE[%s].", printDeviceInfo(connectingBleDevice)));
            return ErrorCode.SUB_ERR_BLE_CONNECTING;
        }
        if (!this.mBluetoothOption.isUseMultiDevice() && (connectedBleDevice = getConnectedBleDevice()) != null && !BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice)) {
            disconnectBLEDevice(connectedBleDevice);
            SystemClock.sleep(300L);
        }
        BleDevice bleDeviceA = a(bluetoothDevice, bleConnectParam);
        long currentTime = CommonUtil.getCurrentTime();
        bleDeviceA.setConnectTime(currentTime);
        startTimeoutTask(12289, bluetoothDevice, bleConnectParam.getTimeout());
        a(bluetoothDevice, 3);
        BluetoothGatt bluetoothGattB = b(bluetoothDevice, bleConnectParam);
        if (bluetoothGattB == null) {
            a(bluetoothDevice, 2);
            return 8193;
        }
        bleDeviceA.setBluetoothGatt(bluetoothGattB);
        JL_Log.d(this.TAG, "connectBluetoothGatt", "start connect ble. startTime : " + currentTime);
        return 0;
    }

    public final void b(ConnectBleParam connectBleParam) {
        this.f5101h = connectBleParam;
    }

    public final void a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, int i3, byte[] bArr) {
        if (this.f5102i != null) {
            SendBleDataThread.BleSendTask bleSendTask = new SendBleDataThread.BleSendTask(bluetoothDevice, uuid, uuid2, bArr, null);
            bleSendTask.setStatus(i3);
            this.f5102i.wakeupSendThread(bleSendTask);
        }
    }

    public final void b(BluetoothDevice bluetoothDevice) {
        if (this.f5096b.isEmpty()) {
            JL_Log.d(this.TAG, "enableBleCharacteristic", "characteristicsTaskQueue is empty.");
            a(bluetoothDevice);
            return;
        }
        BleCharacteristic bleCharacteristicPeek = this.f5096b.peek();
        JL_Log.d(this.TAG, "onBleNotificationStatus", "enable next task. " + bleCharacteristicPeek);
        runInMainThread(new l(this, bluetoothDevice, bleCharacteristicPeek, 1));
    }

    public final void a(ConnectBleParam connectBleParam) {
        this.mHandler.removeMessages(12293);
        b(connectBleParam);
        Handler handler = this.mHandler;
        handler.sendMessageDelayed(handler.obtainMessage(12293, connectBleParam), DeviceReconnectManagerModify.f5836l);
    }

    public final void b(BluetoothDevice bluetoothDevice, int i3) {
        if (i3 != 11 && BluetoothUtil.deviceEquals(bluetoothDevice, this.f5100g)) {
            this.f = 0;
            this.f5099e = 0L;
            this.f5100g = null;
        }
        this.f5098d.onBleBond(bluetoothDevice, i3);
    }

    @SuppressLint({"MissingPermission"})
    public final boolean a(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor) {
        if (bluetoothGatt == null || bluetoothGattDescriptor == null || checkBtEnvIsInvalid("writeDescriptorWorkaround")) {
            return false;
        }
        BluetoothGattCharacteristic characteristic = bluetoothGattDescriptor.getCharacteristic();
        int writeType = characteristic.getWriteType();
        characteristic.setWriteType(2);
        boolean zWriteDescriptor = bluetoothGatt.writeDescriptor(bluetoothGattDescriptor);
        characteristic.setWriteType(writeType);
        return zWriteDescriptor;
    }

    @SuppressLint({"MissingPermission"})
    public final boolean a(BluetoothGatt bluetoothGatt, BluetoothGattDescriptor bluetoothGattDescriptor, int i3, int i6, boolean z4) {
        byte[] bArr;
        if (checkBtEnvIsInvalid("tryToWriteDescriptor")) {
            return false;
        }
        if (!z4) {
            if (i3 == 32) {
                bArr = BluetoothGattDescriptor.ENABLE_INDICATION_VALUE;
            } else {
                bArr = BluetoothGattDescriptor.ENABLE_NOTIFICATION_VALUE;
            }
            z4 = bluetoothGattDescriptor.setValue(bArr);
        }
        if (z4) {
            z4 = a(bluetoothGatt, bluetoothGattDescriptor);
            n.v("writeDescriptorWorkaround : ", z4, this.TAG, "tryToWriteDescriptor");
            if (!z4) {
                int i7 = i6 + 1;
                if (i7 >= 3) {
                    JL_Log.d(this.TAG, "tryToWriteDescriptor", "Exceeded the number of failed retries.");
                    return false;
                }
                JL_Log.d(this.TAG, "tryToWriteDescriptor", "retryCount : " + i7);
                SystemClock.sleep(100L);
                a(bluetoothGatt, bluetoothGattDescriptor, i3, i7, true);
            }
        }
        return z4;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x0064  */
    /* JADX WARN: Code duplicated, block: B:27:0x006b  */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:30:0x007c  */
    /* JADX WARN: Code duplicated, block: B:32:0x0082  */
    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        List<BluetoothDevice> connectedBleDevices;
        BleDevice bleDeviceC = c(bluetoothDevice);
        if (bleDeviceC == null) {
            return;
        }
        int connection = bleDeviceC.getConnection();
        JL_Log.d(this.TAG, "notifyBleConnectStatus", CommonUtil.formatString("previousState : %s, status : %s,\n%s", BluetoothUtil.printConnectionState(connection), BluetoothUtil.printConnectionState(i3), bleDeviceC));
        if (connection == i3) {
            return;
        }
        if (i3 != 3) {
            if (BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingBleDevice())) {
                removeTimeTask(12289);
            }
            bleDeviceC.setConnectTime(0L);
            if (d(bluetoothDevice)) {
                this.mHandler.removeMessages(12293);
                b((ConnectBleParam) null);
            }
        }
        bleDeviceC.setConnection(i3);
        BluetoothDevice connectedBleDevice = getConnectedBleDevice();
        if (i3 == 0) {
            e(bluetoothDevice);
            connectedBleDevices = getConnectedBleDevices();
            if (connectedBleDevices.isEmpty()) {
                c();
            } else if (BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice)) {
                setConnectedBleDevice(connectedBleDevices.get(connectedBleDevices.size() - 1));
            }
        } else if (i3 == 1) {
            if (connectedBleDevice == null) {
                setConnectedBleDevice(bluetoothDevice);
            }
            b();
        } else if (i3 == 2) {
            e(bluetoothDevice);
            connectedBleDevices = getConnectedBleDevices();
            if (connectedBleDevices.isEmpty()) {
                c();
            } else if (BluetoothUtil.deviceEquals(connectedBleDevice, bluetoothDevice)) {
                setConnectedBleDevice(connectedBleDevices.get(connectedBleDevices.size() - 1));
            }
        } else if (i3 == 4) {
            if (connectedBleDevice == null) {
                setConnectedBleDevice(bluetoothDevice);
            }
            b();
        }
        c(bluetoothDevice, i3);
    }

    public final void a() {
        for (BluetoothDevice bluetoothDevice : getConnectedBleDevices()) {
            BluetoothGatt deviceGatt = getDeviceGatt(bluetoothDevice);
            if (deviceGatt != null) {
                if (BluetoothUtil.isBluetoothEnable()) {
                    a(deviceGatt);
                }
                this.f5098d.onBleConnection(bluetoothDevice, 0);
            }
        }
        this.f5095a.clear();
        c();
    }

    public final void a(BluetoothGatt bluetoothGatt, int i3) {
        BluetoothGattCharacteristic characteristic;
        if (bluetoothGatt == null || bluetoothGatt.getServices() == null || bluetoothGatt.getDevice() == null) {
            return;
        }
        this.f5098d.onServicesDiscovered(bluetoothGatt, i3);
        BluetoothDevice device = bluetoothGatt.getDevice();
        BleDevice bleDeviceC = c(device);
        if (bleDeviceC == null) {
            return;
        }
        bleDeviceC.setBluetoothGatt(bluetoothGatt);
        this.f5096b.clear();
        List<BleCharacteristic> bleNotifictionCharacteristicList = bleDeviceC.getParam().getBleNotifictionCharacteristicList();
        if (bleNotifictionCharacteristicList.isEmpty()) {
            JL_Log.d(this.TAG, "onBleServiceDiscovery", "none character list. notify ble connected ok.");
            a(device);
            return;
        }
        boolean z4 = false;
        for (BluetoothGattService bluetoothGattService : bluetoothGatt.getServices()) {
            for (BleCharacteristic bleCharacteristic : bleNotifictionCharacteristicList) {
                if (UuidUtil.equalUUID(bluetoothGattService.getUuid(), bleCharacteristic.getServiceUUID()) && (characteristic = bluetoothGattService.getCharacteristic(bleCharacteristic.getCharacteristicUUID())) != null && (characteristic.getProperties() & bleCharacteristic.getRequiredProperty()) != 0) {
                    if (bleCharacteristic.hasProperty(16) || bleCharacteristic.hasProperty(32)) {
                        this.f5096b.add(bleCharacteristic);
                    }
                    z4 = true;
                }
            }
        }
        n.v("bServiceFound : ", z4, this.TAG, "onBleServiceDiscovery");
        if (!z4) {
            if (bluetoothGatt.getServices().isEmpty()) {
                c(device, bleDeviceC.getParam());
                return;
            } else {
                g(device);
                return;
            }
        }
        b(device);
    }

    public final void a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4) {
        BleCharacteristic bleCharacteristicPeek;
        this.f5098d.onBleNotificationStatus(bluetoothDevice, uuid, uuid2, z4);
        if (!this.f5096b.isEmpty() && (bleCharacteristicPeek = this.f5096b.peek()) != null && bleCharacteristicPeek.getServiceUUID().equals(uuid) && bleCharacteristicPeek.getCharacteristicUUID().equals(uuid2)) {
            this.f5096b.poll();
            if (!z4) {
                JL_Log.i(this.TAG, "onBleNotificationStatus", "Failed to enable characteristic.");
                g(bluetoothDevice);
            } else {
                b(bluetoothDevice);
            }
        }
    }

    public final /* synthetic */ void a(BluetoothDevice bluetoothDevice, BleCharacteristic bleCharacteristic) {
        if (enableBLEDeviceNotification(getDeviceGatt(bluetoothDevice), bleCharacteristic)) {
            return;
        }
        JL_Log.d(this.TAG, "enableBleCharacteristic", "Failed to enable characteristic.");
        g(bluetoothDevice);
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.TAG, "dealWithBleConnected", "device = " + bluetoothDevice);
        if (c(bluetoothDevice) == null) {
            return;
        }
        if (getBluetoothOption().isUseBleBondWay()) {
            f(bluetoothDevice);
        }
        a(bluetoothDevice, 1);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, int i6) {
        removeTimeTask(12291);
        BleDevice bleDeviceC = c(bluetoothDevice);
        if (bleDeviceC != null && i6 == 0) {
            bleDeviceC.setBleMtu(i3);
        }
        this.f5098d.onBleMtuChanged(bluetoothDevice, i3, i6);
    }

    @SuppressLint({"MissingPermission"})
    public final void a(BluetoothGatt bluetoothGatt, BluetoothDevice bluetoothDevice, int i3, int i6) {
        if (checkBtEnvIsInvalid("handleBleConnection", bluetoothDevice)) {
            return;
        }
        BleDevice bleDeviceC = c(bluetoothDevice);
        JL_Log.d(this.TAG, "handleBleConnection", "" + bleDeviceC);
        if (bleDeviceC == null || bluetoothGatt == null) {
            return;
        }
        if (i3 == 0 && i6 == 2) {
            startTimeoutTask(12290, bluetoothDevice, 6000L);
            boolean zDiscoverServices = bluetoothGatt.discoverServices();
            n.v("discoverServices : ", zDiscoverServices, this.TAG, "handleBleConnection");
            if (zDiscoverServices) {
                return;
            }
            removeTimeTask(12290);
            disconnectBLEDevice(bluetoothDevice);
            return;
        }
        boolean z4 = true;
        if (i6 == 1) {
            a(bluetoothDevice, 3);
            return;
        }
        if (i6 == 0) {
            removeTimeTask(12292);
            boolean z6 = this.mHandler.hasMessages(12293) || d(bluetoothDevice);
            if (z6) {
                this.mHandler.removeMessages(12293);
            }
            a(bluetoothGatt);
            bleDeviceC.setBluetoothGatt(null).setBleMtu(20);
            long currentTime = CommonUtil.getCurrentTime();
            long connectTime = bleDeviceC.getConnectTime();
            boolean z7 = connectTime > 0;
            boolean z8 = z7 && currentTime > connectTime + 30000;
            if (i3 != 0) {
                JL_Log.i(this.TAG, "handleBleConnection", "Error :(0x" + Integer.toHexString(i3) + "): " + GattError.parseConnectionError(i3));
            }
            if (!bleDeviceC.isConnected()) {
                if (!z6 && (!bleDeviceC.getParam().isReconnect() || !bleDeviceC.getParam().canRetry() || !z7 || z8 || (i3 != 133 && i3 != 8 && i3 != 22))) {
                    z4 = false;
                }
                JL_Log.d(this.TAG, "handleBleConnection", "mac : " + bluetoothDevice + ", needReconnect : " + z6 + ", canTimeout : " + z7 + ", timeout : " + z8 + ", isAllowReconnect = " + z4);
                if (z4) {
                    JL_Log.d(this.TAG, "handleBleConnection", "retry connect ble.");
                    e(bluetoothDevice);
                    ConnectBleParam connectBleParam = this.f5101h;
                    if (connectBleParam == null) {
                        connectBleParam = new ConnectBleParam(bluetoothDevice, bleDeviceC.getParam());
                    }
                    a(connectBleParam);
                    return;
                }
            }
            JL_Log.d(this.TAG, "handleBleConnection", "callback device is disconnected.");
            a(bluetoothDevice, 0);
        }
    }

    public final BleDevice a(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        if (bluetoothDevice == null || bleConnectParam == null) {
            return null;
        }
        BleDevice bleDeviceC = c(bluetoothDevice);
        if (bleDeviceC != null) {
            return bleDeviceC;
        }
        BleDevice bleDevice = new BleDevice(bluetoothDevice, bleConnectParam);
        this.f5095a.put(bluetoothDevice.getAddress(), bleDevice);
        return bleDevice;
    }

    @SuppressLint({"MissingPermission"})
    public final void a(BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt == null || isBtConnectPermissionDenied()) {
            return;
        }
        BluetoothUtil.refreshBleDeviceCache(this.mContext, bluetoothGatt);
        bluetoothGatt.close();
    }
}
