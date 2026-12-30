package com.jieli.bluetooth.bean.command.data;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.parameter.DataParam;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class DataHasResponseCmd extends CommandWithParamAndResponse<DataParam, CommonResponse> {
    public DataHasResponseCmd(DataParam dataParam) {
        super(1, "DataHasResponseCmd", dataParam);
    }
}
