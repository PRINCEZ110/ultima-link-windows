package g1;

import java.util.ArrayList;
import java.util.List;
import v5.g;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8473a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f8474b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f8475c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f8476d;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.Object, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    public d(String str, boolean z4, List list, List list2) {
        s5.d.e(list, "columns");
        s5.d.e(list2, "orders");
        this.f8473a = str;
        this.f8474b = z4;
        this.f8475c = list;
        this.f8476d = list2;
        if (list2.isEmpty()) {
            int size = list.size();
            list2 = new ArrayList(size);
            for (int i3 = 0; i3 < size; i3++) {
                list2.add("ASC");
            }
        }
        this.f8476d = list2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str = dVar.f8473a;
        if (this.f8474b != dVar.f8474b || !s5.d.a(this.f8475c, dVar.f8475c) || !s5.d.a(this.f8476d, dVar.f8476d)) {
            return false;
        }
        String str2 = this.f8473a;
        return g.y0(str2, "index_") ? g.y0(str, "index_") : str2.equals(str);
    }

    public final int hashCode() {
        String str = this.f8473a;
        return this.f8476d.hashCode() + ((this.f8475c.hashCode() + ((((g.y0(str, "index_") ? -1184239155 : str.hashCode()) * 31) + (this.f8474b ? 1 : 0)) * 31)) * 31);
    }

    public final String toString() {
        return "Index{name='" + this.f8473a + "', unique=" + this.f8474b + ", columns=" + this.f8475c + ", orders=" + this.f8476d + "'}";
    }
}
