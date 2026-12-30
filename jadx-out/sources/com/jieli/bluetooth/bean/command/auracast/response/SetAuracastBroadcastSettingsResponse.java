package com.jieli.bluetooth.bean.command.auracast.response;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class SetAuracastBroadcastSettingsResponse extends AuracastBroadcastSettingsResponse {
    private List<SetResult> results;

    public SetAuracastBroadcastSettingsResponse() {
        this(new ArrayList());
    }

    private static byte[] convertResponse(List<SetResult> list) {
        if (list == null || list.isEmpty()) {
            return new byte[0];
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            Iterator<SetResult> it = list.iterator();
            while (it.hasNext()) {
                byteArrayOutputStream.write(it.next().toData());
            }
        } catch (IOException unused) {
        }
        return byteArrayOutputStream.toByteArray();
    }

    public List<SetResult> getResults() {
        List<SetResult> list = this.results;
        return list == null ? new ArrayList() : list;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.interfaces.IDataOp
    public int parseData(byte[] bArr) {
        if (this.results == null) {
            this.results = new ArrayList();
        }
        int data = super.parseData(bArr);
        if (data > 0) {
            int i3 = 0;
            if (getAction() != 1) {
                return 0;
            }
            this.results.clear();
            byte[] responseData = getResponseData();
            int length = responseData.length;
            if (length > 1) {
                while (i3 < length) {
                    SetResult setResult = new SetResult();
                    int data2 = setResult.parseData(Arrays.copyOfRange(responseData, i3, responseData.length - i3));
                    if (data2 <= 0) {
                        break;
                    }
                    this.results.add(setResult);
                    i3 += data2;
                }
            }
        }
        return data;
    }

    @Override // com.jieli.bluetooth.bean.command.auracast.response.ActionResponse, com.jieli.bluetooth.bean.command.auracast.AuracastAssistantCmd.Response, com.jieli.bluetooth.bean.base.CommonResponse, com.jieli.bluetooth.bean.base.BaseResponse
    public String toString() {
        return "SetAuracastBroadcastSettingsResponse{results=" + this.results + '}';
    }

    public SetAuracastBroadcastSettingsResponse(List<SetResult> list) {
        super(1, convertResponse(list));
        this.results = list;
    }
}
