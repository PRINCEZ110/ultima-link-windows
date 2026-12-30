package com.jieli.filebrowse.callback;

import android.os.Handler;
import androidx.appcompat.app.x;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.filebrowse.interfaces.lrc.LrcReadObserver;
import i5.a;

/* JADX INFO: loaded from: classes.dex */
public class LrcReadObserverCbManager extends CbBasicHelper<LrcReadObserver> implements LrcReadObserver {
    public LrcReadObserverCbManager(Handler handler) {
        super(handler);
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.LrcReadObserver
    public void onLrcReadFailed(int i3) {
        postCbEvent(new a(i3, 1));
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.LrcReadObserver
    public void onLrcReadStart() {
        postCbEvent(new x(21));
    }

    @Override // com.jieli.filebrowse.interfaces.lrc.LrcReadObserver
    public void onLrcReadStop(String str) {
        postCbEvent(new com.google.android.material.search.a(11, str));
    }
}
