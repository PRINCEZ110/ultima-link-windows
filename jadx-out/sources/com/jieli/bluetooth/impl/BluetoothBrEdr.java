package com.jieli.bluetooth.impl;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothHeadset;
import android.bluetooth.BluetoothManager;
import android.bluetooth.BluetoothProfile;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Message;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.callback.OnBrEdrListenerHelper;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair;
import com.jieli.bluetooth.interfaces.bluetooth.OnBrEdrListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothBrEdr extends BluetoothBase implements IBluetoothBrEdr {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f5110l = 26145;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BluetoothAdapter f5111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public BluetoothHeadset f5112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public BluetoothA2dp f5113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IBluetoothPair f5114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnBrEdrListenerHelper f5115e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f5116g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile BluetoothDevice f5117h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public BluetoothHandFreeReceiver f5118i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final BluetoothProfile.ServiceListener f5119j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final OnBtDevicePairListener f5120k;

    public class BluetoothHandFreeReceiver extends BroadcastReceiver {
        public BluetoothHandFreeReceiver() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            BluetoothDevice bluetoothDevice;
            if (intent == null) {
                return;
            }
            String action = intent.getAction();
            if (TextUtils.isEmpty(action) || (bluetoothDevice = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE")) == null) {
                return;
            }
            action.getClass();
            switch (action) {
                case "android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.profile.extra.STATE", 11);
                    JL_Log.d(BluetoothBrEdr.this.TAG, "a2dp#ACTION_PLAYING_STATE_CHANGED", "state : " + intExtra);
                    break;
                case "android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED":
                    try {
                        int intExtra2 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        if (intExtra2 != -1) {
                            JL_Log.d(BluetoothBrEdr.this.TAG, "hfp#ACTION_CONNECTION_STATE_CHANGED", "device : " + BluetoothBrEdr.this.printDeviceInfo(bluetoothDevice) + ", state : " + BluetoothUtil.printBtConnection(intExtra2));
                            BluetoothBrEdr.this.c(bluetoothDevice, intExtra2);
                        }
                        break;
                    } catch (Exception e7) {
                        e7.printStackTrace();
                        return;
                    }
                    break;
                case "android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED":
                    try {
                        int intExtra3 = intent.getIntExtra("android.bluetooth.profile.extra.STATE", -1);
                        if (intExtra3 != -1) {
                            JL_Log.d(BluetoothBrEdr.this.TAG, "a2dp#ACTION_CONNECTION_STATE_CHANGED", "device : " + BluetoothBrEdr.this.printDeviceInfo(bluetoothDevice) + ", state : " + BluetoothUtil.printBtConnection(intExtra3));
                            BluetoothBrEdr.this.a(bluetoothDevice, intExtra3);
                        }
                        break;
                    } catch (Exception e8) {
                        e8.printStackTrace();
                        return;
                    }
                    break;
            }
        }
    }

    public BluetoothBrEdr(Context context, IBluetoothPair iBluetoothPair, BluetoothOption bluetoothOption) {
        super(context, bluetoothOption);
        this.f5119j = new BluetoothProfile.ServiceListener() { // from class: com.jieli.bluetooth.impl.BluetoothBrEdr.1
            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceConnected(int i3, BluetoothProfile bluetoothProfile) {
                JL_Log.i(BluetoothBrEdr.this.TAG, "onServiceConnected", "profile = " + i3);
                if (2 == i3) {
                    BluetoothBrEdr.this.f5113c = (BluetoothA2dp) bluetoothProfile;
                    BluetoothBrEdr.this.f = false;
                } else if (1 == i3) {
                    BluetoothBrEdr.this.f5112b = (BluetoothHeadset) bluetoothProfile;
                    BluetoothBrEdr.this.f5116g = false;
                }
                BluetoothBrEdr.this.a(true, i3, bluetoothProfile);
            }

            @Override // android.bluetooth.BluetoothProfile.ServiceListener
            public void onServiceDisconnected(int i3) {
                JL_Log.i(BluetoothBrEdr.this.TAG, "onServiceDisconnected", "profile = " + i3);
                if (2 == i3) {
                    BluetoothBrEdr.this.f5113c = null;
                    BluetoothBrEdr.this.f = false;
                } else if (1 == i3) {
                    BluetoothBrEdr.this.f5112b = null;
                    BluetoothBrEdr.this.f5116g = false;
                }
                BluetoothBrEdr.this.a(false, i3, (BluetoothProfile) null);
            }
        };
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth.impl.BluetoothBrEdr.2
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onAdapterStatus(boolean z4, boolean z6) {
                BluetoothDevice connectingBrEdrDevice;
                if (z4 || (connectingBrEdrDevice = BluetoothBrEdr.this.getConnectingBrEdrDevice()) == null) {
                    return;
                }
                BluetoothBrEdr.this.b(connectingBrEdrDevice, 0);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3) {
                if (BluetoothUtil.deviceEquals(bluetoothDevice, BluetoothBrEdr.this.getConnectingBrEdrDevice())) {
                    BluetoothBrEdr bluetoothBrEdr = BluetoothBrEdr.this;
                    JL_Log.d(bluetoothBrEdr.TAG, "onBtDeviceBond", CommonUtil.formatString("device : %s, status : %s", bluetoothBrEdr.printDeviceInfo(bluetoothDevice), BluetoothUtil.printBoundState(i3)));
                    if (i3 == 10) {
                        BluetoothBrEdr.this.b(bluetoothDevice, 0);
                        return;
                    }
                    if (i3 == 12) {
                        if (!CommonUtil.checkHasConnectPermission(BluetoothBrEdr.this.mContext) || bluetoothDevice.getType() == 1 || BluetoothBrEdr.this.connectByProfiles(bluetoothDevice)) {
                            BluetoothBrEdr.this.startTimeoutTask(BluetoothBrEdr.f5110l, bluetoothDevice, 30000L);
                        } else {
                            BluetoothBrEdr.this.b(bluetoothDevice, 0);
                        }
                    }
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
                BluetoothBrEdr.this.a(bluetoothDevice, parcelUuidArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                if (BluetoothUtil.deviceEquals(bluetoothDevice, BluetoothBrEdr.this.getConnectingBrEdrDevice())) {
                    BluetoothBrEdr bluetoothBrEdr = BluetoothBrEdr.this;
                    JL_Log.w(bluetoothBrEdr.TAG, "onPairError", CommonUtil.formatString("device : %s, error : %s", bluetoothBrEdr.printDeviceInfo(bluetoothDevice), baseError));
                    onBtDeviceBond(bluetoothDevice, 10);
                }
            }
        };
        this.f5120k = onBtDevicePairListener;
        IBluetoothPair iBluetoothPair2 = (IBluetoothPair) CommonUtil.checkNotNull(iBluetoothPair);
        this.f5114d = iBluetoothPair2;
        this.f5115e = new OnBrEdrListenerHelper();
        iBluetoothPair2.addOnBtDevicePairListener(onBtDevicePairListener);
        BluetoothManager bluetoothManager = (BluetoothManager) getContext().getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        if (bluetoothManager != null) {
            this.f5111a = bluetoothManager.getAdapter();
        } else {
            this.f5111a = BluetoothAdapter.getDefaultAdapter();
        }
        a(context);
        a();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public void addOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.f5115e.addListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public int connectBrEdrDevice(BluetoothDevice bluetoothDevice) {
        boolean zFetchUuidsWithSdp;
        if (checkBtEnvIsInvalid("connectBrEdrDevice", bluetoothDevice)) {
            return 4097;
        }
        BluetoothDevice connectingBrEdrDevice = getConnectingBrEdrDevice();
        if (connectingBrEdrDevice != null) {
            JL_Log.i(this.TAG, "connectBrEdrDevice", CommonUtil.formatString("Device[%s] is connecting.", printDeviceInfo(connectingBrEdrDevice)));
            return 12299;
        }
        a(bluetoothDevice);
        startTimeoutTask(f5110l, bluetoothDevice, 40000L);
        b(bluetoothDevice, 1);
        boolean zIsPaired = this.f5114d.isPaired(bluetoothDevice);
        JL_Log.d(this.TAG, "connectBrEdrDevice", CommonUtil.formatString("device : %s, isPaired : %s", printDeviceInfo(bluetoothDevice), Boolean.valueOf(zIsPaired)));
        if (!zIsPaired) {
            zFetchUuidsWithSdp = this.f5114d.tryToPair(bluetoothDevice);
            n.v("tryToPair : ", zFetchUuidsWithSdp, this.TAG, "connectBrEdrDevice");
        } else if (bluetoothDevice.getUuids() == null || !BluetoothUtil.deviceHasA2dp(this.mContext, bluetoothDevice)) {
            zFetchUuidsWithSdp = bluetoothDevice.fetchUuidsWithSdp();
            n.v("fetchUuidsWithSdp : ", zFetchUuidsWithSdp, this.TAG, "connectBrEdrDevice");
        } else {
            zFetchUuidsWithSdp = connectByProfiles(bluetoothDevice);
            n.v("connectByProfiles : ", zFetchUuidsWithSdp, this.TAG, "connectBrEdrDevice");
        }
        if (zFetchUuidsWithSdp) {
            JL_Log.d(this.TAG, "connectBrEdrDevice", "start connecting.");
            return 0;
        }
        b(bluetoothDevice, 0);
        return ErrorCode.SUB_ERR_REFLECT_WAY;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean connectByA2dp(BluetoothDevice bluetoothDevice) {
        if (a("connectByA2dp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        JL_Log.d(this.TAG, "connectByA2dp", CommonUtil.formatString("device : %s, a2dpStatus : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBtConnection(iIsConnectedByA2dp)));
        if (iIsConnectedByA2dp == 1) {
            JL_Log.d(this.TAG, "connectByA2dp", "A2DP is connecting.");
            return true;
        }
        if (iIsConnectedByA2dp != 2) {
            boolean zConnectDeviceA2dp = BluetoothUtil.connectDeviceA2dp(this.mContext, this.f5113c, bluetoothDevice);
            n.v("", zConnectDeviceA2dp, this.TAG, "connectByA2dp");
            return zConnectDeviceA2dp;
        }
        JL_Log.d(this.TAG, "connectByA2dp", "device already connect a2dp.");
        a(bluetoothDevice, iIsConnectedByA2dp);
        return true;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean connectByHfp(BluetoothDevice bluetoothDevice) {
        if (b("connectByHfp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        JL_Log.d(this.TAG, "connectByHfp", CommonUtil.formatString("device : %s, deviceHfpStatus : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBtConnection(iIsConnectedByHfp)));
        if (iIsConnectedByHfp == 1) {
            JL_Log.d(this.TAG, "connectByHfp", "HFP is connecting.");
            return true;
        }
        if (iIsConnectedByHfp != 2) {
            boolean zConnectDeviceHfp = BluetoothUtil.connectDeviceHfp(this.mContext, this.f5112b, bluetoothDevice);
            n.v("connectDeviceHfp : ", zConnectDeviceHfp, this.TAG, "connectByHfp");
            return zConnectDeviceHfp;
        }
        JL_Log.d(this.TAG, "connectByHfp", "device already connect hfp.");
        c(bluetoothDevice, iIsConnectedByHfp);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0046  */
    /* JADX WARN: Code duplicated, block: B:14:0x0053 A[RETURN] */
    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean connectByProfiles(BluetoothDevice bluetoothDevice) {
        boolean zConnectByA2dp;
        if (checkBtEnvIsInvalid("connectByProfiles", bluetoothDevice)) {
            return false;
        }
        JL_Log.d(this.TAG, "connectByProfiles", "device : " + printDeviceInfo(bluetoothDevice));
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        JL_Log.d(this.TAG, "connectByProfiles", "deviceA2dpStatus : " + BluetoothUtil.printBtConnection(iIsConnectedByA2dp));
        if (iIsConnectedByA2dp == 0) {
            zConnectByA2dp = connectByA2dp(bluetoothDevice);
            n.v("connectByA2dp : ", zConnectByA2dp, this.TAG, "connectByProfiles");
            if (zConnectByA2dp) {
                return true;
            }
        } else {
            if (iIsConnectedByA2dp == 1) {
                return true;
            }
            if (iIsConnectedByA2dp == 3) {
                zConnectByA2dp = connectByA2dp(bluetoothDevice);
                n.v("connectByA2dp : ", zConnectByA2dp, this.TAG, "connectByProfiles");
                if (zConnectByA2dp) {
                    return true;
                }
            }
        }
        if (BluetoothUtil.deviceHasHfp(this.mContext, bluetoothDevice)) {
            int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
            JL_Log.d(this.TAG, "connectByProfiles", "deviceHfpStatus : " + BluetoothUtil.printBtConnection(iIsConnectedByHfp));
            if (iIsConnectedByHfp != 1) {
                if (iIsConnectedByHfp != 2) {
                    boolean zConnectByHfp = connectByHfp(bluetoothDevice);
                    n.v("connectByHfp : ", zConnectByHfp, this.TAG, "connectByProfiles");
                    if (zConnectByHfp) {
                        return true;
                    }
                } else {
                    b(bluetoothDevice, 2);
                }
            }
            return true;
        }
        JL_Log.d(this.TAG, "connectByProfiles", "no hfp.");
        if (iIsConnectedByA2dp == 2) {
            b(bluetoothDevice, 2);
            return true;
        }
        return false;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public void destroy() {
        super.destroy();
        a((BluetoothDevice) null);
        this.mHandler.removeCallbacksAndMessages(null);
        this.f5114d.removeOnBtDevicePairListener(this.f5120k);
        this.f5115e.release();
        b();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public boolean disconnectByProfiles(BluetoothDevice bluetoothDevice) {
        boolean zDisconnectFromHfp;
        if (checkBtEnvIsInvalid("disconnectByProfiles", bluetoothDevice)) {
            return false;
        }
        JL_Log.d(this.TAG, "disconnectByProfiles", "device : " + printDeviceInfo(bluetoothDevice));
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        if (iIsConnectedByA2dp == 2) {
            zDisconnectFromHfp = disconnectFromA2dp(bluetoothDevice);
            n.v("disconnectFromA2dp : ", zDisconnectFromHfp, this.TAG, "disconnectByProfiles");
        } else {
            zDisconnectFromHfp = false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        if (iIsConnectedByHfp == 2) {
            zDisconnectFromHfp = disconnectFromHfp(bluetoothDevice);
            n.v("disconnectFromHfp : ", zDisconnectFromHfp, this.TAG, "disconnectByProfiles");
        }
        if (iIsConnectedByA2dp != 0 || iIsConnectedByHfp != 0) {
            return zDisconnectFromHfp;
        }
        b(bluetoothDevice, 0);
        return true;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean disconnectFromA2dp(BluetoothDevice bluetoothDevice) {
        if (a("disconnectFromA2dp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        JL_Log.d(this.TAG, "disconnectFromA2dp", CommonUtil.formatString("device : %s, a2dpState : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBtConnection(iIsConnectedByA2dp)));
        if (iIsConnectedByA2dp == 1) {
            JL_Log.d(this.TAG, "disconnectFromA2dp", "A2DP is connecting.");
            return false;
        }
        if (iIsConnectedByA2dp != 2) {
            a(bluetoothDevice, 0);
            return true;
        }
        boolean zDisconnectDeviceA2dp = BluetoothUtil.disconnectDeviceA2dp(this.mContext, this.f5113c, bluetoothDevice);
        n.v("disconnectDeviceA2dp : ", zDisconnectDeviceA2dp, this.TAG, "disconnectFromA2dp");
        return zDisconnectDeviceA2dp;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean disconnectFromHfp(BluetoothDevice bluetoothDevice) {
        if (b("disconnectFromHfp", bluetoothDevice)) {
            return false;
        }
        int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
        JL_Log.d(this.TAG, "disconnectFromHfp", CommonUtil.formatString("device : %s, deviceHfpStatus : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBtConnection(iIsConnectedByHfp)));
        if (iIsConnectedByHfp == 1) {
            JL_Log.d(this.TAG, "disconnectFromHfp", "HFP is connecting.");
            return false;
        }
        if (iIsConnectedByHfp != 2) {
            c(bluetoothDevice, 0);
            return true;
        }
        boolean zDisconnectDeviceHfp = BluetoothUtil.disconnectDeviceHfp(this.mContext, this.f5112b, bluetoothDevice);
        n.v("disconnectDeviceHfp : ", zDisconnectDeviceHfp, this.TAG, "disconnectFromHfp");
        return zDisconnectDeviceHfp;
    }

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public BluetoothDevice getActivityBluetoothDevice() {
        return BluetoothUtil.getActivityDevice(this.mContext, this.f5113c);
    }

    public BluetoothA2dp getBluetoothA2dp() {
        return this.f5113c;
    }

    public BluetoothHeadset getBluetoothHfp() {
        return this.f5112b;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public BluetoothDevice getConnectingBrEdrDevice() {
        return this.f5117h;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.CLASSIC_FUNCTION;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 26145) {
            Object obj = message.obj;
            if (!(obj instanceof BluetoothDevice)) {
                return false;
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
            JL_Log.d(this.TAG, "MSG_CONNECT_EDR_TIMEOUT", "device : " + printDeviceInfo(bluetoothDevice));
            if (isConnectedByProfile(bluetoothDevice) != 2) {
                b(bluetoothDevice, 0);
            }
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean isBrEdrConnecting() {
        return getConnectingBrEdrDevice() != null;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public int isConnectedByA2dp(BluetoothDevice bluetoothDevice) {
        if (a("isConnectedByA2dp", bluetoothDevice)) {
            return 0;
        }
        List<BluetoothDevice> connectedDevices = this.f5113c.getConnectedDevices();
        if (connectedDevices != null) {
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    return 2;
                }
            }
        }
        return this.f5113c.getConnectionState(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public int isConnectedByHfp(BluetoothDevice bluetoothDevice) {
        if (b("isConnectedByHfp", bluetoothDevice)) {
            return 0;
        }
        List<BluetoothDevice> connectedDevices = this.f5112b.getConnectedDevices();
        if (connectedDevices != null) {
            Iterator<BluetoothDevice> it = connectedDevices.iterator();
            while (it.hasNext()) {
                if (it.next().getAddress().equals(bluetoothDevice.getAddress())) {
                    return 2;
                }
            }
        }
        return this.f5112b.getConnectionState(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    @SuppressLint({"MissingPermission"})
    public int isConnectedByProfile(BluetoothDevice bluetoothDevice) {
        int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
        return iIsConnectedByA2dp != 2 ? isConnectedByHfp(bluetoothDevice) : iIsConnectedByA2dp;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public void removeOnBrEdrListener(OnBrEdrListener onBrEdrListener) {
        this.f5115e.removeListener(onBrEdrListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBrEdr
    public boolean setActivityBluetoothDevice(BluetoothDevice bluetoothDevice) {
        List<BluetoothDevice> connectedDevices;
        if (bluetoothDevice == null || this.f5113c == null || !CommonUtil.checkHasConnectPermission(this.mContext) || (connectedDevices = this.f5113c.getConnectedDevices()) == null || !connectedDevices.contains(bluetoothDevice)) {
            return false;
        }
        return BluetoothUtil.setActivityDevice(this.mContext, this.f5113c, bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public /* bridge */ /* synthetic */ void setBluetoothOption(BluetoothOption bluetoothOption) {
        super.setBluetoothOption(bluetoothOption);
    }

    public final void c(BluetoothDevice bluetoothDevice, int i3) {
        JL_Log.d(this.TAG, "onHfpStatus", CommonUtil.formatString("device : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBtConnection(i3)));
        this.f5115e.onHfpStatus(bluetoothDevice, i3);
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingBrEdrDevice())) {
            if (i3 == 0) {
                b(bluetoothDevice, 0);
                return;
            }
            if (i3 == 2) {
                int iIsConnectedByA2dp = isConnectedByA2dp(bluetoothDevice);
                JL_Log.d(this.TAG, "onHfpStatus", "hfp is connected, a2dp status = " + BluetoothUtil.printBtConnection(iIsConnectedByA2dp));
                if (iIsConnectedByA2dp == 2) {
                    b(bluetoothDevice, 2);
                    return;
                }
                if (iIsConnectedByA2dp == 0) {
                    if (!BluetoothUtil.deviceHasA2dp(this.mContext, bluetoothDevice)) {
                        b(bluetoothDevice, 2);
                    } else {
                        if (connectByProfiles(bluetoothDevice)) {
                            return;
                        }
                        b(bluetoothDevice, 0);
                    }
                }
            }
        }
    }

    public final void b() {
        if (this.f5118i != null) {
            getContext().unregisterReceiver(this.f5118i);
            this.f5118i = null;
        }
    }

    public final boolean b(String str, BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid(str, bluetoothDevice)) {
            return true;
        }
        if (this.f5112b != null) {
            return false;
        }
        JL_Log.w(this.TAG, str, "The HFP service has not been initialized yet");
        return true;
    }

    public final void a(Context context) {
        if (context == null) {
            return;
        }
        BluetoothAdapter bluetoothAdapter = this.f5111a;
        if (bluetoothAdapter == null) {
            JL_Log.e(this.TAG, "initBrEdrService", "Device does not support Bluetooth function.");
            return;
        }
        if (this.f5113c == null && !this.f) {
            try {
                this.f = bluetoothAdapter.getProfileProxy(context, this.f5119j, 2);
            } catch (Exception e7) {
                e7.printStackTrace();
                this.f = false;
            }
            if (!this.f) {
                JL_Log.e(this.TAG, "initBrEdrService", "Failed to initialize A2DP management.");
            }
        }
        if (this.f5112b != null || this.f5116g) {
            return;
        }
        try {
            this.f5116g = this.f5111a.getProfileProxy(context, this.f5119j, 1);
        } catch (Exception e8) {
            e8.printStackTrace();
            this.f5116g = false;
        }
        if (this.f5116g) {
            return;
        }
        JL_Log.e(this.TAG, "initBrEdrService", "Failed to initialize HFP management.");
    }

    public final void b(BluetoothDevice bluetoothDevice, int i3) {
        BluetoothDevice connectingBrEdrDevice;
        JL_Log.d(this.TAG, "onBrEdrConnection", CommonUtil.formatString("device : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBtConnection(i3)));
        if (i3 != 1 && ((connectingBrEdrDevice = getConnectingBrEdrDevice()) == null || bluetoothDevice == null || BluetoothUtil.deviceEquals(bluetoothDevice, connectingBrEdrDevice))) {
            a((BluetoothDevice) null);
            removeTimeTask(f5110l);
        }
        this.f5115e.onBrEdrConnection(bluetoothDevice, i3);
    }

    public boolean disconnectFromA2dp(String str) {
        return disconnectFromA2dp(BluetoothUtil.getRemoteDevice(str));
    }

    public boolean disconnectFromHfp(String str) {
        return disconnectFromHfp(BluetoothUtil.getRemoteDevice(str));
    }

    public boolean connectByA2dp(String str) {
        return connectByA2dp(BluetoothUtil.getRemoteDevice(str));
    }

    public boolean connectByHfp(String str) {
        return connectByHfp(BluetoothUtil.getRemoteDevice(str));
    }

    public final void a() {
        if (this.f5118i == null) {
            this.f5118i = new BluetoothHandFreeReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.CONNECTION_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.a2dp.profile.action.PLAYING_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.headset.profile.action.CONNECTION_STATE_CHANGED");
            getContext().registerReceiver(this.f5118i, intentFilter);
        }
    }

    public final boolean a(String str, BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid(str, bluetoothDevice)) {
            return true;
        }
        if (this.f5113c != null) {
            return false;
        }
        JL_Log.w(this.TAG, str, "The A2DP service has not been initialized yet");
        return true;
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        this.f5117h = bluetoothDevice;
    }

    public final void a(boolean z4, int i3, BluetoothProfile bluetoothProfile) {
        this.f5115e.onEdrService(z4, i3, bluetoothProfile);
    }

    public final void a(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        this.f5115e.onDeviceUuids(bluetoothDevice, parcelUuidArr);
        if (!BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingBrEdrDevice()) || connectByProfiles(bluetoothDevice)) {
            return;
        }
        b(bluetoothDevice, 0);
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        JL_Log.d(this.TAG, "onA2dpStatus", CommonUtil.formatString("device : %s, status : %s", printDeviceInfo(bluetoothDevice), BluetoothUtil.printBtConnection(i3)));
        this.f5115e.onA2dpStatus(bluetoothDevice, i3);
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getConnectingBrEdrDevice())) {
            if (i3 == 0) {
                b(bluetoothDevice, 0);
                return;
            }
            if (i3 == 2) {
                b(bluetoothDevice, 2);
                int iIsConnectedByHfp = isConnectedByHfp(bluetoothDevice);
                JL_Log.d(this.TAG, "onA2dpStatus", "a2dp is connected, hfp status = " + BluetoothUtil.printBtConnection(iIsConnectedByHfp));
                if (iIsConnectedByHfp == 0) {
                    connectByProfiles(bluetoothDevice);
                }
            }
        }
    }
}
