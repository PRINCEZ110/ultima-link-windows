package com.yscoco.lib.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.Window;
import androidx.appcompat.app.q;

/* JADX INFO: loaded from: classes.dex */
public class ThemeUtil {
    public static void changeNightMode(int i3) {
        if (i3 == 1) {
            q.m(1);
        }
        if (i3 == 2) {
            q.m(2);
        }
        if (i3 == -1) {
            q.m(-1);
        }
    }

    @SuppressLint({"InternalInsetResource"})
    public static int getStatusBarHeight(Context context) {
        int identifier = context.getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return context.getApplicationContext().getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    public static boolean isDarkMode(Context context) {
        return (context.getResources().getConfiguration().uiMode & 48) == 32;
    }

    public static void setStatusBarTransparent(Window window) {
        window.clearFlags(67108864);
        window.addFlags(Integer.MIN_VALUE);
        window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1280);
        window.setStatusBarColor(0);
    }
}
