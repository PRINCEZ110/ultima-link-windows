package com.jieli.bluetooth.bean.command;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.parameter.PhoneCallRequestParam;

/* JADX INFO: loaded from: classes.dex */
public class PhoneCallRequestCmd extends CommandWithParamAndResponse<PhoneCallRequestParam, CommonResponse> {
    public PhoneCallRequestCmd(PhoneCallRequestParam phoneCallRequestParam) {
        super(10, "PhoneCallRequestCmd", phoneCallRequestParam);
    }
}
