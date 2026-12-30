package j0;

import android.os.Bundle;
import android.os.IBinder;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final void a(Bundle bundle, String str, IBinder iBinder) {
        s5.d.e(bundle, "bundle");
        s5.d.e(str, "key");
        bundle.putBinder(str, iBinder);
    }
}
