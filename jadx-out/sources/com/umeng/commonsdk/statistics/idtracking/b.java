package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes.dex */
public class b extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f7970a = "android_id";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f7971b;

    public b(Context context) {
        super(f7970a);
        this.f7971b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        return DeviceConfig.getAndroidId(this.f7971b);
    }
}
