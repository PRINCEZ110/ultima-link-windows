package com.tencent.bugly.crashreport.biz;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.as;
import com.tencent.bugly.proguard.ax;
import com.tencent.bugly.proguard.n;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.s;
import com.tencent.bugly.proguard.t;
import com.tencent.bugly.proguard.v;
import com.tencent.bugly.proguard.w;
import com.umeng.analytics.pro.bg;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f6374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6375b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f6376c;

    /* JADX INFO: renamed from: com.tencent.bugly.crashreport.biz.a$a, reason: collision with other inner class name */
    public class RunnableC0001a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f6379a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UserInfoBean f6380b;

        public RunnableC0001a(UserInfoBean userInfoBean, boolean z4) {
            this.f6380b = userInfoBean;
            this.f6379a = z4;
        }

        @Override // java.lang.Runnable
        public final void run() {
            com.tencent.bugly.crashreport.common.info.a aVarA;
            try {
                UserInfoBean userInfoBean = this.f6380b;
                if (userInfoBean != null) {
                    if (userInfoBean != null && (aVarA = com.tencent.bugly.crashreport.common.info.a.a()) != null) {
                        userInfoBean.f6365j = aVarA.d();
                    }
                    w.c("record userinfo", new Object[0]);
                    a.a(a.this, this.f6380b);
                }
                if (this.f6379a) {
                    a.this.b();
                }
            } catch (Throwable th) {
                if (w.a(th)) {
                    return;
                }
                th.printStackTrace();
            }
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis < a.this.f6375b) {
                v.a().a(a.this.new b(), (a.this.f6375b - jCurrentTimeMillis) + 5000);
                return;
            }
            a.b(a.this);
            a.this.a(3, false, 0L);
            a.this.a();
        }
    }

    public class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private long f6383a;

        public c(long j2) {
            this.f6383a = j2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a.this.b();
            a aVar = a.this;
            long j2 = this.f6383a;
            v.a().a(aVar.new c(j2), j2);
        }
    }

    public a(Context context) {
        this.f6374a = context;
    }

    public static /* synthetic */ int b(a aVar) {
        int i3 = aVar.f6376c;
        aVar.f6376c = i3 + 1;
        return i3;
    }

    public static /* synthetic */ void a(a aVar, UserInfoBean userInfoBean) {
        if (userInfoBean != null) {
            long jA = o.a().a("t_ui", a(userInfoBean), (n) null, true);
            if (jA >= 0) {
                w.c("insert %s success! %d", "t_ui", Long.valueOf(jA));
                userInfoBean.f6357a = jA;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00c9 A[Catch: all -> 0x0054, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0001, B:5:0x0016, B:8:0x001f, B:10:0x0026, B:11:0x0029, B:13:0x002f, B:15:0x0043, B:18:0x0057, B:22:0x005f, B:23:0x0069, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:30:0x008f, B:31:0x0092, B:33:0x00a0, B:37:0x00a7, B:40:0x00ae, B:43:0x00c3, B:45:0x00c9, B:47:0x00ce, B:50:0x00d5, B:54:0x00ec, B:56:0x00f2, B:59:0x00fb, B:61:0x0101, B:64:0x010a, B:66:0x0114, B:69:0x011d, B:41:0x00bd), top: B:76:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:53:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f2 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0001, B:5:0x0016, B:8:0x001f, B:10:0x0026, B:11:0x0029, B:13:0x002f, B:15:0x0043, B:18:0x0057, B:22:0x005f, B:23:0x0069, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:30:0x008f, B:31:0x0092, B:33:0x00a0, B:37:0x00a7, B:40:0x00ae, B:43:0x00c3, B:45:0x00c9, B:47:0x00ce, B:50:0x00d5, B:54:0x00ec, B:56:0x00f2, B:59:0x00fb, B:61:0x0101, B:64:0x010a, B:66:0x0114, B:69:0x011d, B:41:0x00bd), top: B:76:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x00fb A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0001, B:5:0x0016, B:8:0x001f, B:10:0x0026, B:11:0x0029, B:13:0x002f, B:15:0x0043, B:18:0x0057, B:22:0x005f, B:23:0x0069, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:30:0x008f, B:31:0x0092, B:33:0x00a0, B:37:0x00a7, B:40:0x00ae, B:43:0x00c3, B:45:0x00c9, B:47:0x00ce, B:50:0x00d5, B:54:0x00ec, B:56:0x00f2, B:59:0x00fb, B:61:0x0101, B:64:0x010a, B:66:0x0114, B:69:0x011d, B:41:0x00bd), top: B:76:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:61:0x0101 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0001, B:5:0x0016, B:8:0x001f, B:10:0x0026, B:11:0x0029, B:13:0x002f, B:15:0x0043, B:18:0x0057, B:22:0x005f, B:23:0x0069, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:30:0x008f, B:31:0x0092, B:33:0x00a0, B:37:0x00a7, B:40:0x00ae, B:43:0x00c3, B:45:0x00c9, B:47:0x00ce, B:50:0x00d5, B:54:0x00ec, B:56:0x00f2, B:59:0x00fb, B:61:0x0101, B:64:0x010a, B:66:0x0114, B:69:0x011d, B:41:0x00bd), top: B:76:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x010a A[Catch: all -> 0x0054, TRY_ENTER, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0001, B:5:0x0016, B:8:0x001f, B:10:0x0026, B:11:0x0029, B:13:0x002f, B:15:0x0043, B:18:0x0057, B:22:0x005f, B:23:0x0069, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:30:0x008f, B:31:0x0092, B:33:0x00a0, B:37:0x00a7, B:40:0x00ae, B:43:0x00c3, B:45:0x00c9, B:47:0x00ce, B:50:0x00d5, B:54:0x00ec, B:56:0x00f2, B:59:0x00fb, B:61:0x0101, B:64:0x010a, B:66:0x0114, B:69:0x011d, B:41:0x00bd), top: B:76:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x0114 A[Catch: all -> 0x0054, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0001, B:5:0x0016, B:8:0x001f, B:10:0x0026, B:11:0x0029, B:13:0x002f, B:15:0x0043, B:18:0x0057, B:22:0x005f, B:23:0x0069, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:30:0x008f, B:31:0x0092, B:33:0x00a0, B:37:0x00a7, B:40:0x00ae, B:43:0x00c3, B:45:0x00c9, B:47:0x00ce, B:50:0x00d5, B:54:0x00ec, B:56:0x00f2, B:59:0x00fb, B:61:0x0101, B:64:0x010a, B:66:0x0114, B:69:0x011d, B:41:0x00bd), top: B:76:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x011d A[Catch: all -> 0x0054, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0054, blocks: (B:3:0x0001, B:5:0x0016, B:8:0x001f, B:10:0x0026, B:11:0x0029, B:13:0x002f, B:15:0x0043, B:18:0x0057, B:22:0x005f, B:23:0x0069, B:24:0x006e, B:26:0x0074, B:28:0x0082, B:30:0x008f, B:31:0x0092, B:33:0x00a0, B:37:0x00a7, B:40:0x00ae, B:43:0x00c3, B:45:0x00c9, B:47:0x00ce, B:50:0x00d5, B:54:0x00ec, B:56:0x00f2, B:59:0x00fb, B:61:0x0101, B:64:0x010a, B:66:0x0114, B:69:0x011d, B:41:0x00bd), top: B:76:0x0001 }] */
    public final synchronized void b() {
        boolean z4;
        ax axVarA;
        byte[] bArrA;
        as asVarA;
        int i3;
        try {
            String str = com.tencent.bugly.crashreport.common.info.a.a(this.f6374a).f6405d;
            ArrayList arrayList = new ArrayList();
            final List<UserInfoBean> listA = a(str);
            int i6 = 1;
            if (listA != null) {
                int size = listA.size() - 10;
                if (size > 0) {
                    int i7 = 0;
                    while (i7 < listA.size() - 1) {
                        int i8 = i7 + 1;
                        for (int i9 = i8; i9 < listA.size(); i9++) {
                            if (listA.get(i7).f6361e > listA.get(i9).f6361e) {
                                UserInfoBean userInfoBean = listA.get(i7);
                                listA.set(i7, listA.get(i9));
                                listA.set(i9, userInfoBean);
                            }
                        }
                        i7 = i8;
                    }
                    for (int i10 = 0; i10 < size; i10++) {
                        arrayList.add(listA.get(i10));
                    }
                }
                Iterator<UserInfoBean> it = listA.iterator();
                int i11 = 0;
                while (it.hasNext()) {
                    UserInfoBean next = it.next();
                    if (next.f != -1) {
                        it.remove();
                        if (next.f6361e < com.tencent.bugly.proguard.a.c()) {
                            arrayList.add(next);
                        }
                    }
                    if (next.f6361e > System.currentTimeMillis() - 600000 && ((i3 = next.f6358b) == 1 || i3 == 4)) {
                        i11++;
                    }
                }
                if (i11 > 15) {
                    w.d("[userinfo] userinfo too many times in 10 min: %d", Integer.valueOf(i11));
                    z4 = false;
                }
                if (arrayList.size() > 0) {
                    a(arrayList);
                }
                if (z4 && listA.size() != 0) {
                    w.c("[userinfo] do userinfo, size: %d", Integer.valueOf(listA.size()));
                    if (this.f6376c == 1) {
                        i6 = 2;
                    }
                    axVarA = com.tencent.bugly.proguard.a.a(listA, i6);
                    if (axVarA == null) {
                        w.d("[biz] create uPkg fail!", new Object[0]);
                        return;
                    }
                    bArrA = com.tencent.bugly.proguard.a.a(axVarA);
                    if (bArrA == null) {
                        w.d("[biz] send encode fail!", new Object[0]);
                        return;
                    }
                    asVarA = com.tencent.bugly.proguard.a.a(this.f6374a, 640, bArrA);
                    if (asVarA == null) {
                        w.d("request package is null.", new Object[0]);
                    } else {
                        t.a().a(1001, asVarA, (String) null, new s() { // from class: com.tencent.bugly.crashreport.biz.a.1
                            @Override // com.tencent.bugly.proguard.s
                            public final void a(boolean z6) {
                                if (z6) {
                                    w.c("up success do final", new Object[0]);
                                    long jCurrentTimeMillis = System.currentTimeMillis();
                                    for (UserInfoBean userInfoBean2 : listA) {
                                        userInfoBean2.f = jCurrentTimeMillis;
                                        a.a(a.this, userInfoBean2);
                                    }
                                }
                            }
                        }, false);
                    }
                }
            }
            listA = new ArrayList<>();
            z4 = true;
            if (arrayList.size() > 0) {
                a(arrayList);
            }
            if (z4) {
                w.c("[userinfo] do userinfo, size: %d", Integer.valueOf(listA.size()));
                if (this.f6376c == 1) {
                    i6 = 2;
                }
                axVarA = com.tencent.bugly.proguard.a.a(listA, i6);
                if (axVarA == null) {
                    w.d("[biz] create uPkg fail!", new Object[0]);
                    return;
                }
                bArrA = com.tencent.bugly.proguard.a.a(axVarA);
                if (bArrA == null) {
                    w.d("[biz] send encode fail!", new Object[0]);
                    return;
                }
                asVarA = com.tencent.bugly.proguard.a.a(this.f6374a, 640, bArrA);
                if (asVarA == null) {
                    w.d("request package is null.", new Object[0]);
                } else {
                    t.a().a(1001, asVarA, (String) null, new s() { // from class: com.tencent.bugly.crashreport.biz.a.1
                        @Override // com.tencent.bugly.proguard.s
                        public final void a(boolean z6) {
                            if (z6) {
                                w.c("up success do final", new Object[0]);
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                for (UserInfoBean userInfoBean2 : listA) {
                                    userInfoBean2.f = jCurrentTimeMillis;
                                    a.a(a.this, userInfoBean2);
                                }
                            }
                        }
                    }, false);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void a(int i3, boolean z4, long j2) {
        StrategyBean strategyBeanC = com.tencent.bugly.crashreport.common.strategy.a.a().c();
        if (strategyBeanC != null && !strategyBeanC.f6435e && i3 != 1 && i3 != 3) {
            w.e("UserInfo is disable", new Object[0]);
            return;
        }
        if (i3 == 1) {
            this.f6376c++;
        }
        Context context = this.f6374a;
        int i6 = i3 == 1 ? 1 : 0;
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a(context);
        UserInfoBean userInfoBean = new UserInfoBean();
        userInfoBean.f6358b = i3;
        userInfoBean.f6359c = aVarA.f6405d;
        userInfoBean.f6360d = aVarA.f();
        userInfoBean.f6361e = System.currentTimeMillis();
        userInfoBean.f = -1L;
        userInfoBean.f6368n = aVarA.f6409i;
        userInfoBean.f6369o = i6;
        userInfoBean.f6367l = aVarA.f6413n;
        userInfoBean.m = aVarA.f6414o;
        userInfoBean.f6362g = aVarA.f6415p;
        userInfoBean.f6363h = aVarA.f6416q;
        userInfoBean.f6364i = aVarA.f6417r;
        userInfoBean.f6366k = aVarA.f6418s;
        userInfoBean.f6372r = aVarA.y();
        userInfoBean.f6373s = aVarA.C();
        userInfoBean.f6370p = aVarA.D();
        userInfoBean.f6371q = aVarA.E();
        v.a().a(new RunnableC0001a(userInfoBean, z4), 0L);
    }

    public final void a() {
        this.f6375b = com.tencent.bugly.proguard.a.c() + 86400000;
        v.a().a(new b(), (this.f6375b - System.currentTimeMillis()) + 5000);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0038  */
    /* JADX WARN: Code duplicated, block: B:20:0x0054 A[Catch: all -> 0x005e, TryCatch #3 {all -> 0x005e, blocks: (B:17:0x0044, B:18:0x004e, B:20:0x0054, B:22:0x005a, B:28:0x007a, B:29:0x0083, B:31:0x008d, B:26:0x0062), top: B:58:0x0044, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x008d A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #3 {all -> 0x005e, blocks: (B:17:0x0044, B:18:0x004e, B:20:0x0054, B:22:0x005a, B:28:0x007a, B:29:0x0083, B:31:0x008d, B:26:0x0062), top: B:58:0x0044, inners: #2 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:56:0x0062 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0044 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x005a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:9:0x0027  */
    public final List<UserInfoBean> a(String str) {
        String str2;
        Throwable th;
        Cursor cursor;
        Cursor cursorA;
        StringBuilder sb;
        ArrayList arrayList;
        String string;
        UserInfoBean userInfoBeanA;
        if (str != null) {
            try {
                if (str.trim().length() > 0) {
                    str2 = "_pc = '" + str + "'";
                } else {
                    str2 = null;
                }
                cursorA = o.a().a("t_ui", null, str2, null, null, true);
                if (cursorA == null) {
                    if (cursorA != null && !cursorA.isClosed()) {
                        cursorA.close();
                    }
                    return null;
                }
                try {
                    sb = new StringBuilder();
                    arrayList = new ArrayList();
                    while (cursorA.moveToNext()) {
                        userInfoBeanA = a(cursorA);
                        if (userInfoBeanA != null) {
                            arrayList.add(userInfoBeanA);
                        } else {
                            try {
                                long j2 = cursorA.getLong(cursorA.getColumnIndex(bg.f7146d));
                                sb.append(" or _id");
                                sb.append(" = ");
                                sb.append(j2);
                            } catch (Throwable unused) {
                                w.d("unknown id!", new Object[0]);
                            }
                        }
                    }
                    string = sb.toString();
                    if (string.length() > 0) {
                        w.d("[session] deleted %s error data %d", "t_ui", Integer.valueOf(o.a().a("t_ui", string.substring(4), (String[]) null, (n) null, true)));
                    }
                    if (!cursorA.isClosed()) {
                        cursorA.close();
                    }
                    return arrayList;
                } catch (Throwable th2) {
                    cursor = cursorA;
                    th = th2;
                }
            } catch (Throwable th3) {
                th = th3;
                cursor = null;
            }
        } else {
            str2 = null;
            cursorA = o.a().a("t_ui", null, str2, null, null, true);
            if (cursorA == null) {
                if (cursorA != null) {
                    cursorA.close();
                }
                return null;
            }
            sb = new StringBuilder();
            arrayList = new ArrayList();
            while (cursorA.moveToNext()) {
                userInfoBeanA = a(cursorA);
                if (userInfoBeanA != null) {
                    arrayList.add(userInfoBeanA);
                } else {
                    long j5 = cursorA.getLong(cursorA.getColumnIndex(bg.f7146d));
                    sb.append(" or _id");
                    sb.append(" = ");
                    sb.append(j5);
                }
            }
            string = sb.toString();
            if (string.length() > 0) {
                w.d("[session] deleted %s error data %d", "t_ui", Integer.valueOf(o.a().a("t_ui", string.substring(4), (String[]) null, (n) null, true)));
            }
            if (!cursorA.isClosed()) {
                cursorA.close();
            }
            return arrayList;
        }
        try {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        } finally {
            if (cursor != null && !cursor.isClosed()) {
                cursor.close();
            }
        }
    }

    private static void a(List<UserInfoBean> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (UserInfoBean userInfoBean : list) {
            sb.append(" or _id = ");
            sb.append(userInfoBean.f6357a);
        }
        String string = sb.toString();
        if (string.length() > 0) {
            string = string.substring(4);
        }
        String str = string;
        sb.setLength(0);
        try {
            w.c("deleted %s data %d", "t_ui", Integer.valueOf(o.a().a("t_ui", str, (String[]) null, (n) null, true)));
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private static ContentValues a(UserInfoBean userInfoBean) {
        if (userInfoBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j2 = userInfoBean.f6357a;
            if (j2 > 0) {
                contentValues.put(bg.f7146d, Long.valueOf(j2));
            }
            contentValues.put("_tm", Long.valueOf(userInfoBean.f6361e));
            contentValues.put("_ut", Long.valueOf(userInfoBean.f));
            contentValues.put(bg.f7147e, Integer.valueOf(userInfoBean.f6358b));
            contentValues.put("_pc", userInfoBean.f6359c);
            Parcel parcelObtain = Parcel.obtain();
            userInfoBean.writeToParcel(parcelObtain, 0);
            byte[] bArrMarshall = parcelObtain.marshall();
            parcelObtain.recycle();
            contentValues.put("_dt", bArrMarshall);
            return contentValues;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static UserInfoBean a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j2 = cursor.getLong(cursor.getColumnIndex(bg.f7146d));
            UserInfoBean userInfoBean = (UserInfoBean) com.tencent.bugly.proguard.a.a(blob, UserInfoBean.CREATOR);
            if (userInfoBean == null) {
                return userInfoBean;
            }
            userInfoBean.f6357a = j2;
            return userInfoBean;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }
}
