package com.jieli.bluetooth.bean.command;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.parameter.NotifyAppInfoParam;
import com.jieli.bluetooth.constant.Command;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class NotifyAppInfoCmd extends CommandWithParamAndResponse<NotifyAppInfoParam, CommonResponse> {
    public NotifyAppInfoCmd(NotifyAppInfoParam notifyAppInfoParam) {
        super(Command.CMD_NOTIFY_DEVICE_APP_INFO, "NotifyAppInfoCmd", notifyAppInfoParam);
    }
}
