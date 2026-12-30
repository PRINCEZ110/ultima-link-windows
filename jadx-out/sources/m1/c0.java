package m1;

import android.view.ViewGroup;
import android.view.WindowId;

/* JADX INFO: loaded from: classes.dex */
public final class c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WindowId f8968a;

    public c0(ViewGroup viewGroup) {
        this.f8968a = viewGroup.getWindowId();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof c0) && ((c0) obj).f8968a.equals(this.f8968a);
    }

    public final int hashCode() {
        return this.f8968a.hashCode();
    }
}
