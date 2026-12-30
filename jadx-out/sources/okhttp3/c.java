package okhttp3;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9452a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9453b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9454c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f9455d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f9456e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9457g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f9458h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f9459i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f9460j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f9461k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f9462l;
    public String m;

    static {
        TimeUnit.SECONDS.toSeconds(Integer.MAX_VALUE);
    }

    public c(boolean z4, boolean z6, int i3, int i6, boolean z7, boolean z8, boolean z9, int i7, int i8, boolean z10, boolean z11, boolean z12, String str) {
        this.f9452a = z4;
        this.f9453b = z6;
        this.f9454c = i3;
        this.f9455d = i6;
        this.f9456e = z7;
        this.f = z8;
        this.f9457g = z9;
        this.f9458h = i7;
        this.f9459i = i8;
        this.f9460j = z10;
        this.f9461k = z11;
        this.f9462l = z12;
        this.m = str;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:45:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:47:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:48:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:54:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:56:0x0103  */
    /* JADX WARN: Code duplicated, block: B:57:0x0106  */
    /* JADX WARN: Code duplicated, block: B:59:0x010e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0118  */
    /* JADX WARN: Code duplicated, block: B:62:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0128  */
    /* JADX WARN: Code duplicated, block: B:65:0x0131  */
    /* JADX WARN: Code duplicated, block: B:66:0x0134  */
    /* JADX WARN: Code duplicated, block: B:68:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x013f  */
    /* JADX WARN: Code duplicated, block: B:71:0x0147  */
    /* JADX WARN: Code duplicated, block: B:89:0x0149 A[SYNTHETIC] */
    public static c a(o oVar) {
        int i3;
        int iE;
        String strTrim;
        int iE2;
        String strTrim2;
        char cCharAt;
        o oVar2 = oVar;
        int iF = oVar2.f();
        int i6 = 0;
        boolean z4 = true;
        String str = null;
        boolean z6 = false;
        boolean z7 = false;
        int iC = -1;
        int iC2 = -1;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        int iC3 = -1;
        int iC4 = -1;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        while (i6 < iF) {
            String strD = oVar2.d(i6);
            String strG = oVar2.g(i6);
            if (strD.equalsIgnoreCase("Cache-Control")) {
                if (str == null) {
                    str = strG;
                }
                for (i3 = 0; i3 < strG.length(); i3 = iE2) {
                    iE = z5.d.e(i3, strG, "=,;");
                    strTrim = strG.substring(i3, iE).trim();
                    if (iE != strG.length() || strG.charAt(iE) == ',' || strG.charAt(iE) == ';') {
                        iE2 = iE + 1;
                        strTrim2 = null;
                    } else {
                        while (true) {
                            iE++;
                            if (iE >= strG.length() || ((cCharAt = strG.charAt(iE)) != ' ' && cCharAt != '\t')) {
                                break;
                            }
                        }
                        if (iE >= strG.length() || strG.charAt(iE) != '\"') {
                            iE2 = z5.d.e(iE, strG, ",;");
                            strTrim2 = strG.substring(iE, iE2).trim();
                        } else {
                            int i7 = iE + 1;
                            int iE3 = z5.d.e(i7, strG, "\"");
                            strTrim2 = strG.substring(i7, iE3);
                            iE2 = iE3 + 1;
                        }
                    }
                    if ("no-cache".equalsIgnoreCase(strTrim)) {
                        z6 = true;
                    } else if ("no-store".equalsIgnoreCase(strTrim)) {
                        z7 = true;
                    } else {
                        if ("max-age".equalsIgnoreCase(strTrim)) {
                            iC = z5.d.c(-1, strTrim2);
                        } else if ("s-maxage".equalsIgnoreCase(strTrim)) {
                            iC2 = z5.d.c(-1, strTrim2);
                        } else if ("private".equalsIgnoreCase(strTrim)) {
                            z8 = true;
                        } else if ("public".equalsIgnoreCase(strTrim)) {
                            z9 = true;
                        } else if ("must-revalidate".equalsIgnoreCase(strTrim)) {
                            z10 = true;
                        } else if ("max-stale".equalsIgnoreCase(strTrim)) {
                            iC3 = z5.d.c(Integer.MAX_VALUE, strTrim2);
                        } else if ("min-fresh".equalsIgnoreCase(strTrim)) {
                            iC4 = z5.d.c(-1, strTrim2);
                        } else if ("only-if-cached".equalsIgnoreCase(strTrim)) {
                            z11 = true;
                        } else if ("no-transform".equalsIgnoreCase(strTrim)) {
                            z12 = true;
                        } else if ("immutable".equalsIgnoreCase(strTrim)) {
                            z13 = true;
                        }
                    }
                }
                i6++;
                oVar2 = oVar;
            } else {
                if (strD.equalsIgnoreCase("Pragma")) {
                }
                i6++;
                oVar2 = oVar;
            }
            z4 = false;
            while (i3 < strG.length()) {
                iE = z5.d.e(i3, strG, "=,;");
                strTrim = strG.substring(i3, iE).trim();
                if (iE != strG.length()) {
                    iE2 = iE + 1;
                    strTrim2 = null;
                } else {
                    iE2 = iE + 1;
                    strTrim2 = null;
                }
                if ("no-cache".equalsIgnoreCase(strTrim)) {
                    z6 = true;
                } else if ("no-store".equalsIgnoreCase(strTrim)) {
                    z7 = true;
                } else {
                    if ("max-age".equalsIgnoreCase(strTrim)) {
                        iC = z5.d.c(-1, strTrim2);
                    } else if ("s-maxage".equalsIgnoreCase(strTrim)) {
                        iC2 = z5.d.c(-1, strTrim2);
                    } else if ("private".equalsIgnoreCase(strTrim)) {
                        z8 = true;
                    } else if ("public".equalsIgnoreCase(strTrim)) {
                        z9 = true;
                    } else if ("must-revalidate".equalsIgnoreCase(strTrim)) {
                        z10 = true;
                    } else if ("max-stale".equalsIgnoreCase(strTrim)) {
                        iC3 = z5.d.c(Integer.MAX_VALUE, strTrim2);
                    } else if ("min-fresh".equalsIgnoreCase(strTrim)) {
                        iC4 = z5.d.c(-1, strTrim2);
                    } else if ("only-if-cached".equalsIgnoreCase(strTrim)) {
                        z11 = true;
                    } else if ("no-transform".equalsIgnoreCase(strTrim)) {
                        z12 = true;
                    } else if ("immutable".equalsIgnoreCase(strTrim)) {
                        z13 = true;
                    }
                }
            }
            i6++;
            oVar2 = oVar;
        }
        return new c(z6, z7, iC, iC2, z8, z9, z10, iC3, iC4, z11, z12, z13, !z4 ? null : str);
    }

    public final String toString() {
        String string;
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (this.f9452a) {
            sb.append("no-cache, ");
        }
        if (this.f9453b) {
            sb.append("no-store, ");
        }
        int i3 = this.f9454c;
        if (i3 != -1) {
            sb.append("max-age=");
            sb.append(i3);
            sb.append(", ");
        }
        int i6 = this.f9455d;
        if (i6 != -1) {
            sb.append("s-maxage=");
            sb.append(i6);
            sb.append(", ");
        }
        if (this.f9456e) {
            sb.append("private, ");
        }
        if (this.f) {
            sb.append("public, ");
        }
        if (this.f9457g) {
            sb.append("must-revalidate, ");
        }
        int i7 = this.f9458h;
        if (i7 != -1) {
            sb.append("max-stale=");
            sb.append(i7);
            sb.append(", ");
        }
        int i8 = this.f9459i;
        if (i8 != -1) {
            sb.append("min-fresh=");
            sb.append(i8);
            sb.append(", ");
        }
        if (this.f9460j) {
            sb.append("only-if-cached, ");
        }
        if (this.f9461k) {
            sb.append("no-transform, ");
        }
        if (this.f9462l) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            string = "";
        } else {
            sb.delete(sb.length() - 2, sb.length());
            string = sb.toString();
        }
        this.m = string;
        return string;
    }
}
