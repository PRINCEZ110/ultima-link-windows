package com.jieli.bluetooth.bean.command.data;

import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.parameter.DataParam;

/* JADX INFO: loaded from: classes.dex */
public class DataCmd extends CommandBase<DataParam, CommonResponse> {
    public DataCmd(DataParam dataParam) {
        this(dataParam, 1);
    }

    public DataCmd(DataParam dataParam, int i3) {
        super(1, "DataCmd", i3);
        setParam(dataParam);
    }
}
