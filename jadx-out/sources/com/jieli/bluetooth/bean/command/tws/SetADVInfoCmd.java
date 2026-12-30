package com.jieli.bluetooth.bean.command.tws;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.parameter.SetADVInfoParam;
import com.jieli.bluetooth.bean.response.SetADVResponse;
import com.jieli.bluetooth.constant.Command;

/* JADX INFO: loaded from: classes.dex */
public class SetADVInfoCmd extends CommandWithParamAndResponse<SetADVInfoParam, SetADVResponse> {
    public SetADVInfoCmd(SetADVInfoParam setADVInfoParam) {
        super(Command.CMD_ADV_SETTINGS, "SetADVInfoCmd", setADVInfoParam);
    }
}
