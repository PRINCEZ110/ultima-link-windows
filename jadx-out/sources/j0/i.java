package j0;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i f8838b = new i(new j(h.a(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f8839a;

    public i(j jVar) {
        this.f8839a = jVar;
    }

    public static i a(String str) {
        if (str == null || str.isEmpty()) {
            return f8838b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i3 = 0; i3 < length; i3++) {
            localeArr[i3] = g.a(strArrSplit[i3]);
        }
        return new i(new j(h.a(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f8839a.equals(((i) obj).f8839a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f8839a.f8840a.hashCode();
    }

    public final String toString() {
        return this.f8839a.f8840a.toString();
    }
}
