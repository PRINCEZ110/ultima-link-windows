package com.jieli.bluetooth.interfaces.bluetooth;

import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface CommandCallback {
    @Deprecated
    void onCommandResponse(CommandBase commandBase);

    @Deprecated
    void onErrCode(BaseError baseError);
}
