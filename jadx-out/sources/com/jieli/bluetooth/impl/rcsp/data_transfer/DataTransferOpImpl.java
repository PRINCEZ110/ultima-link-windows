package com.jieli.bluetooth.impl.rcsp.data_transfer;

import a3.n;
import android.bluetooth.BluetoothDevice;
import android.os.Handler;
import android.os.Message;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.data.DataTransferCmd;
import com.jieli.bluetooth.bean.data.DataParams;
import com.jieli.bluetooth.bean.data.ReadDataCache;
import com.jieli.bluetooth.bean.data.ReadParams;
import com.jieli.bluetooth.bean.data.SendDataCache;
import com.jieli.bluetooth.bean.data.SendParams;
import com.jieli.bluetooth.constant.ErrorCode;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.callback.BooleanRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.CustomRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback;
import com.jieli.bluetooth.interfaces.rcsp.data.IDataTransferOp;
import com.jieli.bluetooth.interfaces.rcsp.data.OnDataEventCallback;
import com.jieli.bluetooth.interfaces.rcsp.data.OnDataTransferListener;
import com.jieli.bluetooth.tool.DeviceStatusManager;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CHexConver;
import com.jieli.bluetooth.utils.CommonUtil;
import com.jieli.bluetooth.utils.CryptoUtil;
import com.jieli.bluetooth.utils.JL_Log;

/* JADX INFO: loaded from: classes.dex */
public class DataTransferOpImpl extends BaseFunction implements IDataTransferOp {
    public static int WAITING_FOR_DATA_TIMEOUT = 20000;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f5499g = 5237;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile DataTransferOpImpl f5500h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceStatusManager f5501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CallbackManager f5502b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public volatile BluetoothDevice f5503c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile SendDataCache f5504d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile ReadDataCache f5505e;
    public final OnRcspCallback f;

    public static class CallbackManager extends CbBasicHelper<OnDataTransferListener> implements OnDataTransferListener {
        public CallbackManager(Handler handler) {
            super(handler);
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.data.OnDataTransferListener
        public void onError(final BluetoothDevice bluetoothDevice, final BaseError baseError) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.b
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnDataTransferListener) obj).onError(bluetoothDevice, baseError);
                }
            });
        }

        @Override // com.jieli.bluetooth.interfaces.rcsp.data.OnDataTransferListener
        public void onReceiveData(final BluetoothDevice bluetoothDevice, final int i3, final byte[] bArr) {
            postCbEvent(new CbBasicHelper.ICallbackHandler() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.a
                @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
                public final void onCallback(Object obj) {
                    ((OnDataTransferListener) obj).onReceiveData(bluetoothDevice, i3, bArr);
                }
            });
        }
    }

    public DataTransferOpImpl(RcspOpImpl rcspOpImpl) {
        super(rcspOpImpl);
        OnRcspCallback onRcspCallback = new OnRcspCallback() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.DataTransferOpImpl.7
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onConnectStateChange(BluetoothDevice bluetoothDevice, int i3) {
                if (i3 != 1) {
                    BaseError baseError = new BaseError(2, 8198);
                    DataTransferOpImpl.this.b(bluetoothDevice, baseError);
                    DataTransferOpImpl.this.a(bluetoothDevice, baseError);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspCallback
            public void onRcspCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase == null || commandBase.getId() != 48) {
                    return;
                }
                DataTransferCmd dataTransferCmd = (DataTransferCmd) commandBase;
                JL_Log.d(((BaseFunction) DataTransferOpImpl.this).tag, "onRcspCommand", commandBase.toString());
                if (commandBase.getParam() instanceof DataTransferCmd.SendDataParam) {
                    DataTransferOpImpl.this.a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.SendDataParam) commandBase.getParam());
                } else if (commandBase.getParam() instanceof DataTransferCmd.ReadDataParam) {
                    DataTransferOpImpl.this.a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.DataTransferParam) commandBase.getParam());
                } else if (commandBase.getParam() instanceof DataTransferCmd.DataTransferParam) {
                    DataTransferOpImpl.this.a(bluetoothDevice, dataTransferCmd, (DataTransferCmd.DataTransferParam) commandBase.getParam());
                }
            }
        };
        this.f = onRcspCallback;
        this.f5501a = rcspOpImpl.getStatusManager();
        this.f5502b = new CallbackManager(this.uiHandler);
        rcspOpImpl.registerOnRcspCallback(onRcspCallback);
    }

    public static DataTransferOpImpl instance(RcspOpImpl rcspOpImpl) {
        if (f5500h == null) {
            synchronized (DataTransferOpImpl.class) {
                try {
                    if (f5500h == null) {
                        f5500h = new DataTransferOpImpl(rcspOpImpl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f5500h;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.data.IDataTransferOp
    public void addOnDataTransferListener(OnDataTransferListener onDataTransferListener) {
        this.f5502b.addCallback(onDataTransferListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.data.IDataTransferOp
    public void cancelDataTransfer(BluetoothDevice bluetoothDevice, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onSuccess(bluetoothDevice, Boolean.FALSE);
        }
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        super.destroy();
        this.rcspOp.unregisterOnRcspCallback(this.f);
        b(this.f5503c, new BaseError(3, ErrorCode.SUB_ERR_OPERATION_CANCEL, "Cancel send data task."));
        this.f5502b.release();
        f5500h = null;
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction
    public boolean handleUIMessage(Message message) {
        if (5237 == message.what) {
            Object obj = message.obj;
            if (obj instanceof BluetoothDevice) {
                a((BluetoothDevice) obj, new BaseError(2, 12304, "Waiting for data timeout."));
            }
        }
        return super.handleUIMessage(message);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.data.IDataTransferOp
    public boolean isDataTransfer(BluetoothDevice bluetoothDevice) {
        return isFlowRunning(bluetoothDevice, 2);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.data.IDataTransferOp
    public void readLargeData(BluetoothDevice bluetoothDevice, DataParams dataParams, final OnDataEventCallback onDataEventCallback) {
        if (bluetoothDevice == null || dataParams == null) {
            a("readLargeData", onDataEventCallback, bluetoothDevice, new BaseError(4097, "ReadParams can not be null."));
        } else if (isDataTransfer(bluetoothDevice) || b() || a()) {
            a("readLargeData", onDataEventCallback, bluetoothDevice, new BaseError(2, 12305));
        } else {
            a(bluetoothDevice, new DataTransferCmd.ReadDataParam(dataParams.getDataType(), dataParams.getVersion(), dataParams.getSendLimit(), dataParams.getReceiveLimit()), new OnRcspActionCallback<DataTransferCmd.ReadDataResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.DataTransferOpImpl.2
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                    DataTransferOpImpl.this.a("readLargeData", onDataEventCallback, bluetoothDevice2, baseError);
                }

                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
                public void onSuccess(BluetoothDevice bluetoothDevice2, DataTransferCmd.ReadDataResponse readDataResponse) {
                    if (readDataResponse.getResult() != 0) {
                        onError(bluetoothDevice2, BaseError.buildResponseBadResult(readDataResponse.getResult(), 48));
                        return;
                    }
                    int maxReceiveMtu = DataTransferOpImpl.this.f5501a.getMaxReceiveMtu(bluetoothDevice2);
                    if (readDataResponse.getSendDataLimit() >= maxReceiveMtu) {
                        onError(bluetoothDevice2, new BaseError(1, 4097, CommonUtil.formatString("Data sending limit exceeded the protocol MTU[%d] range.", Integer.valueOf(maxReceiveMtu))));
                        return;
                    }
                    DataTransferOpImpl.this.a(bluetoothDevice2);
                    DataTransferOpImpl.this.a(new ReadDataCache(new ReadParams(readDataResponse.getType(), readDataResponse.getVersion(), readDataResponse.getSendDataLimit(), readDataResponse.getReceiveDataLimit(), readDataResponse.getDataLen(), readDataResponse.getCrc())).setCallback(onDataEventCallback));
                    DataTransferOpImpl.this.setWorkState(bluetoothDevice2, 2, true);
                    if (DataTransferOpImpl.this.f5505e.getCallback() != null) {
                        DataTransferOpImpl.this.f5505e.getCallback().onBegin(bluetoothDevice2, 0);
                    }
                    DataTransferOpImpl.this.addTimeoutTask(DataTransferOpImpl.f5499g, bluetoothDevice2, DataTransferOpImpl.WAITING_FOR_DATA_TIMEOUT);
                }
            });
        }
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.data.IDataTransferOp
    public void removeOnDataTransferListener(OnDataTransferListener onDataTransferListener) {
        this.f5502b.removeCallback(onDataTransferListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.data.IDataTransferOp
    public void sendLargeData(BluetoothDevice bluetoothDevice, SendParams sendParams, OnDataEventCallback onDataEventCallback) {
        if (bluetoothDevice == null || sendParams == null) {
            a("sendLargeData", onDataEventCallback, bluetoothDevice, new BaseError(4097, "SendParams can not be null."));
            return;
        }
        if (isDataTransfer(bluetoothDevice) || b()) {
            a("sendLargeData", onDataEventCallback, bluetoothDevice, new BaseError(3, 12305));
            return;
        }
        a(bluetoothDevice);
        a(new SendDataCache(sendParams, onDataEventCallback));
        setWorkState(bluetoothDevice, 2, true);
        a(bluetoothDevice, new DataTransferCmd.SendDataParam(sendParams.getDataType(), sendParams.getVersion(), sendParams.getDataLen(), sendParams.getDataCrc(), sendParams.getSendLimit(), sendParams.getReceiveLimit()), new OnRcspActionCallback<DataTransferCmd.SendDataResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.DataTransferOpImpl.1
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                DataTransferOpImpl.this.b(bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, DataTransferCmd.SendDataResponse sendDataResponse) {
                if (sendDataResponse.getResult() != 0) {
                    onError(bluetoothDevice2, BaseError.buildResponseBadResult(sendDataResponse.getResult(), 48));
                    return;
                }
                if (DataTransferOpImpl.this.isDataTransfer(bluetoothDevice2) && DataTransferOpImpl.this.b()) {
                    int maxReceiveMtu = DataTransferOpImpl.this.f5501a.getMaxReceiveMtu(bluetoothDevice2);
                    if (sendDataResponse.getReceiveDataLimit() >= maxReceiveMtu) {
                        onError(bluetoothDevice2, new BaseError(1, 4097, CommonUtil.formatString("Data Receiving limit exceeded the protocol MTU[%d] range.", Integer.valueOf(maxReceiveMtu))));
                        return;
                    }
                    DataTransferOpImpl.this.f5504d.setSendLimit(sendDataResponse.getSendDataLimit());
                    DataTransferOpImpl.this.f5504d.setReceiveLimit(sendDataResponse.getReceiveDataLimit());
                    DataTransferOpImpl.this.f5504d.setOffset(0);
                    DataTransferOpImpl.this.f5504d.setSeq(-1);
                    if (DataTransferOpImpl.this.f5504d.getCallback() != null) {
                        DataTransferOpImpl.this.f5504d.getCallback().onBegin(bluetoothDevice2, 1);
                    }
                    DataTransferOpImpl dataTransferOpImpl = DataTransferOpImpl.this;
                    dataTransferOpImpl.a(bluetoothDevice2, dataTransferOpImpl.f5504d);
                }
            }
        });
    }

    public final boolean b() {
        return this.f5504d != null;
    }

    public final void b(BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (bluetoothDevice == null || baseError == null || !b() || !BluetoothUtil.deviceEquals(this.f5503c, bluetoothDevice)) {
            return;
        }
        OnDataEventCallback callback = this.f5504d.getCallback();
        this.f5504d.release();
        a((SendDataCache) null);
        a((BluetoothDevice) null);
        setWorkState(bluetoothDevice, 2, false);
        a("onSendError", callback, bluetoothDevice, baseError);
    }

    public final boolean a() {
        return this.f5505e != null;
    }

    public final void a(BluetoothDevice bluetoothDevice) {
        this.f5503c = bluetoothDevice;
    }

    public final void a(SendDataCache sendDataCache) {
        this.f5504d = sendDataCache;
    }

    public final void a(ReadDataCache readDataCache) {
        this.f5505e = readDataCache;
    }

    public final void a(String str, OnDataEventCallback onDataEventCallback, BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (bluetoothDevice == null || baseError == null) {
            return;
        }
        JL_Log.w(this.tag, str, "(SendDataError) ---> device : " + bluetoothDevice + ", " + baseError);
        if (onDataEventCallback != null) {
            onDataEventCallback.onError(bluetoothDevice, baseError);
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, BaseError baseError) {
        if (bluetoothDevice == null || baseError == null || !a() || !BluetoothUtil.deviceEquals(this.f5503c, bluetoothDevice)) {
            return;
        }
        OnDataEventCallback callback = this.f5505e.getCallback();
        removeTimeoutTask(f5499g);
        this.f5505e.release();
        a((ReadDataCache) null);
        a((BluetoothDevice) null);
        setWorkState(bluetoothDevice, 2, false);
        a("onReadError", callback, bluetoothDevice, baseError);
        this.f5502b.onError(bluetoothDevice, baseError);
    }

    public final void a(BluetoothDevice bluetoothDevice, SendDataCache sendDataCache) {
        if (bluetoothDevice == null || sendDataCache == null || !isDataTransfer(bluetoothDevice)) {
            return;
        }
        int receiveLimit = sendDataCache.getReceiveLimit();
        boolean z4 = sendDataCache.getOffset() + receiveLimit >= sendDataCache.getDataLen();
        int iMin = Math.min(sendDataCache.getDataLen() - sendDataCache.getOffset(), receiveLimit);
        byte[] bArr = new byte[iMin];
        System.arraycopy(sendDataCache.getData(), sendDataCache.getOffset(), bArr, 0, iMin);
        short sCRC16 = CryptoUtil.CRC16(bArr, (short) 0);
        sendDataCache.setSeq(sendDataCache.getSeq() + 1);
        DataTransferCmd.DataTransferParam dataTransferParam = new DataTransferCmd.DataTransferParam(sendDataCache.getDataType(), z4, sendDataCache.getSeq(), sCRC16, sendDataCache.getOffset(), bArr);
        sendDataCache.setOffset(sendDataCache.getOffset() + iMin);
        a(bluetoothDevice, dataTransferParam, new OnRcspActionCallback<DataTransferCmd.DataTransferResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.DataTransferOpImpl.3
            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onError(BluetoothDevice bluetoothDevice2, BaseError baseError) {
                DataTransferOpImpl.this.b(bluetoothDevice2, baseError);
            }

            @Override // com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback
            public void onSuccess(BluetoothDevice bluetoothDevice2, DataTransferCmd.DataTransferResponse dataTransferResponse) {
                String str;
                if (dataTransferResponse.getResult() != 0) {
                    try {
                        str = (dataTransferResponse.getMessage() == null || dataTransferResponse.getMessage().length <= 0) ? "" : new String(dataTransferResponse.getMessage());
                    } catch (Exception e7) {
                        e7.printStackTrace();
                    }
                    BaseError baseErrorBuildResponseBadResult = BaseError.buildResponseBadResult(dataTransferResponse.getResult(), 48);
                    if (!str.isEmpty()) {
                        baseErrorBuildResponseBadResult.setMessage(str);
                    }
                    onError(bluetoothDevice2, baseErrorBuildResponseBadResult);
                    return;
                }
                if (DataTransferOpImpl.this.isDataTransfer(bluetoothDevice2) && DataTransferOpImpl.this.b()) {
                    if (!dataTransferResponse.isEnd()) {
                        if (DataTransferOpImpl.this.f5504d.getDataLen() > 0) {
                            float offset = (DataTransferOpImpl.this.f5504d.getOffset() * 100.0f) / DataTransferOpImpl.this.f5504d.getDataLen();
                            if (DataTransferOpImpl.this.f5504d.getCallback() != null) {
                                DataTransferOpImpl.this.f5504d.getCallback().onProgress(bluetoothDevice2, offset);
                            }
                        }
                        DataTransferOpImpl dataTransferOpImpl = DataTransferOpImpl.this;
                        dataTransferOpImpl.a(bluetoothDevice2, dataTransferOpImpl.f5504d);
                        return;
                    }
                    OnDataEventCallback callback = DataTransferOpImpl.this.f5504d.getCallback();
                    int dataType = DataTransferOpImpl.this.f5504d.getDataType();
                    byte[] data = DataTransferOpImpl.this.f5504d.getData();
                    DataTransferOpImpl.this.f5504d.release();
                    DataTransferOpImpl.this.a((SendDataCache) null);
                    DataTransferOpImpl.this.a((BluetoothDevice) null);
                    DataTransferOpImpl.this.setWorkState(bluetoothDevice2, 2, false);
                    if (callback != null) {
                        callback.onProgress(bluetoothDevice2, 100.0f);
                        callback.onStop(bluetoothDevice2, dataType, data);
                    }
                }
            }
        });
    }

    public final void a(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd, DataTransferCmd.SendDataParam sendDataParam) {
        if (bluetoothDevice == null || dataTransferCmd == null || sendDataParam == null) {
            return;
        }
        if (a()) {
            dataTransferCmd.setParam(null);
            dataTransferCmd.setStatus(3);
            this.rcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
            return;
        }
        JL_Log.d(this.tag, "handleDataParam", sendDataParam.toString());
        DataTransferCmd.SendDataResponse sendDataResponse = new DataTransferCmd.SendDataResponse(sendDataParam.getWay(), sendDataParam.getType(), sendDataParam.getVersion(), 0, sendDataParam.getSendDataLimit(), sendDataParam.getReceiveDataLimit());
        JL_Log.d(this.tag, "handleDataParam", sendDataResponse + "\n data = " + CHexConver.byte2HexStr(sendDataResponse.getParamData()));
        dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(sendDataResponse.getParamData()));
        dataTransferCmd.setStatus(0);
        this.rcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
        a(bluetoothDevice);
        a(new ReadDataCache(new ReadParams(sendDataParam.getType(), sendDataParam.getVersion(), sendDataParam.getSendDataLimit(), sendDataParam.getReceiveDataLimit(), sendDataParam.getDataLen(), sendDataParam.getCrc())));
        setWorkState(bluetoothDevice, 2, true);
        addTimeoutTask(f5499g, bluetoothDevice, WAITING_FOR_DATA_TIMEOUT);
    }

    public final void a(BluetoothDevice bluetoothDevice, DataTransferCmd dataTransferCmd, DataTransferCmd.DataTransferParam dataTransferParam) {
        int i3;
        if (bluetoothDevice == null || dataTransferCmd == null || dataTransferParam == null) {
            return;
        }
        if (!a()) {
            dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(new DataTransferCmd.DataTransferResponse(dataTransferParam.getType(), true, dataTransferParam.getSeq(), 7, a(7).getBytes()).getParamData()));
            dataTransferCmd.setStatus(0);
            this.rcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
            return;
        }
        removeTimeoutTask(f5499g);
        byte[] data = dataTransferParam.getData();
        short sCRC16 = CryptoUtil.CRC16(data, (short) 0);
        JL_Log.d(this.tag, "handleDataEvent", CommonUtil.formatString("device give crc = %s, app count crc = %s", CommonUtil.formatInt(dataTransferParam.getCrc()), CommonUtil.formatInt(sCRC16)));
        int i6 = 1;
        if (sCRC16 == dataTransferParam.getCrc()) {
            JL_Log.d(this.tag, "handleDataEvent", CommonUtil.formatString("device give seq = %d, app count seq = %d", Integer.valueOf(dataTransferParam.getSeq()), Integer.valueOf(this.f5505e.getSeq() + 1)));
            if (this.f5505e.getSeq() + 1 == dataTransferParam.getSeq()) {
                boolean zPutData = this.f5505e.putData(data);
                JL_Log.d(this.tag, "handleDataEvent", "write data result : " + zPutData + ", data size = " + data.length);
                if (zPutData) {
                    this.f5505e.setOffset(dataTransferParam.getOffset());
                    this.f5505e.setSeq(dataTransferParam.getSeq());
                    if (dataTransferParam.isEnd()) {
                        short sCRC17 = CryptoUtil.CRC16(this.f5505e.getOutputData(), (short) 0);
                        JL_Log.i(this.tag, "handleDataEvent", CommonUtil.formatString("Checking Data Integrity. totalCrc : %s, device give data crc = %s.", CommonUtil.formatInt(sCRC17), CommonUtil.formatInt(this.f5505e.getCrc())));
                        if (sCRC17 != this.f5505e.getCrc()) {
                        }
                    }
                    i3 = 0;
                } else {
                    i6 = 6;
                }
                i3 = i6;
            } else {
                i3 = 2;
            }
        } else {
            i3 = i6;
        }
        DataTransferCmd.DataTransferResponse dataTransferResponse = new DataTransferCmd.DataTransferResponse(dataTransferParam.getType(), dataTransferParam.isEnd(), dataTransferParam.getSeq(), i3, a(i3).getBytes());
        int i7 = i3;
        JL_Log.d(this.tag, "handleDataEvent", "result : " + a(i7));
        dataTransferCmd.setParam(new DataTransferCmd.CustomReplyParam(dataTransferResponse.getParamData()));
        dataTransferCmd.setStatus(0);
        this.rcspOp.sendCommandResponse(bluetoothDevice, dataTransferCmd, null);
        if (i7 == 0) {
            OnDataEventCallback callback = this.f5505e.getCallback();
            if (dataTransferParam.isEnd()) {
                byte[] bArr = (byte[]) this.f5505e.getOutputData().clone();
                this.f5505e.release();
                a((ReadDataCache) null);
                a((BluetoothDevice) null);
                setWorkState(bluetoothDevice, 2, false);
                if (callback != null) {
                    callback.onProgress(bluetoothDevice, 100.0f);
                    callback.onStop(bluetoothDevice, dataTransferParam.getType(), bArr);
                }
                this.f5502b.onReceiveData(bluetoothDevice, dataTransferParam.getType(), bArr);
                return;
            }
            if (this.f5505e.getDataLen() > 0) {
                float offset = ((this.f5505e.getOffset() + data.length) * 100.0f) / this.f5505e.getDataLen();
                if (callback != null) {
                    callback.onProgress(bluetoothDevice, offset);
                }
            }
            addTimeoutTask(f5499g, bluetoothDevice, WAITING_FOR_DATA_TIMEOUT);
            return;
        }
        a(bluetoothDevice, BaseError.buildResponseBadResult(i7, 48));
    }

    public final void a(BluetoothDevice bluetoothDevice, DataTransferCmd.SendDataParam sendDataParam, OnRcspActionCallback<DataTransferCmd.SendDataResponse> onRcspActionCallback) {
        if (bluetoothDevice != null && sendDataParam != null) {
            this.rcspOp.sendRcspCommand(bluetoothDevice, new DataTransferCmd(sendDataParam), new CustomRcspActionCallback("sendDataParam", onRcspActionCallback, new IResponseParser<DataTransferCmd.SendDataResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.DataTransferOpImpl.4
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public DataTransferCmd.SendDataResponse obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (commandBase != null && commandBase.getStatus() == 0 && (commandBase.getResponse() instanceof DataTransferCmd.SendDataResponse)) {
                        return (DataTransferCmd.SendDataResponse) commandBase.getResponse();
                    }
                    return null;
                }
            }));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(1, 4097, "SendDataParam can not be null."));
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, DataTransferCmd.ReadDataParam readDataParam, OnRcspActionCallback<DataTransferCmd.ReadDataResponse> onRcspActionCallback) {
        if (bluetoothDevice != null && readDataParam != null) {
            this.rcspOp.sendRcspCommand(bluetoothDevice, new DataTransferCmd(readDataParam), new CustomRcspActionCallback("readDataParam", onRcspActionCallback, new IResponseParser<DataTransferCmd.ReadDataResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.DataTransferOpImpl.5
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public DataTransferCmd.ReadDataResponse obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (commandBase != null && commandBase.getStatus() == 0 && (commandBase.getResponse() instanceof DataTransferCmd.ReadDataResponse)) {
                        return (DataTransferCmd.ReadDataResponse) commandBase.getResponse();
                    }
                    return null;
                }
            }));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(1, 4097, "ReadDataParam can not be null."));
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, DataTransferCmd.DataTransferParam dataTransferParam, OnRcspActionCallback<DataTransferCmd.DataTransferResponse> onRcspActionCallback) {
        if (bluetoothDevice != null && dataTransferParam != null) {
            this.rcspOp.sendRcspCommand(bluetoothDevice, new DataTransferCmd(dataTransferParam), new CustomRcspActionCallback("sendDataBlock", onRcspActionCallback, new IResponseParser<DataTransferCmd.DataTransferResponse>() { // from class: com.jieli.bluetooth.impl.rcsp.data_transfer.DataTransferOpImpl.6
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public int hasResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    return 0;
                }

                /* JADX WARN: Can't rename method to resolve collision */
                @Override // com.jieli.bluetooth.interfaces.rcsp.callback.IResponseParser
                public DataTransferCmd.DataTransferResponse obtainResult(BluetoothDevice bluetoothDevice2, CommandBase commandBase) {
                    if (commandBase != null && commandBase.getStatus() == 0 && (commandBase.getResponse() instanceof DataTransferCmd.DataTransferResponse)) {
                        return (DataTransferCmd.DataTransferResponse) commandBase.getResponse();
                    }
                    return null;
                }
            }));
        } else if (onRcspActionCallback != null) {
            onRcspActionCallback.onError(bluetoothDevice, new BaseError(1, 4097, "DataTransferParam can not be null."));
        }
    }

    public final void a(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.rcspOp.sendRcspCommand(bluetoothDevice, new DataTransferCmd(new DataTransferCmd.CancelTransferParam(i3)), new BooleanRcspActionCallback("cancelTransfer", onRcspActionCallback));
    }

    public static String a(int i3) {
        switch (i3) {
            case 0:
                return "Successful.";
            case 1:
                return "CRC error.";
            case 2:
                return "Sequence error.";
            case 3:
                return "Data type is not supported.";
            case 4:
                return "Transfer way is not supported.";
            case 5:
                return "Data length is out of bounds.";
            case 6:
                return "Read/write Data Exception.";
            case 7:
                return "Missing parameter configuration.";
            default:
                return n.e(i3, "Unknown error : ");
        }
    }
}
