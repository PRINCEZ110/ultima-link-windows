package com.jieli.bluetooth.interfaces.rcsp.callback;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.utils.BluetoothUtil;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class CustomRcspActionCallback<T> implements RcspCommandCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f5730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final OnRcspActionCallback<T> f5732c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final IResponseParser<T> f5733d;

    public CustomRcspActionCallback(String str, OnRcspActionCallback<T> onRcspActionCallback, IResponseParser<T> iResponseParser) {
        this("RcspCommandCallback", str, onRcspActionCallback, iResponseParser);
    }

    public final void a(BluetoothDevice bluetoothDevice, T t6) {
        OnRcspActionCallback<T> onRcspActionCallback = this.f5732c;
        if (onRcspActionCallback != null) {
            onRcspActionCallback.onSuccess(bluetoothDevice, t6);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
    public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase == null) {
            a(bluetoothDevice, this.f5733d.obtainResult(bluetoothDevice, null));
            return;
        }
        int status = commandBase.getStatus();
        if (status != 0) {
            onErrCode(bluetoothDevice, BaseError.buildResponseBadStatus(status, commandBase.getId(), commandBase.getOpCodeSn()).setMessage(CommonUtil.formatString("The device response a bad state : %s.", BluetoothUtil.printResponseStatus(status))));
            return;
        }
        int iHasResult = this.f5733d.hasResult(bluetoothDevice, commandBase);
        if (iHasResult != 0) {
            onErrCode(bluetoothDevice, BaseError.buildResponseBadResult(iHasResult, commandBase.getId()).setMessage(CommonUtil.formatString("The device response a bad result : %d.", Integer.valueOf(iHasResult))));
        } else {
            a(bluetoothDevice, this.f5733d.obtainResult(bluetoothDevice, commandBase));
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
    public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
        CommonUtil.callbackErrorEvent(this.f5730a, this.f5731b, this.f5732c, bluetoothDevice, baseError);
    }

    public CustomRcspActionCallback(String str, String str2, OnRcspActionCallback<T> onRcspActionCallback, IResponseParser<T> iResponseParser) {
        this.f5730a = str;
        this.f5731b = str2;
        this.f5732c = onRcspActionCallback;
        this.f5733d = iResponseParser;
    }
}
