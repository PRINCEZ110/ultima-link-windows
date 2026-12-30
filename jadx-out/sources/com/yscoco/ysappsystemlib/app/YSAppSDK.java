package com.yscoco.ysappsystemlib.app;

import a0.u;
import a2.b;
import a2.c;
import android.app.Application;
import com.blankj.utilcode.util.e;
import com.blankj.utilcode.util.l;
import com.blankj.utilcode.util.s;
import com.yscoco.kanha.constant.BundleConstant;
import java.util.ArrayList;
import okhttp3.m;
import y4.f;

/* JADX INFO: loaded from: classes.dex */
public class YSAppSDK {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static YSAppSDK f8248a;

    public static YSAppSDK getInstance() {
        if (f8248a == null) {
            f8248a = new YSAppSDK();
        }
        return f8248a;
    }

    public void appDevice(String str, String str2, String str3, String str4) {
        e.a("pid=" + str + "\nmac=" + str2 + "\nmodel=" + str3 + "\nproductName=" + str4);
        if (l.a("ysapp").f3192a.getBoolean("appDeviceMac" + str2.replaceAll(":", ""), false)) {
            return;
        }
        if (c.f66c == null) {
            c.f66c = new c(1);
        }
        c cVar = c.f66c;
        u uVar = new u(24);
        uVar.o("pid", str);
        uVar.o(BundleConstant.MAC_KEY, str2);
        uVar.o("model", str3);
        uVar.o("productName", str4);
        cVar.m("home/index/c", new m((ArrayList) uVar.f38b, (ArrayList) uVar.f39c), new b(2, str2));
    }

    public void appKeyValue(String str, String str2) {
        if (c.f66c == null) {
            c.f66c = new c(1);
        }
        c cVar = c.f66c;
        u uVar = new u(24);
        uVar.o("keyName", str);
        uVar.o("keyValue", str2);
        cVar.m("home/index/d", new m((ArrayList) uVar.f38b, (ArrayList) uVar.f39c), null);
    }

    public void init(Application application, String str, String str2) {
        l.a("ysapp").b("appId", str, false);
        l.a("ysapp").b("appKey", str2, false);
        com.blankj.utilcode.util.b.g(application);
        e.f3181c.getClass();
        if (c.f66c == null) {
            c.f66c = new c(1);
        }
        c.f66c.m("home/index/b", new m(new ArrayList(), new ArrayList()), new z2.e(1));
        int i3 = s.f3200a;
        if (System.currentTimeMillis() - l.a("ysapp").f3192a.getLong("appCheckTime", 0L) >= 604800000) {
            if (c.f66c == null) {
                c.f66c = new c(1);
            }
            c.f66c.m("home/index/a", new m(new ArrayList(), new ArrayList()), new f(1));
        }
    }
}
