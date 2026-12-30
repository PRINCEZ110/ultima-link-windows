package com.jieli.bluetooth.tool.handler;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.l0;
import androidx.emoji2.text.l;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.data.ReceivedDataInfo;
import com.jieli.bluetooth.bean.data.SendDataInfo;
import com.jieli.bluetooth.interfaces.bluetooth.CommandCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.tool.CommandHelper;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.jieli.bluetooth.tool.ParseHelper;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RcspDataHandler implements IDataHandler {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f5975j = "RcspDataHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBluetoothProxy f5976a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnRcspHandlerListener f5977b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final DeviceStatusManager f5978c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final RcspPacketParse f5979d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final CopyOnWriteArrayList<SendDataInfo> f5980e;
    public final HandlerThread f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Handler f5981g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Handler f5982h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CommandBase f5983i;

    public class TimeOutCheck implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final SendDataInfo f5984a;

        public TimeOutCheck(SendDataInfo sendDataInfo) {
            this.f5984a = sendDataInfo;
            sendDataInfo.setSendTime(System.currentTimeMillis());
        }

        @Override // java.lang.Runnable
        public void run() {
            BasePacket basePacket;
            SendDataInfo sendDataInfo = this.f5984a;
            if (sendDataInfo == null || (basePacket = sendDataInfo.getBasePacket()) == null) {
                return;
            }
            BluetoothDevice device = this.f5984a.getDevice();
            int opCode = basePacket.getOpCode();
            int opCodeSn = basePacket.getOpCodeSn();
            int reSendCount = this.f5984a.getReSendCount();
            JL_Log.w(RcspDataHandler.f5975j, "TimeOutCheck", CommonUtil.formatString("Waiting for reply command timeout.\ndevice : %s, op : %s, sn : %s, reSendCount : %d.", device, CommonUtil.formatInt(opCode), CommonUtil.formatInt(opCodeSn), Integer.valueOf(reSendCount)));
            if (reSendCount < 3) {
                this.f5984a.setReSendCount(reSendCount + 1);
                RcspDataHandler.this.addSendData(this.f5984a);
            } else {
                RcspDataHandler.this.f5980e.remove(this.f5984a);
                CommandHelper.getInstance().removeCommandBase(device, opCode, opCodeSn);
                RcspDataHandler.this.a(this.f5984a, new BaseError(3, 12295));
            }
        }
    }

    public RcspDataHandler(IBluetoothProxy iBluetoothProxy, OnRcspHandlerListener onRcspHandlerListener) {
        HandlerThread handlerThread = new HandlerThread(f5975j);
        this.f = handlerThread;
        this.f5976a = iBluetoothProxy;
        if (iBluetoothProxy == null) {
            throw new NullPointerException("IBluetoothProxy can not be null.");
        }
        this.f5977b = onRcspHandlerListener;
        this.f5978c = DeviceStatusManager.getInstance();
        this.f5979d = new RcspPacketParse();
        this.f5980e = new CopyOnWriteArrayList<>();
        this.f5982h = new Handler(Looper.getMainLooper());
        handlerThread.start();
        this.f5981g = new Handler(handlerThread.getLooper(), new b());
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public void addRecvData(ReceivedDataInfo receivedDataInfo) {
        this.f5981g.post(new l0(4, this, receivedDataInfo));
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public void addSendData(SendDataInfo sendDataInfo) {
        this.f5981g.post(new l0(5, this, sendDataInfo));
    }

    public final /* synthetic */ void b(SendDataInfo sendDataInfo) {
        if (!c(sendDataInfo)) {
            a(sendDataInfo, new BaseError(3, 12290));
            return;
        }
        BluetoothDevice device = sendDataInfo.getDevice();
        JL_Log.d(f5975j, "TX", "device : " + device + ", " + sendDataInfo.getCommand());
        sendDataInfo.setSendTime(b());
        if (sendDataInfo.getBasePacket().getHasResponse() != 1) {
            a(sendDataInfo);
            return;
        }
        if (!this.f5980e.contains(sendDataInfo)) {
            this.f5980e.add(sendDataInfo);
        }
        int iD = d(sendDataInfo);
        this.f5981g.removeMessages(iD);
        Handler handler = this.f5981g;
        handler.sendMessageDelayed(handler.obtainMessage(iD, new TimeOutCheck(sendDataInfo)), sendDataInfo.getTimeoutMs());
    }

    public final boolean c(SendDataInfo sendDataInfo) {
        if (sendDataInfo == null) {
            return false;
        }
        byte[] sendData = sendDataInfo.getSendData();
        if (sendData == null || sendData.length == 0) {
            JL_Log.i(f5975j, "sendData", "send data is null.");
            return false;
        }
        int iB = b(sendDataInfo.getDevice());
        if (sendData.length > iB) {
            JL_Log.w(f5975j, "sendData", "send data over communication mtu [" + iB + "] limit.");
            return false;
        }
        boolean zSendDataToDevice = false;
        for (int i3 = 0; i3 < 3 && !(zSendDataToDevice = this.f5976a.sendDataToDevice(sendDataInfo.getDevice(), sendData)); i3++) {
            try {
                Thread.sleep(10L);
            } catch (InterruptedException e7) {
                e7.printStackTrace();
            }
        }
        n.v("send ret : ", zSendDataToDevice, f5975j, "sendData");
        return zSendDataToDevice;
    }

    public final int d(SendDataInfo sendDataInfo) {
        if (sendDataInfo == null) {
            return Integer.MAX_VALUE;
        }
        return sendDataInfo.getOpCode() | (sendDataInfo.getSn() << 16);
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public ArrayList<BasePacket> findPacketData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return this.f5979d.findPacketData(a(bluetoothDevice), bArr);
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public void release() {
        JL_Log.i(f5975j, "release", "=====>>>");
        this.f5983i = null;
        this.f5982h.removeCallbacksAndMessages(null);
        this.f5981g.removeCallbacksAndMessages(null);
        this.f5979d.release();
        CommandHelper.getInstance().release();
        if (!this.f5980e.isEmpty()) {
            ArrayList arrayList = new ArrayList(this.f5980e);
            this.f5980e.clear();
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                SendDataInfo sendDataInfo = (SendDataInfo) obj;
                RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
                if (rcspCmdCallback != null) {
                    rcspCmdCallback.onErrCode(sendDataInfo.getDevice(), new BaseError(8198));
                }
            }
        }
        this.f.quitSafely();
    }

    public static /* synthetic */ boolean a(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Runnable)) {
            return true;
        }
        ((Runnable) obj).run();
        return true;
    }

    public final /* synthetic */ void a(ReceivedDataInfo receivedDataInfo) {
        BluetoothDevice device = receivedDataInfo.getDevice();
        ArrayList<BasePacket> arrayListFindPacketData = findPacketData(device, receivedDataInfo.getData());
        if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
            int size = arrayListFindPacketData.size();
            int i3 = 0;
            while (i3 < size) {
                BasePacket basePacket = arrayListFindPacketData.get(i3);
                i3++;
                BasePacket basePacket2 = basePacket;
                CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(device, basePacket2);
                if (basePacket2.getType() == 1) {
                    a(device, commandBaseConvert2Command);
                } else {
                    SendDataInfo sendDataInfoA = a(device, basePacket2);
                    if (sendDataInfoA == null) {
                        JL_Log.i(f5975j, "addRecvData", "not found cache data info. " + basePacket2);
                    } else {
                        if (commandBaseConvert2Command == null) {
                            a(sendDataInfoA, new BaseError(3, 12293).setOpCode(basePacket2.getOpCode()).setSn(basePacket2.getOpCodeSn()));
                        } else {
                            a(device, commandBaseConvert2Command);
                            sendDataInfoA.setCommand(commandBaseConvert2Command);
                            a(sendDataInfoA);
                        }
                        this.f5980e.remove(sendDataInfoA);
                        this.f5981g.removeMessages(d(sendDataInfoA));
                    }
                }
                CommandHelper.getInstance().removeCommandBase(device, basePacket2);
            }
            return;
        }
        JL_Log.i(f5975j, "addRecvData", "Not found command.");
    }

    public final long b() {
        return System.currentTimeMillis();
    }

    public final int b(BluetoothDevice bluetoothDevice) {
        return this.f5978c.getMaxReceiveMtu(bluetoothDevice);
    }

    private int a(BluetoothDevice bluetoothDevice) {
        return this.f5978c.getMaxCommunicationMtu(bluetoothDevice);
    }

    public final SendDataInfo a(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
        if (basePacket == null) {
            return null;
        }
        for (SendDataInfo sendDataInfo : this.f5980e) {
            if (sendDataInfo.getOpCode() == basePacket.getOpCode() && sendDataInfo.getSn() == basePacket.getOpCodeSn() && BluetoothUtil.deviceEquals(sendDataInfo.getDevice(), bluetoothDevice)) {
                return sendDataInfo;
            }
        }
        return null;
    }

    private void a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (bluetoothDevice == null || commandBase == null || this.f5977b == null) {
            return;
        }
        String str = f5975j;
        JL_Log.d(str, "RX", "device : " + bluetoothDevice + ", " + commandBase);
        if (!commandBase.isResponseCmd()) {
            if (commandBase.equals(this.f5983i)) {
                JL_Log.w(str, "RX", "Same as the previous command, skip this commands. opCode : " + CommonUtil.formatInt(commandBase.getId()) + ", sn : " + CommonUtil.formatInt(commandBase.getOpCodeSn()));
                return;
            }
            this.f5983i = commandBase;
        }
        this.f5977b.onReceivedCommand(bluetoothDevice, commandBase);
    }

    public final void a(final SendDataInfo sendDataInfo, final BaseError baseError) {
        if (sendDataInfo == null || baseError == null) {
            return;
        }
        baseError.setOpCode(sendDataInfo.getOpCode()).setSn(sendDataInfo.getSn());
        JL_Log.w(f5975j, "callError", "device : " + sendDataInfo.getDevice() + ", " + baseError);
        final CommandCallback callback = sendDataInfo.getCallback();
        final RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
        this.f5982h.post(new Runnable() { // from class: com.jieli.bluetooth.tool.handler.a
            @Override // java.lang.Runnable
            public final void run() {
                this.f5989a.a(rcspCmdCallback, sendDataInfo, baseError, callback);
            }
        });
    }

    public final /* synthetic */ void a(RcspCommandCallback rcspCommandCallback, SendDataInfo sendDataInfo, BaseError baseError, CommandCallback commandCallback) {
        if (rcspCommandCallback != null) {
            rcspCommandCallback.onErrCode(sendDataInfo.getDevice(), baseError);
        }
        if (commandCallback != null) {
            commandCallback.onErrCode(baseError);
        }
        OnRcspHandlerListener onRcspHandlerListener = this.f5977b;
        if (onRcspHandlerListener != null) {
            onRcspHandlerListener.onError(sendDataInfo.getDevice(), baseError);
        }
    }

    private void a(SendDataInfo sendDataInfo) {
        if (sendDataInfo == null) {
            return;
        }
        CommandCallback callback = sendDataInfo.getCallback();
        RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
        boolean z4 = sendDataInfo.getOpCode() != 52;
        JL_Log.d(f5975j, "callbackCmd", "isNeedCallbackInMain : " + z4);
        l lVar = new l(callback, sendDataInfo, rcspCmdCallback, 5);
        if (z4) {
            this.f5982h.post(lVar);
        } else {
            lVar.run();
        }
    }

    public static /* synthetic */ void a(CommandCallback commandCallback, SendDataInfo sendDataInfo, RcspCommandCallback rcspCommandCallback) {
        JL_Log.d(f5975j, "callbackCmd", "callback");
        if (commandCallback != null) {
            commandCallback.onCommandResponse(sendDataInfo.getCommand());
        }
        if (rcspCommandCallback != null) {
            rcspCommandCallback.onCommandResponse(sendDataInfo.getDevice(), sendDataInfo.getCommand());
        }
    }
}
