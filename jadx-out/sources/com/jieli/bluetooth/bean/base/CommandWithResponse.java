package com.jieli.bluetooth.bean.base;

import com.jieli.bluetooth.bean.base.CommonResponse;

/* JADX INFO: loaded from: classes.dex */
public class CommandWithResponse<R extends CommonResponse> extends CommandBase<BaseParameter, R> {
    public CommandWithResponse(int i3, String str) {
        super(i3, str, 3);
    }
}
