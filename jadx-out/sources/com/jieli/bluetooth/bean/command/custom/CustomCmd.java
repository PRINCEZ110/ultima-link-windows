package com.jieli.bluetooth.bean.command.custom;

import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.parameter.CustomParam;
import com.jieli.bluetooth.bean.response.CustomResponse;

/* JADX INFO: loaded from: classes.dex */
public class CustomCmd extends CommandBase<CustomParam, CustomResponse> {
    public CustomCmd(CustomParam customParam) {
        this(2, customParam);
    }

    public CustomCmd(int i3, CustomParam customParam) {
        super(255, "CustomCmd", i3);
        setParam(customParam);
    }
}
