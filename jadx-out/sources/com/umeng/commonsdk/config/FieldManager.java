package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class FieldManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7718a = "cfgfd";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b f7719b = b.b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static boolean f7720c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Object f7721d = new Object();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final FieldManager f7722a = new FieldManager();

        private a() {
        }
    }

    public static FieldManager a() {
        return a.f7722a;
    }

    public static boolean allow(String str) {
        synchronized (f7721d) {
            try {
                if (!f7720c) {
                    return false;
                }
                return b.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static boolean b() {
        boolean z4;
        synchronized (f7721d) {
            z4 = f7720c;
        }
        return z4;
    }

    private FieldManager() {
    }

    public void a(Context context) {
        String str;
        String str2 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {d.a.class.getName(), d.b.class.getName(), d.c.class.getName(), d.EnumC0009d.class.getName()};
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, "cfgfd", "1001@3749699455,2130669566,262139,1983");
        synchronized (f7721d) {
            try {
                Pair<Long, String> pairA = a(strImprintProperty);
                if (((Long) pairA.first).longValue() > 1000 && (str = (String) pairA.second) != null && str.length() > 0) {
                    str2 = str;
                }
                String[] strArrSplit = str2.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    g gVar = new g();
                    for (int i3 = 0; i3 < length; i3++) {
                        arrayList.add(gVar);
                        ((e) arrayList.get(i3)).a(strArrSplit[i3], f7719b, d.b(strArr[i3]));
                    }
                }
                f7720c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void a(Context context, String str) {
        String str2;
        String str3 = "1001@3749699455,2130669566,262139,1983";
        String[] strArr = {d.a.class.getName(), d.b.class.getName(), d.c.class.getName(), d.EnumC0009d.class.getName()};
        synchronized (f7721d) {
            try {
                f7719b.a();
                if (str != null) {
                    Pair<Long, String> pairA = a(str);
                    if (((Long) pairA.first).longValue() > 1000 && (str2 = (String) pairA.second) != null && str2.length() > 0) {
                        str3 = str2;
                    }
                }
                String[] strArrSplit = str3.split(",");
                int length = strArrSplit.length;
                if (length > 0) {
                    ArrayList arrayList = new ArrayList();
                    g gVar = new g();
                    for (int i3 = 0; i3 < length; i3++) {
                        arrayList.add(gVar);
                        ((e) arrayList.get(i3)).a(strArrSplit[i3], f7719b, d.b(strArr[i3]));
                    }
                }
                f7720c = true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private static Pair<Long, String> a(String str) {
        Pair<Long, String> pair = new Pair<>(-1L, null);
        if (str != null && str.length() >= 2) {
            String[] strArrSplit = str.split("@");
            if (strArrSplit.length >= 2) {
                try {
                    long j2 = Long.parseLong(strArrSplit[0]);
                    return new Pair<>(Long.valueOf(j2), strArrSplit[1]);
                } catch (Throwable unused) {
                }
            }
        }
        return pair;
    }
}
