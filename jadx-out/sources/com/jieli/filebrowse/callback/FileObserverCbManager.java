package com.jieli.filebrowse.callback;

import android.os.Handler;
import androidx.appcompat.app.x;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.filebrowse.bean.FileStruct;
import com.jieli.filebrowse.bean.SDCardBean;
import com.jieli.filebrowse.interfaces.FileObserver;
import i5.a;
import i5.b;
import i5.c;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileObserverCbManager extends CbBasicHelper<FileObserver> implements FileObserver {
    public FileObserverCbManager(Handler handler) {
        super(handler);
    }

    @Override // com.jieli.filebrowse.interfaces.FileObserver
    public void OnFlayCallback(boolean z4) {
        postCbEvent(new b(1, z4));
    }

    @Override // com.jieli.filebrowse.interfaces.FileObserver
    public void onFileReadFailed(int i3) {
        postCbEvent(new a(i3, 0));
    }

    @Override // com.jieli.filebrowse.interfaces.FileObserver
    public void onFileReadStart() {
        postCbEvent(new x(20));
    }

    @Override // com.jieli.filebrowse.interfaces.FileObserver
    public void onFileReadStop(boolean z4) {
        postCbEvent(new b(0, z4));
    }

    @Override // com.jieli.filebrowse.interfaces.FileObserver
    public void onFileReceiver(List<FileStruct> list) {
        postCbEvent(new c(0, list));
    }

    @Override // com.jieli.filebrowse.interfaces.FileObserver
    public void onSdCardStatusChange(List<SDCardBean> list) {
        postCbEvent(new c(1, list));
    }
}
