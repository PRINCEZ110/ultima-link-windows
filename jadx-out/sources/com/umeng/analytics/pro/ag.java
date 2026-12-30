package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class ag implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Integer> f6971a;

    public ag(Set<Integer> set) {
        this.f6971a = null;
        this.f6971a = new HashSet(set);
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean a() {
        try {
            int i3 = Calendar.getInstance().get(11);
            Set<Integer> set = this.f6971a;
            if (set != null && set.contains(Integer.valueOf(i3))) {
                return true;
            }
            String str = "";
            Iterator<Integer> it = this.f6971a.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "HourOn skipped. hour of day: " + i3 + "; config: " + str);
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean b() {
        return !a();
    }

    @Override // com.umeng.analytics.pro.ac
    public long c() {
        return 0L;
    }
}
