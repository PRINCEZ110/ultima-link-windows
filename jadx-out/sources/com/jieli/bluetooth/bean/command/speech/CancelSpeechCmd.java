package com.jieli.bluetooth.bean.command.speech;

import com.jieli.bluetooth.bean.base.CommandWithResponse;
import com.jieli.bluetooth.bean.base.CommonResponse;
import com.jieli.bluetooth.constant.Command;

/* JADX INFO: loaded from: classes.dex */
public class CancelSpeechCmd extends CommandWithResponse<CommonResponse> {
    public CancelSpeechCmd() {
        super(Command.CMD_RECEIVE_SPEECH_CANCEL, "CancelSpeechCmd");
    }
}
