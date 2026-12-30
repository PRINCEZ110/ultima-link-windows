package com.jieli.bluetooth.bean.command;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.parameter.StartPeripheralsScanParam;
import com.jieli.bluetooth.bean.response.StartPeripheralsScanResponse;

/* JADX INFO: loaded from: classes.dex */
public class StartClassBluetoothScanCmd extends CommandWithParamAndResponse<StartPeripheralsScanParam, StartPeripheralsScanResponse> {
    public StartClassBluetoothScanCmd(StartPeripheralsScanParam startPeripheralsScanParam) {
        super(18, "StartClassBluetoothScanCmd", startPeripheralsScanParam);
    }
}
