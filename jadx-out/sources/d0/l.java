package d0;

import android.content.res.Resources;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Resources f8275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Resources.Theme f8276b;

    public l(Resources resources, Resources.Theme theme) {
        this.f8275a = resources;
        this.f8276b = theme;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && l.class == obj.getClass()) {
            l lVar = (l) obj;
            if (this.f8275a.equals(lVar.f8275a) && m0.b.a(this.f8276b, lVar.f8276b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return m0.b.b(this.f8275a, this.f8276b);
    }
}
