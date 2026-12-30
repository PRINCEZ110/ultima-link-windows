package com.jieli.bluetooth.bean.command;

import com.jieli.bluetooth.bean.base.CommandWithResponse;
import com.jieli.bluetooth.bean.response.TargetFeatureMapResponse;

/* JADX INFO: loaded from: classes.dex */
public class GetTargetFeatureMapCmd extends CommandWithResponse<TargetFeatureMapResponse> {
    public GetTargetFeatureMapCmd() {
        super(2, "GetTargetFeatureMapCmd");
    }
}
