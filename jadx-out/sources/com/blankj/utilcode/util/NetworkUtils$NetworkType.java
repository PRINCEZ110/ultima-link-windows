package com.blankj.utilcode.util;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* JADX INFO: loaded from: classes.dex */
public final class NetworkUtils$NetworkType {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final NetworkUtils$NetworkType f3144a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final NetworkUtils$NetworkType f3145b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final NetworkUtils$NetworkType f3146c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final NetworkUtils$NetworkType f3147d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final NetworkUtils$NetworkType f3148e;
    public static final NetworkUtils$NetworkType f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final NetworkUtils$NetworkType f3149g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final NetworkUtils$NetworkType f3150h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ NetworkUtils$NetworkType[] f3151i;

    static {
        NetworkUtils$NetworkType networkUtils$NetworkType = new NetworkUtils$NetworkType("NETWORK_ETHERNET", 0);
        f3144a = networkUtils$NetworkType;
        NetworkUtils$NetworkType networkUtils$NetworkType2 = new NetworkUtils$NetworkType("NETWORK_WIFI", 1);
        f3145b = networkUtils$NetworkType2;
        NetworkUtils$NetworkType networkUtils$NetworkType3 = new NetworkUtils$NetworkType("NETWORK_5G", 2);
        f3146c = networkUtils$NetworkType3;
        NetworkUtils$NetworkType networkUtils$NetworkType4 = new NetworkUtils$NetworkType("NETWORK_4G", 3);
        f3147d = networkUtils$NetworkType4;
        NetworkUtils$NetworkType networkUtils$NetworkType5 = new NetworkUtils$NetworkType("NETWORK_3G", 4);
        f3148e = networkUtils$NetworkType5;
        NetworkUtils$NetworkType networkUtils$NetworkType6 = new NetworkUtils$NetworkType("NETWORK_2G", 5);
        f = networkUtils$NetworkType6;
        NetworkUtils$NetworkType networkUtils$NetworkType7 = new NetworkUtils$NetworkType("NETWORK_UNKNOWN", 6);
        f3149g = networkUtils$NetworkType7;
        NetworkUtils$NetworkType networkUtils$NetworkType8 = new NetworkUtils$NetworkType("NETWORK_NO", 7);
        f3150h = networkUtils$NetworkType8;
        f3151i = new NetworkUtils$NetworkType[]{networkUtils$NetworkType, networkUtils$NetworkType2, networkUtils$NetworkType3, networkUtils$NetworkType4, networkUtils$NetworkType5, networkUtils$NetworkType6, networkUtils$NetworkType7, networkUtils$NetworkType8};
    }

    public static NetworkUtils$NetworkType valueOf(String str) {
        return (NetworkUtils$NetworkType) Enum.valueOf(NetworkUtils$NetworkType.class, str);
    }

    public static NetworkUtils$NetworkType[] values() {
        return (NetworkUtils$NetworkType[]) f3151i.clone();
    }
}
