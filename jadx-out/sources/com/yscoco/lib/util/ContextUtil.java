package com.yscoco.lib.util;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class ContextUtil {
    private static Context appContext;

    public static Context getAppContext() {
        return appContext;
    }

    public static void setAppContext(Context context) {
        appContext = context;
    }
}
