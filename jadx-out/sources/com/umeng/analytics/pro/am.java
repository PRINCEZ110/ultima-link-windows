package com.umeng.analytics.pro;

import com.umeng.commonsdk.debug.UMRTLog;
import java.util.Calendar;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class am implements ac {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Set<Integer> f6982a;

    public am(Set<Integer> set) {
        this.f6982a = null;
        this.f6982a = new HashSet(set);
    }

    @Override // com.umeng.analytics.pro.ac
    public boolean a() {
        try {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(System.currentTimeMillis());
            int i3 = 7;
            int i6 = calendar.get(7) - 1;
            if (i6 != 0) {
                i3 = i6;
            }
            Set<Integer> set = this.f6982a;
            if (set != null && set.contains(Integer.valueOf(i3))) {
                return true;
            }
            String str = "";
            Iterator<Integer> it = this.f6982a.iterator();
            while (it.hasNext()) {
                str = str + it.next() + ",";
            }
            UMRTLog.i(UMRTLog.RTLOG_TAG, "WeekOn skipped. day of week: " + i3 + "; config: " + str);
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
