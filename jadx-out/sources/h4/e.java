package h4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f8558a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f8559b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8560c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8561d;

    public e(float f, ArrayList arrayList, int i3, int i6) {
        this.f8558a = f;
        this.f8559b = Collections.unmodifiableList(arrayList);
        this.f8560c = i3;
        this.f8561d = i6;
    }

    public final d a() {
        return (d) this.f8559b.get(this.f8560c);
    }

    public final d b() {
        return (d) this.f8559b.get(0);
    }

    public final d c() {
        return (d) this.f8559b.get(this.f8561d);
    }

    public final d d() {
        List list = this.f8559b;
        return (d) list.get(list.size() - 1);
    }
}
