package g5;

import android.content.Context;
import android.os.Build;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f8515a;

    static {
        if (h.i()) {
            f8515a = new q();
            return;
        }
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 31) {
            f8515a = new p();
            return;
        }
        if (h.h()) {
            f8515a = new o();
            return;
        }
        if (h.g()) {
            f8515a = new n();
            return;
        }
        if (i3 >= 28) {
            f8515a = new m();
        } else if (h.j()) {
            f8515a = new l();
        } else {
            f8515a = new k();
        }
    }

    public static boolean a(Context context, ArrayList arrayList) {
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                if (!f8515a.k(context, (String) obj)) {
                }
            }
            return true;
        }
        return false;
    }
}
