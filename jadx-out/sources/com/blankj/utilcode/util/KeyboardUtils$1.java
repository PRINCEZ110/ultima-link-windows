package com.blankj.utilcode.util;

import android.os.Bundle;
import android.os.ResultReceiver;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
final class KeyboardUtils$1 extends ResultReceiver {
    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i3, Bundle bundle) {
        InputMethodManager inputMethodManager;
        if ((i3 == 1 || i3 == 3) && (inputMethodManager = (InputMethodManager) b.c().getSystemService("input_method")) != null) {
            inputMethodManager.toggleSoftInput(0, 0);
        }
    }
}
