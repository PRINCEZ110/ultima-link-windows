package com.jieli.filebrowse.interfaces;

import com.jieli.filebrowse.bean.FileStruct;

/* JADX INFO: loaded from: classes.dex */
public interface DeleteCallback {
    void onError(int i3, FileStruct fileStruct);

    void onFinish();

    void onSuccess(FileStruct fileStruct);
}
