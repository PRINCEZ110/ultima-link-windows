package com.jieli.bluetooth.bean.base;

import com.jieli.bluetooth.bean.base.BaseParameter;

/* JADX INFO: loaded from: classes.dex */
public class CommandWithParam<P extends BaseParameter> extends CommandBase<P, CommonResponse> {
    public CommandWithParam(int i3, String str, P p5) {
        super(i3, str, 1);
        setParam(p5);
    }
}
