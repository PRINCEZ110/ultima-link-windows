package com.jieli.filebrowse.interfaces;

import com.jieli.filebrowse.bean.PathData;

/* JADX INFO: loaded from: classes.dex */
public interface FileBrowseOperator {
    boolean dataHasPacket();

    void deleteFile(int i3, byte b3, int i6, boolean z4, OperatCallback operatCallback);

    void formatDevice(int i3, OperatCallback operatCallback);

    void sendPathDataCmd(PathData pathData, byte[] bArr, OperatCallback operatCallback);
}
