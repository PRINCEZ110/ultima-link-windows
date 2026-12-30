package m1;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import androidx.appcompat.widget.k3;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f9032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final k3 f9033b;

    static {
        if (Build.VERSION.SDK_INT >= 29) {
            f9032a = new y();
        } else {
            f9032a = new x();
        }
        f9033b = new k3(Float.class, "translationAlpha", 6);
        new k3(Rect.class, "clipBounds", 7);
    }

    public static void a(View view, int i3, int i6, int i7, int i8) {
        f9032a.h0(view, i3, i6, i7, i8);
    }
}
