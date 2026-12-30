package p3;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import com.google.android.gms.common.api.internal.zabx;

/* JADX INFO: loaded from: classes.dex */
public abstract class c extends c0.e {
    public static void d(Context context, zabx zabxVar, IntentFilter intentFilter) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            context.registerReceiver(zabxVar, intentFilter, i3 >= 33 ? 2 : 0);
        } else {
            context.registerReceiver(zabxVar, intentFilter);
        }
    }
}
