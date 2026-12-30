package b6;

import java.util.Locale;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final ByteString f2677d = ByteString.e(":");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f2678e = ByteString.e(":status");
    public static final ByteString f = ByteString.e(":method");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final ByteString f2679g = ByteString.e(":path");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final ByteString f2680h = ByteString.e(":scheme");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final ByteString f2681i = ByteString.e(":authority");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ByteString f2682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ByteString f2683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2684c;

    public a(String str, String str2) {
        this(ByteString.e(str), ByteString.e(str2));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f2682a.equals(aVar.f2682a) && this.f2683b.equals(aVar.f2683b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f2683b.hashCode() + ((this.f2682a.hashCode() + 527) * 31);
    }

    public final String toString() {
        String strP = this.f2682a.p();
        String strP2 = this.f2683b.p();
        byte[] bArr = w5.c.f10743a;
        Locale locale = Locale.US;
        return strP + ": " + strP2;
    }

    public a(ByteString byteString, String str) {
        this(byteString, ByteString.e(str));
    }

    public a(ByteString byteString, ByteString byteString2) {
        this.f2682a = byteString;
        this.f2683b = byteString2;
        this.f2684c = byteString2.l() + byteString.l() + 32;
    }
}
