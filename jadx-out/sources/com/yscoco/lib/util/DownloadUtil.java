package com.yscoco.lib.util;

import androidx.appcompat.app.l0;
import h6.a;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class DownloadUtil {
    public static final String TAG = "DownloadUtil";

    public interface DownloadListener {
        void onFailure();

        void onFinish(File file);

        void onProgress(int i3);

        void onStart();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$saveNetworkFile$0(String str, DownloadListener downloadListener, a aVar) {
        LogUtil.info(TAG, "saveNetworkFile name = " + str);
        new File(ContextUtil.getAppContext().getFilesDir(), str);
        downloadListener.onStart();
        throw null;
    }

    public static void saveNetworkFile(String str, a aVar, DownloadListener downloadListener) {
        new Thread(new l0(10, str, downloadListener)).start();
    }
}
