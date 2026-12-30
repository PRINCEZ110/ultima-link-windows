package com.yscoco.lib.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import com.jieli.bluetooth.impl.rcsp.task.d;

/* JADX INFO: loaded from: classes.dex */
public class ToastUtil {
    private static Toast sToast;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$showToast$0(Context context, String str, int i3) {
        Toast toastMakeText = Toast.makeText(context, str, i3);
        sToast = toastMakeText;
        toastMakeText.show();
    }

    public static void showToast(Context context, String str) {
        showToast(context, str, 0);
    }

    public static void showToast(Context context, String str, int i3) {
        Toast toast = sToast;
        if (toast != null) {
            toast.cancel();
        }
        new Handler(Looper.getMainLooper()).post(new d(context, str, i3, 2));
    }
}
