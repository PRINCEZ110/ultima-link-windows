package com.github.gzuliyujiang.dialog;

import android.content.DialogInterface;
import android.graphics.Point;
import android.view.WindowManager;

/* JADX INFO: loaded from: classes.dex */
public abstract class BottomDialog extends BaseDialog {
    @Override // com.github.gzuliyujiang.dialog.BaseDialog, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
    }

    @Override // com.github.gzuliyujiang.dialog.BaseDialog, android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        e();
        try {
            getWindow().setDimAmount(0.0f);
            new WindowManager.LayoutParams().width = -1;
            new Point();
            throw null;
        } catch (Throwable unused) {
        }
    }

    public void e() {
    }
}
