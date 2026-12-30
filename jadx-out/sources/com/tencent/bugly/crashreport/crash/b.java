package com.tencent.bugly.crashreport.crash;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.os.Parcel;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.common.info.PlugInBean;
import com.tencent.bugly.crashreport.common.strategy.StrategyBean;
import com.tencent.bugly.proguard.an;
import com.tencent.bugly.proguard.ap;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.ar;
import com.tencent.bugly.proguard.as;
import com.tencent.bugly.proguard.n;
import com.tencent.bugly.proguard.o;
import com.tencent.bugly.proguard.q;
import com.tencent.bugly.proguard.s;
import com.tencent.bugly.proguard.t;
import com.tencent.bugly.proguard.w;
import com.umeng.analytics.pro.bg;
import com.yscoco.lib.util.LicenseUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f6516a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f6517b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o f6518c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private com.tencent.bugly.crashreport.common.strategy.a f6519d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private n f6520e;
    private BuglyStrategy.a f;

    public b(int i3, Context context, t tVar, o oVar, com.tencent.bugly.crashreport.common.strategy.a aVar, BuglyStrategy.a aVar2, n nVar) {
        f6516a = i3;
        this.f6517b = context;
        this.f6518c = oVar;
        this.f6519d = aVar;
        this.f = aVar2;
        this.f6520e = nVar;
    }

    private static List<a> a(List<a> list) {
        if (list == null || list.size() == 0) {
            return null;
        }
        long jC = com.tencent.bugly.proguard.a.c();
        ArrayList arrayList = new ArrayList();
        for (a aVar : list) {
            if (aVar.f6489d && aVar.f6487b < jC - 86400000) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private static ContentValues d(CrashDetailBean crashDetailBean) {
        if (crashDetailBean == null) {
            return null;
        }
        try {
            ContentValues contentValues = new ContentValues();
            long j2 = crashDetailBean.f6462a;
            if (j2 > 0) {
                contentValues.put(bg.f7146d, Long.valueOf(j2));
            }
            contentValues.put("_tm", Long.valueOf(crashDetailBean.f6477r));
            contentValues.put("_s1", crashDetailBean.f6480u);
            contentValues.put("_up", Integer.valueOf(crashDetailBean.f6465d ? 1 : 0));
            contentValues.put("_me", Integer.valueOf(crashDetailBean.f6470j ? 1 : 0));
            contentValues.put("_uc", Integer.valueOf(crashDetailBean.f6472l));
            Parcel parcelObtain = Parcel.obtain();
            crashDetailBean.writeToParcel(parcelObtain, 0);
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

    /* JADX WARN: Code duplicated, block: B:31:0x005b  */
    public final void b(CrashDetailBean crashDetailBean) {
        int i3;
        Map mapOnCrashHandleStart;
        String strSubstring;
        if (crashDetailBean == null) {
            return;
        }
        if (this.f == null && this.f6520e == null) {
            return;
        }
        try {
            w.a("[crash callback] start user's callback:onCrashHandleStart()", new Object[0]);
            switch (crashDetailBean.f6463b) {
                case 0:
                    i3 = 0;
                    break;
                case 1:
                    i3 = 2;
                    break;
                case 2:
                    i3 = 1;
                    break;
                case 3:
                    i3 = 4;
                    break;
                case 4:
                    i3 = 3;
                    break;
                case 5:
                    i3 = 5;
                    break;
                case 6:
                    i3 = 6;
                    break;
                case 7:
                    i3 = 7;
                    break;
                default:
                    return;
            }
            String str = crashDetailBean.f6473n;
            String str2 = crashDetailBean.f6476q;
            n nVar = this.f6520e;
            byte[] bArrOnCrashHandleStart2GetExtraDatas = null;
            if (nVar != null) {
                String strB = nVar.b();
                if (strB != null) {
                    HashMap map = new HashMap(1);
                    map.put("userData", strB);
                    mapOnCrashHandleStart = map;
                } else {
                    mapOnCrashHandleStart = null;
                }
            } else {
                BuglyStrategy.a aVar = this.f;
                if (aVar != null) {
                    mapOnCrashHandleStart = aVar.onCrashHandleStart(i3, str, crashDetailBean.f6474o, str2);
                } else {
                    mapOnCrashHandleStart = null;
                }
            }
            if (mapOnCrashHandleStart != null && mapOnCrashHandleStart.size() > 0) {
                crashDetailBean.N = new LinkedHashMap(mapOnCrashHandleStart.size());
                for (Map.Entry entry : mapOnCrashHandleStart.entrySet()) {
                    String str3 = (String) entry.getKey();
                    if (str3 != null && str3.trim().length() > 0) {
                        String strSubstring2 = (String) entry.getKey();
                        if (strSubstring2.length() > 100) {
                            strSubstring2 = strSubstring2.substring(0, 100);
                            w.d("setted key length is over limit %d substring to %s", 100, strSubstring2);
                        }
                        String str4 = (String) entry.getValue();
                        if (str4 == null || str4.trim().length() <= 0 || ((String) entry.getValue()).length() <= 30000) {
                            strSubstring = ((String) entry.getValue());
                        } else {
                            strSubstring = ((String) entry.getValue()).substring(((String) entry.getValue()).length() - 30000);
                            w.d("setted %s value length is over limit %d substring", strSubstring2, 30000);
                        }
                        crashDetailBean.N.put(strSubstring2, strSubstring);
                        w.a("add setted key %s value size:%d", strSubstring2, Integer.valueOf(strSubstring.length()));
                    }
                }
            }
            w.a("[crash callback] start user's callback:onCrashHandleStart2GetExtraDatas()", new Object[0]);
            n nVar2 = this.f6520e;
            if (nVar2 != null) {
                bArrOnCrashHandleStart2GetExtraDatas = nVar2.a();
            } else {
                BuglyStrategy.a aVar2 = this.f;
                if (aVar2 != null) {
                    bArrOnCrashHandleStart2GetExtraDatas = aVar2.onCrashHandleStart2GetExtraDatas(i3, crashDetailBean.f6473n, crashDetailBean.f6474o, crashDetailBean.f6476q);
                }
            }
            crashDetailBean.S = bArrOnCrashHandleStart2GetExtraDatas;
            if (bArrOnCrashHandleStart2GetExtraDatas != null) {
                if (bArrOnCrashHandleStart2GetExtraDatas.length > 30000) {
                    w.d("extra bytes size %d is over limit %d will drop over part", Integer.valueOf(bArrOnCrashHandleStart2GetExtraDatas.length), 30000);
                }
                w.a("add extra bytes %d ", Integer.valueOf(crashDetailBean.S.length));
            }
        } catch (Throwable th) {
            w.d("crash handle callback somthing wrong! %s", th.getClass().getName());
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public final void c(CrashDetailBean crashDetailBean) {
        ContentValues contentValuesD;
        if (crashDetailBean == null || (contentValuesD = d(crashDetailBean)) == null) {
            return;
        }
        long jA = o.a().a("t_cr", contentValuesD, (n) null, true);
        if (jA >= 0) {
            w.c("insert %s success!", "t_cr");
            crashDetailBean.f6462a = jA;
        }
    }

    private static void c(List<a> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (a aVar : list) {
            sb.append(" or _id = ");
            sb.append(aVar.f6486a);
        }
        String string = sb.toString();
        if (string.length() > 0) {
            string = string.substring(4);
        }
        String str = string;
        sb.setLength(0);
        try {
            w.c("deleted %s data %d", "t_cr", Integer.valueOf(o.a().a("t_cr", str, (String[]) null, (n) null, true)));
        } catch (Throwable th) {
            if (w.a(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    private CrashDetailBean a(List<a> list, CrashDetailBean crashDetailBean) {
        List<CrashDetailBean> listB;
        String[] strArrSplit;
        if (list == null || list.size() == 0) {
            return crashDetailBean;
        }
        ArrayList arrayList = new ArrayList(10);
        for (a aVar : list) {
            if (aVar.f6490e) {
                arrayList.add(aVar);
            }
        }
        CrashDetailBean crashDetailBean2 = null;
        if (arrayList.size() > 0 && (listB = b(arrayList)) != null && listB.size() > 0) {
            Collections.sort(listB);
            for (int i3 = 0; i3 < listB.size(); i3++) {
                CrashDetailBean crashDetailBean3 = listB.get(i3);
                if (i3 == 0) {
                    crashDetailBean2 = crashDetailBean3;
                } else {
                    String str = crashDetailBean3.f6478s;
                    if (str != null && (strArrSplit = str.split("\n")) != null) {
                        for (String str2 : strArrSplit) {
                            if (!crashDetailBean2.f6478s.contains(str2)) {
                                crashDetailBean2.f6479t++;
                                crashDetailBean2.f6478s += str2 + "\n";
                            }
                        }
                    }
                }
            }
        }
        if (crashDetailBean2 == null) {
            crashDetailBean.f6470j = true;
            crashDetailBean.f6479t = 0;
            crashDetailBean.f6478s = "";
            crashDetailBean2 = crashDetailBean;
        }
        for (a aVar2 : list) {
            if (!aVar2.f6490e && !aVar2.f6489d) {
                String str3 = crashDetailBean2.f6478s;
                StringBuilder sb = new StringBuilder();
                sb.append(aVar2.f6487b);
                if (!str3.contains(sb.toString())) {
                    crashDetailBean2.f6479t++;
                    crashDetailBean2.f6478s += aVar2.f6487b + "\n";
                }
            }
        }
        if (crashDetailBean2.f6477r != crashDetailBean.f6477r) {
            String str4 = crashDetailBean2.f6478s;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.f6477r);
            if (!str4.contains(sb2.toString())) {
                crashDetailBean2.f6479t++;
                crashDetailBean2.f6478s += crashDetailBean.f6477r + "\n";
            }
        }
        return crashDetailBean2;
    }

    private static void d(List<CrashDetailBean> list) {
        if (list != null) {
            try {
                if (list.size() == 0) {
                    return;
                }
                StringBuilder sb = new StringBuilder();
                for (CrashDetailBean crashDetailBean : list) {
                    sb.append(" or _id");
                    sb.append(" = ");
                    sb.append(crashDetailBean.f6462a);
                }
                String string = sb.toString();
                if (string.length() > 0) {
                    string = string.substring(4);
                }
                sb.setLength(0);
                w.c("deleted %s data %d", "t_cr", Integer.valueOf(o.a().a("t_cr", string, (String[]) null, (n) null, true)));
            } catch (Throwable th) {
                if (w.a(th)) {
                    return;
                }
                th.printStackTrace();
            }
        }
    }

    public final boolean a(CrashDetailBean crashDetailBean) {
        return a(crashDetailBean, -123456789);
    }

    public final boolean a(CrashDetailBean crashDetailBean, int i3) {
        ArrayList arrayList;
        int i6 = crashDetailBean.f6463b;
        n nVar = this.f6520e;
        if (nVar != null && !nVar.c()) {
            return true;
        }
        if (crashDetailBean.f6463b != 2) {
            q qVar = new q();
            qVar.f6796b = 1;
            qVar.f6797c = crashDetailBean.f6485z;
            qVar.f6798d = crashDetailBean.A;
            qVar.f6799e = crashDetailBean.f6477r;
            o.b(1);
            this.f6518c.a(qVar);
            w.b("[crash] a crash occur, handling...", new Object[0]);
        } else {
            w.b("[crash] a caught exception occur, handling...", new Object[0]);
        }
        List<a> listB = b();
        if (listB == null || listB.size() <= 0) {
            arrayList = null;
        } else {
            arrayList = new ArrayList(10);
            ArrayList arrayList2 = new ArrayList(10);
            arrayList.addAll(a(listB));
            listB.removeAll(arrayList);
            if (!com.tencent.bugly.b.f6351b && c.f6525c) {
                boolean z4 = false;
                for (a aVar : listB) {
                    if (crashDetailBean.f6480u.equals(aVar.f6488c)) {
                        if (aVar.f6490e) {
                            z4 = true;
                        }
                        arrayList2.add(aVar);
                    }
                }
                if (z4 || arrayList2.size() + 1 >= 5) {
                    w.a("same crash occur too much do merged!", new Object[0]);
                    CrashDetailBean crashDetailBeanA = a(arrayList2, crashDetailBean);
                    crashDetailBeanA.f6462a = -1L;
                    c(crashDetailBeanA);
                    arrayList.addAll(arrayList2);
                    c(arrayList);
                    w.b("[crash] save crash success. this device crash many times, won't upload crashes immediately", new Object[0]);
                    return true;
                }
            }
        }
        c(crashDetailBean);
        c(arrayList);
        w.b("[crash] save crash success", new Object[0]);
        return false;
    }

    private List<CrashDetailBean> b(List<a> list) {
        Throwable th;
        Cursor cursorA;
        if (list == null || list.size() == 0) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (a aVar : list) {
            sb.append(" or _id = ");
            sb.append(aVar.f6486a);
        }
        String string = sb.toString();
        if (string.length() > 0) {
            string = string.substring(4);
        }
        String str = string;
        sb.setLength(0);
        try {
            cursorA = o.a().a("t_cr", null, str, null, null, true);
            if (cursorA == null) {
                if (cursorA != null && !cursorA.isClosed()) {
                    cursorA.close();
                }
                return null;
            }
            try {
                ArrayList arrayList = new ArrayList();
                while (cursorA.moveToNext()) {
                    CrashDetailBean crashDetailBeanA = a(cursorA);
                    if (crashDetailBeanA != null) {
                        arrayList.add(crashDetailBeanA);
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
                String string2 = sb.toString();
                if (string2.length() > 0) {
                    w.d("deleted %s illegle data %d", "t_cr", Integer.valueOf(o.a().a("t_cr", string2.substring(4), (String[]) null, (n) null, true)));
                }
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
                return arrayList;
            } catch (Throwable th2) {
                th = th2;
                try {
                    if (!w.a(th)) {
                        th.printStackTrace();
                    }
                    return null;
                } finally {
                    if (cursorA != null && !cursorA.isClosed()) {
                        cursorA.close();
                    }
                }
            }
        } catch (Throwable th3) {
            th = th3;
            cursorA = null;
        }
    }

    private static a b(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            a aVar = new a();
            aVar.f6486a = cursor.getLong(cursor.getColumnIndex(bg.f7146d));
            aVar.f6487b = cursor.getLong(cursor.getColumnIndex("_tm"));
            aVar.f6488c = cursor.getString(cursor.getColumnIndex("_s1"));
            aVar.f6489d = cursor.getInt(cursor.getColumnIndex("_up")) == 1;
            aVar.f6490e = cursor.getInt(cursor.getColumnIndex("_me")) == 1;
            aVar.f = cursor.getInt(cursor.getColumnIndex("_uc"));
            return aVar;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    public final List<CrashDetailBean> a() {
        StrategyBean strategyBeanC = com.tencent.bugly.crashreport.common.strategy.a.a().c();
        if (strategyBeanC == null) {
            w.d("have not synced remote!", new Object[0]);
            return null;
        }
        if (!strategyBeanC.f6434d) {
            w.d("Crashreport remote closed, please check your APPID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            w.b("[init] WARNING! Crashreport closed by server, please check your APPID correct and Version available, then uninstall and reinstall your app.", new Object[0]);
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jC = com.tencent.bugly.proguard.a.c();
        List<a> listB = b();
        if (listB == null || listB.size() <= 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<a> it = listB.iterator();
        while (it.hasNext()) {
            a next = it.next();
            long j2 = next.f6487b;
            if (j2 < jC - c.f) {
                it.remove();
                arrayList.add(next);
            } else if (next.f6489d) {
                if (j2 >= jCurrentTimeMillis - 86400000) {
                    it.remove();
                } else if (!next.f6490e) {
                    it.remove();
                    arrayList.add(next);
                }
            } else if (next.f >= 3 && j2 < jCurrentTimeMillis - 86400000) {
                it.remove();
                arrayList.add(next);
            }
        }
        if (arrayList.size() > 0) {
            c(arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        List<CrashDetailBean> listB2 = b(listB);
        if (listB2 != null && listB2.size() > 0) {
            String str = com.tencent.bugly.crashreport.common.info.a.a().f6409i;
            Iterator<CrashDetailBean> it2 = listB2.iterator();
            while (it2.hasNext()) {
                CrashDetailBean next2 = it2.next();
                if (!str.equals(next2.f)) {
                    it2.remove();
                    arrayList2.add(next2);
                }
            }
        }
        if (arrayList2.size() > 0) {
            d(arrayList2);
        }
        return listB2;
    }

    private List<a> b() {
        ArrayList arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            Cursor cursorA = o.a().a("t_cr", new String[]{bg.f7146d, "_tm", "_s1", "_up", "_me", "_uc"}, null, null, null, true);
            if (cursorA == null) {
                if (cursorA != null && !cursorA.isClosed()) {
                    cursorA.close();
                }
                return null;
            }
            try {
                StringBuilder sb = new StringBuilder();
                while (cursorA.moveToNext()) {
                    a aVarB = b(cursorA);
                    if (aVarB != null) {
                        arrayList.add(aVarB);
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
                String string = sb.toString();
                if (string.length() > 0) {
                    w.d("deleted %s illegle data %d", "t_cr", Integer.valueOf(o.a().a("t_cr", string.substring(4), (String[]) null, (n) null, true)));
                }
                if (!cursorA.isClosed()) {
                    cursorA.close();
                }
            } catch (Throwable th) {
                th = th;
                cursor = cursorA;
                try {
                    if (!w.a(th)) {
                        th.printStackTrace();
                    }
                    return arrayList;
                } finally {
                    if (cursor != null && !cursor.isClosed()) {
                        cursor.close();
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void a(CrashDetailBean crashDetailBean, long j2, boolean z4) {
        w.a("try to upload right now", new Object[0]);
        ArrayList arrayList = new ArrayList();
        arrayList.add(crashDetailBean);
        if (crashDetailBean.f6463b == 7) {
            a(arrayList, 3000L, z4, true);
        } else {
            a(arrayList, 3000L, z4, false);
        }
    }

    public final void a(final List<CrashDetailBean> list, long j2, boolean z4, boolean z6) {
        ar arVar;
        if (!this.f6519d.c().f6434d) {
            w.d("remote report is disable!", new Object[0]);
            w.b("[crash] server closed bugly in this app. please check your appid if is correct, and re-install it", new Object[0]);
            return;
        }
        if (list == null || list.size() == 0) {
            return;
        }
        try {
            Context context = this.f6517b;
            com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a();
            if (context == null || list.size() == 0 || aVarA == null) {
                w.d("enEXPPkg args == null!", new Object[0]);
                arVar = null;
            } else {
                aVarA.s();
                arVar = new ar();
                arVar.f6680a = new ArrayList<>();
                Iterator<CrashDetailBean> it = list.iterator();
                while (it.hasNext()) {
                    arVar.f6680a.add(a(context, it.next(), aVarA));
                }
            }
            if (arVar == null) {
                w.d("create eupPkg fail!", new Object[0]);
                return;
            }
            byte[] bArrA = com.tencent.bugly.proguard.a.a(arVar);
            if (bArrA == null) {
                w.d("send encode fail!", new Object[0]);
                return;
            }
            as asVarA = com.tencent.bugly.proguard.a.a(this.f6517b, 630, bArrA);
            if (asVarA == null) {
                w.d("request package is null.", new Object[0]);
                return;
            }
            s sVar = new s() { // from class: com.tencent.bugly.crashreport.crash.b.1
                @Override // com.tencent.bugly.proguard.s
                public final void a(boolean z7) {
                    b.a(z7, (List<CrashDetailBean>) list);
                }
            };
            if (z4) {
                if (!z6) {
                    t.a().a(f6516a, asVarA, null, sVar, true, j2, false);
                } else {
                    t.a().a(f6516a, asVarA, null, sVar, true, j2, true);
                }
                w.a("wake up!", new Object[0]);
                return;
            }
            if (!z6) {
                t.a().a(f6516a, asVarA, (String) null, sVar, false);
            } else {
                t.a().a(f6516a, asVarA, (String) null, sVar, true);
            }
        } catch (Throwable th) {
            w.e("req cr error %s", th.toString());
            if (w.b(th)) {
                return;
            }
            th.printStackTrace();
        }
    }

    public static void a(boolean z4, List<CrashDetailBean> list) {
        if (list != null && list.size() > 0) {
            w.c("up finish update state %b", Boolean.valueOf(z4));
            for (CrashDetailBean crashDetailBean : list) {
                w.c("pre uid:%s uc:%d re:%b me:%b", crashDetailBean.f6464c, Integer.valueOf(crashDetailBean.f6472l), Boolean.valueOf(crashDetailBean.f6465d), Boolean.valueOf(crashDetailBean.f6470j));
                int i3 = crashDetailBean.f6472l + 1;
                crashDetailBean.f6472l = i3;
                crashDetailBean.f6465d = z4;
                w.c("set uid:%s uc:%d re:%b me:%b", crashDetailBean.f6464c, Integer.valueOf(i3), Boolean.valueOf(crashDetailBean.f6465d), Boolean.valueOf(crashDetailBean.f6470j));
            }
            Iterator<CrashDetailBean> it = list.iterator();
            while (it.hasNext()) {
                c.a().a(it.next());
            }
            w.c("update state size %d", Integer.valueOf(list.size()));
        }
        if (z4) {
            return;
        }
        w.b("[crash] upload fail.", new Object[0]);
    }

    private static CrashDetailBean a(Cursor cursor) {
        if (cursor == null) {
            return null;
        }
        try {
            byte[] blob = cursor.getBlob(cursor.getColumnIndex("_dt"));
            if (blob == null) {
                return null;
            }
            long j2 = cursor.getLong(cursor.getColumnIndex(bg.f7146d));
            CrashDetailBean crashDetailBean = (CrashDetailBean) com.tencent.bugly.proguard.a.a(blob, CrashDetailBean.CREATOR);
            if (crashDetailBean == null) {
                return crashDetailBean;
            }
            crashDetailBean.f6462a = j2;
            return crashDetailBean;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return null;
        }
    }

    private static aq a(Context context, CrashDetailBean crashDetailBean, com.tencent.bugly.crashreport.common.info.a aVar) {
        ap apVar;
        ap apVarA;
        ap apVarA2;
        if (context != null && crashDetailBean != null && aVar != null) {
            aq aqVar = new aq();
            int i3 = crashDetailBean.f6463b;
            switch (i3) {
                case 0:
                    aqVar.f6660a = crashDetailBean.f6470j ? "200" : "100";
                    break;
                case 1:
                    aqVar.f6660a = crashDetailBean.f6470j ? "201" : "101";
                    break;
                case 2:
                    aqVar.f6660a = crashDetailBean.f6470j ? "202" : "102";
                    break;
                case 3:
                    aqVar.f6660a = crashDetailBean.f6470j ? "203" : "103";
                    break;
                case 4:
                    aqVar.f6660a = crashDetailBean.f6470j ? "204" : "104";
                    break;
                case 5:
                    aqVar.f6660a = crashDetailBean.f6470j ? "207" : "107";
                    break;
                case 6:
                    aqVar.f6660a = crashDetailBean.f6470j ? "206" : "106";
                    break;
                case 7:
                    aqVar.f6660a = crashDetailBean.f6470j ? "208" : "108";
                    break;
                default:
                    w.e("crash type error! %d", Integer.valueOf(i3));
                    break;
            }
            aqVar.f6661b = crashDetailBean.f6477r;
            aqVar.f6662c = crashDetailBean.f6473n;
            aqVar.f6663d = crashDetailBean.f6474o;
            aqVar.f6664e = crashDetailBean.f6475p;
            aqVar.f6665g = crashDetailBean.f6476q;
            aqVar.f6666h = crashDetailBean.f6484y;
            aqVar.f6667i = crashDetailBean.f6464c;
            aqVar.f6668j = null;
            aqVar.f6670l = crashDetailBean.m;
            aqVar.m = crashDetailBean.f6466e;
            aqVar.f = crashDetailBean.A;
            aqVar.f6677t = com.tencent.bugly.crashreport.common.info.a.a().h();
            aqVar.f6671n = null;
            Map<String, PlugInBean> map = crashDetailBean.f6469i;
            if (map != null && map.size() > 0) {
                aqVar.f6672o = new ArrayList<>();
                for (Map.Entry<String, PlugInBean> entry : crashDetailBean.f6469i.entrySet()) {
                    an anVar = new an();
                    anVar.f6643a = entry.getValue().f6399a;
                    anVar.f6645c = entry.getValue().f6401c;
                    anVar.f6646d = entry.getValue().f6400b;
                    anVar.f6644b = aVar.q();
                    aqVar.f6672o.add(anVar);
                }
            }
            Map<String, PlugInBean> map2 = crashDetailBean.f6468h;
            if (map2 != null && map2.size() > 0) {
                aqVar.f6673p = new ArrayList<>();
                for (Map.Entry<String, PlugInBean> entry2 : crashDetailBean.f6468h.entrySet()) {
                    an anVar2 = new an();
                    anVar2.f6643a = entry2.getValue().f6399a;
                    anVar2.f6645c = entry2.getValue().f6401c;
                    anVar2.f6646d = entry2.getValue().f6400b;
                    aqVar.f6673p.add(anVar2);
                }
            }
            if (crashDetailBean.f6470j) {
                aqVar.f6669k = crashDetailBean.f6479t;
                String str = crashDetailBean.f6478s;
                if (str != null && str.length() > 0) {
                    if (aqVar.f6674q == null) {
                        aqVar.f6674q = new ArrayList<>();
                    }
                    try {
                        aqVar.f6674q.add(new ap((byte) 1, "alltimes.txt", crashDetailBean.f6478s.getBytes("utf-8")));
                    } catch (UnsupportedEncodingException e7) {
                        e7.printStackTrace();
                        aqVar.f6674q = null;
                    }
                }
                Integer numValueOf = Integer.valueOf(aqVar.f6669k);
                ArrayList<ap> arrayList = aqVar.f6674q;
                w.c("crashcount:%d sz:%d", numValueOf, Integer.valueOf(arrayList != null ? arrayList.size() : 0));
            }
            if (crashDetailBean.f6482w != null) {
                if (aqVar.f6674q == null) {
                    aqVar.f6674q = new ArrayList<>();
                }
                try {
                    aqVar.f6674q.add(new ap((byte) 1, "log.txt", crashDetailBean.f6482w.getBytes("utf-8")));
                } catch (UnsupportedEncodingException e8) {
                    e8.printStackTrace();
                    aqVar.f6674q = null;
                }
            }
            String str2 = crashDetailBean.T;
            if (str2 != null || str2.length() > 0) {
                if (aqVar.f6674q == null) {
                    aqVar.f6674q = new ArrayList<>();
                }
                try {
                    apVar = new ap((byte) 1, "crashInfos.txt", crashDetailBean.T.getBytes("utf-8"));
                } catch (UnsupportedEncodingException e9) {
                    e9.printStackTrace();
                    apVar = null;
                }
                if (apVar != null) {
                    w.c("attach crash infos", new Object[0]);
                    aqVar.f6674q.add(apVar);
                }
            }
            if (crashDetailBean.U != null) {
                if (aqVar.f6674q == null) {
                    aqVar.f6674q = new ArrayList<>();
                }
                ap apVarA3 = a("backupRecord.zip", context, crashDetailBean.U);
                if (apVarA3 != null) {
                    w.c("attach backup record", new Object[0]);
                    aqVar.f6674q.add(apVarA3);
                }
            }
            byte[] bArr = crashDetailBean.f6483x;
            if (bArr != null && bArr.length > 0) {
                ap apVar2 = new ap((byte) 2, "buglylog.zip", bArr);
                w.c("attach user log", new Object[0]);
                if (aqVar.f6674q == null) {
                    aqVar.f6674q = new ArrayList<>();
                }
                aqVar.f6674q.add(apVar2);
            }
            if (crashDetailBean.f6463b == 3) {
                if (aqVar.f6674q == null) {
                    aqVar.f6674q = new ArrayList<>();
                }
                Map<String, String> map3 = crashDetailBean.N;
                if (map3 != null && map3.containsKey("BUGLY_CR_01")) {
                    try {
                        aqVar.f6674q.add(new ap((byte) 1, "anrMessage.txt", crashDetailBean.N.get("BUGLY_CR_01").getBytes("utf-8")));
                        w.c("attach anr message", new Object[0]);
                    } catch (UnsupportedEncodingException e10) {
                        e10.printStackTrace();
                        aqVar.f6674q = null;
                    }
                    crashDetailBean.N.remove("BUGLY_CR_01");
                }
                String str3 = crashDetailBean.f6481v;
                if (str3 != null && (apVarA2 = a("trace.zip", context, str3)) != null) {
                    w.c("attach traces", new Object[0]);
                    aqVar.f6674q.add(apVarA2);
                }
            }
            if (crashDetailBean.f6463b == 1) {
                if (aqVar.f6674q == null) {
                    aqVar.f6674q = new ArrayList<>();
                }
                String str4 = crashDetailBean.f6481v;
                if (str4 != null && (apVarA = a("tomb.zip", context, str4)) != null) {
                    w.c("attach tombs", new Object[0]);
                    aqVar.f6674q.add(apVarA);
                }
            }
            byte[] bArr2 = crashDetailBean.S;
            if (bArr2 != null && bArr2.length > 0) {
                if (aqVar.f6674q == null) {
                    aqVar.f6674q = new ArrayList<>();
                }
                aqVar.f6674q.add(new ap((byte) 1, "userExtraByteData", crashDetailBean.S));
                w.c("attach extraData", new Object[0]);
            }
            HashMap map4 = new HashMap();
            aqVar.f6675r = map4;
            StringBuilder sb = new StringBuilder();
            sb.append(crashDetailBean.B);
            map4.put("A9", sb.toString());
            Map<String, String> map5 = aqVar.f6675r;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(crashDetailBean.C);
            map5.put("A11", sb2.toString());
            Map<String, String> map6 = aqVar.f6675r;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(crashDetailBean.D);
            map6.put("A10", sb3.toString());
            aqVar.f6675r.put("A23", crashDetailBean.f);
            aqVar.f6675r.put("A7", aVar.f6406e);
            aqVar.f6675r.put("A6", aVar.r());
            aqVar.f6675r.put("A5", aVar.q());
            aqVar.f6675r.put("A22", aVar.g());
            Map<String, String> map7 = aqVar.f6675r;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(crashDetailBean.F);
            map7.put("A2", sb4.toString());
            Map<String, String> map8 = aqVar.f6675r;
            StringBuilder sb5 = new StringBuilder();
            sb5.append(crashDetailBean.E);
            map8.put("A1", sb5.toString());
            aqVar.f6675r.put("A24", aVar.f6407g);
            Map<String, String> map9 = aqVar.f6675r;
            StringBuilder sb6 = new StringBuilder();
            sb6.append(crashDetailBean.G);
            map9.put("A17", sb6.toString());
            aqVar.f6675r.put("A3", aVar.j());
            aqVar.f6675r.put("A16", aVar.l());
            aqVar.f6675r.put("A25", aVar.m());
            aqVar.f6675r.put("A14", aVar.k());
            aqVar.f6675r.put("A15", aVar.v());
            Map<String, String> map10 = aqVar.f6675r;
            StringBuilder sb7 = new StringBuilder();
            sb7.append(aVar.w());
            map10.put("A13", sb7.toString());
            aqVar.f6675r.put("A34", crashDetailBean.f6485z);
            if (aVar.f6422w != null) {
                aqVar.f6675r.put("productIdentify", aVar.f6422w);
            }
            try {
                aqVar.f6675r.put("A26", URLEncoder.encode(crashDetailBean.H, "utf-8"));
            } catch (UnsupportedEncodingException e11) {
                e11.printStackTrace();
            }
            if (crashDetailBean.f6463b == 1) {
                aqVar.f6675r.put("A27", crashDetailBean.J);
                aqVar.f6675r.put("A28", crashDetailBean.I);
                Map<String, String> map11 = aqVar.f6675r;
                StringBuilder sb8 = new StringBuilder();
                sb8.append(crashDetailBean.f6471k);
                map11.put("A29", sb8.toString());
            }
            aqVar.f6675r.put("A30", crashDetailBean.K);
            Map<String, String> map12 = aqVar.f6675r;
            StringBuilder sb9 = new StringBuilder();
            sb9.append(crashDetailBean.L);
            map12.put("A18", sb9.toString());
            Map<String, String> map13 = aqVar.f6675r;
            StringBuilder sb10 = new StringBuilder();
            sb10.append(!crashDetailBean.M);
            map13.put("A36", sb10.toString());
            Map<String, String> map14 = aqVar.f6675r;
            StringBuilder sb11 = new StringBuilder();
            sb11.append(aVar.f6415p);
            map14.put("F02", sb11.toString());
            Map<String, String> map15 = aqVar.f6675r;
            StringBuilder sb12 = new StringBuilder();
            sb12.append(aVar.f6416q);
            map15.put("F03", sb12.toString());
            aqVar.f6675r.put("F04", aVar.d());
            Map<String, String> map16 = aqVar.f6675r;
            StringBuilder sb13 = new StringBuilder();
            sb13.append(aVar.f6417r);
            map16.put("F05", sb13.toString());
            aqVar.f6675r.put("F06", aVar.f6414o);
            aqVar.f6675r.put("F08", aVar.f6420u);
            aqVar.f6675r.put("F09", aVar.f6421v);
            Map<String, String> map17 = aqVar.f6675r;
            StringBuilder sb14 = new StringBuilder();
            sb14.append(aVar.f6418s);
            map17.put("F10", sb14.toString());
            if (crashDetailBean.O >= 0) {
                Map<String, String> map18 = aqVar.f6675r;
                StringBuilder sb15 = new StringBuilder();
                sb15.append(crashDetailBean.O);
                map18.put("C01", sb15.toString());
            }
            if (crashDetailBean.P >= 0) {
                Map<String, String> map19 = aqVar.f6675r;
                StringBuilder sb16 = new StringBuilder();
                sb16.append(crashDetailBean.P);
                map19.put("C02", sb16.toString());
            }
            Map<String, String> map20 = crashDetailBean.Q;
            if (map20 != null && map20.size() > 0) {
                for (Map.Entry<String, String> entry3 : crashDetailBean.Q.entrySet()) {
                    aqVar.f6675r.put("C03_" + entry3.getKey(), entry3.getValue());
                }
            }
            Map<String, String> map21 = crashDetailBean.R;
            if (map21 != null && map21.size() > 0) {
                for (Map.Entry<String, String> entry4 : crashDetailBean.R.entrySet()) {
                    aqVar.f6675r.put("C04_" + entry4.getKey(), entry4.getValue());
                }
            }
            aqVar.f6676s = null;
            Map<String, String> map22 = crashDetailBean.N;
            if (map22 != null && map22.size() > 0) {
                Map<String, String> map23 = crashDetailBean.N;
                aqVar.f6676s = map23;
                w.a("setted message size %d", Integer.valueOf(map23.size()));
            }
            w.c("%s rid:%s sess:%s ls:%ds isR:%b isF:%b isM:%b isN:%b mc:%d ,%s ,isUp:%b ,vm:%d", crashDetailBean.f6473n, crashDetailBean.f6464c, aVar.d(), Long.valueOf((crashDetailBean.f6477r - crashDetailBean.L) / 1000), Boolean.valueOf(crashDetailBean.f6471k), Boolean.valueOf(crashDetailBean.M), Boolean.valueOf(crashDetailBean.f6470j), Boolean.valueOf(crashDetailBean.f6463b == 1), Integer.valueOf(crashDetailBean.f6479t), crashDetailBean.f6478s, Boolean.valueOf(crashDetailBean.f6465d), Integer.valueOf(aqVar.f6675r.size()));
            return aqVar;
        }
        w.d("enExp args == null", new Object[0]);
        return null;
    }

    private static ap a(String str, Context context, String str2) {
        FileInputStream fileInputStream;
        if (str2 != null && context != null) {
            w.c("zip %s", str2);
            File file = new File(str2);
            File file2 = new File(context.getCacheDir(), str);
            if (!com.tencent.bugly.proguard.a.a(file, file2, BluetoothConstant.FAST_BOND_LIMIT_TIME)) {
                w.d("zip fail!", new Object[0]);
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                fileInputStream = new FileInputStream(file2);
                try {
                    byte[] bArr = new byte[LicenseUtil.VALIDATE_LINE];
                    while (true) {
                        int i3 = fileInputStream.read(bArr);
                        if (i3 <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr, 0, i3);
                        byteArrayOutputStream.flush();
                    }
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    w.c("read bytes :%d", Integer.valueOf(byteArray.length));
                    ap apVar = new ap((byte) 2, file2.getName(), byteArray);
                    try {
                        fileInputStream.close();
                    } catch (IOException e7) {
                        if (!w.a(e7)) {
                            e7.printStackTrace();
                        }
                    }
                    if (file2.exists()) {
                        w.c("del tmp", new Object[0]);
                        file2.delete();
                    }
                    return apVar;
                } catch (Throwable th) {
                    th = th;
                    try {
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e8) {
                                if (!w.a(e8)) {
                                    e8.printStackTrace();
                                }
                            }
                        }
                        if (file2.exists()) {
                            w.c("del tmp", new Object[0]);
                        }
                        return null;
                    } finally {
                        if (fileInputStream != null) {
                            try {
                                fileInputStream.close();
                            } catch (IOException e9) {
                                if (!w.a(e9)) {
                                    e9.printStackTrace();
                                }
                            }
                        }
                        if (file2.exists()) {
                            w.c("del tmp", new Object[0]);
                            file2.delete();
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = null;
            }
        } else {
            w.d("rqdp{  createZipAttachment sourcePath == null || context == null ,pls check}", new Object[0]);
            return null;
        }
    }

    public static void a(String str, String str2, String str3, Thread thread, String str4, CrashDetailBean crashDetailBean) {
        String str5;
        com.tencent.bugly.crashreport.common.info.a aVarA = com.tencent.bugly.crashreport.common.info.a.a();
        if (aVarA == null) {
            return;
        }
        w.e("#++++++++++Record By Bugly++++++++++#", new Object[0]);
        w.e("# You can use Bugly(http:\\\\bugly.qq.com) to get more Crash Detail!", new Object[0]);
        w.e("# PKG NAME: %s", aVarA.f6404c);
        w.e("# APP VER: %s", aVarA.f6409i);
        w.e("# LAUNCH TIME: %s", com.tencent.bugly.proguard.a.a(new Date(com.tencent.bugly.crashreport.common.info.a.a().f6402a)));
        w.e("# CRASH TYPE: %s", str);
        w.e("# CRASH TIME: %s", str2);
        w.e("# CRASH PROCESS: %s", str3);
        if (thread != null) {
            w.e("# CRASH THREAD: %s", thread.getName());
        }
        if (crashDetailBean != null) {
            w.e("# REPORT ID: %s", crashDetailBean.f6464c);
            w.e("# CRASH DEVICE: %s %s", aVarA.f, aVarA.w().booleanValue() ? "ROOTED" : "UNROOT");
            w.e("# RUNTIME AVAIL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.B), Long.valueOf(crashDetailBean.C), Long.valueOf(crashDetailBean.D));
            w.e("# RUNTIME TOTAL RAM:%d ROM:%d SD:%d", Long.valueOf(crashDetailBean.E), Long.valueOf(crashDetailBean.F), Long.valueOf(crashDetailBean.G));
            String str6 = crashDetailBean.J;
            if (str6 != null && str6.trim().length() > 0) {
                w.e("# EXCEPTION FIRED BY %s %s", crashDetailBean.J, crashDetailBean.I);
            } else if (crashDetailBean.f6463b == 3) {
                if (crashDetailBean.N == null) {
                    str5 = "null";
                } else {
                    str5 = crashDetailBean.N.get("BUGLY_CR_01");
                }
                w.e("# EXCEPTION ANR MESSAGE:\n %s", str5);
            }
        }
        if (str4 != null && str4.trim().length() > 0) {
            w.e("# CRASH STACK: ", new Object[0]);
            w.e(str4, new Object[0]);
        }
        w.e("#++++++++++++++++++++++++++++++++++++++++++#", new Object[0]);
    }
}
