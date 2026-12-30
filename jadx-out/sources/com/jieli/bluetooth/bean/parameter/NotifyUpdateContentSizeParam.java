package com.jieli.bluetooth.bean.parameter;

import a3.n;
import com.jieli.bluetooth.bean.base.BaseParameter;
import com.jieli.bluetooth.utils.CHexConver;
import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class NotifyUpdateContentSizeParam extends BaseParameter {
    private int contentSize;
    private int currentProgress = 0;

    public NotifyUpdateContentSizeParam(int i3) {
        this.contentSize = i3;
    }

    public int getContentSize() {
        return this.contentSize;
    }

    public int getCurrentProgress() {
        return this.currentProgress;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter, com.jieli.bluetooth.interfaces.command.IParamBase
    public byte[] getParamData() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write(CHexConver.intToBigBytes(this.contentSize));
            int i3 = this.currentProgress;
            if (i3 > 0) {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return byteArrayOutputStream.toByteArray();
    }

    public NotifyUpdateContentSizeParam setContentSize(int i3) {
        this.contentSize = i3;
        return this;
    }

    public NotifyUpdateContentSizeParam setCurrentProgress(int i3) {
        this.currentProgress = i3;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.BaseParameter
    public String toString() {
        StringBuilder sb = new StringBuilder("NotifyUpdateContentSizeParam{contentSize=");
        sb.append(this.contentSize);
        sb.append(", currentProgress=");
        return n.l(sb, this.currentProgress, "} ");
    }
}
