package com.jieli.bluetooth.impl;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothSocket;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.os.ParcelUuid;
import android.os.SystemClock;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.spp.SppDevice;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.callback.OnBtSppListenerHelper;
import com.jieli.bluetooth.interfaces.OnThreadStateListener;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtSppListener;
import com.jieli.bluetooth.tool.spp.ConnectionSppThread;
import com.jieli.bluetooth.tool.spp.ReceiveSppDataThread;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothSpp extends BluetoothBase implements IBluetoothSpp {
    public static final int f = 41013;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5179g = 41014;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f5180h = "uuid";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f5181i = 500;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Map<String, SppDevice> f5182a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnBtSppListenerHelper f5183b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IBluetoothPair f5184c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ConnectionSppThread f5185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final OnBtDevicePairListener f5186e;

    public BluetoothSpp(Context context, IBluetoothPair iBluetoothPair, BluetoothOption bluetoothOption) {
        super(context, bluetoothOption);
        this.f5182a = Collections.synchronizedMap(new HashMap());
        OnBtDevicePairListener onBtDevicePairListener = new OnBtDevicePairListener() { // from class: com.jieli.bluetooth.impl.BluetoothSpp.3
            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onAdapterStatus(boolean z4, boolean z6) {
                if (z4) {
                    return;
                }
                BluetoothSpp.this.a();
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onBtDeviceBond(BluetoothDevice bluetoothDevice, int i3) {
                BluetoothSpp.this.a(bluetoothDevice, i3);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onDeviceUuids(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
                BluetoothSpp.this.a(bluetoothDevice, parcelUuidArr);
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener
            public void onPairError(BluetoothDevice bluetoothDevice, BaseError baseError) {
                BluetoothSpp.this.a(bluetoothDevice, 10);
            }
        };
        this.f5186e = onBtDevicePairListener;
        IBluetoothPair iBluetoothPair2 = (IBluetoothPair) CommonUtil.checkNotNull(iBluetoothPair);
        this.f5184c = iBluetoothPair2;
        iBluetoothPair2.addOnBtDevicePairListener(onBtDevicePairListener);
        this.f5183b = new OnBtSppListenerHelper();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public void addOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.f5183b.addListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    @SuppressLint({"MissingPermission"})
    public int connectSPPDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice connectedSPPDevice;
        if (checkBtEnvIsInvalid("connectSPPDevice", bluetoothDevice)) {
            return 4113;
        }
        JL_Log.d(this.TAG, "connectSPPDevice", "device : " + printDeviceInfo(bluetoothDevice));
        BluetoothDevice sppConnectingDevice = getSppConnectingDevice();
        if (sppConnectingDevice != null) {
            JL_Log.i(this.TAG, "connectSPPDevice", CommonUtil.formatString("Device(%s) is connecting.", printDeviceInfo(sppConnectingDevice)));
            return ErrorCode.SUB_ERR_SPP_CONNECTING;
        }
        boolean zTryToPair = true;
        if (isConnectedSppDevice(bluetoothDevice)) {
            c(bluetoothDevice, 1);
            return 0;
        }
        UUID sppUUID = this.mBluetoothOption.getSppUUID();
        if (sppUUID == null) {
            JL_Log.i(this.TAG, "connectSPPDevice", "UUID is null.");
            return 4097;
        }
        if (!this.mBluetoothOption.isUseMultiDevice() && (connectedSPPDevice = getConnectedSPPDevice()) != null && !BluetoothUtil.deviceEquals(connectedSPPDevice, bluetoothDevice)) {
            disconnectSPPDevice(connectedSPPDevice);
            SystemClock.sleep(300L);
        }
        SppDevice sppDeviceB = b(bluetoothDevice);
        if (sppDeviceB == null) {
            sppDeviceB = new SppDevice(bluetoothDevice);
            this.f5182a.put(bluetoothDevice.getAddress(), sppDeviceB);
        }
        startTimeoutTask(f, bluetoothDevice, 40000L);
        b(bluetoothDevice, 3);
        boolean zIsPaired = this.f5184c.isPaired(bluetoothDevice);
        n.v("isPaired : ", zIsPaired, this.TAG, "connectSPPDevice");
        if (!zIsPaired) {
            zTryToPair = this.f5184c.tryToPair(bluetoothDevice);
            sppDeviceB.setWaitingBoundState(zTryToPair);
            n.v("tryToPair : ", zTryToPair, this.TAG, "connectSPPDevice");
        } else if (bluetoothDevice.getUuids() == null || !BluetoothUtil.deviceHasProfile(this.mContext, bluetoothDevice, sppUUID)) {
            boolean zFetchUuidsWithSdp = bluetoothDevice.fetchUuidsWithSdp();
            sppDeviceB.setWaitingUUID(true);
            n.v("fetchUuidsWithSdp : ", zFetchUuidsWithSdp, this.TAG, "connectSPPDevice");
            zTryToPair = zFetchUuidsWithSdp;
        } else {
            a(bluetoothDevice, 0L);
        }
        if (zTryToPair) {
            return 0;
        }
        b(bluetoothDevice, 2);
        return ErrorCode.SUB_ERR_REFLECT_WAY;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public void destroy() {
        super.destroy();
        this.f5184c.removeOnBtDevicePairListener(this.f5186e);
        this.f5183b.release();
        b();
        a();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean disconnectSPPDevice(BluetoothDevice bluetoothDevice) {
        JL_Log.d(this.TAG, "disconnectSPPDevice", "device : " + printDeviceInfo(bluetoothDevice));
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice())) {
            b();
            a(bluetoothDevice);
            b(bluetoothDevice, 0);
            return true;
        }
        boolean zA = a(bluetoothDevice);
        if (zA) {
            b(bluetoothDevice, 0);
        }
        return zA;
    }

    public void finalize() throws Throwable {
        destroy();
        super.finalize();
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ BluetoothOption getBluetoothOption() {
        return super.getBluetoothOption();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public BluetoothDevice getConnectedSPPDevice() {
        for (SppDevice sppDevice : this.f5182a.values()) {
            if (sppDevice.isSppConnected() && sppDevice.isUsing()) {
                return sppDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public List<BluetoothDevice> getConnectedSppDevices() {
        ArrayList arrayList = new ArrayList();
        for (SppDevice sppDevice : this.f5182a.values()) {
            if (sppDevice.isSppConnected()) {
                arrayList.add(sppDevice.getDevice());
            }
        }
        return arrayList;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public /* bridge */ /* synthetic */ Context getContext() {
        return super.getContext();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.SPP_FUNCTION;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public BluetoothDevice getSppConnectingDevice() {
        for (SppDevice sppDevice : this.f5182a.values()) {
            if (sppDevice.isSppConnecting()) {
                return sppDevice.getDevice();
            }
        }
        return null;
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public boolean handleTaskMessage(Message message) {
        int i3 = message.what;
        if (i3 == 41013) {
            Object obj = message.obj;
            if (!(obj instanceof BluetoothDevice)) {
                return false;
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
            JL_Log.d(this.TAG, "MSG_CONNECT_SPP_TIMEOUT", "device : " + printDeviceInfo(bluetoothDevice));
            if (!disconnectSPPDevice(bluetoothDevice)) {
                b(bluetoothDevice, 0);
            }
        } else if (i3 == 41014) {
            Object obj2 = message.obj;
            if (!(obj2 instanceof BluetoothDevice)) {
                return false;
            }
            BluetoothDevice bluetoothDevice2 = (BluetoothDevice) obj2;
            UUID sppUUID = message.getData() != null ? (UUID) message.getData().getSerializable(f5180h) : null;
            if (sppUUID == null) {
                sppUUID = getBluetoothOption().getSppUUID();
            }
            b(bluetoothDevice2, sppUUID);
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean isConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        SppDevice sppDeviceB = b(bluetoothDevice);
        if (sppDeviceB == null) {
            return false;
        }
        return sppDeviceB.isSppConnected();
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public boolean isSppConnecting() {
        return getSppConnectingDevice() != null;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public void removeOnBtSppListener(OnBtSppListener onBtSppListener) {
        this.f5183b.removeListener(onBtSppListener);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public /* bridge */ /* synthetic */ void setBluetoothOption(BluetoothOption bluetoothOption) {
        super.setBluetoothOption(bluetoothOption);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public void setConnectedSppDevice(BluetoothDevice bluetoothDevice) {
        BluetoothDevice connectedSPPDevice = getConnectedSPPDevice();
        if (bluetoothDevice == null || BluetoothUtil.deviceEquals(connectedSPPDevice, bluetoothDevice)) {
            return;
        }
        SppDevice sppDeviceB = b(connectedSPPDevice);
        if (sppDeviceB != null) {
            sppDeviceB.setUsing(false);
        }
        SppDevice sppDeviceB2 = b(bluetoothDevice);
        if (sppDeviceB2 != null) {
            sppDeviceB2.setUsing(true);
            this.f5183b.onSwitchSppDevice(bluetoothDevice);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public synchronized boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return writeDataToSppDevice(bluetoothDevice, getBluetoothOption().getSppUUID(), bArr);
    }

    private void c(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return;
        }
        this.f5182a.remove(bluetoothDevice.getAddress());
        List<BluetoothDevice> connectedSppDevices = getConnectedSppDevices();
        if (connectedSppDevices.isEmpty()) {
            setConnectedSppDevice(null);
        } else if (BluetoothUtil.deviceEquals(bluetoothDevice, getConnectedSPPDevice())) {
            setConnectedSppDevice(connectedSppDevices.get(connectedSppDevices.size() - 1));
        }
    }

    public final SppDevice b(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return null;
        }
        return this.f5182a.get(bluetoothDevice.getAddress());
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothSpp
    public synchronized boolean writeDataToSppDevice(BluetoothDevice bluetoothDevice, UUID uuid, byte[] bArr) {
        if (bluetoothDevice != null && bArr != null) {
            if (bArr.length != 0) {
                if (uuid == null) {
                    JL_Log.w(this.TAG, "writeDataToSppDevice", "sppUUID is null.");
                    return false;
                }
                BluetoothSocket bluetoothSocketA = a(bluetoothDevice, uuid);
                if (bluetoothSocketA == null || !bluetoothSocketA.isConnected()) {
                    JL_Log.w(this.TAG, "writeDataToSppDevice", "spp socket is close.");
                    return false;
                }
                try {
                    bluetoothSocketA.getOutputStream().write(bArr);
                    JL_Log.d(this.TAG, "writeDataToSppDevice", CommonUtil.formatString(">>> Successfully sent data to device(%s).\n %s", bluetoothDevice, CHexConver.byte2HexStr(bArr)));
                    return true;
                } catch (Exception e7) {
                    JL_Log.w(this.TAG, "writeDataToSppDevice", "IO exception : " + e7);
                    e7.printStackTrace();
                    return false;
                }
            }
        }
        JL_Log.w(this.TAG, "writeDataToSppDevice", "Invalid parameter. device : " + bluetoothDevice);
        return false;
    }

    public final void b(BluetoothDevice bluetoothDevice, UUID uuid) {
        if (bluetoothDevice == null || this.f5185d != null) {
            return;
        }
        ConnectionSppThread connectionSppThread = new ConnectionSppThread(getContext(), bluetoothDevice, uuid, new OnThreadStateListener() { // from class: com.jieli.bluetooth.impl.BluetoothSpp.1
            @Override // com.jieli.bluetooth.interfaces.OnThreadStateListener
            public void onEnd(long j2, String str) {
                if (BluetoothSpp.this.f5185d == null || BluetoothSpp.this.f5185d.getId() != j2) {
                    return;
                }
                BluetoothSpp.this.f5185d = null;
            }

            @Override // com.jieli.bluetooth.interfaces.OnThreadStateListener
            public void onStart(long j2, String str) {
            }
        }, new ConnectionSppThread.OnSppConnectionListener() { // from class: com.jieli.bluetooth.impl.c
            @Override // com.jieli.bluetooth.tool.spp.ConnectionSppThread.OnSppConnectionListener
            public final void onConnection(BluetoothDevice bluetoothDevice2, UUID uuid2, int i3, BluetoothSocket bluetoothSocket) {
                this.f5219a.a(bluetoothDevice2, uuid2, i3, bluetoothSocket);
            }
        });
        this.f5185d = connectionSppThread;
        connectionSppThread.start();
    }

    public final BluetoothSocket a(BluetoothDevice bluetoothDevice, UUID uuid) {
        SppDevice sppDeviceB = b(bluetoothDevice);
        if (sppDeviceB == null || uuid == null) {
            return null;
        }
        return sppDeviceB.getSocket(uuid);
    }

    public final void b() {
        ConnectionSppThread connectionSppThread = this.f5185d;
        if (connectionSppThread != null) {
            connectionSppThread.stopThread();
            this.f5185d = null;
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, long j2) {
        this.mHandler.removeMessages(f5179g);
        Bundle bundle = new Bundle();
        bundle.putSerializable(f5180h, getBluetoothOption().getSppUUID());
        Message messageObtainMessage = this.mHandler.obtainMessage(f5179g, bluetoothDevice);
        messageObtainMessage.setData(bundle);
        this.mHandler.sendMessageDelayed(messageObtainMessage, j2);
    }

    public final void b(BluetoothDevice bluetoothDevice, int i3) {
        UUID sppUUID;
        int connection;
        SppDevice sppDeviceB = b(bluetoothDevice);
        if (sppDeviceB == null || (connection = sppDeviceB.getConnection((sppUUID = getBluetoothOption().getSppUUID()))) == i3) {
            return;
        }
        JL_Log.d(this.TAG, "notifySppState", CommonUtil.formatString("device : %s, uuid : %s, status : %s, prevStatus : %s", bluetoothDevice, sppUUID, BluetoothUtil.printConnectionState(i3), BluetoothUtil.printConnectionState(connection)));
        if (i3 != 3) {
            if (BluetoothUtil.deviceEquals(getSppConnectingDevice(), bluetoothDevice)) {
                removeTimeTask(f);
                this.mHandler.removeMessages(f5179g);
            }
            if (i3 == 0 || i3 == 2) {
                c(bluetoothDevice);
            }
        }
        sppDeviceB.setConnection(sppUUID, i3);
        c(bluetoothDevice, i3);
    }

    public final void c(BluetoothDevice bluetoothDevice, int i3) {
        this.f5183b.onSppConnection(bluetoothDevice, i3);
    }

    public final void a(BluetoothDevice bluetoothDevice, UUID uuid, int i3, BluetoothSocket bluetoothSocket) {
        SppDevice sppDeviceB = b(bluetoothDevice);
        if (sppDeviceB == null) {
            return;
        }
        sppDeviceB.getConnectingUUIDList().remove(uuid);
        if (i3 == 1) {
            ReceiveSppDataThread receiveSppDataThread = new ReceiveSppDataThread(bluetoothDevice, uuid, bluetoothSocket, new ReceiveSppDataThread.OnRecvSppDataListener() { // from class: com.jieli.bluetooth.impl.BluetoothSpp.2
                @Override // com.jieli.bluetooth.tool.spp.ReceiveSppDataThread.OnRecvSppDataListener
                public void onRecvSppData(long j2, BluetoothDevice bluetoothDevice2, UUID uuid2, byte[] bArr) {
                    JL_Log.d(BluetoothSpp.this.TAG, "onRecvSppData", CommonUtil.formatString("<<< receive data from device(%s).\n %s", bluetoothDevice2, CHexConver.byte2HexStr(bArr)));
                    BluetoothSpp.this.f5183b.onSppDataNotify(bluetoothDevice2, BluetoothSpp.this.mBluetoothOption.getSppUUID(), bArr);
                }

                @Override // com.jieli.bluetooth.tool.spp.ReceiveSppDataThread.OnRecvSppDataListener
                public void onThreadStart(long j2, UUID uuid2) {
                }

                @Override // com.jieli.bluetooth.tool.spp.ReceiveSppDataThread.OnRecvSppDataListener
                public void onThreadStop(long j2, int i6, BluetoothDevice bluetoothDevice2, UUID uuid2) {
                    BluetoothSpp bluetoothSpp = BluetoothSpp.this;
                    JL_Log.w(bluetoothSpp.TAG, "onThreadStop", CommonUtil.formatString("device : %s, reason : %d", bluetoothSpp.printDeviceInfo(bluetoothDevice2), Integer.valueOf(i6)));
                    BluetoothSpp.this.disconnectSPPDevice(bluetoothDevice2);
                }
            });
            receiveSppDataThread.start();
            sppDeviceB.setReceiveSppDataThread(receiveSppDataThread);
        }
        b(bluetoothDevice, i3);
    }

    public final boolean a(BluetoothDevice bluetoothDevice) {
        SppDevice sppDeviceB;
        if (checkBtEnvIsInvalid("disconnectSpp", false, bluetoothDevice) || (sppDeviceB = b(bluetoothDevice)) == null) {
            return false;
        }
        JL_Log.d(this.TAG, "disconnectSpp", sppDeviceB.toString());
        if (!sppDeviceB.isSppConnected()) {
            JL_Log.i(this.TAG, "disconnectSpp", "device is not connected device.");
            return true;
        }
        Iterator<UUID> it = sppDeviceB.getUuidStateMap().keySet().iterator();
        while (it.hasNext()) {
            BluetoothSocket socket = sppDeviceB.getSocket(it.next());
            if (socket != null) {
                try {
                    socket.close();
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        JL_Log.d(this.TAG, "clearDevices", "");
        Iterator<BluetoothDevice> it = getConnectedSppDevices().iterator();
        while (it.hasNext()) {
            disconnectSPPDevice(it.next());
        }
        this.f5182a.clear();
        setConnectedSppDevice(null);
    }

    public final void a(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
        SppDevice sppDeviceB;
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice()) && (sppDeviceB = b(bluetoothDevice)) != null && sppDeviceB.isWaitingUUID()) {
            JL_Log.d(this.TAG, "handleDeviceUuids", CommonUtil.formatString("Successfully obtained the UUID list[%d] for the device[%s].", Integer.valueOf(parcelUuidArr.length), bluetoothDevice));
            a(bluetoothDevice, 500L);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3) {
        SppDevice sppDeviceB;
        if (BluetoothUtil.deviceEquals(bluetoothDevice, getSppConnectingDevice()) && (sppDeviceB = b(bluetoothDevice)) != null && sppDeviceB.isWaitingBoundState()) {
            JL_Log.d(this.TAG, "handleDeviceBoundState", "device : " + printDeviceInfo(bluetoothDevice) + ", status : " + BluetoothUtil.printBoundState(i3));
            if (i3 == 10) {
                b(bluetoothDevice, 2);
            } else {
                if (i3 != 12) {
                    return;
                }
                startTimeoutTask(f, bluetoothDevice, 30000L);
                a(bluetoothDevice, 500L);
            }
        }
    }
}
