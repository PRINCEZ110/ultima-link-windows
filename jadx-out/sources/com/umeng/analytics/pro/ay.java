package com.umeng.analytics.pro;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class ay {
    public static final String A = "rtd";
    public static final String B = "lepd";
    public static final String C = "ccfg";
    private static Map<String, String> D = null;
    private static String E = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f7039a = "env";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f7040b = "exp";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f7041c = "imp";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f7042d = "ua";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f7043e = "zc";
    public static final String f = "id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f7044g = "zf";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f7045h = "exid";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f7046i = "ucc";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f7047j = "ugc";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f7048k = "usi";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f7049l = "uso";
    public static final String m = "user";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f7050n = "uspi";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f7051o = "dtfn";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f7052p = "pr";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f7053q = "upg";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f7054r = "pri";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f7055s = "probe";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f7056t = "bl";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f7057u = "wl";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f7058v = "subp";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f7059w = "subua";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f7060x = "sta";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f7061y = "emi";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f7062z = "sli";

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final ay f7063a = new ay();

        private a() {
        }
    }

    static {
        HashMap map = new HashMap();
        D = map;
        E = "";
        map.put(f7039a, "envelope");
        D.put(f7040b, ".umeng");
        D.put(f7041c, ".imprint");
        D.put(f7042d, "ua.db");
        D.put(f7043e, "umeng_zero_cache.db");
        D.put("id", "umeng_it.cache");
        D.put(f7044g, "umeng_zcfg_flag");
        D.put(f7045h, "exid.dat");
        D.put(f7046i, "umeng_common_config");
        D.put(f7047j, "umeng_general_config");
        D.put(f7048k, "um_session_id");
        D.put(f7049l, "umeng_sp_oaid");
        D.put(m, "mobclick_agent_user_");
        D.put(f7050n, "umeng_subprocess_info");
        D.put(f7051o, "delayed_transmission_flag_new");
        D.put("pr", "umeng_policy_result_flag");
        D.put(f7053q, "um_policy_grant");
        D.put(f7054r, "um_pri");
        D.put(f7055s, "UM_PROBE_DATA");
        D.put(f7056t, "ekv_bl");
        D.put(f7057u, "ekv_wl");
        D.put(f7058v, g.f7351a);
        D.put(f7059w, "ua_");
        D.put(f7060x, "stateless");
        D.put(f7061y, ".emitter");
        D.put(f7062z, "um_slmode_sp");
        D.put(A, "um_rtd_conf");
        D.put(B, "");
        D.put(C, ".dmpvedpogjhejs.cfg");
    }

    private ay() {
    }

    public void a(String str) {
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(E)) {
            if (str.length() <= 3) {
                E = str.concat("_");
                return;
            }
            E = str.substring(0, 3) + "_";
        }
    }

    public String b(String str) {
        if (!D.containsKey(str)) {
            return "";
        }
        String str2 = D.get(str);
        if (!f7040b.equalsIgnoreCase(str) && !f7041c.equalsIgnoreCase(str) && !f7061y.equalsIgnoreCase(str)) {
            return a3.n.m(new StringBuilder(), E, str2);
        }
        return "." + E + str2.substring(1);
    }

    public void a() {
        E = "";
    }

    public static ay b() {
        return a.f7063a;
    }
}
