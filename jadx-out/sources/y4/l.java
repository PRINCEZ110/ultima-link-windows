package y4;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class l implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10956a;

    public l(float f) {
        this.f10956a = f;
    }

    @Override // y4.d
    public final float a(RectF rectF) {
        return Math.min(rectF.width(), rectF.height()) * this.f10956a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof l) && this.f10956a == ((l) obj).f10956a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10956a)});
    }
}
