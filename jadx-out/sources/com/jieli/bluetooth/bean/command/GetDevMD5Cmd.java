package com.jieli.bluetooth.bean.command;

import com.jieli.bluetooth.bean.base.CommandWithResponse;
import com.jieli.bluetooth.bean.response.GetDevMD5Response;

/* JADX INFO: loaded from: classes.dex */
public class GetDevMD5Cmd extends CommandWithResponse<GetDevMD5Response> {
    public GetDevMD5Cmd() {
        super(212, "GetDevMD5Cmd");
    }
}
