package com.jieli.bluetooth.bean.command.file_op;

import com.jieli.bluetooth.bean.base.CommandWithResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class StopLrcGetCmd extends CommandWithResponse<CommonResponse> {
    public StopLrcGetCmd() {
        super(16, "StopLrcGetCmd");
    }
}
