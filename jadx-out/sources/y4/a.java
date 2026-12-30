package y4;

import android.graphics.RectF;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f10909a;

    public a(float f) {
        this.f10909a = f;
    }

    @Override // y4.d
    public final float a(RectF rectF) {
        return this.f10909a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f10909a == ((a) obj).f10909a;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Float.valueOf(this.f10909a)});
    }
}
