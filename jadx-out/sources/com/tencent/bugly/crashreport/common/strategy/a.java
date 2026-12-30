package com.tencent.bugly.crashreport.common.strategy;

import android.content.Context;
import android.os.Parcel;
import com.tencent.bugly.crashreport.biz.b;
import com.tencent.bugly.proguard.au;
import com.tencent.bugly.proguard.av;
import com.tencent.bugly.proguard.n;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.q;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static int f6451a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static a f6452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<com.tencent.bugly.a> f6453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final v f6454d;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Context f6456g;
    private StrategyBean f = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final StrategyBean f6455e = new StrategyBean();

    private a(Context context, List<com.tencent.bugly.a> list) {
        this.f6456g = context;
        this.f6453c = list;
        v vVarA = v.a();
        this.f6454d = vVarA;
        vVarA.b(new Thread() { // from class: com.tencent.bugly.crashreport.common.strategy.a.1
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    Map<String, byte[]> mapA = o.a().a(a.f6451a, (n) null, true);
                    if (mapA != null) {
                        byte[] bArr = mapA.get("key_imei");
                        byte[] bArr2 = mapA.get("key_ip");
                        if (bArr != null) {
                            com.tencent.bugly.crashreport.common.info.a.a(a.this.f6456g).e(new String(bArr));
                        }
                        if (bArr2 != null) {
                            com.tencent.bugly.crashreport.common.info.a.a(a.this.f6456g).d(new String(bArr2));
                        }
                    }
                    a.this.f = a.d();
                    a aVar = a.this;
                    aVar.a(aVar.f);
                } catch (Throwable th) {
                    if (w.a(th)) {
                        return;
                    }
                    th.printStackTrace();
                }
            }
        });
    }

    public static StrategyBean d() {
        byte[] bArr;
        List<q> listA = o.a().a(2);
        if (listA == null || listA.size() <= 0 || (bArr = listA.get(0).f6800g) == null) {
            return null;
        }
        return (StrategyBean) com.tencent.bugly.proguard.a.a(bArr, StrategyBean.CREATOR);
    }

    public final StrategyBean c() {
        StrategyBean strategyBean = this.f;
        return strategyBean != null ? strategyBean : this.f6455e;
    }

    public final synchronized boolean b() {
        return this.f != null;
    }

    public static synchronized a a(Context context, List<com.tencent.bugly.a> list) {
        try {
            if (f6452b == null) {
                f6452b = new a(context, list);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f6452b;
    }

    public static synchronized a a() {
        return f6452b;
    }

    public final void a(StrategyBean strategyBean) {
        for (com.tencent.bugly.a aVar : this.f6453c) {
            try {
                w.c("[strategy] Notify %s", aVar.getClass().getName());
                aVar.onServerStrategyChanged(strategyBean);
            } catch (Throwable th) {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        b.a(strategyBean);
    }

    public final void a(av avVar) {
        String str;
        if (avVar == null) {
            return;
        }
        StrategyBean strategyBean = this.f;
        if (strategyBean == null || avVar.f6724h != strategyBean.m) {
            StrategyBean strategyBean2 = new StrategyBean();
            strategyBean2.f6434d = avVar.f6718a;
            strategyBean2.f = avVar.f6720c;
            strategyBean2.f6435e = avVar.f6719b;
            String str2 = avVar.f6721d;
            if (str2 != null && str2.trim().length() > 0) {
                w.c("upload url changes to %s", avVar.f6721d);
                strategyBean2.f6443o = avVar.f6721d;
            }
            String str3 = avVar.f6722e;
            if (str3 != null && str3.trim().length() > 0) {
                w.c("exception upload url changes to %s", avVar.f6722e);
                strategyBean2.f6444p = avVar.f6722e;
            }
            au auVar = avVar.f;
            if (auVar != null && (str = auVar.f6714a) != null && str.trim().length() > 0) {
                strategyBean2.f6446r = avVar.f.f6714a;
            }
            long j2 = avVar.f6724h;
            if (j2 != 0) {
                strategyBean2.m = j2;
            }
            Map<String, String> map = avVar.f6723g;
            if (map != null && map.size() > 0) {
                Map<String, String> map2 = avVar.f6723g;
                strategyBean2.f6447s = map2;
                String str4 = map2.get("B11");
                if (str4 != null && str4.equals(SdkVersion.MINI_VERSION)) {
                    strategyBean2.f6436g = true;
                } else {
                    strategyBean2.f6436g = false;
                }
                String str5 = avVar.f6723g.get("B3");
                if (str5 != null) {
                    strategyBean2.f6450v = Long.valueOf(str5).longValue();
                }
                int i3 = avVar.f6725i;
                strategyBean2.f6442n = i3;
                strategyBean2.f6449u = i3;
                String str6 = avVar.f6723g.get("B27");
                if (str6 != null && str6.length() > 0) {
                    try {
                        int i6 = Integer.parseInt(str6);
                        if (i6 > 0) {
                            strategyBean2.f6448t = i6;
                        }
                    } catch (Exception e7) {
                        if (!w.a(e7)) {
                            e7.printStackTrace();
                        }
                    }
                }
                String str7 = avVar.f6723g.get("B25");
                if (str7 != null && str7.equals(SdkVersion.MINI_VERSION)) {
                    strategyBean2.f6438i = true;
                } else {
                    strategyBean2.f6438i = false;
                }
            }
            w.a("cr:%b,qu:%b,uin:%b,an:%b,bl:%b,ss:%b,ssT:%b,ssOT:%d,cos:%b,lstT:%d", Boolean.valueOf(strategyBean2.f6434d), Boolean.valueOf(strategyBean2.f), Boolean.valueOf(strategyBean2.f6435e), Boolean.valueOf(strategyBean2.f6436g), Boolean.valueOf(strategyBean2.f6437h), Boolean.valueOf(strategyBean2.f6440k), Boolean.valueOf(strategyBean2.f6441l), Long.valueOf(strategyBean2.f6442n), Boolean.valueOf(strategyBean2.f6438i), Long.valueOf(strategyBean2.m));
            this.f = strategyBean2;
            o.a();
            o.b(2);
            q qVar = new q();
            qVar.f6796b = 2;
            qVar.f6795a = strategyBean2.f6432b;
            qVar.f6799e = strategyBean2.f6433c;
            Parcel parcelObtain = Parcel.obtain();
            strategyBean2.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            qVar.f6800g = bArrMarshall;
            o.a().a(qVar);
            a(strategyBean2);
        }
    }
}
