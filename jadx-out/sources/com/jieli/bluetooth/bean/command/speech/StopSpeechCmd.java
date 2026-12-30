package com.jieli.bluetooth.bean.command.speech;

import com.jieli.bluetooth.bean.base.CommandWithParamAndResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.bean.parameter.StopSpeechParam;

/* JADX INFO: loaded from: classes.dex */
public class StopSpeechCmd extends CommandWithParamAndResponse<StopSpeechParam, CommonResponse> {
    public StopSpeechCmd(StopSpeechParam stopSpeechParam) {
        super(5, "StopSpeechCmd", stopSpeechParam);
    }
}
