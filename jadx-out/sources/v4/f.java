package v4;

import android.content.res.Configuration;
import android.graphics.Typeface;
import android.os.Build;
import com.yscoco.lib.util.LicenseUtil;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static Typeface a(Configuration configuration, Typeface typeface) {
        int i3;
        if (Build.VERSION.SDK_INT < 31 || (i3 = configuration.fontWeightAdjustment) == Integer.MAX_VALUE || i3 == 0 || typeface == null) {
            return null;
        }
        return Typeface.create(typeface, m2.a.d(typeface.getWeight() + configuration.fontWeightAdjustment, 1, LicenseUtil.VALIDATE_LINE), typeface.isItalic());
    }
}
