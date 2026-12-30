package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes.dex */
public class f extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7989a = "imei";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f7990b;

    public f(Context context) {
        super(f7989a);
        this.f7990b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getImeiNew(this.f7990b);
    }
}
