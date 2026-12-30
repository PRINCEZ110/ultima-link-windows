package x1;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f implements e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f10766a;

    public f(List list) {
        this.f10766a = list;
    }

    @Override // x1.e
    public final List b() {
        return this.f10766a;
    }

    @Override // x1.e
    public final boolean c() {
        List list = this.f10766a;
        return list.isEmpty() || (list.size() == 1 && ((e2.a) list.get(0)).c());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        List list = this.f10766a;
        if (!list.isEmpty()) {
            sb.append("values=");
            sb.append(Arrays.toString(list.toArray()));
        }
        return sb.toString();
    }
}
