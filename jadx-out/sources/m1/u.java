package m1;

import android.view.View;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f9030b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f9029a = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final ArrayList f9031c = new ArrayList();

    public u(View view) {
        this.f9030b = view;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f9030b == uVar.f9030b && this.f9029a.equals(uVar.f9029a);
    }

    public final int hashCode() {
        return this.f9029a.hashCode() + (this.f9030b.hashCode() * 31);
    }

    public final String toString() {
        String strY = a3.n.y(("TransitionValues@" + Integer.toHexString(hashCode()) + ":\n") + "    view = " + this.f9030b + "\n", "    values:");
        HashMap map = this.f9029a;
        for (String str : map.keySet()) {
            strY = strY + "    " + str + ": " + map.get(str) + "\n";
        }
        return strY;
    }
}
