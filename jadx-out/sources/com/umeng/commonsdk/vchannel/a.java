package com.umeng.commonsdk.vchannel;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f8153a = "https://pslog.umeng.com";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f8154b = "https://pslog.umeng.com/";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f8155c = "explog";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f8156d = "analytics";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f8157e = "ekv";
    public static final String f = "id";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f8158g = "ts";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f8159h = "ds";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f8160i = "pn";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static String f8161j = "";

    static {
        String str = "SUB" + System.currentTimeMillis();
        StringBuilder sbQ = n.q(str);
        sbQ.append(String.format("%0" + (32 - str.length()) + "d", 0));
        f8161j = sbQ.toString();
    }
}
