package okhttp3;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final char[] f9537i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9539b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9540c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9541d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f9542e;
    public final List f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f9543g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f9544h;

    public q(p pVar) {
        this.f9538a = pVar.f9530a;
        String str = pVar.f9531b;
        this.f9539b = g(0, str.length(), str, false);
        String str2 = pVar.f9532c;
        this.f9540c = g(0, str2.length(), str2, false);
        this.f9541d = pVar.f9533d;
        int i3 = pVar.f9534e;
        this.f9542e = i3 == -1 ? b(pVar.f9530a) : i3;
        h(pVar.f, false);
        ArrayList arrayList = pVar.f9535g;
        this.f = arrayList != null ? h(arrayList, true) : null;
        String str3 = pVar.f9536h;
        this.f9543g = str3 != null ? g(0, str3.length(), str3, false) : null;
        this.f9544h = pVar.toString();
    }

    public static String a(String str, int i3, int i6, String str2, boolean z4, boolean z6, boolean z7, boolean z8) {
        int iCharCount = i3;
        while (iCharCount < i6) {
            int iCodePointAt = str.codePointAt(iCharCount);
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && z8) || str2.indexOf(iCodePointAt) != -1 || ((iCodePointAt == 37 && (!z4 || (z6 && !i(iCharCount, i6, str)))) || (iCodePointAt == 43 && z7)))) {
                okio.d dVar = new okio.d();
                dVar.V(i3, iCharCount, str);
                okio.d dVar2 = null;
                while (iCharCount < i6) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z4 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z7) {
                            String str3 = z4 ? "+" : "%2B";
                            dVar.V(0, str3.length(), str3);
                        } else if (iCodePointAt2 < 32 || iCodePointAt2 == 127 || ((iCodePointAt2 >= 128 && z8) || str2.indexOf(iCodePointAt2) != -1 || (iCodePointAt2 == 37 && (!z4 || (z6 && !i(iCharCount, i6, str)))))) {
                            if (dVar2 == null) {
                                dVar2 = new okio.d();
                            }
                            dVar2.W(iCodePointAt2);
                            while (!dVar2.m()) {
                                byte b3 = dVar2.readByte();
                                dVar.R(37);
                                char[] cArr = f9537i;
                                dVar.R(cArr[((b3 & 255) >> 4) & 15]);
                                dVar.R(cArr[b3 & 15]);
                            }
                        } else {
                            dVar.W(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                }
                return dVar.z();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i3, i6);
    }

    public static int b(String str) {
        if (str.equals("http")) {
            return 80;
        }
        return str.equals("https") ? 443 : -1;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0052  */
    public static String g(int i3, int i6, String str, boolean z4) {
        int i7;
        int iCharCount = i3;
        while (iCharCount < i6) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z4)) {
                okio.d dVar = new okio.d();
                dVar.V(i3, iCharCount, str);
                while (iCharCount < i6) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i7 = iCharCount + 2) < i6) {
                        int iE = w5.c.e(str.charAt(iCharCount + 1));
                        int iE2 = w5.c.e(str.charAt(i7));
                        if (iE == -1 || iE2 == -1) {
                            dVar.W(iCodePointAt);
                        } else {
                            dVar.R((iE << 4) + iE2);
                            iCharCount = i7;
                        }
                    } else if (iCodePointAt == 43 && z4) {
                        dVar.R(32);
                    } else {
                        dVar.W(iCodePointAt);
                    }
                    iCharCount += Character.charCount(iCodePointAt);
                }
                return dVar.z();
            }
            iCharCount++;
        }
        return str.substring(i3, i6);
    }

    public static List h(ArrayList arrayList, boolean z4) {
        int size = arrayList.size();
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            String str = (String) arrayList.get(i3);
            arrayList2.add(str != null ? g(0, str.length(), str, z4) : null);
        }
        return Collections.unmodifiableList(arrayList2);
    }

    public static boolean i(int i3, int i6, String str) {
        int i7 = i3 + 2;
        return i7 < i6 && str.charAt(i3) == '%' && w5.c.e(str.charAt(i3 + 1)) != -1 && w5.c.e(str.charAt(i7)) != -1;
    }

    public static ArrayList j(String str) {
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        while (i3 <= str.length()) {
            int iIndexOf = str.indexOf(38, i3);
            if (iIndexOf == -1) {
                iIndexOf = str.length();
            }
            int iIndexOf2 = str.indexOf(61, i3);
            if (iIndexOf2 == -1 || iIndexOf2 > iIndexOf) {
                arrayList.add(str.substring(i3, iIndexOf));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i3, iIndexOf2));
                arrayList.add(str.substring(iIndexOf2 + 1, iIndexOf));
            }
            i3 = iIndexOf + 1;
        }
        return arrayList;
    }

    public final String c() {
        if (this.f9540c.isEmpty()) {
            return "";
        }
        int length = this.f9538a.length() + 3;
        String str = this.f9544h;
        return str.substring(str.indexOf(58, length) + 1, str.indexOf(64));
    }

    public final ArrayList d() {
        int length = this.f9538a.length() + 3;
        String str = this.f9544h;
        int iIndexOf = str.indexOf(47, length);
        int iG = w5.c.g(iIndexOf, str, str.length(), "?#");
        ArrayList arrayList = new ArrayList();
        while (iIndexOf < iG) {
            int i3 = iIndexOf + 1;
            int iH = w5.c.h(str, i3, iG, '/');
            arrayList.add(str.substring(i3, iH));
            iIndexOf = iH;
        }
        return arrayList;
    }

    public final String e() {
        if (this.f == null) {
            return null;
        }
        String str = this.f9544h;
        int iIndexOf = str.indexOf(63) + 1;
        return str.substring(iIndexOf, w5.c.h(str, iIndexOf, str.length(), '#'));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof q) && ((q) obj).f9544h.equals(this.f9544h);
    }

    public final String f() {
        if (this.f9539b.isEmpty()) {
            return "";
        }
        int length = this.f9538a.length() + 3;
        String str = this.f9544h;
        return str.substring(length, w5.c.g(length, str, str.length(), ":@"));
    }

    public final int hashCode() {
        return this.f9544h.hashCode();
    }

    public final String k() {
        p pVar;
        try {
            pVar = new p();
            pVar.b(this, "/...");
        } catch (IllegalArgumentException unused) {
            pVar = null;
        }
        pVar.getClass();
        pVar.f9531b = a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        pVar.f9532c = a("", 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, true);
        return pVar.a().f9544h;
    }

    public final URI l() {
        p pVar = new p();
        String str = this.f9538a;
        pVar.f9530a = str;
        pVar.f9531b = f();
        pVar.f9532c = c();
        pVar.f9533d = this.f9541d;
        int iB = b(str);
        int i3 = this.f9542e;
        if (i3 == iB) {
            i3 = -1;
        }
        pVar.f9534e = i3;
        ArrayList arrayList = pVar.f;
        arrayList.clear();
        arrayList.addAll(d());
        String strE = e();
        String strSubstring = null;
        pVar.f9535g = strE != null ? j(a(strE, 0, strE.length(), " \"'<>#", true, false, true, true)) : null;
        if (this.f9543g != null) {
            String str2 = this.f9544h;
            strSubstring = str2.substring(str2.indexOf(35) + 1);
        }
        pVar.f9536h = strSubstring;
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            String str3 = (String) arrayList.get(i6);
            arrayList.set(i6, a(str3, 0, str3.length(), "[]", true, true, false, true));
        }
        ArrayList arrayList2 = pVar.f9535g;
        if (arrayList2 != null) {
            int size2 = arrayList2.size();
            for (int i7 = 0; i7 < size2; i7++) {
                String str4 = (String) pVar.f9535g.get(i7);
                if (str4 != null) {
                    pVar.f9535g.set(i7, a(str4, 0, str4.length(), "\\^`{|}", true, true, true, true));
                }
            }
        }
        String str5 = pVar.f9536h;
        if (str5 != null) {
            pVar.f9536h = a(str5, 0, str5.length(), " \"#<>\\^`{|}", true, true, false, false);
        }
        String string = pVar.toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e7) {
            try {
                return URI.create(string.replaceAll("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]", ""));
            } catch (Exception unused) {
                throw new RuntimeException(e7);
            }
        }
    }

    public final String toString() {
        return this.f9544h;
    }
}
