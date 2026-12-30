package com.jieli.filebrowse.interfaces;

import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.SDCardBean;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface FileObserver {
    void OnFlayCallback(boolean z4);

    void onFileReadFailed(int i3);

    void onFileReadStart();

    void onFileReadStop(boolean z4);

    void onFileReceiver(List<FileStruct> list);

    void onSdCardStatusChange(List<SDCardBean> list);
}
