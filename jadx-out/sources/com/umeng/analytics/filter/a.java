package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

/* JADX INFO: loaded from: classes.dex */
public class a extends EventList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f6936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Object f6937b;

    public a(String str, String str2) {
        super(str, str2);
        this.f6937b = new Object();
    }

    @Override // com.umeng.analytics.filter.EventList
    public void eventListChange() {
        if (TextUtils.isEmpty(this.mEventList)) {
            return;
        }
        synchronized (this.f6937b) {
            this.f6936a = null;
            this.f6936a = new d(false, this.mEventList);
        }
    }

    @Override // com.umeng.analytics.filter.EventList
    public boolean matchHit(String str) {
        boolean zA;
        if (TextUtils.isEmpty(this.mEventList)) {
            return false;
        }
        synchronized (this.f6937b) {
            try {
                if (this.f6936a == null) {
                    this.f6936a = new d(false, this.mEventList);
                }
                zA = this.f6936a.a(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        return zA;
    }

    @Override // com.umeng.analytics.filter.EventList
    public void setMD5ClearFlag(boolean z4) {
        AnalyticsConfig.CLEAR_EKV_BL = z4;
    }
}
