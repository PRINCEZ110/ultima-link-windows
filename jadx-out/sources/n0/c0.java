package n0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.PointerIcon;

/* JADX INFO: loaded from: classes.dex */
public abstract class c0 {
    public static PointerIcon a(Bitmap bitmap, float f, float f3) {
        return PointerIcon.create(bitmap, f, f3);
    }

    public static PointerIcon b(Context context, int i3) {
        return PointerIcon.getSystemIcon(context, i3);
    }

    public static PointerIcon c(Resources resources, int i3) {
        return PointerIcon.load(resources, i3);
    }
}
