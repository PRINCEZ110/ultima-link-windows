package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: loaded from: classes.dex */
public class b extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f6938a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f6939b;

    public b(String str, String str2) {
        super(str, str2);
        this.f6939b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f6939b) {
            this.f6938a = null;
            this.f6938a = new d(true, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return true;
        }
        synchronized (this.f6939b) {
            try {
                if (this.f6938a == null) {
                    this.f6938a = new d(true, this.mEventList);
                }
                zA = this.f6938a.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zA;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z4) {
        AnalyticsConfig.CLEAR_EKV_WL = z4;
    }
}
