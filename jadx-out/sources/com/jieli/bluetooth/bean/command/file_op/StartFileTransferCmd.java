package com.jieli.bluetooth.bean.command.file_op;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.parameter.StartFileTransferParam;
import com.jieli.bluetooth.bean.response.StartFileTranferResponse;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class StartFileTransferCmd extends CommandWithParamAndResponse<StartFileTransferParam, StartFileTranferResponse> {
    public StartFileTransferCmd(StartFileTransferParam startFileTransferParam) {
        super(22, "StartFileTransferCmd", startFileTransferParam);
    }
}
