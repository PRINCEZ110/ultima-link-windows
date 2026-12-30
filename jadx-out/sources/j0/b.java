package j0;

import android.os.Bundle;
import android.util.Size;
import android.util.SizeF;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final void a(Bundle bundle, String str, Size size) {
        s5.d.e(bundle, "bundle");
        s5.d.e(str, "key");
        bundle.putSize(str, size);
    }

    public static final void b(Bundle bundle, String str, SizeF sizeF) {
        s5.d.e(bundle, "bundle");
        s5.d.e(str, "key");
        bundle.putSizeF(str, sizeF);
    }
}
