package a3;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f69a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final a0.u f70b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.google.android.gms.common.api.b f71c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f72d;

    public a(a0.u uVar, com.google.android.gms.common.api.b bVar, String str) {
        this.f70b = uVar;
        this.f71c = bVar;
        this.f72d = str;
        this.f69a = Arrays.hashCode(new Object[]{uVar, bVar, str});
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return c3.m.g(this.f70b, aVar.f70b) && c3.m.g(this.f71c, aVar.f71c) && c3.m.g(this.f72d, aVar.f72d);
    }

    public final int hashCode() {
        return this.f69a;
    }
}
