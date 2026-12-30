package com.jieli.bluetooth.tool;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import androidx.emoji2.text.l;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.BasePacket;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.data.DataInfo;
import com.jieli.bluetooth.bean.data.ReceivedDataInfo;
import com.jieli.bluetooth.bean.data.SendDataInfo;
import com.jieli.bluetooth.interfaces.bluetooth.CommandCallback;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothProxy;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.tool.handler.IDataHandler;
import com.jieli.bluetooth.tool.handler.OnRcspHandlerListener;
import com.jieli.bluetooth.tool.handler.RcspPacketParse;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.JL_Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DataHandler implements IDataHandler {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f5783g = "DataHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IBluetoothProxy f5784a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final OnRcspHandlerListener f5785b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Handler f5786c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public WorkThread f5787d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DataHandlerThread f5788e;
    public final RcspPacketParse f;

    public class DataHandlerThread extends Thread {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final String f5789h = "DataHandlerThread";

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile boolean f5790a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f5791b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<ReceivedDataInfo> f5792c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final LinkedBlockingQueue<DataInfo> f5793d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final List<SendDataInfo> f5794e;
        public TimerThread f;

        public DataHandlerThread() {
            super(f5789h);
            this.f5792c = Collections.synchronizedList(new ArrayList());
            this.f5793d = new LinkedBlockingQueue<>();
            this.f5794e = Collections.synchronizedList(new ArrayList());
        }

        public final void c(SendDataInfo sendDataInfo) {
            byte[] sendData = sendDataInfo.getSendData();
            if (sendData == null) {
                JL_Log.i(DataHandler.f5783g, "sendData", "pack data error.");
                b(sendDataInfo);
                return;
            }
            int iC = DataHandler.c(sendDataInfo.getDevice());
            JL_Log.i(DataHandler.f5783g, "sendData", "data : [" + CHexConver.byte2HexStr(sendData, sendData.length) + "]");
            if (sendData.length > iC + 8) {
                JL_Log.e(DataHandler.f5783g, "sendData", "data over communication mtu [" + iC + "] limit.");
                b(sendDataInfo);
                return;
            }
            boolean zSendDataToDevice = false;
            for (int i3 = 0; i3 < 3; i3++) {
                if (DataHandler.this.f5784a != null) {
                    zSendDataToDevice = DataHandler.this.f5784a.sendDataToDevice(sendDataInfo.getDevice(), sendData);
                }
                if (zSendDataToDevice) {
                    break;
                }
                try {
                    Thread.sleep(10L);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
            }
            JL_Log.i(DataHandler.f5783g, "sendData", "" + zSendDataToDevice);
            if (!zSendDataToDevice) {
                b(sendDataInfo);
            } else if (sendDataInfo.getBasePacket().getHasResponse() == 1) {
                sendDataInfo.setSend(true);
                sendDataInfo.setSendTime(Calendar.getInstance().getTimeInMillis());
            } else {
                DataHandler.this.a(sendDataInfo);
                this.f5794e.remove(sendDataInfo);
            }
        }

        public final void d() {
            TimerThread timerThread = this.f;
            if (timerThread == null || !timerThread.f5798b) {
                return;
            }
            JL_Log.i(DataHandler.f5783g, f5789h, "stopTimer");
            this.f.a();
        }

        public final void e() {
            if (this.f5791b) {
                synchronized (this.f5793d) {
                    this.f5793d.notify();
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f5793d) {
                while (this.f5790a) {
                    if (this.f5793d.isEmpty()) {
                        this.f5791b = true;
                        b();
                        try {
                            this.f5793d.wait();
                        } catch (InterruptedException e7) {
                            e7.printStackTrace();
                        }
                    } else {
                        this.f5791b = false;
                        b(this.f5793d.poll());
                        b();
                    }
                }
            }
            JL_Log.e(DataHandler.f5783g, f5789h, "exit...");
            this.f5792c.clear();
            this.f5794e.clear();
            this.f5793d.clear();
            this.f5790a = false;
            d();
            DataHandler.this.f5788e = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f5790a = true;
            super.start();
            JL_Log.i(DataHandler.f5783g, f5789h, "start....");
        }

        public void stopThread() {
            JL_Log.w(DataHandler.f5783g, f5789h, "stopThread");
            this.f5790a = false;
            e();
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            boolean zA = a(dataInfo);
            JL_Log.d(DataHandler.f5783g, "tryToAddRecvData", "ret : " + zA + ", isWaiting = " + this.f5791b);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            boolean zA = a(dataInfo);
            JL_Log.d(DataHandler.f5783g, "tryToAddSendData", "ret : " + zA + ", isWaiting = " + this.f5791b);
        }

        public final void b() {
            a();
            SendDataInfo sendDataInfoC = c();
            if (sendDataInfoC != null) {
                c(sendDataInfoC);
            } else if (this.f5794e.isEmpty()) {
                d();
            } else {
                a(500);
            }
        }

        public final void a(int i3) {
            TimerThread timerThread = this.f;
            if (timerThread != null) {
                if (timerThread.f5798b) {
                    return;
                }
                this.f.f5798b = true;
            } else {
                TimerThread timerThread2 = DataHandler.this.new TimerThread(i3, new ThreadStateListener() { // from class: com.jieli.bluetooth.tool.DataHandler.DataHandlerThread.1
                    @Override // com.jieli.bluetooth.tool.DataHandler.ThreadStateListener
                    public void onFinish(long j2) {
                        if (DataHandlerThread.this.f == null || DataHandlerThread.this.f.getId() != j2) {
                            return;
                        }
                        DataHandlerThread.this.f = null;
                    }

                    @Override // com.jieli.bluetooth.tool.DataHandler.ThreadStateListener
                    public void onStart(long j2) {
                    }
                });
                this.f = timerThread2;
                timerThread2.start();
            }
        }

        public final boolean a(DataInfo dataInfo) {
            boolean zOffer;
            if (dataInfo != null) {
                try {
                    zOffer = this.f5793d.offer(dataInfo, 3L, TimeUnit.SECONDS);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                    zOffer = false;
                }
            } else {
                zOffer = false;
            }
            if (zOffer) {
                e();
            }
            return zOffer;
        }

        public final void b(SendDataInfo sendDataInfo) {
            if (sendDataInfo == null) {
                return;
            }
            this.f5794e.remove(sendDataInfo);
            DataHandler.this.a(sendDataInfo, new BaseError(3, 12290));
        }

        public final void b(DataInfo dataInfo) {
            if (dataInfo == null) {
                return;
            }
            if (dataInfo.getType() == 1) {
                this.f5792c.add((ReceivedDataInfo) dataInfo);
                e();
            } else {
                this.f5794e.add((SendDataInfo) dataInfo);
            }
        }

        public final void a() {
            int i3 = 1;
            if (!this.f5792c.isEmpty()) {
                JL_Log.d(DataHandler.f5783g, "checkResponseListModify", " start --> ");
                ArrayList arrayList = new ArrayList(this.f5792c);
                this.f5792c.clear();
                int size = arrayList.size();
                int i6 = 0;
                while (i6 < size) {
                    Object obj = arrayList.get(i6);
                    i6++;
                    ReceivedDataInfo receivedDataInfo = (ReceivedDataInfo) obj;
                    BluetoothDevice device = receivedDataInfo.getDevice();
                    ArrayList<BasePacket> arrayListFindPacketData = DataHandler.this.findPacketData(device, receivedDataInfo.getData());
                    if (arrayListFindPacketData != null && !arrayListFindPacketData.isEmpty()) {
                        int size2 = arrayListFindPacketData.size();
                        int i7 = 0;
                        while (i7 < size2) {
                            BasePacket basePacket = arrayListFindPacketData.get(i7);
                            i7++;
                            BasePacket basePacket2 = basePacket;
                            if (basePacket2.getType() == i3) {
                                DataHandler.this.a(device, ParseHelper.convert2Command(device, basePacket2));
                            } else {
                                SendDataInfo sendDataInfoA = a(device, basePacket2);
                                if (sendDataInfoA == null) {
                                    JL_Log.w(DataHandler.f5783g, "checkResponseListModify", "No cache command.");
                                } else {
                                    CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(device, basePacket2);
                                    if (commandBaseConvert2Command == null) {
                                        DataHandler.this.a(sendDataInfoA, new BaseError(3, 12293));
                                    } else {
                                        sendDataInfoA.setCommand(commandBaseConvert2Command);
                                        DataHandler.this.a(sendDataInfoA);
                                        DataHandler.this.a(device, commandBaseConvert2Command);
                                    }
                                    this.f5794e.remove(sendDataInfoA);
                                    CommandHelper.getInstance().removeCommandBase(sendDataInfoA.getDevice(), basePacket2);
                                }
                                i3 = i3;
                            }
                            i3 = i3;
                            i3 = i3;
                        }
                    }
                    i3 = i3;
                }
            }
            if (!this.f5794e.isEmpty()) {
                ArrayList arrayList2 = new ArrayList(this.f5794e);
                int size3 = arrayList2.size();
                int i8 = 0;
                while (i8 < size3) {
                    Object obj2 = arrayList2.get(i8);
                    i8++;
                    SendDataInfo sendDataInfo = (SendDataInfo) obj2;
                    if (sendDataInfo.isSend()) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - sendDataInfo.getSendTime();
                        if (sendDataInfo.getTimeoutMs() < 500) {
                            sendDataInfo.setTimeoutMs(500);
                        }
                        if (jCurrentTimeMillis >= sendDataInfo.getTimeoutMs()) {
                            if (sendDataInfo.getReSendCount() > 3) {
                                JL_Log.e(DataHandler.f5783g, "checkResponseListModify", "命令超时-->" + sendDataInfo);
                                a(sendDataInfo);
                                this.f5794e.remove(sendDataInfo);
                            } else {
                                sendDataInfo.setReSendCount(sendDataInfo.getReSendCount() + 1);
                                sendDataInfo.setSend(false);
                            }
                        }
                    }
                }
            }
            JL_Log.d(DataHandler.f5783g, "checkResponseListModify", "end--> ");
        }

        public final SendDataInfo c() {
            if (this.f5794e.isEmpty()) {
                return null;
            }
            for (SendDataInfo sendDataInfo : this.f5794e) {
                if (!sendDataInfo.isSend()) {
                    return sendDataInfo;
                }
            }
            return null;
        }

        public final SendDataInfo a(BluetoothDevice bluetoothDevice, BasePacket basePacket) {
            if (basePacket != null && !this.f5794e.isEmpty()) {
                ArrayList arrayList = new ArrayList(this.f5794e);
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    SendDataInfo sendDataInfo = (SendDataInfo) obj;
                    if (sendDataInfo.isSend() && basePacket.getOpCode() == sendDataInfo.getOpCode() && basePacket.getOpCodeSn() == sendDataInfo.getSn() && BluetoothUtil.deviceEquals(bluetoothDevice, sendDataInfo.getDevice())) {
                        return sendDataInfo;
                    }
                }
            }
            return null;
        }

        public final void a(SendDataInfo sendDataInfo) {
            CommandHelper.getInstance().removeCommandBase(sendDataInfo.getDevice(), sendDataInfo.getBasePacket());
            DataHandler.this.a(sendDataInfo, new BaseError(3, 12295));
        }
    }

    public interface ThreadStateListener {
        void onFinish(long j2);

        void onStart(long j2);
    }

    public class TimerThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f5797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public volatile boolean f5798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ThreadStateListener f5799c;

        public TimerThread(long j2, ThreadStateListener threadStateListener) {
            super("TimerThread");
            this.f5797a = j2;
            this.f5799c = threadStateListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f5798b) {
                try {
                    Thread.sleep(this.f5797a);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                if (DataHandler.this.f5788e == null) {
                    break;
                } else {
                    DataHandler.this.f5788e.e();
                }
            }
            this.f5798b = false;
            JL_Log.w(DataHandler.f5783g, "TimerThread", "end....");
            ThreadStateListener threadStateListener = this.f5799c;
            if (threadStateListener != null) {
                threadStateListener.onFinish(getId());
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f5798b = true;
            super.start();
            JL_Log.w(DataHandler.f5783g, "TimerThread", "start....");
            ThreadStateListener threadStateListener = this.f5799c;
            if (threadStateListener != null) {
                threadStateListener.onStart(getId());
            }
        }

        public synchronized void a() {
            this.f5798b = false;
        }
    }

    public class WorkThread extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final int f5801c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final int f5802d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Handler f5803a;

        public WorkThread(String str) {
            super(str, 10);
        }

        public Handler getWorkHandler() {
            if (this.f5803a == null) {
                this.f5803a = new Handler(getLooper(), this);
            }
            return this.f5803a;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 1) {
                DataInfo dataInfo = (DataInfo) message.obj;
                if (DataHandler.this.f5788e == null) {
                    return false;
                }
                DataHandler.this.f5788e.tryToAddSendData(dataInfo);
                return false;
            }
            if (i3 != 2) {
                return false;
            }
            DataInfo dataInfo2 = (DataInfo) message.obj;
            if (DataHandler.this.f5788e == null || dataInfo2 == null) {
                return false;
            }
            DataHandler.this.f5788e.tryToAddRecvData(dataInfo2);
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            this.f5803a = new Handler(getLooper(), this);
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            if (this.f5803a == null) {
                this.f5803a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f5803a.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = dataInfo;
            this.f5803a.sendMessage(messageObtainMessage);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            if (this.f5803a == null) {
                this.f5803a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f5803a.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = dataInfo;
            this.f5803a.sendMessage(messageObtainMessage);
        }
    }

    public DataHandler(IBluetoothProxy iBluetoothProxy, OnRcspHandlerListener onRcspHandlerListener) {
        this(iBluetoothProxy, onRcspHandlerListener, new Handler(Looper.getMainLooper()));
    }

    public static int c(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxReceiveMtu(bluetoothDevice);
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public void addRecvData(ReceivedDataInfo receivedDataInfo) {
        if (this.f5787d == null) {
            b();
        }
        WorkThread workThread = this.f5787d;
        if (workThread != null) {
            workThread.tryToAddRecvData(receivedDataInfo);
        }
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public void addSendData(SendDataInfo sendDataInfo) {
        if (this.f5787d == null) {
            b();
        }
        WorkThread workThread = this.f5787d;
        if (workThread != null) {
            workThread.tryToAddSendData(sendDataInfo);
        }
    }

    public final void d() {
        DataHandlerThread dataHandlerThread = this.f5788e;
        if (dataHandlerThread != null) {
            dataHandlerThread.stopThread();
        }
        e();
    }

    public final void e() {
        WorkThread workThread = this.f5787d;
        if (workThread != null) {
            workThread.quitSafely();
            this.f5787d = null;
        }
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public ArrayList<BasePacket> findPacketData(BluetoothDevice bluetoothDevice, byte[] bArr) {
        return this.f.findPacketData(b(bluetoothDevice), bArr);
    }

    @Override // com.jieli.bluetooth.tool.handler.IDataHandler
    public void release() {
        JL_Log.e(f5783g, "release", "");
        this.f5786c.removeCallbacksAndMessages(null);
        this.f.release();
        CommandHelper.getInstance().release();
        d();
    }

    public DataHandler(IBluetoothProxy iBluetoothProxy, OnRcspHandlerListener onRcspHandlerListener, Handler handler) {
        if (iBluetoothProxy == null) {
            throw new NullPointerException("IBluetoothManager can not be null.");
        }
        this.f5784a = iBluetoothProxy;
        this.f5785b = onRcspHandlerListener;
        this.f5786c = handler;
        this.f = new RcspPacketParse();
        b();
    }

    public static int b(BluetoothDevice bluetoothDevice) {
        return DeviceStatusManager.getInstance().getMaxCommunicationMtu(bluetoothDevice);
    }

    public final void c() {
        if (this.f5787d == null) {
            this.f5787d = new WorkThread("Work_Thread");
        }
        this.f5787d.start();
    }

    public final void b() {
        if (this.f5788e == null) {
            DataHandlerThread dataHandlerThread = new DataHandlerThread();
            this.f5788e = dataHandlerThread;
            dataHandlerThread.start();
            c();
        }
    }

    public final /* synthetic */ void b(SendDataInfo sendDataInfo, BaseError baseError) {
        CommandCallback callback = sendDataInfo.getCallback();
        RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
        if (callback != null) {
            callback.onErrCode(baseError);
        }
        if (rcspCmdCallback != null) {
            rcspCmdCallback.onErrCode(sendDataInfo.getDevice(), baseError);
        }
        OnRcspHandlerListener onRcspHandlerListener = this.f5785b;
        if (onRcspHandlerListener != null) {
            onRcspHandlerListener.onError(sendDataInfo.getDevice(), baseError);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (bluetoothDevice == null || commandBase == null || this.f5785b == null) {
            return;
        }
        JL_Log.d(f5783g, "RX", "device : " + bluetoothDevice + ", " + commandBase);
        this.f5785b.onReceivedCommand(bluetoothDevice, commandBase);
    }

    public final void a(SendDataInfo sendDataInfo, BaseError baseError) {
        if (sendDataInfo == null || baseError == null) {
            return;
        }
        baseError.setOpCode(sendDataInfo.getOpCode()).setSn(sendDataInfo.getSn());
        this.f5786c.post(new l(this, sendDataInfo, baseError, 3));
    }

    public static /* synthetic */ void b(SendDataInfo sendDataInfo) {
        CommandCallback callback = sendDataInfo.getCallback();
        RcspCommandCallback rcspCmdCallback = sendDataInfo.getRcspCmdCallback();
        if (callback != null) {
            callback.onCommandResponse(sendDataInfo.getCommand());
        }
        if (rcspCmdCallback != null) {
            rcspCmdCallback.onCommandResponse(sendDataInfo.getDevice(), sendDataInfo.getCommand());
        }
    }

    public final void a(SendDataInfo sendDataInfo) {
        if (sendDataInfo == null) {
            return;
        }
        this.f5786c.post(new a0.a(12, sendDataInfo));
    }
}
