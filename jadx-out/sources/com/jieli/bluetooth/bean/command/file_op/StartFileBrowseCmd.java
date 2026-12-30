package com.jieli.bluetooth.bean.command.file_op;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.parameter.StartFileBrowseParam;
import com.jieli.bluetooth.bean.response.StartFileBrowseResponse;

/* JADX INFO: loaded from: classes.dex */
public class StartFileBrowseCmd extends CommandWithParamAndResponse<StartFileBrowseParam, StartFileBrowseResponse> {
    public StartFileBrowseCmd(StartFileBrowseParam startFileBrowseParam) {
        super(12, "StartFileBrowseCmd", startFileBrowseParam);
    }
}
