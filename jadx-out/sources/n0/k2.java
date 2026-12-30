package n0;

import android.os.Build;
import android.view.View;
import android.view.Window;
import android.view.WindowInsetsController;

/* JADX INFO: loaded from: classes.dex */
public final class k2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final no.nordicsemi.android.support.v18.scanner.b f9108a;

    public k2(WindowInsetsController windowInsetsController) {
        this.f9108a = new j2(windowInsetsController);
    }

    public k2(Window window, View view) {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 30) {
            this.f9108a = new j2(window);
        } else if (i3 >= 26) {
            this.f9108a = new i2(window, view);
        } else {
            this.f9108a = new h2(window, view);
        }
    }
}
