package com.jieli.bluetooth.impl;

import a3.n;
import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothManager;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Message;
import android.os.ParcelUuid;
import android.os.Parcelable;
import android.text.TextUtils;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.callback.OnBtDevicePairListenerHelper;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair;
import com.jieli.bluetooth.interfaces.bluetooth.OnBtDevicePairListener;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothPair extends BluetoothBase implements IBluetoothPair {
    public static final int f = 8212;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OnBtDevicePairListenerHelper f5164a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final BluetoothAdapter f5165b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile BluetoothDevice f5166c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public BluetoothPairReceiver f5167d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public PairBtDeviceThread f5168e;

    public class BluetoothPairReceiver extends BroadcastReceiver {
        public BluetoothPairReceiver() {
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
                case "android.bluetooth.adapter.action.STATE_CHANGED":
                    int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", -1);
                    int intExtra2 = intent.getIntExtra("android.bluetooth.adapter.extra.PREVIOUS_STATE", -1);
                    if (intExtra != -1) {
                        if (intExtra2 == -1 || intExtra2 != intExtra) {
                            JL_Log.d(BluetoothPair.this.TAG, "ACTION_STATE_CHANGED", "prevState : " + intExtra2 + ", state : " + intExtra);
                            if (intExtra == 10) {
                                BluetoothDevice bluetoothDevice = BluetoothPair.this.f5166c;
                                BluetoothPair.this.c();
                                if (bluetoothDevice != null) {
                                    BluetoothPair.this.a(bluetoothDevice, new BaseError(1, 4099, ErrorCode.code2Msg(4099)));
                                }
                            } else if (intExtra == 11 || intExtra == 13) {
                            }
                            BluetoothPair.this.f5164a.onAdapterStatus(intExtra == 12, BluetoothUtil.hasBle(BluetoothPair.this.getContext()));
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.UUID":
                    BluetoothDevice bluetoothDevice2 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice2 != null) {
                        Parcelable[] parcelableArrayExtra = intent.getParcelableArrayExtra("android.bluetooth.device.extra.UUID");
                        if (parcelableArrayExtra == null) {
                            JL_Log.d(BluetoothPair.this.TAG, "ACTION_UUID", "no uuids");
                            BluetoothPair.this.f5164a.onDeviceUuids(bluetoothDevice2, new ParcelUuid[0]);
                        } else {
                            ParcelUuid[] parcelUuidArr = new ParcelUuid[parcelableArrayExtra.length];
                            StringBuilder sb = new StringBuilder("\n┌--------------------------\n");
                            for (int i3 = 0; i3 < parcelableArrayExtra.length; i3++) {
                                ParcelUuid parcelUuidFromString = ParcelUuid.fromString(parcelableArrayExtra[i3].toString());
                                parcelUuidArr[i3] = parcelUuidFromString;
                                sb.append(CommonUtil.formatString("├ uuid[%s] \n", parcelUuidFromString.toString()));
                            }
                            sb.append("└--------------------------\n");
                            JL_Log.d(BluetoothPair.this.TAG, "ACTION_UUID", sb.toString());
                            BluetoothPair.this.f5164a.onDeviceUuids(bluetoothDevice2, parcelUuidArr);
                        }
                        break;
                    }
                    break;
                case "android.bluetooth.device.action.BOND_STATE_CHANGED":
                    BluetoothDevice bluetoothDevice3 = (BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE");
                    if (bluetoothDevice3 != null) {
                        int bondState = bluetoothDevice3.getBondState();
                        JL_Log.i(BluetoothPair.this.TAG, "ACTION_BOND_STATE_CHANGED", "device : " + BluetoothPair.this.printDeviceInfo(bluetoothDevice3) + ", bound : " + BluetoothUtil.printBoundState(bondState));
                        if (bondState == 10 || bondState == 12) {
                            BluetoothPair.this.d(bluetoothDevice3);
                            BluetoothPair.this.e(bluetoothDevice3);
                        }
                        BluetoothPair.this.f5164a.onBtDeviceBond(bluetoothDevice3, bondState);
                        break;
                    }
                    break;
            }
        }
    }

    public class PairBtDeviceThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f5170a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5171b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public boolean f5172c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f5173d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final LinkedBlockingQueue<PairTask> f5174e;
        public BluetoothDevice f;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            JL_Log.d(BluetoothPair.this.TAG, this.f5170a, "start.");
            this.f5171b = true;
            synchronized (this.f5174e) {
                while (this.f5171b) {
                    boolean z4 = false;
                    this.f5173d = false;
                    this.f = null;
                    if (this.f5174e.isEmpty()) {
                        this.f5172c = true;
                        JL_Log.d(BluetoothPair.this.TAG, this.f5170a, "Task queue is empty, wait ...");
                        try {
                            this.f5174e.wait();
                        } catch (InterruptedException e7) {
                            e7.printStackTrace();
                        }
                    } else {
                        this.f5172c = false;
                        PairTask pairTaskPeek = this.f5174e.peek();
                        if (pairTaskPeek != null) {
                            this.f = pairTaskPeek.getDevice();
                            if (pairTaskPeek.getOp() == 0) {
                                if (BluetoothPair.this.pair(this.f, pairTaskPeek.getPairWay()) == 0) {
                                    z4 = true;
                                }
                            } else if (BluetoothPair.this.unPair(this.f) == 0) {
                                z4 = true;
                            }
                            JL_Log.d(BluetoothPair.this.TAG, this.f5170a, CommonUtil.formatString("task : %s,  ret : %s", pairTaskPeek, Boolean.valueOf(z4)));
                            if (z4) {
                                this.f5173d = true;
                                JL_Log.d(BluetoothPair.this.TAG, this.f5170a, "Waiting for system callback");
                                try {
                                    this.f5174e.wait(30000L);
                                } catch (InterruptedException e8) {
                                    e8.printStackTrace();
                                }
                                JL_Log.i(BluetoothPair.this.TAG, this.f5170a, "System callback, notify and poll .");
                            } else {
                                BluetoothPair bluetoothPair = BluetoothPair.this;
                                BluetoothDevice bluetoothDevice = this.f;
                                bluetoothPair.a(bluetoothDevice, new BaseError(1, 4102, bluetoothDevice == null ? "" : bluetoothDevice.getAddress()));
                            }
                        }
                        this.f5174e.poll();
                    }
                }
            }
            this.f5174e.clear();
            BluetoothPair.this.f5168e = null;
            JL_Log.i(BluetoothPair.this.TAG, this.f5170a, "stop.");
        }

        public PairBtDeviceThread() {
            super("PairBtDeviceThread");
            this.f5170a = PairBtDeviceThread.class.getSimpleName();
            this.f5174e = new LinkedBlockingQueue<>();
        }

        public final boolean a(PairTask pairTask) {
            boolean z4;
            if (pairTask != null) {
                try {
                    this.f5174e.put(pairTask);
                    z4 = true;
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                    z4 = false;
                }
            } else {
                z4 = false;
            }
            if (z4 && this.f5174e.size() == 1 && this.f5172c && !this.f5173d) {
                this.f5172c = false;
                synchronized (this.f5174e) {
                    JL_Log.d(BluetoothPair.this.TAG, "addPairTask", "notify");
                    this.f5174e.notify();
                }
            }
            return z4;
        }

        public final void a(BluetoothDevice bluetoothDevice) {
            if (bluetoothDevice == null || BluetoothUtil.deviceEquals(this.f, bluetoothDevice)) {
                synchronized (this.f5174e) {
                    try {
                        if (this.f5173d) {
                            if (this.f5172c) {
                                this.f5174e.notifyAll();
                            } else {
                                this.f5174e.notify();
                            }
                        } else if (this.f5172c) {
                            this.f5174e.notify();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        public final void a() {
            JL_Log.i(BluetoothPair.this.TAG, "stopThread", ">>>");
            this.f5171b = false;
            this.f = null;
            a((BluetoothDevice) null);
        }
    }

    public static class PairTask {
        public static final int OP_CANCEL_PAIR = 1;
        public static final int OP_PAIR = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f5176a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BluetoothDevice f5177b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5178c = 0;

        public PairTask(int i3, BluetoothDevice bluetoothDevice) {
            this.f5176a = i3;
            this.f5177b = bluetoothDevice;
        }

        public BluetoothDevice getDevice() {
            return this.f5177b;
        }

        public int getOp() {
            return this.f5176a;
        }

        public int getPairWay() {
            return this.f5178c;
        }

        public PairTask setPairWay(int i3) {
            this.f5178c = i3;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("PairTask{op=");
            sb.append(this.f5176a);
            sb.append(", device=");
            sb.append(this.f5177b);
            sb.append(", pairWay=");
            return n.k(sb, this.f5178c, '}');
        }
    }

    public BluetoothPair(Context context, BluetoothOption bluetoothOption) {
        super(context, bluetoothOption);
        this.f5164a = new OnBtDevicePairListenerHelper();
        BluetoothManager bluetoothManager = (BluetoothManager) context.getSystemService(BluetoothConstant.BLUETOOTH_MANAGER);
        if (bluetoothManager != null) {
            this.f5165b = bluetoothManager.getAdapter();
        } else {
            this.f5165b = BluetoothAdapter.getDefaultAdapter();
        }
        a();
        b();
    }

    private void d() {
        if (this.f5167d != null) {
            getContext().unregisterReceiver(this.f5167d);
            this.f5167d = null;
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public void addOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.f5164a.addListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public void destroy() {
        super.destroy();
        d();
        c();
        this.f5164a.release();
        this.mHandler.removeCallbacksAndMessages(null);
    }

    public final void e(BluetoothDevice bluetoothDevice) {
        PairBtDeviceThread pairBtDeviceThread = this.f5168e;
        if (pairBtDeviceThread != null) {
            pairBtDeviceThread.a(bluetoothDevice);
        }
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

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public String getFunctionType() {
        return BluetoothConstant.BOUND_FUNCTION;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public List<BluetoothDevice> getPairedDevices() {
        return BluetoothUtil.getPairedDevices(getContext());
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase
    public boolean handleTaskMessage(Message message) {
        if (message.what == 8212) {
            Object obj = message.obj;
            if (!(obj instanceof BluetoothDevice)) {
                return false;
            }
            BluetoothDevice bluetoothDevice = (BluetoothDevice) obj;
            e(bluetoothDevice);
            a(bluetoothDevice, new BaseError(3, 12291, bluetoothDevice.getAddress()));
        }
        return super.handleTaskMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public boolean isPaired(BluetoothDevice bluetoothDevice) {
        return (checkBtEnvIsInvalid("isPaired", bluetoothDevice) || bluetoothDevice == null || 12 != bluetoothDevice.getBondState()) ? false : true;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public boolean isPairing(BluetoothDevice bluetoothDevice) {
        return (checkBtEnvIsInvalid("isPairing", bluetoothDevice) || bluetoothDevice == null || 11 != bluetoothDevice.getBondState()) ? false : true;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    @SuppressLint({"MissingPermission"})
    public int pair(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("pair", bluetoothDevice)) {
            return 4113;
        }
        return pair(bluetoothDevice, a(bluetoothDevice));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public void removeOnBtDevicePairListener(OnBtDevicePairListener onBtDevicePairListener) {
        this.f5164a.removeListener(onBtDevicePairListener);
    }

    @Override // com.jieli.bluetooth.impl.BluetoothBase, com.jieli.bluetooth.interfaces.bluetooth.IBluetoothBase
    public /* bridge */ /* synthetic */ void setBluetoothOption(BluetoothOption bluetoothOption) {
        super.setBluetoothOption(bluetoothOption);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean tryToPair(BluetoothDevice bluetoothDevice) {
        return tryToPair(bluetoothDevice, a(bluetoothDevice));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean tryToUnPair(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        return a(new PairTask(1, bluetoothDevice));
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public int unPair(BluetoothDevice bluetoothDevice) {
        if (checkBtEnvIsInvalid("unPair", bluetoothDevice)) {
            return 4113;
        }
        boolean zRemoveBond = BluetoothUtil.removeBond(this.mContext, bluetoothDevice);
        JL_Log.d(this.TAG, "unPair", CommonUtil.formatString("device : %s, removeBond : %s ", printDeviceInfo(bluetoothDevice), Boolean.valueOf(zRemoveBond)));
        if (!zRemoveBond) {
            return 4102;
        }
        c(bluetoothDevice);
        return 0;
    }

    public final void c(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            a((BluetoothDevice) null, new BaseError(3, 4097, "param is error."));
        } else if (this.mHandler.hasMessages(8212)) {
            a(bluetoothDevice, new BaseError(3, 12298, "device is pairing."));
        } else {
            b(bluetoothDevice);
            startTimeoutTask(8212, bluetoothDevice, 30000L);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public boolean tryToPair(BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice == null) {
            return false;
        }
        return a(new PairTask(0, bluetoothDevice).setPairWay(i3));
    }

    public final void b(BluetoothDevice bluetoothDevice) {
        this.f5166c = bluetoothDevice;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothPair
    public int pair(BluetoothDevice bluetoothDevice, int i3) {
        boolean zCreateBond;
        if (checkBtEnvIsInvalid("pair", bluetoothDevice)) {
            return 4113;
        }
        if (i3 < 0 || i3 > 2) {
            i3 = 0;
        }
        if (i3 == 0) {
            zCreateBond = BluetoothUtil.createBond(this.mContext, bluetoothDevice);
            n.v("createBond ---> ", zCreateBond, this.TAG, "pair");
        } else {
            boolean zCreateBond2 = BluetoothUtil.createBond(this.mContext, bluetoothDevice, i3);
            JL_Log.d(this.TAG, "pair", "createBond pairWay = " + i3 + ", result : " + zCreateBond2);
            if (zCreateBond2) {
                zCreateBond = zCreateBond2;
            } else {
                zCreateBond = BluetoothUtil.createBond(this.mContext, bluetoothDevice);
                JL_Log.i(this.TAG, "pair", "Failed to pair with way, so createBond result : " + zCreateBond);
            }
        }
        if (!zCreateBond) {
            return ErrorCode.SUB_ERR_REFLECT_WAY;
        }
        c(bluetoothDevice);
        return 0;
    }

    public final void b() {
        if (this.f5168e == null) {
            PairBtDeviceThread pairBtDeviceThread = new PairBtDeviceThread();
            this.f5168e = pairBtDeviceThread;
            pairBtDeviceThread.start();
        }
    }

    public final void d(BluetoothDevice bluetoothDevice) {
        if (this.mHandler.hasMessages(8212) && BluetoothUtil.deviceEquals(bluetoothDevice, this.f5166c)) {
            removeTimeTask(8212);
            b((BluetoothDevice) null);
        }
    }

    @SuppressLint({"MissingPermission"})
    public final int a(BluetoothDevice bluetoothDevice) {
        BluetoothAdapter bluetoothAdapter;
        int i3 = 0;
        if (checkBtEnvIsInvalid("getDeviceBoundWay", bluetoothDevice)) {
            return 0;
        }
        BluetoothOption bluetoothOption = this.mBluetoothOption;
        if (bluetoothOption != null && bluetoothOption.isSupportCTKD() && bluetoothDevice.getType() == 3) {
            if (Build.VERSION.SDK_INT >= 33 && (bluetoothAdapter = this.f5165b) != null && bluetoothAdapter.isLeAudioSupported() == 10) {
                i3 = 1;
            }
            i3 ^= 1;
        }
        JL_Log.d(this.TAG, "getDeviceBoundWay", "pairWay : " + i3);
        return i3;
    }

    public final void c() {
        PairBtDeviceThread pairBtDeviceThread = this.f5168e;
        if (pairBtDeviceThread != null) {
            pairBtDeviceThread.a();
            this.f5168e = null;
        }
    }

    private void a() {
        if (this.f5167d == null) {
            this.f5167d = new BluetoothPairReceiver();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.UUID");
            intentFilter.addAction("android.bluetooth.device.action.BOND_STATE_CHANGED");
            intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
            getContext().registerReceiver(this.f5167d, intentFilter);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, BaseError baseError) {
        d(bluetoothDevice);
        this.f5164a.onPairError(bluetoothDevice, baseError);
    }

    public final boolean a(PairTask pairTask) {
        if (pairTask == null) {
            return false;
        }
        b();
        return this.f5168e.a(pairTask);
    }
}
