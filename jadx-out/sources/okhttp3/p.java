package okhttp3;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f9530a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f9533d;
    public final ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ArrayList f9535g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f9536h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f9531b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f9532c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f9534e = -1;

    public p() {
        ArrayList arrayList = new ArrayList();
        this.f = arrayList;
        arrayList.add("");
    }

    public final q a() {
        if (this.f9530a == null) {
            throw new IllegalStateException("scheme == null");
        }
        if (this.f9533d != null) {
            return new q(this);
        }
        throw new IllegalStateException("host == null");
    }

    public final void b(q qVar, String str) {
        char cCharAt;
        int i3;
        char c2;
        int iG;
        ArrayList arrayList;
        String str2;
        int i6;
        int i7;
        ArrayList arrayList2;
        int i8;
        String str3;
        char c7;
        ArrayList arrayList3;
        char cCharAt2;
        String str4 = str;
        int iQ = w5.c.q(0, str4.length(), str4);
        int iR = w5.c.r(iQ, str4.length(), str4);
        if (iR - iQ < 2 || (((cCharAt = str4.charAt(iQ)) < 'a' || cCharAt > 'z') && (cCharAt < 'A' || cCharAt > 'Z'))) {
            i3 = -1;
            break;
        }
        int i9 = iQ + 1;
        while (true) {
            if (i9 < iR) {
                char cCharAt3 = str4.charAt(i9);
                if ((cCharAt3 >= 'a' && cCharAt3 <= 'z') || ((cCharAt3 >= 'A' && cCharAt3 <= 'Z') || ((cCharAt3 >= '0' && cCharAt3 <= '9') || cCharAt3 == '+' || cCharAt3 == '-' || cCharAt3 == '.'))) {
                    i9++;
                } else if (cCharAt3 == ':') {
                    i3 = i9;
                    break;
                }
            }
            i3 = -1;
            break;
        }
        if (i3 != -1) {
            if (str4.regionMatches(true, iQ, "https:", 0, 6)) {
                this.f9530a = "https";
                iQ += 6;
                str4 = str;
            } else {
                str4 = str;
                if (!str4.regionMatches(true, iQ, "http:", 0, 5)) {
                    throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str4.substring(0, i3) + "'");
                }
                this.f9530a = "http";
                iQ += 5;
            }
        } else {
            if (qVar == null) {
                throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but no colon was found");
            }
            this.f9530a = qVar.f9538a;
        }
        int i10 = iQ;
        int i11 = 0;
        while (true) {
            c2 = '\\';
            if (i10 >= iR || !((cCharAt2 = str4.charAt(i10)) == '\\' || cCharAt2 == '/')) {
                break;
            }
            i11++;
            i10++;
        }
        char c8 = '?';
        ArrayList arrayList4 = this.f;
        char c9 = '#';
        if (i11 >= 2 || qVar == null || !qVar.f9538a.equals(this.f9530a)) {
            int i12 = iQ + i11;
            boolean z4 = false;
            boolean z6 = false;
            while (true) {
                iG = w5.c.g(i12, str4, iR, "@/\\?#");
                byte bCharAt = iG != iR ? str4.charAt(iG) : (byte) -1;
                if (bCharAt == -1 || bCharAt == c9 || bCharAt == 47 || bCharAt == c2 || bCharAt == c8) {
                    break;
                }
                if (bCharAt != 64) {
                    str3 = str4;
                    arrayList2 = arrayList4;
                } else {
                    if (z4) {
                        arrayList2 = arrayList4;
                        i8 = iG;
                        StringBuilder sb = new StringBuilder();
                        sb.append(this.f9532c);
                        sb.append("%40");
                        str3 = str;
                        sb.append(q.a(str3, i12, i8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true));
                        this.f9532c = sb.toString();
                    } else {
                        ArrayList arrayList5 = arrayList4;
                        int iH = w5.c.h(str4, i12, iG, ':');
                        arrayList2 = arrayList5;
                        String strA = q.a(str, i12, iH, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                        if (z6) {
                            strA = this.f9531b + "%40" + strA;
                        }
                        this.f9531b = strA;
                        if (iH != iG) {
                            int i13 = iH + 1;
                            i8 = iG;
                            this.f9532c = q.a(str, i13, i8, " \"':;<=>@[]^`{}|/\\?#", true, false, false, true);
                            z4 = true;
                        } else {
                            i8 = iG;
                        }
                        str3 = str;
                        z6 = true;
                    }
                    i12 = i8 + 1;
                }
                arrayList4 = arrayList2;
                str4 = str3;
                c9 = '#';
                c2 = '\\';
                c8 = '?';
            }
            arrayList = arrayList4;
            int i14 = i12;
            str2 = str4;
            int i15 = i14;
            while (true) {
                if (i15 < iG) {
                    char cCharAt4 = str2.charAt(i15);
                    if (cCharAt4 == ':') {
                        i6 = i15;
                        break;
                    }
                    if (cCharAt4 == '[') {
                        do {
                            i15++;
                            if (i15 >= iG) {
                                break;
                            }
                        } while (str2.charAt(i15) != ']');
                    }
                    i15++;
                } else {
                    i6 = iG;
                    break;
                }
            }
            int i16 = i6 + 1;
            if (i16 < iG) {
                this.f9533d = w5.c.a(q.g(i14, i6, str2, false));
                try {
                    i7 = Integer.parseInt(q.a(str2, i16, iG, "", false, false, false, true));
                    if (i7 <= 0 || i7 > 65535) {
                        i7 = -1;
                    }
                } catch (NumberFormatException unused) {
                }
                this.f9534e = i7;
                if (i7 == -1) {
                    throw new IllegalArgumentException("Invalid URL port: \"" + str2.substring(i16, iG) + '\"');
                }
            } else {
                this.f9533d = w5.c.a(q.g(i14, i6, str2, false));
                this.f9534e = q.b(this.f9530a);
            }
            if (this.f9533d == null) {
                throw new IllegalArgumentException("Invalid URL host: \"" + str2.substring(i14, i6) + '\"');
            }
            iQ = iG;
        } else {
            this.f9531b = qVar.f();
            this.f9532c = qVar.c();
            this.f9533d = qVar.f9541d;
            this.f9534e = qVar.f9542e;
            arrayList4.clear();
            arrayList4.addAll(qVar.d());
            if (iQ == iR || str4.charAt(iQ) == '#') {
                String strE = qVar.e();
                this.f9535g = strE != null ? q.j(q.a(strE, 0, strE.length(), " \"'<>#", true, false, true, true)) : null;
            }
            str2 = str4;
            arrayList = arrayList4;
        }
        int iG2 = w5.c.g(iQ, str2, iR, "?#");
        if (iQ != iG2) {
            char cCharAt5 = str2.charAt(iQ);
            if (cCharAt5 == '/' || cCharAt5 == '\\') {
                arrayList3 = arrayList;
                arrayList3.clear();
                arrayList3.add("");
                iQ++;
            } else {
                arrayList3 = arrayList;
                arrayList3.set(arrayList.size() - 1, "");
            }
            int i17 = iQ;
            while (i17 < iG2) {
                int iG3 = w5.c.g(i17, str2, iG2, "/\\");
                boolean z7 = iG3 < iG2;
                String strA2 = q.a(str2, i17, iG3, " \"<>^`{}|/\\?#", true, false, false, true);
                if (!strA2.equals(".") && !strA2.equalsIgnoreCase("%2e")) {
                    if (!strA2.equals("..") && !strA2.equalsIgnoreCase("%2e.") && !strA2.equalsIgnoreCase(".%2e") && !strA2.equalsIgnoreCase("%2e%2e")) {
                        if (((String) arrayList3.get(arrayList3.size() - 1)).isEmpty()) {
                            arrayList3.set(arrayList3.size() - 1, strA2);
                        } else {
                            arrayList3.add(strA2);
                        }
                        if (z7) {
                            arrayList3.add("");
                        }
                    } else if (!((String) arrayList3.remove(arrayList3.size() - 1)).isEmpty() || arrayList3.isEmpty()) {
                        arrayList3.add("");
                    } else {
                        arrayList3.set(arrayList3.size() - 1, "");
                    }
                }
                if (z7) {
                    iG3++;
                }
                i17 = iG3;
            }
        }
        if (iG2 >= iR || str2.charAt(iG2) != '?') {
            c7 = '#';
        } else {
            c7 = '#';
            int iH2 = w5.c.h(str2, iG2, iR, '#');
            this.f9535g = q.j(q.a(str2, iG2 + 1, iH2, " \"'<>#", true, false, true, true));
            iG2 = iH2;
        }
        if (iG2 >= iR || str2.charAt(iG2) != c7) {
            return;
        }
        this.f9536h = q.a(str2, iG2 + 1, iR, "", true, false, false, false);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        String str = this.f9530a;
        if (str != null) {
            sb.append(str);
            sb.append("://");
        } else {
            sb.append("//");
        }
        if (!this.f9531b.isEmpty() || !this.f9532c.isEmpty()) {
            sb.append(this.f9531b);
            if (!this.f9532c.isEmpty()) {
                sb.append(':');
                sb.append(this.f9532c);
            }
            sb.append('@');
        }
        String str2 = this.f9533d;
        if (str2 != null) {
            if (str2.indexOf(58) != -1) {
                sb.append('[');
                sb.append(this.f9533d);
                sb.append(']');
            } else {
                sb.append(this.f9533d);
            }
        }
        int iB = this.f9534e;
        if (iB != -1 || this.f9530a != null) {
            if (iB == -1) {
                iB = q.b(this.f9530a);
            }
            String str3 = this.f9530a;
            if (str3 == null || iB != q.b(str3)) {
                sb.append(':');
                sb.append(iB);
            }
        }
        ArrayList arrayList = this.f;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            sb.append('/');
            sb.append((String) arrayList.get(i3));
        }
        if (this.f9535g != null) {
            sb.append('?');
            ArrayList arrayList2 = this.f9535g;
            int size2 = arrayList2.size();
            for (int i6 = 0; i6 < size2; i6 += 2) {
                String str4 = (String) arrayList2.get(i6);
                String str5 = (String) arrayList2.get(i6 + 1);
                if (i6 > 0) {
                    sb.append('&');
                }
                sb.append(str4);
                if (str5 != null) {
                    sb.append('=');
                    sb.append(str5);
                }
            }
        }
        if (this.f9536h != null) {
            sb.append('#');
            sb.append(this.f9536h);
        }
        return sb.toString();
    }
}
