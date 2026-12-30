package com.jieli.bluetooth.bean.command.file_op;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.parameter.NotifyFileTransferParam;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NotifyFileTransferOpCmd extends CommandWithParamAndResponse<NotifyFileTransferParam, CommonResponse> {
    public NotifyFileTransferOpCmd(NotifyFileTransferParam notifyFileTransferParam) {
        super(24, "NotifyFileTransferOpCmd", notifyFileTransferParam);
    }
}
