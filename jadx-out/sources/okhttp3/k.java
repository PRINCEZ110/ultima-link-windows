package okhttp3;

import java.text.DateFormat;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Pattern f9508j = Pattern.compile("(\\d{2,4})[^\\d]*");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Pattern f9509k = Pattern.compile("(?i)(jan|feb|mar|apr|may|jun|jul|aug|sep|oct|nov|dec).*");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Pattern f9510l = Pattern.compile("(\\d{1,2})[^\\d]*");
    public static final Pattern m = Pattern.compile("(\\d{1,2}):(\\d{1,2}):(\\d{1,2})[^\\d]*");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f9511a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9512b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f9513c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f9514d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f9515e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f9516g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f9517h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f9518i;

    public k(String str, String str2, long j2, String str3, String str4, boolean z4, boolean z6, boolean z7, boolean z8) {
        this.f9511a = str;
        this.f9512b = str2;
        this.f9513c = j2;
        this.f9514d = str3;
        this.f9515e = str4;
        this.f = z4;
        this.f9516g = z6;
        this.f9518i = z7;
        this.f9517h = z8;
    }

    public static int a(int i3, int i6, String str, boolean z4) {
        while (i3 < i6) {
            char cCharAt = str.charAt(i3);
            if (((cCharAt < ' ' && cCharAt != '\t') || cCharAt >= 127 || (cCharAt >= '0' && cCharAt <= '9') || ((cCharAt >= 'a' && cCharAt <= 'z') || ((cCharAt >= 'A' && cCharAt <= 'Z') || cCharAt == ':'))) == (!z4)) {
                return i3;
            }
            i3++;
        }
        return i6;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x007f  */
    public static long b(int i3, String str) {
        int iA = a(0, i3, str, false);
        Pattern pattern = m;
        Matcher matcher = pattern.matcher(str);
        int i6 = -1;
        int i7 = -1;
        int i8 = -1;
        int iIndexOf = -1;
        int i9 = -1;
        int i10 = -1;
        while (iA < i3) {
            int iA2 = a(iA + 1, i3, str, true);
            matcher.region(iA, iA2);
            if (i7 == -1 && matcher.usePattern(pattern).matches()) {
                i7 = Integer.parseInt(matcher.group(1));
                i9 = Integer.parseInt(matcher.group(2));
                i10 = Integer.parseInt(matcher.group(3));
            } else if (i8 == -1 && matcher.usePattern(f9510l).matches()) {
                i8 = Integer.parseInt(matcher.group(1));
            } else if (iIndexOf == -1) {
                Pattern pattern2 = f9509k;
                if (matcher.usePattern(pattern2).matches()) {
                    iIndexOf = pattern2.pattern().indexOf(matcher.group(1).toLowerCase(Locale.US)) / 4;
                } else if (i6 != -1 && matcher.usePattern(f9508j).matches()) {
                    i6 = Integer.parseInt(matcher.group(1));
                }
            } else if (i6 != -1) {
            }
            iA = a(iA2 + 1, i3, str, false);
        }
        if (i6 >= 70 && i6 <= 99) {
            i6 += 1900;
        }
        if (i6 >= 0 && i6 <= 69) {
            i6 += 2000;
        }
        if (i6 < 1601) {
            throw new IllegalArgumentException();
        }
        if (iIndexOf == -1) {
            throw new IllegalArgumentException();
        }
        if (i8 < 1 || i8 > 31) {
            throw new IllegalArgumentException();
        }
        if (i7 < 0 || i7 > 23) {
            throw new IllegalArgumentException();
        }
        if (i9 < 0 || i9 > 59) {
            throw new IllegalArgumentException();
        }
        if (i10 < 0 || i10 > 59) {
            throw new IllegalArgumentException();
        }
        GregorianCalendar gregorianCalendar = new GregorianCalendar(w5.c.f10749h);
        gregorianCalendar.setLenient(false);
        gregorianCalendar.set(1, i6);
        gregorianCalendar.set(2, iIndexOf - 1);
        gregorianCalendar.set(5, i8);
        gregorianCalendar.set(11, i7);
        gregorianCalendar.set(12, i9);
        gregorianCalendar.set(13, i10);
        gregorianCalendar.set(14, 0);
        return gregorianCalendar.getTimeInMillis();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kVar.f9511a.equals(this.f9511a) && kVar.f9512b.equals(this.f9512b) && kVar.f9514d.equals(this.f9514d) && kVar.f9515e.equals(this.f9515e) && kVar.f9513c == this.f9513c && kVar.f == this.f && kVar.f9516g == this.f9516g && kVar.f9517h == this.f9517h && kVar.f9518i == this.f9518i;
    }

    public final int hashCode() {
        int iHashCode = (this.f9515e.hashCode() + ((this.f9514d.hashCode() + ((this.f9512b.hashCode() + ((this.f9511a.hashCode() + 527) * 31)) * 31)) * 31)) * 31;
        long j2 = this.f9513c;
        return ((((((((iHashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + (!this.f ? 1 : 0)) * 31) + (!this.f9516g ? 1 : 0)) * 31) + (!this.f9517h ? 1 : 0)) * 31) + (!this.f9518i ? 1 : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f9511a);
        sb.append('=');
        sb.append(this.f9512b);
        if (this.f9517h) {
            long j2 = this.f9513c;
            if (j2 == Long.MIN_VALUE) {
                sb.append("; max-age=0");
            } else {
                sb.append("; expires=");
                sb.append(((DateFormat) z5.c.f11194a.get()).format(new Date(j2)));
            }
        }
        if (!this.f9518i) {
            sb.append("; domain=");
            sb.append(this.f9514d);
        }
        sb.append("; path=");
        sb.append(this.f9515e);
        if (this.f) {
            sb.append("; secure");
        }
        if (this.f9516g) {
            sb.append("; httponly");
        }
        return sb.toString();
    }
}
