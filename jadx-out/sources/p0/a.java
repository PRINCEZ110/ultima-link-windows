package p0;

import android.graphics.Path;
import android.view.animation.PathInterpolator;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static PathInterpolator a(float f, float f3) {
        return new PathInterpolator(f, f3);
    }

    public static PathInterpolator b(float f, float f3, float f7, float f8) {
        return new PathInterpolator(f, f3, f7, f8);
    }

    public static PathInterpolator c(Path path) {
        return new PathInterpolator(path);
    }
}
