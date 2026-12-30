package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.analytics.pro.ay;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.bz;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.yscoco.kanha.constant.BundleConstant;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f7978a = 86400000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f7979b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f7980c = ay.b().b("id");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static Object f7981j = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private File f7982d;
    private long f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f7986i;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.umeng.commonsdk.statistics.proto.c f7983e = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private Set<com.umeng.commonsdk.statistics.idtracking.a> f7985h = new HashSet();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private long f7984g = 86400000;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Context f7987a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Set<String> f7988b = new HashSet();

        public a(Context context) {
            this.f7987a = context;
        }

        public synchronized boolean a(String str) {
            return !this.f7988b.contains(str);
        }

        public synchronized void b(String str) {
            this.f7988b.add(str);
        }

        public void c(String str) {
            this.f7988b.remove(str);
        }

        public synchronized void a() {
            try {
                if (!this.f7988b.isEmpty()) {
                    StringBuilder sb = new StringBuilder();
                    Iterator<String> it = this.f7988b.iterator();
                    while (it.hasNext()) {
                        sb.append(it.next());
                        sb.append(',');
                    }
                    sb.deleteCharAt(sb.length() - 1);
                    PreferenceWrapper.getDefault(this.f7987a).edit().putString("invld_id", sb.toString()).commit();
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public synchronized void b() {
            String[] strArrSplit;
            String string = PreferenceWrapper.getDefault(this.f7987a).getString("invld_id", null);
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split(",")) != null) {
                for (String str : strArrSplit) {
                    if (!TextUtils.isEmpty(str)) {
                        this.f7988b.add(str);
                    }
                }
            }
        }
    }

    public e(Context context) {
        this.f7986i = null;
        this.f7982d = new File(context.getFilesDir(), f7980c);
        a aVar = new a(context);
        this.f7986i = aVar;
        aVar.b();
    }

    public static synchronized void a() {
        e eVar = f7979b;
        if (eVar != null) {
            eVar.e();
            f7979b = null;
        }
    }

    private synchronized void h() {
        try {
            com.umeng.commonsdk.statistics.proto.c cVar = new com.umeng.commonsdk.statistics.proto.c();
            HashMap map = new HashMap();
            ArrayList arrayList = new ArrayList();
            for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f7985h) {
                if (aVar.c()) {
                    if (aVar.d() != null) {
                        map.put(aVar.b(), aVar.d());
                    }
                    if (aVar.e() != null && !aVar.e().isEmpty()) {
                        arrayList.addAll(aVar.e());
                    }
                }
            }
            cVar.a(arrayList);
            cVar.a(map);
            synchronized (this) {
                this.f7983e = cVar;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private com.umeng.commonsdk.statistics.proto.c i() {
        Throwable th;
        FileInputStream fileInputStream;
        synchronized (f7981j) {
            if (!this.f7982d.exists()) {
                return null;
            }
            try {
                fileInputStream = new FileInputStream(this.f7982d);
                try {
                    try {
                        byte[] streamToByteArray = HelperUtils.readStreamToByteArray(fileInputStream);
                        com.umeng.commonsdk.statistics.proto.c cVar = new com.umeng.commonsdk.statistics.proto.c();
                        new bt().a(cVar, streamToByteArray);
                        HelperUtils.safeClose(fileInputStream);
                        return cVar;
                    } catch (Exception e7) {
                        e = e7;
                        e.printStackTrace();
                        HelperUtils.safeClose(fileInputStream);
                        return null;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    HelperUtils.safeClose(fileInputStream);
                    throw th;
                }
            } catch (Exception e8) {
                e = e8;
                fileInputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileInputStream = null;
                HelperUtils.safeClose(fileInputStream);
                throw th;
            }
        }
    }

    public synchronized void b() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.f >= this.f7984g) {
                boolean z4 = false;
                for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f7985h) {
                    if (aVar.c() && aVar.a()) {
                        if (!aVar.c()) {
                            this.f7986i.b(aVar.b());
                        }
                        z4 = true;
                    }
                }
                if (z4) {
                    h();
                    this.f7986i.a();
                    g();
                }
                this.f = jCurrentTimeMillis;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized com.umeng.commonsdk.statistics.proto.c c() {
        return this.f7983e;
    }

    public String d() {
        return null;
    }

    public synchronized void e() {
        try {
            if (f7979b == null) {
                return;
            }
            boolean z4 = false;
            for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f7985h) {
                if (aVar.c() && aVar.e() != null && !aVar.e().isEmpty()) {
                    aVar.a((List<com.umeng.commonsdk.statistics.proto.a>) null);
                    z4 = true;
                }
            }
            if (z4) {
                this.f7983e.b(false);
                g();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void f() {
        try {
            com.umeng.commonsdk.statistics.proto.c cVarI = i();
            if (cVarI == null) {
                return;
            }
            a(cVarI);
            ArrayList arrayList = new ArrayList(this.f7985h.size());
            synchronized (this) {
                try {
                    this.f7983e = cVarI;
                    for (com.umeng.commonsdk.statistics.idtracking.a aVar : this.f7985h) {
                        aVar.a(this.f7983e);
                        if (!aVar.c()) {
                            arrayList.add(aVar);
                        }
                    }
                    int size = arrayList.size();
                    int i3 = 0;
                    while (i3 < size) {
                        Object obj = arrayList.get(i3);
                        i3++;
                        this.f7985h.remove((com.umeng.commonsdk.statistics.idtracking.a) obj);
                    }
                    h();
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public synchronized void g() {
        com.umeng.commonsdk.statistics.proto.c cVar = this.f7983e;
        if (cVar != null) {
            b(cVar);
        }
    }

    public static synchronized e a(Context context) {
        try {
            if (f7979b == null) {
                e eVar = new e(context);
                f7979b = eVar;
                eVar.a(new f(context));
                f7979b.a(new b(context));
                f7979b.a(new j(context));
                f7979b.a(new d(context));
                f7979b.a(new g(context));
                f7979b.a(new i());
                if (FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
                    f7979b.a(new h(context));
                    if (DeviceConfig.isHonorDevice()) {
                        f7979b.a(new c(context));
                    }
                }
                f7979b.f();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7979b;
    }

    private void b(com.umeng.commonsdk.statistics.proto.c cVar) {
        byte[] bArrA;
        synchronized (f7981j) {
            if (cVar != null) {
                try {
                    synchronized (this) {
                        a(cVar);
                        bArrA = new bz().a(cVar);
                    }
                    if (bArrA != null) {
                        HelperUtils.writeFile(this.f7982d, bArrA);
                    }
                } catch (Exception e7) {
                    e7.printStackTrace();
                }
            }
        }
    }

    private boolean a(com.umeng.commonsdk.statistics.idtracking.a aVar) {
        if (this.f7986i.a(aVar.b())) {
            return this.f7985h.add(aVar);
        }
        if (!AnalyticsConstants.UM_DEBUG) {
            return false;
        }
        MLog.w("invalid domain: " + aVar.b());
        return false;
    }

    public void a(long j2) {
        this.f7984g = j2;
    }

    private void a(com.umeng.commonsdk.statistics.proto.c cVar) {
        Map<String, com.umeng.commonsdk.statistics.proto.b> map;
        if (cVar == null || (map = cVar.f8064a) == null) {
            return;
        }
        if (map.containsKey(BundleConstant.MAC_KEY) && !FieldManager.allow(com.umeng.commonsdk.utils.d.f8135h)) {
            cVar.f8064a.remove(BundleConstant.MAC_KEY);
        }
        if (cVar.f8064a.containsKey("imei") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f8134g)) {
            cVar.f8064a.remove("imei");
        }
        if (cVar.f8064a.containsKey("android_id") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f8136i)) {
            cVar.f8064a.remove("android_id");
        }
        if (cVar.f8064a.containsKey("serial") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f8137j)) {
            cVar.f8064a.remove("serial");
        }
        if (cVar.f8064a.containsKey("idfa") && !FieldManager.allow(com.umeng.commonsdk.utils.d.f8149w)) {
            cVar.f8064a.remove("idfa");
        }
        if (!cVar.f8064a.containsKey("oaid") || FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
            return;
        }
        cVar.f8064a.remove("oaid");
    }
}
