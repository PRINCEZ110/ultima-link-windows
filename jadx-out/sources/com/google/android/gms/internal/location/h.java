package com.google.android.gms.internal.location;

import com.tencent.bugly.crashreport.crash.BuglyBroadcastRecevier;
import com.umeng.analytics.pro.bc;
import java.text.SimpleDateFormat;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SimpleDateFormat f3572a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StringBuilder f3573b;

    static {
        Locale locale = Locale.ROOT;
        f3572a = new SimpleDateFormat("MM-dd HH:mm:ss.SSS", locale);
        new SimpleDateFormat("MM-dd HH:mm:ss", locale);
        f3573b = new StringBuilder(33);
    }

    public static void a(long j2, StringBuilder sb) {
        if (j2 == 0) {
            sb.append("0s");
            return;
        }
        sb.ensureCapacity(sb.length() + 27);
        boolean z4 = false;
        if (j2 < 0) {
            sb.append("-");
            if (j2 != Long.MIN_VALUE) {
                j2 = -j2;
            } else {
                j2 = Long.MAX_VALUE;
                z4 = true;
            }
        }
        if (j2 >= 86400000) {
            sb.append(j2 / 86400000);
            sb.append("d");
            j2 %= 86400000;
        }
        if (true == z4) {
            j2 = 25975808;
        }
        if (j2 >= 3600000) {
            sb.append(j2 / 3600000);
            sb.append(bc.aM);
            j2 %= 3600000;
        }
        if (j2 >= BuglyBroadcastRecevier.UPLOADLIMITED) {
            sb.append(j2 / BuglyBroadcastRecevier.UPLOADLIMITED);
            sb.append("m");
            j2 %= BuglyBroadcastRecevier.UPLOADLIMITED;
        }
        if (j2 >= 1000) {
            sb.append(j2 / 1000);
            sb.append(bc.aH);
            j2 %= 1000;
        }
        if (j2 > 0) {
            sb.append(j2);
            sb.append("ms");
        }
    }
}
