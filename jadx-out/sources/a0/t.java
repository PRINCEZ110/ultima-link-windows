package a0;

import android.app.PendingIntent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bundle f31a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IconCompat f32b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f33c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f34d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f35e;
    public final CharSequence f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final PendingIntent f36g;

    public t(String str, PendingIntent pendingIntent) {
        IconCompat iconCompatB = IconCompat.b(2131165339);
        Bundle bundle = new Bundle();
        this.f34d = true;
        this.f32b = iconCompatB;
        int iIntValue = iconCompatB.f1457a;
        if (iIntValue == -1) {
            int i3 = Build.VERSION.SDK_INT;
            Object obj = iconCompatB.f1458b;
            if (i3 >= 28) {
                iIntValue = f0.f.c(obj);
            } else {
                try {
                    iIntValue = ((Integer) obj.getClass().getMethod("getType", null).invoke(obj, null)).intValue();
                } catch (IllegalAccessException e7) {
                    Log.e("IconCompat", "Unable to get icon type " + obj, e7);
                    iIntValue = -1;
                } catch (NoSuchMethodException e8) {
                    Log.e("IconCompat", "Unable to get icon type " + obj, e8);
                    iIntValue = -1;
                } catch (InvocationTargetException e9) {
                    Log.e("IconCompat", "Unable to get icon type " + obj, e9);
                    iIntValue = -1;
                }
            }
        }
        if (iIntValue == 2) {
            this.f35e = iconCompatB.c();
        }
        this.f = v.b(str);
        this.f36g = pendingIntent;
        this.f31a = bundle;
        this.f33c = true;
        this.f34d = true;
    }
}
