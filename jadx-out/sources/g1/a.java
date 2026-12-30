package g1;

import a3.n;
import java.util.Locale;
import v5.g;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f8458a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f8459b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8460c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8461d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f8462e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f8463g;

    public a(String str, String str2, boolean z4, int i3, String str3, int i6) {
        this.f8458a = str;
        this.f8459b = str2;
        this.f8460c = z4;
        this.f8461d = i3;
        this.f8462e = str3;
        this.f = i6;
        Locale locale = Locale.US;
        s5.d.d(locale, "US");
        String upperCase = str2.toUpperCase(locale);
        s5.d.d(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.f8463g = g.x0(upperCase, "INT") ? 3 : (g.x0(upperCase, "CHAR") || g.x0(upperCase, "CLOB") || g.x0(upperCase, "TEXT")) ? 2 : g.x0(upperCase, "BLOB") ? 5 : (g.x0(upperCase, "REAL") || g.x0(upperCase, "FLOA") || g.x0(upperCase, "DOUB")) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f8461d != aVar.f8461d) {
                return false;
            }
            int i3 = aVar.f;
            String str = aVar.f8462e;
            if (!this.f8458a.equals(aVar.f8458a) || this.f8460c != aVar.f8460c) {
                return false;
            }
            String str2 = this.f8462e;
            int i6 = this.f;
            if (i6 == 1 && i3 == 2 && str2 != null && !m2.a.o(str2, str)) {
                return false;
            }
            if (i6 == 2 && i3 == 1 && str != null && !m2.a.o(str, str2)) {
                return false;
            }
            if (i6 != 0 && i6 == i3) {
                if (str2 != null) {
                    if (!m2.a.o(str2, str)) {
                        return false;
                    }
                } else if (str != null) {
                    return false;
                }
            }
            if (this.f8463g != aVar.f8463g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f8458a.hashCode() * 31) + this.f8463g) * 31) + (this.f8460c ? 1231 : 1237)) * 31) + this.f8461d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Column{name='");
        sb.append(this.f8458a);
        sb.append("', type='");
        sb.append(this.f8459b);
        sb.append("', affinity='");
        sb.append(this.f8463g);
        sb.append("', notNull=");
        sb.append(this.f8460c);
        sb.append(", primaryKeyPosition=");
        sb.append(this.f8461d);
        sb.append(", defaultValue='");
        String str = this.f8462e;
        if (str == null) {
            str = "undefined";
        }
        return n.m(sb, str, "'}");
    }
}
