package n0;

import android.view.DisplayCutout;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DisplayCutout f9109a;

    public l(DisplayCutout displayCutout) {
        this.f9109a = displayCutout;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        return m0.b.a(this.f9109a, ((l) obj).f9109a);
    }

    public final int hashCode() {
        DisplayCutout displayCutout = this.f9109a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public final String toString() {
        return "DisplayCutoutCompat{" + this.f9109a + "}";
    }
}
