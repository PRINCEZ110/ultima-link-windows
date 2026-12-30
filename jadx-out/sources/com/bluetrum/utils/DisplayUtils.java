package com.bluetrum.utils;

import android.content.Context;
import android.util.TypedValue;
import androidx.fragment.app.Fragment;

/* JADX INFO: loaded from: classes.dex */
public class DisplayUtils {
    public static int dip2px(Fragment fragment, int i3) {
        return dip2px(fragment.requireContext(), i3);
    }

    public static int dip2px(Context context, int i3) {
        return (int) TypedValue.applyDimension(1, i3, context.getResources().getDisplayMetrics());
    }
}
