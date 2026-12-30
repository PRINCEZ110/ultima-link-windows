package com.jieli.jl_bt_ota.tool;

import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.interfaces.CommandCallback;
import com.jieli.jl_bt_ota.model.DataInfo;
import com.jieli.jl_bt_ota.model.OTAError;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.model.base.BasePacket;
import com.jieli.jl_bt_ota.model.base.CommandBase;
import com.jieli.jl_bt_ota.util.CHexConver;
import com.jieli.jl_bt_ota.util.JL_Log;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class DataHandler implements IDataHandler {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f6203e = "DataHandler";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final BluetoothOTAManager f6204a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f6205b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private WorkThread f6206c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DataHandlerThread f6207d;

    public class DataHandlerThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private volatile boolean f6208a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f6209b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private ArrayList<BasePacket> f6210c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final LinkedBlockingQueue<DataInfo> f6211d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<DataInfo> f6212e;
        private final List<DataInfo> f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private TimerThread f6213g;

        public DataHandlerThread() {
            super(com.jieli.bluetooth.tool.DataHandler.DataHandlerThread.f5789h);
            this.f6211d = new LinkedBlockingQueue<>();
            this.f6212e = Collections.synchronizedList(new ArrayList());
            this.f = Collections.synchronizedList(new ArrayList());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void f() {
            if (this.f6209b) {
                synchronized (this.f6211d) {
                    try {
                        if (this.f6209b) {
                            JL_Log.i(DataHandler.f6203e, "wakeUpThread:: notifyAll");
                            this.f6211d.notifyAll();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (this.f6211d) {
                while (this.f6208a) {
                    if (this.f6211d.isEmpty()) {
                        this.f6209b = true;
                        c();
                        JL_Log.d(DataHandler.f6203e, "DataHandlerThread is waiting...");
                        try {
                            this.f6211d.wait();
                        } catch (InterruptedException e7) {
                            e7.printStackTrace();
                        }
                    } else {
                        this.f6209b = false;
                        c(this.f6211d.poll());
                        c();
                    }
                }
            }
            JL_Log.e(DataHandler.f6203e, "-DataHandlerThread- exit...");
            this.f6212e.clear();
            this.f.clear();
            this.f6211d.clear();
            this.f6208a = false;
            e();
            DataHandler.this.f6207d = null;
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f6208a = true;
            super.start();
            JL_Log.i(DataHandler.f6203e, "DataHandlerThread start....");
        }

        public void stopThread() {
            JL_Log.w(DataHandler.f6203e, "-stopThread-");
            this.f6208a = false;
            f();
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            JL_Log.d(DataHandler.f6203e, "-tryToAddRecvData-  ret : " + a(dataInfo) + ",isWaiting = " + this.f6209b);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            JL_Log.d(DataHandler.f6203e, "-tryToAddSendData-  ret : " + a(dataInfo) + ",isWaiting = " + this.f6209b);
        }

        private int b(BluetoothDevice bluetoothDevice) {
            return DataHandler.this.f6204a.getReceiveMtu(bluetoothDevice);
        }

        private void c() {
            a();
            DataInfo dataInfoD = d();
            if (dataInfoD != null) {
                e(dataInfoD);
                return;
            }
            if (this.f.size() > 0) {
                a(500);
            } else if (this.f6212e.size() > 0) {
                a(500);
            } else {
                e();
            }
        }

        private void d(DataInfo dataInfo) {
            BasePacket basePacket = dataInfo.getBasePacket();
            if (basePacket == null) {
                return;
            }
            if (basePacket.getHasResponse() == 1) {
                this.f.remove(dataInfo);
            } else {
                this.f6212e.remove(dataInfo);
            }
            DataHandler.this.f6205b.post(new i(this, basePacket, dataInfo.getCallback(), 0));
        }

        private void e() {
            TimerThread timerThread = this.f6213g;
            if (timerThread == null || !timerThread.f6217b) {
                return;
            }
            JL_Log.i(DataHandler.f6203e, "-stopTimer- >>> ");
            this.f6213g.a();
        }

        private void a(int i3) {
            TimerThread timerThread = this.f6213g;
            if (timerThread != null) {
                if (timerThread.f6217b) {
                    return;
                }
                this.f6213g.f6217b = true;
            } else {
                TimerThread timerThread2 = DataHandler.this.new TimerThread(i3, new ThreadStateListener() { // from class: com.jieli.jl_bt_ota.tool.DataHandler.DataHandlerThread.1
                    @Override // com.jieli.jl_bt_ota.tool.DataHandler.ThreadStateListener
                    public void onFinish(long j2) {
                        if (DataHandlerThread.this.f6213g == null || DataHandlerThread.this.f6213g.getId() != j2) {
                            return;
                        }
                        DataHandlerThread.this.f6213g = null;
                    }

                    @Override // com.jieli.jl_bt_ota.tool.DataHandler.ThreadStateListener
                    public void onStart(long j2) {
                    }
                });
                this.f6213g = timerThread2;
                timerThread2.start();
            }
        }

        private ArrayList<DataInfo> b() {
            if (this.f.size() <= 0) {
                return null;
            }
            ArrayList<DataInfo> arrayList = new ArrayList<>();
            for (DataInfo dataInfo : this.f) {
                if (dataInfo.isSend()) {
                    arrayList.add(dataInfo);
                }
            }
            return arrayList;
        }

        private void e(DataInfo dataInfo) {
            byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(dataInfo.getBasePacket());
            if (bArrPackSendBasePacket == null) {
                JL_Log.i(DataHandler.f6203e, "send data :: pack data error.");
                d(dataInfo);
                return;
            }
            int iA = a(dataInfo.getDevice());
            JL_Log.i(DataHandler.f6203e, "send data : [" + CHexConver.byte2HexStr(bArrPackSendBasePacket) + "], sendMtu = " + iA);
            if (bArrPackSendBasePacket.length > iA + 8) {
                JL_Log.e(DataHandler.f6203e, "send data over communication mtu [" + iA + "] limit.");
                d(dataInfo);
                return;
            }
            boolean zSendDataToDevice = false;
            for (int i3 = 0; i3 < 3; i3++) {
                if (DataHandler.this.f6204a != null) {
                    zSendDataToDevice = DataHandler.this.f6204a.sendDataToDevice(DataHandler.this.f6204a.getConnectedDevice(), bArrPackSendBasePacket);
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
            JL_Log.i(DataHandler.f6203e, "send ret : " + zSendDataToDevice);
            if (!zSendDataToDevice) {
                d(dataInfo);
                return;
            }
            if (dataInfo.getBasePacket().getHasResponse() == 1) {
                dataInfo.setSend(true);
                dataInfo.setSendTime(Calendar.getInstance().getTimeInMillis());
            } else {
                final CommandCallback callback = dataInfo.getCallback();
                if (callback != null) {
                    DataHandler.this.f6205b.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            callback.onCommandResponse(null);
                        }
                    });
                }
                this.f6212e.remove(dataInfo);
            }
        }

        private DataInfo d() {
            int i3 = 0;
            if (this.f6212e.size() > 0) {
                while (i3 < this.f6212e.size()) {
                    DataInfo dataInfo = this.f6212e.get(i3);
                    if (!dataInfo.isSend()) {
                        return dataInfo;
                    }
                    i3++;
                }
                return null;
            }
            if (this.f.size() <= 0) {
                return null;
            }
            while (i3 < this.f.size()) {
                DataInfo dataInfo2 = this.f.get(i3);
                if (!dataInfo2.isSend()) {
                    return dataInfo2;
                }
                i3++;
            }
            return null;
        }

        private int a(BluetoothDevice bluetoothDevice) {
            return DataHandler.this.f6204a.getCommunicationMtu(bluetoothDevice);
        }

        private void b(DataInfo dataInfo) {
            CommandCallback callback = dataInfo.getCallback();
            DataHandler.this.f6204a.removeCacheCommand(dataInfo.getDevice(), dataInfo.getBasePacket());
            DataHandler.this.f6205b.post(new h(0, this, callback));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(BasePacket basePacket, CommandCallback commandCallback) {
            BaseError baseErrorBuildError = OTAError.buildError(12290);
            baseErrorBuildError.setOpCode(basePacket.getOpCode());
            if (commandCallback != null) {
                commandCallback.onErrCode(baseErrorBuildError);
            }
            DataHandler.this.f6204a.errorEventCallback(baseErrorBuildError);
        }

        private void c(DataInfo dataInfo) {
            if (dataInfo != null) {
                if (dataInfo.getType() == 1) {
                    ArrayList<BasePacket> arrayListFindPacketData = ParseHelper.findPacketData(dataInfo.getDevice(), b(dataInfo.getDevice()), dataInfo.getRecvData());
                    if (arrayListFindPacketData != null) {
                        ArrayList<BasePacket> arrayList = this.f6210c;
                        if (arrayList != null && arrayList.size() != 0) {
                            this.f6210c.addAll(arrayListFindPacketData);
                        } else {
                            this.f6210c = arrayListFindPacketData;
                        }
                        int size = arrayListFindPacketData.size();
                        int i3 = 0;
                        while (i3 < size) {
                            BasePacket basePacket = arrayListFindPacketData.get(i3);
                            i3++;
                            JL_Log.d(DataHandler.f6203e, "-handlerQueue- opCode : " + basePacket.getOpCode());
                        }
                        f();
                        return;
                    }
                    JL_Log.e(DataHandler.f6203e, "-handlerQueue- findPacketData not found. ");
                    return;
                }
                if (dataInfo.getBasePacket() != null) {
                    if (dataInfo.getBasePacket().getHasResponse() == 1) {
                        if (this.f.size() < 30) {
                            this.f.add(dataInfo);
                            return;
                        } else {
                            JL_Log.i(DataHandler.f6203e, "-handlerQueue- haveResponseDataList is busy. ");
                            DataHandler.this.f6204a.errorEventCallback(OTAError.buildError(12291));
                            return;
                        }
                    }
                    if (this.f6212e.size() < 60) {
                        this.f6212e.add(dataInfo);
                    } else {
                        JL_Log.i(DataHandler.f6203e, "-handlerQueue- noResponseDataList is busy. ");
                        DataHandler.this.f6204a.errorEventCallback(OTAError.buildError(12291));
                    }
                }
            }
        }

        private boolean a(DataInfo dataInfo) {
            boolean zOffer;
            if (dataInfo != null) {
                try {
                    zOffer = this.f6211d.offer(dataInfo, 3L, TimeUnit.SECONDS);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                    zOffer = false;
                }
            } else {
                zOffer = false;
            }
            if (zOffer) {
                f();
            }
            return zOffer;
        }

        private void a() {
            ArrayList<BasePacket> arrayList = new ArrayList<>();
            ArrayList<BasePacket> arrayList2 = this.f6210c;
            if (arrayList2 != null && arrayList2.size() > 0) {
                ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList(this.f6210c);
                int size = arrayList5.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList5.get(i3);
                    i3++;
                    BasePacket basePacket = (BasePacket) obj;
                    byte[] bArrPackSendBasePacket = ParseHelper.packSendBasePacket(basePacket);
                    if (bArrPackSendBasePacket != null) {
                        if (DataHandler.this.f6204a != null) {
                            DataHandler.this.f6204a.receiveDataFromDevice(DataHandler.this.f6204a.getConnectedDevice(), bArrPackSendBasePacket);
                        }
                        if (basePacket.getType() == 1) {
                            arrayList3.add(basePacket);
                        } else {
                            arrayList.add(basePacket);
                        }
                    } else {
                        arrayList4.add(basePacket);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    this.f6210c.removeAll(arrayList3);
                }
                if (arrayList4.size() > 0) {
                    this.f6210c.removeAll(arrayList4);
                }
                a(arrayList);
                return;
            }
            a((ArrayList<BasePacket>) null);
        }

        private void a(ArrayList<BasePacket> arrayList) {
            String str;
            int i3;
            if (this.f.size() > 0) {
                ArrayList<DataInfo> arrayListB = b();
                StringBuilder sb = new StringBuilder("-checkHaveResponseList- waitList size : ");
                sb.append(arrayListB == null ? 0 : arrayListB.size());
                JL_Log.w(DataHandler.f6203e, sb.toString());
                if (arrayListB == null || arrayListB.size() <= 0) {
                    return;
                }
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                long timeInMillis = Calendar.getInstance().getTimeInMillis();
                String str2 = ", data : ";
                if (arrayList == null || arrayList.size() <= 0) {
                    str = ", data : ";
                } else {
                    int size = arrayList.size();
                    int i6 = 0;
                    while (i6 < size) {
                        int i7 = i6 + 1;
                        final BasePacket basePacket = arrayList.get(i6);
                        JL_Log.w(DataHandler.f6203e, "-checkHaveResponseList- opCode : " + basePacket.getOpCode() + ", sn : " + basePacket.getOpCodeSn());
                        int size2 = arrayListB.size();
                        int i8 = 0;
                        while (true) {
                            if (i8 >= size2) {
                                i3 = size;
                                break;
                            }
                            DataInfo dataInfo = arrayListB.get(i8);
                            int i9 = i8 + 1;
                            final DataInfo dataInfo2 = dataInfo;
                            final BasePacket basePacket2 = dataInfo2.getBasePacket();
                            if (basePacket2 != null) {
                                JL_Log.w(DataHandler.f6203e, "-checkHaveResponseList- packet opCode : " + basePacket2.getOpCode() + ", packet sn : " + basePacket2.getOpCodeSn());
                            }
                            if (basePacket2 != null && basePacket2.getOpCode() == basePacket.getOpCode() && basePacket2.getOpCodeSn() == basePacket.getOpCodeSn()) {
                                JL_Log.w(DataHandler.f6203e, "-checkHaveResponseList- callback");
                                int i10 = size;
                                final CommandCallback callback = dataInfo2.getCallback();
                                i3 = i10;
                                DataHandler.this.f6205b.post(new Runnable() { // from class: com.jieli.jl_bt_ota.tool.f
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        this.f6285a.a(callback, basePacket, dataInfo2, basePacket2);
                                    }
                                });
                                arrayList2.add(basePacket);
                                arrayList3.add(dataInfo2);
                                break;
                            }
                            int i11 = size;
                            if (dataInfo2.getTimeoutMs() < 500) {
                                dataInfo2.setTimeoutMs(500);
                            }
                            String str3 = str2;
                            if (timeInMillis - dataInfo2.getSendTime() > dataInfo2.getTimeoutMs()) {
                                int reSendCount = dataInfo2.getReSendCount();
                                JL_Log.e(DataHandler.f6203e, "wait for response timeout !!! reSend count : " + reSendCount + str3 + dataInfo2);
                                if (reSendCount >= 3) {
                                    JL_Log.e(DataHandler.f6203e, "retry count over time, callbackTimeOutError.");
                                    b(dataInfo2);
                                    arrayList2.add(basePacket);
                                    arrayList3.add(dataInfo2);
                                } else {
                                    dataInfo2.setReSendCount(reSendCount + 1);
                                    dataInfo2.setSend(false);
                                }
                            }
                            str2 = str3;
                            size = i11;
                            i8 = i9;
                        }
                        str2 = str2;
                        i6 = i7;
                        size = i3;
                    }
                    str = str2;
                    if (arrayList2.size() > 0 && this.f6210c != null) {
                        arrayList.removeAll(arrayList2);
                        this.f6210c.removeAll(arrayList2);
                    }
                    if (arrayList.size() > 0 && this.f6210c != null) {
                        JL_Log.e(DataHandler.f6203e, "-checkHaveResponseList- remove unused response.");
                        this.f6210c.removeAll(arrayList);
                    }
                    if (arrayList3.size() > 0) {
                        this.f.removeAll(arrayList3);
                        arrayList3.clear();
                        arrayListB = b();
                    }
                }
                if (arrayListB == null || arrayListB.size() <= 0) {
                    return;
                }
                int size3 = arrayListB.size();
                int i12 = 0;
                while (i12 < size3) {
                    DataInfo dataInfo3 = arrayListB.get(i12);
                    i12++;
                    DataInfo dataInfo4 = dataInfo3;
                    if (dataInfo4.getTimeoutMs() < 500) {
                        dataInfo4.setTimeoutMs(500);
                    }
                    if (timeInMillis - dataInfo4.getSendTime() > dataInfo4.getTimeoutMs()) {
                        int reSendCount2 = dataInfo4.getReSendCount();
                        JL_Log.e(DataHandler.f6203e, "wait for response timeout 222222 !!! reSend count : " + reSendCount2 + str + dataInfo4);
                        if (reSendCount2 >= 3) {
                            JL_Log.e(DataHandler.f6203e, "retry count over time 222222, callbackTimeOutError.");
                            b(dataInfo4);
                            arrayList3.add(dataInfo4);
                        } else {
                            dataInfo4.setReSendCount(reSendCount2 + 1);
                            dataInfo4.setSend(false);
                        }
                    }
                }
                if (arrayList3.size() > 0) {
                    this.f.removeAll(arrayList3);
                    return;
                }
                return;
            }
            if (arrayList == null || arrayList.size() <= 0 || this.f6210c == null) {
                return;
            }
            JL_Log.e(DataHandler.f6203e, "-checkHaveResponseList- 22222 remove unused response.");
            this.f6210c.removeAll(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(CommandCallback commandCallback, BasePacket basePacket, DataInfo dataInfo, BasePacket basePacket2) {
            if (commandCallback != null) {
                CommandBase commandBaseConvert2Command = ParseHelper.convert2Command(basePacket, DataHandler.this.f6204a.getCacheCommand(dataInfo.getDevice(), basePacket));
                if (commandBaseConvert2Command == null) {
                    commandCallback.onErrCode(OTAError.buildError(12293));
                } else {
                    commandCallback.onCommandResponse(commandBaseConvert2Command);
                }
            }
            DataHandler.this.f6204a.removeCacheCommand(dataInfo.getDevice(), basePacket2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void a(CommandCallback commandCallback) {
            BaseError baseErrorBuildError = OTAError.buildError(12295);
            if (commandCallback != null) {
                commandCallback.onErrCode(baseErrorBuildError);
            }
            DataHandler.this.f6204a.errorEventCallback(baseErrorBuildError);
        }
    }

    public interface ThreadStateListener {
        void onFinish(long j2);

        void onStart(long j2);
    }

    public class TimerThread extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f6216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f6217b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final ThreadStateListener f6218c;

        public TimerThread(long j2, ThreadStateListener threadStateListener) {
            super("TimerThread");
            this.f6216a = j2;
            this.f6218c = threadStateListener;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.f6217b) {
                try {
                    Thread.sleep(this.f6216a);
                } catch (InterruptedException e7) {
                    e7.printStackTrace();
                }
                if (DataHandler.this.f6207d == null) {
                    break;
                } else {
                    DataHandler.this.f6207d.f();
                }
            }
            this.f6217b = false;
            JL_Log.w(DataHandler.f6203e, "TimerThread is end....name : " + getName());
            ThreadStateListener threadStateListener = this.f6218c;
            if (threadStateListener != null) {
                threadStateListener.onFinish(getId());
            }
        }

        @Override // java.lang.Thread
        public synchronized void start() {
            this.f6217b = true;
            super.start();
            JL_Log.w(DataHandler.f6203e, "TimerThread is start....name : " + getName());
            ThreadStateListener threadStateListener = this.f6218c;
            if (threadStateListener != null) {
                threadStateListener.onStart(getId());
            }
        }

        public synchronized void a() {
            this.f6217b = false;
        }
    }

    public class WorkThread extends HandlerThread implements Handler.Callback {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private static final int f6220c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final int f6221d = 2;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Handler f6222a;

        public WorkThread(String str) {
            super(str, 10);
        }

        public Handler getWorkHandler() {
            if (this.f6222a == null) {
                this.f6222a = new Handler(getLooper(), this);
            }
            return this.f6222a;
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            int i3 = message.what;
            if (i3 == 1) {
                DataInfo dataInfo = (DataInfo) message.obj;
                if (DataHandler.this.f6207d == null) {
                    return false;
                }
                DataHandler.this.f6207d.tryToAddSendData(dataInfo);
                return false;
            }
            if (i3 != 2) {
                return false;
            }
            DataInfo dataInfo2 = (DataInfo) message.obj;
            if (DataHandler.this.f6207d == null || dataInfo2 == null) {
                return false;
            }
            DataHandler.this.f6207d.tryToAddRecvData(dataInfo2);
            return false;
        }

        @Override // android.os.HandlerThread
        public void onLooperPrepared() {
            super.onLooperPrepared();
            this.f6222a = new Handler(getLooper(), this);
        }

        public void tryToAddRecvData(DataInfo dataInfo) {
            if (this.f6222a == null) {
                this.f6222a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f6222a.obtainMessage();
            messageObtainMessage.what = 2;
            messageObtainMessage.obj = dataInfo;
            this.f6222a.sendMessage(messageObtainMessage);
        }

        public void tryToAddSendData(DataInfo dataInfo) {
            if (this.f6222a == null) {
                this.f6222a = new Handler(getLooper(), this);
            }
            Message messageObtainMessage = this.f6222a.obtainMessage();
            messageObtainMessage.what = 1;
            messageObtainMessage.obj = dataInfo;
            this.f6222a.sendMessage(messageObtainMessage);
        }
    }

    public DataHandler(BluetoothOTAManager bluetoothOTAManager) {
        this.f6204a = bluetoothOTAManager;
        a();
    }

    private void d() {
        WorkThread workThread = this.f6206c;
        if (workThread != null) {
            workThread.quitSafely();
            this.f6206c = null;
        }
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void addRecvData(DataInfo dataInfo) {
        if (this.f6206c == null) {
            a();
        }
        this.f6206c.tryToAddRecvData(dataInfo);
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void addSendData(DataInfo dataInfo) {
        if (this.f6206c == null) {
            a();
        }
        this.f6206c.tryToAddSendData(dataInfo);
    }

    @Override // com.jieli.jl_bt_ota.tool.IDataHandler
    public void release() {
        JL_Log.e(f6203e, "-release-");
        c();
    }

    private void b() {
        if (this.f6206c == null) {
            this.f6206c = new WorkThread("Work_Thread");
        }
        this.f6206c.start();
    }

    private void c() {
        DataHandlerThread dataHandlerThread = this.f6207d;
        if (dataHandlerThread != null) {
            dataHandlerThread.stopThread();
        }
        d();
    }

    private void a() {
        if (this.f6207d == null) {
            DataHandlerThread dataHandlerThread = new DataHandlerThread();
            this.f6207d = dataHandlerThread;
            dataHandlerThread.start();
            b();
        }
    }
}
