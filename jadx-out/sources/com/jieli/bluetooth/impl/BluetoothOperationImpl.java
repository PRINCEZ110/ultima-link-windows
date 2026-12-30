package com.jieli.bluetooth.impl;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import android.os.ParcelUuid;
import android.text.TextUtils;
import androidx.appcompat.app.x;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.ble.BleCharacteristic;
import com.jieli.bluetooth.bean.ble.BleConnectParam;
import com.jieli.bluetooth.bean.device.DeviceInfo;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.bean.history.RemoveHistoryDeviceTask;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.interfaces.IActionCallback;
import com.jieli.bluetooth.interfaces.OnReconnectHistoryRecordListener;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp;
import com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnWriteDataCallback;
import com.jieli.bluetooth.tool.DeviceAddrManager;
import com.jieli.bluetooth.tool.DeviceReconnectManagerModify;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.jieli.bluetooth.tool.callback.BluetoothCallbackManager;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothOperationImpl extends BluetoothBase implements IBluetoothOperation {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final int f5139s = 4112;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final int f5140t = 4113;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f5141u = 4114;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBluetoothDiscovery f5142a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IBluetoothPair f5143b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBluetoothBrEdr f5144c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IBluetoothSpp f5145d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final IBluetoothBle f5146e;
    public final DeviceReconnectManagerModify f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final DeviceAddrManager f5147g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final DeviceStatusManager f5148h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final BluetoothCallbackManager f5149i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public volatile BluetoothDevice f5150j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile BluetoothDevice f5151k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public RemoveHistoryDeviceTask f5152l;
    public BluetoothReceiver m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final OnBtDiscoveryListener f5153n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final OnBtDevicePairListener f5154o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final OnBrEdrListener f5155p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final OnBtSppListener f5156q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final OnBtBleListener f5157r;

    public class BluetoothReceiver extends BroadcastReceiver {
        public BluetoothReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action)) {
                return;
            }
            Objects.requireNonNull(action);
            if (action.equals("android.bluetooth.device.action.ACL_CONNECTED")) {
                BluetoothDevice bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                JL_Log.d(BluetoothOperationImpl.this.TAG, "ACTION_ACL_CONNECTED", "device : " + BluetoothOperationImpl.this.printDeviceInfo(bluetoothDevice));
                BluetoothOperationImpl.this.a(bluetoothDevice, 2);
                return;
            }
            if (action.equals("android.bluetooth.device.action.ACL_DISCONNECTED")) {
                BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                JL_Log.d(BluetoothOperationImpl.this.TAG, "ACTION_ACL_DISCONNECTED", "device : " + BluetoothOperationImpl.this.printDeviceInfo(bluetoothDevice2));
                BluetoothOperationImpl.this.a(bluetoothDevice2, 0);
            }
        }
    }

    public BluetoothOperationImpl(Context context, BluetoothOption bluetoothOption) {
        super(context, bluetoothOption);
        OnBtDiscoveryListener onBtDiscoveryListener = new OnBtDiscoveryListener() { // from class: com.jieli.bluetooth.impl.BluetoothOperationImpl.1
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
            public void onDiscoveryDevice(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                BluetoothOperationImpl.this.f5149i.onDiscovery(bluetoothDevice);
                BluetoothOperationImpl.this.f5149i.onDiscovery(bluetoothDevice, bleScanMessage);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
            public void onDiscoveryError(BaseError baseError) {
                BluetoothOperationImpl.this.f5149i.onError(baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
            public void onDiscoveryStatusChange(boolean z4, boolean z6) {
                BluetoothOperationImpl.this.f5149i.onDiscoveryStatus(z4, z6);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDiscoveryListener
            public void onShowProductDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
                BluetoothOperationImpl.this.f5149i.onShowDialog(bluetoothDevice, bleScanMessage);
            }
        };
        this.f5153n = onBtDiscoveryListener;
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth.impl.BluetoothOperationImpl.2
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onAdapterStatus(boolean z4, boolean z6) {
                BluetoothOperationImpl.this.f5149i.onAdapterStatus(z4, z6);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3) {
                BluetoothOperationImpl.this.f5149i.onBondStatus(bluetoothDevice, i3);
                if (bluetoothDevice == null || i3 != 10) {
                    return;
                }
                if (BluetoothOperationImpl.this.d(bluetoothDevice)) {
                    BluetoothOperationImpl bluetoothOperationImpl = BluetoothOperationImpl.this;
                    JL_Log.d(bluetoothOperationImpl.TAG, "onBtDeviceBond", CommonUtil.formatString("device(%s) is Task Device.", bluetoothOperationImpl.printDeviceInfo(bluetoothDevice)));
                    return;
                }
                HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice = BluetoothOperationImpl.this.f5147g.findHistoryBluetoothDevice(bluetoothDevice);
                JL_Log.d(BluetoothOperationImpl.this.TAG, "onBtDeviceBond", "device : " + BluetoothOperationImpl.this.printDeviceInfo(bluetoothDevice) + ", " + historyBluetoothDeviceFindHistoryBluetoothDevice);
                if (historyBluetoothDeviceFindHistoryBluetoothDevice != null) {
                    BluetoothDevice remoteDevice = BluetoothOperationImpl.this.getRemoteDevice(historyBluetoothDeviceFindHistoryBluetoothDevice.getAddress());
                    if (remoteDevice != null && BluetoothOperationImpl.this.isConnectedDevice(remoteDevice)) {
                        BluetoothOperationImpl.this.disconnectBtDevice(remoteDevice);
                    }
                    BluetoothOperationImpl.this.syncHistoryBtDeviceRecord();
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                BluetoothOperationImpl.this.f5149i.onError(baseError);
                if (baseError == null) {
                    return;
                }
                int subCode = baseError.getSubCode();
                if (subCode == 4102 || subCode == 12291) {
                    String message = baseError.getMessage();
                    if (!BluetoothAdapter.checkBluetoothAddress(message) || BluetoothOperationImpl.this.f5152l == null) {
                        return;
                    }
                    BluetoothDevice historyDevice = BluetoothOperationImpl.this.f5152l.getHistoryDevice();
                    BluetoothDevice mappedDevice = BluetoothOperationImpl.this.f5152l.getMappedDevice();
                    if ((historyDevice == null || !message.equals(historyDevice.getAddress())) && (mappedDevice == null || !message.equals(mappedDevice.getAddress()))) {
                        return;
                    }
                    if (subCode == 4102) {
                        HistoryBluetoothDevice historyBluetoothDevice = BluetoothOperationImpl.this.f5152l.getHistoryBluetoothDevice();
                        if (historyBluetoothDevice != null) {
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(historyBluetoothDevice);
                            BluetoothOperationImpl.this.a(arrayList);
                        }
                        JL_Log.i(BluetoothOperationImpl.this.TAG, "onPairError", "Un-Pair Bluetooth Device failed. But the record is still deleted.");
                        IActionCallback<HistoryBluetoothDevice> callback = BluetoothOperationImpl.this.f5152l.getCallback();
                        if (callback != null) {
                            callback.onSuccess(historyBluetoothDevice);
                        }
                        if (!BluetoothOperationImpl.this.isConnectedDevice(historyDevice)) {
                            historyDevice = BluetoothOperationImpl.this.isConnectedDevice(mappedDevice) ? mappedDevice : null;
                        }
                        if (historyDevice != null) {
                            BluetoothOperationImpl.this.disconnectBtDevice(historyDevice);
                        }
                    } else {
                        IActionCallback<HistoryBluetoothDevice> callback2 = BluetoothOperationImpl.this.f5152l.getCallback();
                        if (callback2 != null) {
                            baseError.setMessage("pairing callback timeout.");
                            callback2.onError(baseError);
                        }
                    }
                    BluetoothOperationImpl.this.f5152l = null;
                }
            }
        };
        this.f5154o = onBtDevicePairListener;
        OnBrEdrListener onBrEdrListener = new OnBrEdrListener() { // from class: com.jieli.bluetooth.impl.BluetoothOperationImpl.3
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
            public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
                BluetoothOperationImpl.this.f5149i.onA2dpStatus(bluetoothDevice, i3);
                BluetoothOperationImpl.this.a(bluetoothDevice, 2, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
            public void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i3) {
                HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
                BluetoothOperationImpl.this.f5149i.onBrEdrConnection(bluetoothDevice, i3);
                if (i3 != 2 || !BluetoothOperationImpl.this.getBluetoothOption().isReconnect() || BluetoothUtil.deviceEquals(bluetoothDevice, BluetoothOperationImpl.this.getConnectingDevice()) || BluetoothUtil.deviceEquals(bluetoothDevice, BluetoothOperationImpl.this.f5144c.getConnectingBrEdrDevice()) || (historyBluetoothDeviceFindHistoryBluetoothDevice = BluetoothOperationImpl.this.f5147g.findHistoryBluetoothDevice(bluetoothDevice)) == null) {
                    return;
                }
                BluetoothDevice remoteDevice = BluetoothOperationImpl.this.getRemoteDevice(historyBluetoothDeviceFindHistoryBluetoothDevice.getAddress());
                if (BluetoothOperationImpl.this.isConnectedDevice(remoteDevice)) {
                    BluetoothOperationImpl.this.i(remoteDevice);
                } else {
                    BluetoothOperationImpl.this.startTimeoutTask(4113, remoteDevice, Math.max(BluetoothOperationImpl.this.getBluetoothOption().getReconnectDelay(), 300L));
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
                BluetoothOperationImpl.this.f5149i.onDeviceUuidsDiscovery(bluetoothDevice, parcelUuidArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
            public void onEdrService(boolean z4, int i3, BluetoothProfile bluetoothProfile) {
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener
            public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
                BluetoothOperationImpl.this.f5149i.onHfpStatus(bluetoothDevice, i3);
                BluetoothOperationImpl.this.a(bluetoothDevice, 1, i3);
            }
        };
        this.f5155p = onBrEdrListener;
        OnBtSppListener onBtSppListener = new OnBtSppListener() { // from class: com.jieli.bluetooth.impl.BluetoothOperationImpl.4
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener
            public void onSppConnection(BluetoothDevice bluetoothDevice, int i3) {
                BluetoothOperationImpl.this.f5149i.onSppStatus(bluetoothDevice, i3);
                BluetoothOperationImpl.this.b(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener
            public void onSppDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
                BluetoothOperationImpl.this.f5149i.onSppDataNotification(bluetoothDevice, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener
            public void onSwitchSppDevice(BluetoothDevice bluetoothDevice) {
            }
        };
        this.f5156q = onBtSppListener;
        OnBtBleListener onBtBleListener = new OnBtBleListener() { // from class: com.jieli.bluetooth.impl.BluetoothOperationImpl.5
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onBleBond(BluetoothDevice bluetoothDevice, int i3) {
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onBleConnection(BluetoothDevice bluetoothDevice, int i3) {
                BluetoothOperationImpl.this.f5149i.onBleConnection(bluetoothDevice, i3);
                if (i3 == 1) {
                    BluetoothOperationImpl.this.l(bluetoothDevice);
                } else {
                    BluetoothOperationImpl.this.b(bluetoothDevice, i3);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onBleDataNotify(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
                BluetoothOperationImpl.this.f5149i.onBleDataNotification(bluetoothDevice, uuid, uuid2, bArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onBleMtuChanged(BluetoothDevice bluetoothDevice, int i3, int i6) {
                BluetoothOperationImpl.this.f5149i.onBleDataBlockChanged(bluetoothDevice, i3, i6);
                boolean zHasMessages = BluetoothOperationImpl.this.mHandler.hasMessages(4114);
                n.v("isChangeBleMtu : ", zHasMessages, BluetoothOperationImpl.this.TAG, "onBleMtuChanged");
                if (zHasMessages) {
                    BluetoothOperationImpl.this.removeTimeTask(4114);
                    BluetoothOperationImpl.this.b(bluetoothDevice, 1);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4) {
                BluetoothOperationImpl.this.f5149i.onBleNotificationStatus(bluetoothDevice, uuid, uuid2, z4);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3) {
                BluetoothOperationImpl.this.f5149i.onBleWriteStatus(bluetoothDevice, uuid, uuid2, bArr, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onConnectionUpdatedCallback(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8) {
                BluetoothOperationImpl.this.f5149i.onConnectionUpdated(bluetoothGatt, i3, i6, i7, i8);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtBleListener
            public void onSwitchBleDevice(BluetoothDevice bluetoothDevice) {
            }
        };
        this.f5157r = onBtBleListener;
        this.f5149i = new BluetoothCallbackManager(this.mHandler);
        this.f5147g = DeviceAddrManager.getInstance();
        this.f5148h = DeviceStatusManager.getInstance();
        BluetoothDiscovery bluetoothDiscovery = new BluetoothDiscovery(context, bluetoothOption);
        this.f5142a = bluetoothDiscovery;
        bluetoothDiscovery.addOnBtDiscoveryListener(onBtDiscoveryListener);
        BluetoothPair bluetoothPair = new BluetoothPair(context, bluetoothOption);
        this.f5143b = bluetoothPair;
        bluetoothPair.addOnBtDevicePairListener(onBtDevicePairListener);
        BluetoothBrEdr bluetoothBrEdr = new BluetoothBrEdr(context, bluetoothPair, bluetoothOption);
        this.f5144c = bluetoothBrEdr;
        bluetoothBrEdr.addOnBrEdrListener(onBrEdrListener);
        BluetoothSpp bluetoothSpp = new BluetoothSpp(context, bluetoothPair, bluetoothOption);
        this.f5145d = bluetoothSpp;
        bluetoothSpp.addOnBtSppListener(onBtSppListener);
        BluetoothBle bluetoothBle = new BluetoothBle(context, bluetoothPair, bluetoothOption);
        this.f5146e = bluetoothBle;
        bluetoothBle.addOnBtBleListener(onBtBleListener);
        this.f = new DeviceReconnectManagerModify(context, this);
        c();
    }

    public static /* synthetic */ void a(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4, byte[] bArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public void addOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.f5144c.addOnBrEdrListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void addOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.f5146e.addOnBtBleListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public void addOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.f5143b.addOnBtDevicePairListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public void addOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.f5142a.addOnBtDiscoveryListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public void addOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.f5145d.addOnBtSppListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    @Deprecated
    public void checkBleIsConnected() {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean checkDeviceIsCertify(BluetoothDevice bluetoothDevice) {
        return !getBluetoothOption().isUseDeviceAuth() || this.f5148h.isAuthBtDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public int connectBLEDevice(BluetoothDevice bluetoothDevice) {
        return this.f5146e.connectBLEDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public int connectBrEdrDevice(BluetoothDevice bluetoothDevice) {
        return this.f5144c.connectBrEdrDevice(bluetoothDevice);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0036  */
    /* JADX WARN: Code duplicated, block: B:19:0x003c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0044  */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:23:0x0053  */
    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    @SuppressLint({"MissingPermission"})
    public int connectBtDevice(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("connectBtDevice", bluetoothDevice)) {
            return 4097;
        }
        int priority = getBluetoothOption().getPriority();
        int type = bluetoothDevice.getType();
        if (type == 0) {
            if (f(bluetoothDevice)) {
                JL_Log.d(this.TAG, "connectBtDevice", "connectBLEDevice by configure");
                priority = 0;
            } else if (g(bluetoothDevice)) {
                JL_Log.d(this.TAG, "connectBtDevice", "connectGattOverBrEdrDevice by configure");
                priority = 2;
            } else {
                JL_Log.d(this.TAG, "connectBtDevice", "connectSPPDevice by configure");
                bluetoothDevice = getCacheEdrDevice(bluetoothDevice);
                priority = 1;
            }
        } else if (type == 1) {
            JL_Log.d(this.TAG, "connectBtDevice", "connectSPPDevice by device type");
            priority = 1;
        } else if (type == 2) {
            JL_Log.d(this.TAG, "connectBtDevice", "connectBLEDevice by device type");
            priority = 0;
        } else if (type == 3) {
            if (f(bluetoothDevice)) {
                JL_Log.d(this.TAG, "connectBtDevice", "connectBLEDevice by configure");
                priority = 0;
            } else if (g(bluetoothDevice)) {
                JL_Log.d(this.TAG, "connectBtDevice", "connectGattOverBrEdrDevice by configure");
                priority = 2;
            } else {
                JL_Log.d(this.TAG, "connectBtDevice", "connectSPPDevice by configure");
                bluetoothDevice = getCacheEdrDevice(bluetoothDevice);
                priority = 1;
            }
        }
        return connectBtDevice(bluetoothDevice, priority);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean connectByA2dp(BluetoothDevice bluetoothDevice) {
        return this.f5144c.connectByA2dp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean connectByHfp(BluetoothDevice bluetoothDevice) {
        return this.f5144c.connectByHfp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean connectByProfiles(BluetoothDevice bluetoothDevice) {
        return this.f5144c.connectByProfiles(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public int connectSPPDevice(BluetoothDevice bluetoothDevice) {
        return this.f5145d.connectSPPDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public void destroy() {
        JL_Log.i(this.TAG, "destroy", ">>>");
        if (isScanning()) {
            stopBLEScan();
            stopDeviceScan();
        }
        b();
        k(null);
        this.f5146e.removeOnBtBleListener(this.f5157r);
        this.f5146e.destroy();
        this.f5145d.removeOnBtSppListener(this.f5156q);
        this.f5145d.destroy();
        this.f5144c.removeOnBrEdrListener(this.f5155p);
        this.f5144c.destroy();
        this.f5143b.removeOnBtDevicePairListener(this.f5154o);
        this.f5143b.destroy();
        this.f5142a.removeOnBtDiscoveryListener(this.f5153n);
        this.f5142a.destroy();
        this.f5147g.release();
        this.f.destroy();
        this.f5148h.release();
        this.f5149i.release();
        d();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean deviceHasA2dp(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceHasA2dp(this.mContext, bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean deviceHasHfp(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.deviceHasHfp(this.mContext, bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean disableBluetooth() {
        return BluetoothUtil.disableBluetooth(this.mContext);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean disconnectBLEDevice(BluetoothDevice bluetoothDevice) {
        return this.f5146e.disconnectBLEDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public void disconnectBtDevice(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("disconnectBtDevice", bluetoothDevice)) {
            return;
        }
        JL_Log.d(this.TAG, "disconnectBtDevice", "device : " + printDeviceInfo(bluetoothDevice));
        if (isConnectedGattDevice(bluetoothDevice)) {
            disconnectBLEDevice(bluetoothDevice);
        } else if (isConnectedSppDevice(bluetoothDevice)) {
            disconnectSPPDevice(bluetoothDevice);
        }
        String deviceAddr = this.f5147g.getDeviceAddr(bluetoothDevice.getAddress());
        BluetoothDevice remoteDevice = getRemoteDevice(deviceAddr);
        if (remoteDevice == null || deviceAddr.equals(bluetoothDevice.getAddress())) {
            return;
        }
        if (isConnectedGattDevice(remoteDevice)) {
            disconnectBLEDevice(remoteDevice);
        } else if (isConnectedSppDevice(remoteDevice)) {
            disconnectSPPDevice(remoteDevice);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean disconnectByProfiles(BluetoothDevice bluetoothDevice) {
        return this.f5144c.disconnectByProfiles(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice) {
        return this.f5144c.disconnectFromA2dp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean disconnectFromHfp(BluetoothDevice bluetoothDevice) {
        return this.f5144c.disconnectFromHfp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice) {
        return this.f5145d.disconnectSPPDevice(bluetoothDevice);
    }

    public final int e(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return -1;
        }
        int deviceConnectWay = this.f5147g.getDeviceConnectWay(bluetoothDevice.getAddress());
        if (deviceConnectWay != -1) {
            return deviceConnectWay;
        }
        int deviceConnectWay2 = this.f5147g.getDeviceConnectWay(this.f5147g.getDeviceAddr(bluetoothDevice.getAddress()));
        return deviceConnectWay2 != -1 ? deviceConnectWay2 : getBluetoothOption().getPriority();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean enableBLEDeviceNotification(BluetoothGatt bluetoothGatt, BleCharacteristic bleCharacteristic) {
        return this.f5146e.enableBLEDeviceNotification(bluetoothGatt, bleCharacteristic);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean enableBluetooth() {
        return BluetoothUtil.enableBluetooth(this.mContext);
    }

    public final boolean f(BluetoothDevice bluetoothDevice) {
        return BluetoothUtil.isUseBle(getBluetoothOption(), bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean fastConnect() {
        List<HistoryBluetoothDevice> historyBtDeviceList;
        syncHistoryBtDeviceRecord();
        boolean zIsReconnecting = isReconnecting();
        n.v("isDeviceReconnecting : ", zIsReconnecting, this.TAG, "fastConnect");
        if (zIsReconnecting || (historyBtDeviceList = this.f5147g.getHistoryBtDeviceList()) == null || historyBtDeviceList.isEmpty()) {
            return false;
        }
        Iterator<HistoryBluetoothDevice> it = historyBtDeviceList.iterator();
        while (it.hasNext()) {
            this.f.reconnectHistory(it.next());
        }
        return true;
    }

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public HistoryBluetoothDevice findHistoryBluetoothDevice(String str) {
        return this.f5147g.findHistoryBluetoothDevice(str);
    }

    public final boolean g(BluetoothDevice bluetoothDevice) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        int priority = getBluetoothOption().getPriority();
        if (bluetoothDevice != null && (historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice.getAddress())) != null) {
            priority = historyBluetoothDeviceFindHistoryBluetoothDevice.getType();
        }
        return priority == 2;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public BluetoothDevice getActivityBluetoothDevice() {
        return this.f5144c.getActivityBluetoothDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public int getBleMtu(BluetoothDevice bluetoothDevice) {
        return this.f5146e.getBleMtu(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    @SuppressLint({"MissingPermission"})
    public BluetoothDevice getCacheEdrDevice(BluetoothDevice bluetoothDevice) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        DeviceInfo deviceInfo;
        BluetoothDevice remoteDevice;
        BluetoothDevice bluetoothDevice2 = null;
        if (bluetoothDevice == null) {
            return null;
        }
        if (isConnectedDevice(bluetoothDevice) && (deviceInfo = this.f5148h.getDeviceInfo(bluetoothDevice)) != null && (remoteDevice = getRemoteDevice(deviceInfo.getEdrAddr())) != null) {
            bluetoothDevice2 = remoteDevice;
        }
        String address = bluetoothDevice.getAddress();
        if (bluetoothDevice2 == null && (historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(address)) != null) {
            String classicAddress = historyBluetoothDeviceFindHistoryBluetoothDevice.getClassicAddress();
            if (CHexConver.checkBluetoothAddress(classicAddress)) {
                BluetoothDevice remoteDevice2 = getRemoteDevice(classicAddress);
                String str = this.TAG;
                StringBuilder sbR = n.r("edrAddr : ", classicAddress, ", classic : ");
                sbR.append(BluetoothUtil.printBtDeviceInfo(remoteDevice2));
                JL_Log.d(str, "getCacheEdrDevice", sbR.toString());
                if (remoteDevice2 != null) {
                    bluetoothDevice2 = remoteDevice2;
                }
            }
        }
        return bluetoothDevice2 == null ? bluetoothDevice : bluetoothDevice2;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public BluetoothDevice getConnectedBleDevice() {
        return this.f5146e.getConnectedBleDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public List<BluetoothDevice> getConnectedBleDevices() {
        return this.f5146e.getConnectedBleDevices();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public BluetoothGatt getConnectedBluetoothGatt() {
        return getDeviceGatt(this.f5146e.getConnectedBleDevice());
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public BluetoothDevice getConnectedDevice() {
        if (this.f5151k == null) {
            this.f5151k = this.f5146e.getConnectedBleDevice();
        }
        if (this.f5151k == null) {
            this.f5151k = this.f5145d.getConnectedSPPDevice();
        }
        return this.f5151k;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public List<BluetoothDevice> getConnectedDeviceList() {
        ArrayList arrayList = new ArrayList(getConnectedBleDevices());
        List<BluetoothDevice> connectedSppDevices = getConnectedSppDevices();
        if (!connectedSppDevices.isEmpty()) {
            for (BluetoothDevice bluetoothDevice : connectedSppDevices) {
                if (!arrayList.contains(bluetoothDevice)) {
                    arrayList.add(bluetoothDevice);
                }
            }
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public BluetoothDevice getConnectedSPPDevice() {
        return this.f5145d.getConnectedSPPDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public List<BluetoothDevice> getConnectedSppDevices() {
        return this.f5145d.getConnectedSppDevices();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public List<BluetoothDevice> getConnectedSppList() {
        return this.f5145d.getConnectedSppDevices();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public BluetoothDevice getConnectingBleDevice() {
        return this.f5146e.getConnectingBleDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public BluetoothDevice getConnectingBrEdrDevice() {
        return this.f5144c.getConnectingBrEdrDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public BluetoothDevice getConnectingDevice() {
        if (this.f5150j == null) {
            k(getConnectingBleDevice());
        }
        if (this.f5150j == null) {
            k(getSppConnectingDevice());
        }
        return this.f5150j;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public BluetoothGatt getDeviceGatt(BluetoothDevice bluetoothDevice) {
        return this.f5146e.getDeviceGatt(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public List<BluetoothDevice> getDevicesConnectedByProfile() {
        return BluetoothUtil.getSystemConnectedBtDeviceList(this.mContext);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public ArrayList<BluetoothDevice> getDiscoveredBluetoothDevices() {
        return this.f5142a.getDiscoveredBluetoothDevices();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.BLUETOOTH_MANAGER;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public List<BluetoothDevice> getPairedBLEDevices() {
        return BluetoothUtil.getPairedBLEDevices(this.mContext);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public List<BluetoothDevice> getPairedDevices() {
        return this.f5143b.getPairedDevices();
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public BluetoothDevice getRemoteDevice(String str) {
        return BluetoothUtil.getRemoteDevice(str);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public int getScanType() {
        return this.f5142a.getScanType();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public BluetoothDevice getSppConnectingDevice() {
        return this.f5145d.getSppConnectingDevice();
    }

    public final void h(BluetoothDevice bluetoothDevice) {
        int deviceConnectStatus = this.f5148h.getDeviceConnectStatus(bluetoothDevice);
        JL_Log.d(this.TAG, "onConnectFailed", "connectionState = " + BluetoothUtil.printConnectionState(deviceConnectStatus));
        if (deviceConnectStatus != 2) {
            b(bluetoothDevice, 2);
            disconnectBtDevice(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public boolean handleTaskMessage(Message message) {
        switch (message.what) {
            case 4112:
                Object obj = message.obj;
                if (!(obj instanceof BluetoothDevice)) {
                    return false;
                }
                BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
                if (!isConnectedDevice(bluetoothDevice)) {
                    JL_Log.i(this.TAG, "MSG_CONNECT_DEVICE_TIMEOUT", "device : " + printDeviceInfo(bluetoothDevice));
                    h(bluetoothDevice);
                }
                k(null);
                break;
                break;
            case 4113:
                Object obj2 = message.obj;
                if (!(obj2 instanceof BluetoothDevice)) {
                    return false;
                }
                connectBtDevice((BluetoothDevice) obj2);
                break;
                break;
            case 4114:
                Object obj3 = message.obj;
                if (!(obj3 instanceof BluetoothDevice)) {
                    return false;
                }
                b((BluetoothDevice) obj3, 1);
                break;
                break;
        }
        return super.handleTaskMessage(message);
    }

    public final void i(BluetoothDevice bluetoothDevice) {
        int deviceConnectStatus = this.f5148h.getDeviceConnectStatus(bluetoothDevice);
        JL_Log.d(this.TAG, "onConnectSuccess", "connectionState = " + BluetoothUtil.printConnectionState(deviceConnectStatus));
        if (deviceConnectStatus == 1 || !checkDeviceIsCertify(bluetoothDevice)) {
            return;
        }
        b(bluetoothDevice, 1);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isBleConnecting() {
        return this.f5146e.isBleConnecting();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public boolean isBleScanning() {
        return this.f5142a.isBleScanning();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean isBluetoothEnabled() {
        return BluetoothUtil.isBluetoothEnable();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean isBrEdrConnecting() {
        return this.f5144c.isBrEdrConnecting();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean isConnectedBLEDevice(BluetoothDevice bluetoothDevice) {
        return isConnectedBleDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        return this.f5146e.isConnectedBleDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public int isConnectedByA2dp(BluetoothDevice bluetoothDevice) {
        return this.f5144c.isConnectedByA2dp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public int isConnectedByHfp(BluetoothDevice bluetoothDevice) {
        return this.f5144c.isConnectedByHfp(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public int isConnectedByProfile(BluetoothDevice bluetoothDevice) {
        return this.f5144c.isConnectedByProfile(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean isConnectedDevice(BluetoothDevice bluetoothDevice) {
        return isConnectedGattDevice(bluetoothDevice) || isConnectedSppDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isConnectedGattDevice(BluetoothDevice bluetoothDevice) {
        return this.f5146e.isConnectedGattDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean isConnectedGattOverBrEdrDevice(BluetoothDevice bluetoothDevice) {
        return this.f5146e.isConnectedGattOverBrEdrDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        return this.f5145d.isConnectedSppDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean isConnecting() {
        return getConnectingDevice() != null || isBleConnecting() || isSppConnecting();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public boolean isDeviceScanning() {
        return this.f5142a.isDeviceScanning();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean isPaired(BluetoothDevice bluetoothDevice) {
        return this.f5143b.isPaired(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean isPairing(BluetoothDevice bluetoothDevice) {
        return this.f5143b.isPairing(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean isReconnecting() {
        return this.f.isReconnecting();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public boolean isScanning() {
        return this.f5142a.isScanning();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean isSppConnecting() {
        return this.f5145d.isSppConnecting();
    }

    public final void j(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        String deviceAddr = this.f5147g.getDeviceAddr(bluetoothDevice.getAddress());
        JL_Log.d(this.TAG, "removeDevice", "device : " + bluetoothDevice + ", mMappedAddr = " + deviceAddr);
        if (BluetoothAdapter.checkBluetoothAddress(deviceAddr)) {
            this.f5148h.removeDeviceStatus(deviceAddr);
        }
        this.f5148h.removeDeviceStatus(bluetoothDevice);
        b(bluetoothDevice);
    }

    public final void k(BluetoothDevice bluetoothDevice) {
        this.f5150j = bluetoothDevice;
    }

    public final void l(BluetoothDevice bluetoothDevice) {
        boolean zRequestBleMtu;
        int mtu = getBluetoothOption().getMtu();
        if (mtu > 20) {
            startTimeoutTask(4114, bluetoothDevice, 6000L);
            zRequestBleMtu = requestBleMtu(bluetoothDevice, mtu);
        } else {
            zRequestBleMtu = false;
        }
        if (zRequestBleMtu) {
            return;
        }
        removeTimeTask(4114);
        b(bluetoothDevice, 1);
    }

    public final void m(BluetoothDevice bluetoothDevice) {
        int i3;
        if (isConnectedDevice(bluetoothDevice)) {
            if (isConnectedSppDevice(bluetoothDevice)) {
                i3 = 1;
            } else {
                i3 = isConnectedGattOverBrEdrDevice(bluetoothDevice) ? 2 : 0;
            }
            this.f5147g.saveBluetoothDeviceAddr(bluetoothDevice, i3);
            this.f5147g.saveCacheBleDeviceAddr(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public int pair(BluetoothDevice bluetoothDevice) {
        return this.f5143b.pair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public void reconnectHistoryBluetoothDevice(HistoryBluetoothDevice historyBluetoothDevice, long j2, OnReconnectHistoryRecordListener onReconnectHistoryRecordListener) {
        JL_Log.d(this.TAG, "reconnectHistoryBluetoothDevice", "" + historyBluetoothDevice);
        int type = historyBluetoothDevice.getType();
        int chipType = historyBluetoothDevice.getChipType();
        if (chipType == 8 || chipType == 9 || chipType == 13 || chipType == 3 || chipType == 12) {
            type = 0;
        }
        this.f.reconnectDevice(historyBluetoothDevice.getAddress(), type, historyBluetoothDevice.isSupportLeAudio(), j2, onReconnectHistoryRecordListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean registerBluetoothCallback(IBluetoothCallback iBluetoothCallback) {
        return this.f5149i.addCallback(iBluetoothCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public void removeHistoryDevice(HistoryBluetoothDevice historyBluetoothDevice, IActionCallback<HistoryBluetoothDevice> iActionCallback) {
        if (historyBluetoothDevice != null) {
            stopReconnect();
            if (this.f5147g.isContains(this.f5147g.getHistoryBtDeviceList(), historyBluetoothDevice.getAddress()) >= 0) {
                String address = historyBluetoothDevice.getAddress();
                String deviceAddr = this.f5147g.getDeviceAddr(address);
                if (BluetoothAdapter.checkBluetoothAddress(address)) {
                    BluetoothDevice remoteDevice = getRemoteDevice(address);
                    BluetoothDevice remoteDevice2 = getRemoteDevice(deviceAddr);
                    BluetoothDevice remoteDevice3 = getRemoteDevice(address);
                    if (BluetoothUtil.deviceEquals(remoteDevice, remoteDevice3) || BluetoothUtil.deviceEquals(remoteDevice2, remoteDevice3)) {
                        disconnectBtDevice(remoteDevice3);
                    }
                    this.f5152l = new RemoveHistoryDeviceTask(historyBluetoothDevice, remoteDevice, remoteDevice2, iActionCallback);
                    JL_Log.i(this.TAG, "removeHistoryDevice", "task : " + this.f5152l);
                    a();
                    return;
                }
                JL_Log.i(this.TAG, "removeHistoryDevice", "Not found cache address.");
                ArrayList arrayList = new ArrayList();
                arrayList.add(historyBluetoothDevice);
                a(arrayList);
            } else {
                JL_Log.i(this.TAG, "removeHistoryDevice", "Not found cache history.");
            }
        }
        this.f5152l = null;
        if (iActionCallback != null) {
            iActionCallback.onError(new BaseError(1, 4113, "remove historyDevice failed."));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public void removeOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.f5144c.removeOnBrEdrListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void removeOnBtBleListener(OnBtBleListener onBtBleListener) {
        this.f5146e.removeOnBtBleListener(onBtBleListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public void removeOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.f5143b.removeOnBtDevicePairListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public void removeOnBtDiscoveryListener(OnBtDiscoveryListener onBtDiscoveryListener) {
        this.f5142a.removeOnBtDiscoveryListener(onBtDiscoveryListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public void removeOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.f5145d.removeOnBtSppListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean requestBleMtu(BluetoothDevice bluetoothDevice, int i3) {
        return this.f5146e.requestBleMtu(bluetoothDevice, i3);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean setActivityBluetoothDevice(BluetoothDevice bluetoothDevice) {
        return this.f5144c.setActivityBluetoothDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public void setBluetoothOption(BluetoothOption bluetoothOption) {
        if (bluetoothOption == null) {
            bluetoothOption = BluetoothOption.createDefaultOption();
        }
        super.setBluetoothOption(bluetoothOption);
        this.f5142a.setBluetoothOption(bluetoothOption);
        this.f5143b.setBluetoothOption(bluetoothOption);
        this.f5146e.setBluetoothOption(bluetoothOption);
        this.f5145d.setBluetoothOption(bluetoothOption);
        this.f5144c.setBluetoothOption(bluetoothOption);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void setConnectedBleDevice(BluetoothDevice bluetoothDevice) {
        this.f5146e.setConnectedBleDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public void setConnectedDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice connectedDevice = getConnectedDevice();
        if (BluetoothUtil.deviceEquals(connectedDevice, bluetoothDevice)) {
            return;
        }
        this.f5151k = bluetoothDevice;
        if (isConnectedDevice(bluetoothDevice)) {
            if (isConnectedGattDevice(bluetoothDevice)) {
                setConnectedBleDevice(bluetoothDevice);
            } else if (isConnectedSppDevice(bluetoothDevice)) {
                setConnectedSppDevice(bluetoothDevice);
            }
            m(bluetoothDevice);
            if (connectedDevice != null) {
                this.f5149i.onSwitchConnectedDevice(bluetoothDevice);
            }
        }
        JL_Log.d(this.TAG, "setConnectedDevice", "device : " + BluetoothUtil.printBtDeviceInfo(this.f5151k));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public void setConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        this.f5145d.setConnectedSppDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public int startBLEScan(long j2) {
        return this.f5142a.startBLEScan(j2);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public int startConnectByBreProfiles(BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.TAG, "startConnectByBreProfiles", "edrDevice : " + printDeviceInfo(bluetoothDevice));
        return this.f5144c.connectBrEdrDevice(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public int startDeviceScan(long j2) {
        return this.f5142a.startDeviceScan(j2);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public int stopBLEScan() {
        return this.f5142a.stopBLEScan();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothDiscovery
    public int stopDeviceScan() {
        return this.f5142a.stopDeviceScan();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean stopReconnect() {
        if (!isReconnecting()) {
            return false;
        }
        this.f.stopReconnect();
        return true;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public void syncHistoryBtDeviceRecord() {
        if (checkBtEnvIsInvalid("syncHistoryBtDeviceRecord")) {
            return;
        }
        List<BluetoothDevice> pairedDevices = getPairedDevices();
        List<HistoryBluetoothDevice> historyBtDeviceList = this.f5147g.getHistoryBtDeviceList();
        if (pairedDevices == null || historyBtDeviceList == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (HistoryBluetoothDevice historyBluetoothDevice : historyBtDeviceList) {
            if (historyBluetoothDevice != null) {
                String address = historyBluetoothDevice.getAddress();
                String deviceAddr = this.f5147g.getDeviceAddr(address);
                if (historyBluetoothDevice.getType() != 0 || (deviceAddr != null && historyBluetoothDevice.getChipType() != 12 && !this.mBluetoothOption.isMandatoryUseBLE())) {
                    for (BluetoothDevice bluetoothDevice : pairedDevices) {
                        if (bluetoothDevice != null) {
                            String address2 = bluetoothDevice.getAddress();
                            if (address2.equals(address) || address2.equals(deviceAddr)) {
                                historyBluetoothDevice = null;
                                break;
                            }
                        }
                    }
                    if (historyBluetoothDevice != null) {
                        JL_Log.d(this.TAG, "syncHistoryBtDeviceRecord", "mDeleteDevice : " + historyBluetoothDevice);
                        arrayList.add(historyBluetoothDevice);
                    }
                }
            }
        }
        a(arrayList);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    @SuppressLint({"MissingPermission"})
    public void synchronizationBtDeviceStatus() {
        if (checkBtEnvIsInvalid("synchronizationBtDeviceStatus")) {
            return;
        }
        BluetoothDevice connectedDevice = getConnectedDevice();
        if (connectedDevice == null) {
            if (isConnecting() || this.f.isReconnecting()) {
                return;
            }
            fastConnect();
            return;
        }
        if (this.f5148h.isMandatoryUpgrade(connectedDevice) || this.f5148h.isEnterLowPowerMode(connectedDevice) || this.mBluetoothOption.isEnterLowPowerMode()) {
            return;
        }
        BluetoothDevice cacheEdrDevice = getCacheEdrDevice(connectedDevice);
        int iIsConnectedByProfile = isConnectedByProfile(cacheEdrDevice);
        if (cacheEdrDevice == null || cacheEdrDevice.getType() == 2 || iIsConnectedByProfile != 0) {
            return;
        }
        startConnectByBreProfiles(cacheEdrDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean tryToPair(BluetoothDevice bluetoothDevice) {
        return this.f5143b.tryToPair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean tryToUnPair(BluetoothDevice bluetoothDevice) {
        return this.f5143b.tryToUnPair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public int unPair(BluetoothDevice bluetoothDevice) {
        return this.f5143b.unPair(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean unregisterBluetoothCallback(IBluetoothCallback iBluetoothCallback) {
        return this.f5149i.removeCallback(iBluetoothCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public void writeDataByBleAsync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, OnWriteDataCallback onWriteDataCallback) {
        this.f5146e.writeDataByBleAsync(bluetoothDevice, uuid, uuid2, bArr, onWriteDataCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public boolean writeDataByBleSync(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        return this.f5146e.writeDataByBleSync(bluetoothDevice, uuid, uuid2, bArr);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public boolean writeDataToBLEDevice(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
        boolean zIsConnectedGattDevice = isConnectedGattDevice(bluetoothDevice);
        if (zIsConnectedGattDevice) {
            writeDataByBleAsync(bluetoothDevice, uuid, uuid2, bArr, new x(16));
            return zIsConnectedGattDevice;
        }
        JL_Log.d(this.TAG, "writeDataToBLEDevice", CommonUtil.formatString("Device(%s) is disconnected.", bluetoothDevice));
        return zIsConnectedGattDevice;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return this.f5145d.writeDataToSppDevice(bluetoothDevice, bArr);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBle
    public int connectBLEDevice(BluetoothDevice bluetoothDevice, BleConnectParam bleConnectParam) {
        return this.f5146e.connectBLEDevice(bluetoothDevice, bleConnectParam);
    }

    public final void d() {
        if (this.m != null) {
            getContext().unregisterReceiver(this.m);
            this.m = null;
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public int pair(BluetoothDevice bluetoothDevice, int i3) {
        return this.f5143b.pair(bluetoothDevice, i3);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean tryToPair(BluetoothDevice bluetoothDevice, int i3) {
        return this.f5143b.tryToPair(bluetoothDevice, i3);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
        return this.f5145d.writeDataToSppDevice(bluetoothDevice, uuid, bArr);
    }

    public final void c() {
        if (this.m == null) {
            this.m = new BluetoothReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.ACL_CONNECTED");
            intentFilter.addAction("android.bluetooth.device.action.ACL_DISCONNECTED");
            getContext().registerReceiver(this.m, intentFilter);
        }
    }

    private void b() {
        for (BluetoothDevice bluetoothDevice : getConnectedDeviceList()) {
            if (bluetoothDevice != null) {
                disconnectBtDevice(bluetoothDevice);
                j(bluetoothDevice);
            }
        }
        setConnectedDevice(null);
    }

    public final boolean d(BluetoothDevice bluetoothDevice) {
        RemoveHistoryDeviceTask removeHistoryDeviceTask;
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(this.mContext) || bluetoothDevice.getBondState() != 10 || (removeHistoryDeviceTask = this.f5152l) == null) {
            return false;
        }
        if (BluetoothUtil.deviceEquals(bluetoothDevice, removeHistoryDeviceTask.getHistoryDevice())) {
            a();
            return true;
        }
        if (!BluetoothUtil.deviceEquals(bluetoothDevice, this.f5152l.getMappedDevice())) {
            return false;
        }
        a();
        return true;
    }

    public final void a() {
        if (this.f5152l != null && CommonUtil.checkHasConnectPermission(this.mContext)) {
            HistoryBluetoothDevice historyBluetoothDevice = this.f5152l.getHistoryBluetoothDevice();
            BluetoothDevice historyDevice = this.f5152l.getHistoryDevice();
            BluetoothDevice mappedDevice = this.f5152l.getMappedDevice();
            IActionCallback<HistoryBluetoothDevice> callback = this.f5152l.getCallback();
            if (historyDevice != null && historyDevice.getType() == 1) {
                mappedDevice = historyDevice;
                historyDevice = mappedDevice;
            }
            boolean zIsPaired = isPaired(historyDevice);
            n.v("isPairFirstDevice : ", zIsPaired, this.TAG, "checkRemoveHistoryDeviceTask");
            if (!zIsPaired) {
                boolean zIsPaired2 = isPaired(mappedDevice);
                n.v("isPairSecondDevice : ", zIsPaired2, this.TAG, "checkRemoveHistoryDeviceTask");
                if (!zIsPaired2) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(historyBluetoothDevice);
                    a(arrayList);
                    this.f5152l = null;
                    if (callback != null) {
                        callback.onSuccess(historyBluetoothDevice);
                        return;
                    }
                    return;
                }
                boolean zTryToUnPair = tryToUnPair(mappedDevice);
                n.v("isAddUnPairSecondDevice : ", zTryToUnPair, this.TAG, "checkRemoveHistoryDeviceTask");
                if (zTryToUnPair) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(historyBluetoothDevice);
                a(arrayList2);
                this.f5152l = null;
                if (callback != null) {
                    callback.onError(new BaseError(1, 4113, "removeHistoryDevice failed."));
                    return;
                }
                return;
            }
            boolean zTryToUnPair2 = tryToUnPair(historyDevice);
            n.v("isAddUnPairFirstDevice : ", zTryToUnPair2, this.TAG, "checkRemoveHistoryDeviceTask");
            if (zTryToUnPair2) {
                return;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(historyBluetoothDevice);
            a(arrayList3);
            this.f5152l = null;
            if (callback != null) {
                callback.onError(new BaseError(1, 4113));
                return;
            }
            return;
        }
        JL_Log.i(this.TAG, "checkRemoveHistoryDeviceTask", "param is error.");
    }

    public final void b(BluetoothDevice bluetoothDevice) {
        List<HistoryBluetoothDevice> historyBtDeviceList;
        if (getConnectedDeviceList().isEmpty()) {
            setConnectedDevice(null);
            return;
        }
        if (!BluetoothUtil.deviceEquals(getConnectedDevice(), bluetoothDevice) || (historyBtDeviceList = this.f5147g.getHistoryBtDeviceList()) == null) {
            return;
        }
        for (int size = historyBtDeviceList.size() - 1; size >= 0; size--) {
            HistoryBluetoothDevice historyBluetoothDevice = historyBtDeviceList.get(size);
            if (historyBluetoothDevice != null) {
                BluetoothDevice remoteDevice = getRemoteDevice(historyBluetoothDevice.getAddress());
                if (isConnectedDevice(remoteDevice)) {
                    setConnectedDevice(remoteDevice);
                    return;
                }
            }
        }
    }

    public final boolean c(BluetoothDevice bluetoothDevice) {
        BluetoothDevice remoteDevice;
        if (bluetoothDevice == null || (remoteDevice = getRemoteDevice(this.f5147g.getDeviceAddr(bluetoothDevice.getAddress()))) == null) {
            return false;
        }
        return isConnectedSppDevice(remoteDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothOperation
    public int connectBtDevice(BluetoothDevice bluetoothDevice, int i3) {
        if (checkBtEnvIsInvalid("connectBtDevice", bluetoothDevice)) {
            return 4097;
        }
        JL_Log.d(this.TAG, "connectBtDevice", "device : " + printDeviceInfo(bluetoothDevice) + ", way : " + BluetoothConstant.printProtocolType(i3));
        if (isConnectedDevice(bluetoothDevice)) {
            this.f5149i.onConnection(bluetoothDevice, 1);
            return ErrorCode.SUB_ERR_DEVICE_IS_CONNECTED;
        }
        BluetoothDevice connectingDevice = getConnectingDevice();
        if (connectingDevice != null) {
            JL_Log.i(this.TAG, "connectBtDevice", CommonUtil.formatString("Device(%s) is connecting.", printDeviceInfo(connectingDevice)));
            return ErrorCode.SUB_ERR_DEVICE_CONNECTING;
        }
        k(bluetoothDevice);
        startTimeoutTask(4112, bluetoothDevice, 40000L);
        b(bluetoothDevice, 3);
        if (i3 == 1) {
            return connectSPPDevice(bluetoothDevice);
        }
        if (i3 != 2) {
            return connectBLEDevice(bluetoothDevice);
        }
        BluetoothOption bluetoothOption = getBluetoothOption();
        return connectBLEDevice(bluetoothDevice, new BleConnectParam().setMandatoryUseBLE(bluetoothOption.isMandatoryUseBLE()).setMtu(bluetoothOption.getMtu()).setReconnect(bluetoothOption.isReconnect()).setAutoConnectBle(bluetoothOption.isAutoConnectBle()).setMandatoryUseBLE(bluetoothOption.isMandatoryUseBLE()).setUseBleBondWay(bluetoothOption.isUseBleBondWay()).setReconnectDelay(bluetoothOption.getReconnectDelay()).setTransport(1).setPreferredPhy(1));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0029  */
    public final void b(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        if (!BluetoothConstant.IS_CHANGE_ACTIVITY_DEVICE || bluetoothDevice == null || bluetoothDevice2 == null) {
            return;
        }
        BluetoothDevice connectedDevice = getConnectedDevice();
        BluetoothDevice activityBluetoothDevice = getActivityBluetoothDevice();
        if (BluetoothUtil.deviceEquals(bluetoothDevice, connectedDevice)) {
            if (BluetoothUtil.deviceEquals(activityBluetoothDevice, bluetoothDevice2)) {
                bluetoothDevice2 = null;
            }
        } else {
            bluetoothDevice2 = getCacheEdrDevice(connectedDevice);
            if (BluetoothUtil.deviceEquals(activityBluetoothDevice, bluetoothDevice2)) {
                bluetoothDevice2 = null;
            }
        }
        if (bluetoothDevice2 != null) {
            boolean activityBluetoothDevice2 = setActivityBluetoothDevice(bluetoothDevice2);
            JL_Log.d(this.TAG, "tryToChangeActivityDevice", "setActivityBluetoothDevice : " + activityBluetoothDevice2 + ", device : " + printDeviceInfo(bluetoothDevice2));
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0085  */
    public final void b(BluetoothDevice bluetoothDevice, int i3) {
        int deviceConnectStatus = this.f5148h.getDeviceConnectStatus(bluetoothDevice);
        JL_Log.d(this.TAG, "notifyConnectionStatus", "device : " + printDeviceInfo(bluetoothDevice) + ", status : " + BluetoothUtil.printConnectionState(i3) + ", connectionState : " + BluetoothUtil.printConnectionState(deviceConnectStatus));
        if (deviceConnectStatus == i3) {
            JL_Log.w(this.TAG, "notifyConnectionStatus", "same status. skip");
            return;
        }
        if (i3 != 3) {
            if (a(bluetoothDevice, getConnectingDevice())) {
                k(null);
                removeTimeTask(4112);
            }
            if (i3 == 0) {
                j(bluetoothDevice);
            } else if (i3 == 1) {
                if (getConnectedDevice() == null) {
                    setConnectedDevice(bluetoothDevice);
                }
                JL_Log.d(this.TAG, "notifyConnectionStatus", "connected List : " + getConnectedDeviceList().size());
            } else if (i3 == 2) {
                j(bluetoothDevice);
            }
            m(bluetoothDevice);
        }
        this.f5149i.onConnection(bluetoothDevice, i3);
    }

    public final void a(List<HistoryBluetoothDevice> list) {
        List<HistoryBluetoothDevice> historyBtDeviceList = this.f5147g.getHistoryBtDeviceList();
        if (historyBtDeviceList == null || historyBtDeviceList.isEmpty() || list == null || list.isEmpty() || historyBtDeviceList.size() < list.size()) {
            return;
        }
        boolean zRemoveAll = historyBtDeviceList.removeAll(list);
        n.v("isDeleteRecord : ", zRemoveAll, this.TAG, "removeHistoryRecord");
        if (zRemoveAll) {
            this.f5147g.syncHistoryBluetoothDeviceRecord(historyBtDeviceList);
            String cacheBleDeviceAddr = this.f5147g.getCacheBleDeviceAddr();
            for (HistoryBluetoothDevice historyBluetoothDevice : list) {
                if (historyBluetoothDevice != null) {
                    String address = historyBluetoothDevice.getAddress();
                    String deviceAddr = this.f5147g.getDeviceAddr(address);
                    if (historyBluetoothDevice.getType() != 0) {
                        address = deviceAddr;
                    }
                    if (this.f5147g.isMatchDevice(cacheBleDeviceAddr, address)) {
                        JL_Log.d(this.TAG, "removeHistoryRecord", "removeCacheBluetoothDeviceAddr " + cacheBleDeviceAddr);
                        this.f5147g.removeCacheBluetoothDeviceAddr();
                    }
                    if (BluetoothAdapter.checkBluetoothAddress(deviceAddr)) {
                        JL_Log.d(this.TAG, "removeHistoryRecord", "removeDeviceAddr " + deviceAddr);
                        this.f5147g.removeDeviceAddr(address);
                    }
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0070 A[PHI: r1
  0x0070: PHI (r1v2 boolean) = (r1v1 boolean), (r1v3 boolean), (r1v3 boolean) binds: [B:17:0x005e, B:21:0x0067, B:23:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    public final void a(BluetoothDevice bluetoothDevice, int i3, int i6) {
        HistoryBluetoothDevice historyBluetoothDeviceFindHistoryBluetoothDevice;
        if (BluetoothUtil.deviceEquals(this.f5144c.getConnectingBrEdrDevice(), bluetoothDevice)) {
            JL_Log.i(this.TAG, "handleBrEdrProfileStatus", CommonUtil.formatString("Connecting brEdr, device : %s, protocol : %d, status : %s", printDeviceInfo(bluetoothDevice), Integer.valueOf(i3), BluetoothUtil.printBtConnection(i6)));
            return;
        }
        if (!a(bluetoothDevice) || BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingDevice())) {
            return;
        }
        JL_Log.d(this.TAG, "handleBrEdrProfileStatus", CommonUtil.formatString("device : %s, protocol : %d, status : %s", printDeviceInfo(bluetoothDevice), Integer.valueOf(i3), BluetoothUtil.printBtConnection(i6)));
        if (i6 == 2) {
            boolean z4 = true;
            if (i3 != 2) {
                boolean z6 = false;
                if (i3 != 1) {
                    z4 = z6;
                } else {
                    z6 = isConnectedByA2dp(bluetoothDevice) == 2;
                    if (z6 || deviceHasA2dp(bluetoothDevice)) {
                        z4 = z6;
                    }
                }
            }
            if (z4 && getBluetoothOption().isReconnect() && (historyBluetoothDeviceFindHistoryBluetoothDevice = findHistoryBluetoothDevice(bluetoothDevice.getAddress())) != null) {
                reconnectHistoryBluetoothDevice(historyBluetoothDeviceFindHistoryBluetoothDevice, 0L, null);
            }
        }
    }

    public final boolean a(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        return this.f5147g.isMatchDevice(bluetoothDevice, bluetoothDevice2);
    }

    public final boolean a(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return a(bluetoothDevice, getConnectingDevice()) || this.f5147g.findHistoryBluetoothDevice(bluetoothDevice) != null || isConnectedDevice(bluetoothDevice);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        this.f5149i.onBtDeviceConnectStatus(bluetoothDevice, i3);
    }
}
