package com.umeng.commonsdk.statistics;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.bt;
import com.umeng.analytics.pro.ci;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.framework.UMWorkDispatch;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.MLog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.idtracking.e;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.internal.d;
import com.umeng.commonsdk.statistics.noise.ABTest;
import com.umeng.commonsdk.statistics.noise.Defcon;
import com.umeng.commonsdk.statistics.proto.Response;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int f7928b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f7929c = 2;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f7930d = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f7931o = "thtstart";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f7932p = "gkvc";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f7933q = "ekvc";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    String f7934a;
    private com.umeng.commonsdk.statistics.internal.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private ImprintHandler f7936g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private e f7937h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private ImprintHandler.a f7938i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Defcon f7940k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private long f7941l;
    private int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f7942n;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Context f7943r;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f7935e = 1;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private ABTest f7939j = null;

    public c(Context context) {
        this.f7937h = null;
        this.f7938i = null;
        this.f7940k = null;
        this.f7941l = 0L;
        this.m = 0;
        this.f7942n = 0;
        this.f7934a = null;
        this.f7943r = context;
        this.f7938i = ImprintHandler.getImprintService(context).c();
        this.f7940k = Defcon.getService(this.f7943r);
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(this.f7943r);
        this.f7941l = sharedPreferences.getLong(f7931o, 0L);
        this.m = sharedPreferences.getInt(f7932p, 0);
        this.f7942n = sharedPreferences.getInt(f7933q, 0);
        this.f7934a = UMEnvelopeBuild.imprintProperty(this.f7943r, "track_list", null);
        ImprintHandler imprintService = ImprintHandler.getImprintService(this.f7943r);
        this.f7936g = imprintService;
        imprintService.a(new d() { // from class: com.umeng.commonsdk.statistics.c.1
            @Override // com.umeng.commonsdk.statistics.internal.d
            public void onImprintChanged(ImprintHandler.a aVar) {
                c.this.f7940k.onImprintChanged(aVar);
                c cVar = c.this;
                cVar.f7934a = UMEnvelopeBuild.imprintProperty(cVar.f7943r, "track_list", null);
            }
        });
        if (!UMConfigure.needSendZcfgEnv(this.f7943r)) {
            this.f7937h = e.a(this.f7943r);
        }
        com.umeng.commonsdk.statistics.internal.c cVar = new com.umeng.commonsdk.statistics.internal.c(this.f7943r);
        this.f = cVar;
        cVar.a(StatTracer.getInstance(this.f7943r));
    }

    public boolean a(File file) {
        String strC;
        if (file == null) {
            return false;
        }
        try {
            byte[] byteArray = UMFrUtils.toByteArray(file.getPath());
            if (byteArray == null) {
                return false;
            }
            String name = file.getName();
            if (TextUtils.isEmpty(name)) {
                return false;
            }
            com.umeng.commonsdk.statistics.internal.a aVarA = com.umeng.commonsdk.statistics.internal.a.a(this.f7943r);
            aVarA.e(name);
            boolean zA = aVarA.a(name);
            boolean zB = aVarA.b(name);
            boolean zC = aVarA.c(name);
            boolean zD = aVarA.d(name);
            String strD = com.umeng.commonsdk.stateless.d.d(name);
            if (!TextUtils.isEmpty(strD)) {
                strC = com.umeng.commonsdk.stateless.d.c(strD);
            } else if (zD) {
                strC = UMServerURL.SILENT_HEART_BEAT;
            } else {
                strC = zC ? UMServerURL.ZCFG_PATH : UMServerURL.PATH_ANALYTICS;
            }
            byte[] bArrA = this.f.a(byteArray, zA, zC, strC);
            int iA = bArrA == null ? 1 : a(bArrA);
            if (UMConfigure.isDebugLog()) {
                if (zD && iA == 2) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "heart beat req: succeed.");
                } else if (zC && iA == 2) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Zero req: succeed.");
                } else if (zB && iA == 2) {
                    MLog.d("本次启动数据: 发送成功!");
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Send instant data: succeed.");
                } else if (zA && iA == 2) {
                    MLog.d("普通统计数据: 发送成功!");
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Send analytics data: succeed.");
                } else if (iA == 2) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "Inner req: succeed.");
                }
            }
            if (iA == 2) {
                e eVar = this.f7937h;
                if (eVar != null) {
                    eVar.e();
                }
                StatTracer.getInstance(this.f7943r).saveSate();
                if (zD) {
                    String strImprintProperty = UMEnvelopeBuild.imprintProperty(this.f7943r, "iss", "");
                    if (!TextUtils.isEmpty(strImprintProperty)) {
                        if (SdkVersion.MINI_VERSION.equalsIgnoreCase(strImprintProperty)) {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 更新静默心跳最后一次成功请求时间.");
                            com.umeng.commonsdk.utils.c.a(this.f7943r, System.currentTimeMillis());
                        } else if ("0".equalsIgnoreCase(strImprintProperty)) {
                            UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 静默模式 -> 正常模式。重置 last req time");
                            com.umeng.commonsdk.utils.c.a(this.f7943r, 0L);
                            com.umeng.commonsdk.utils.c.d(this.f7943r);
                        }
                    }
                }
            } else if (iA == 3) {
                StatTracer.getInstance(this.f7943r).saveSate();
                if (zC) {
                    FieldManager.a().a(this.f7943r);
                    UMRTLog.e(UMRTLog.RTLOG_TAG, "--->>> 零号报文应答内容报错!!! ，特殊处理!，继续正常流程。");
                    Context context = this.f7943r;
                    UMWorkDispatch.sendEvent(context, com.umeng.commonsdk.internal.a.f7854s, com.umeng.commonsdk.internal.b.a(context).a(), null);
                    return true;
                }
            }
            return iA == 2;
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f7943r, th);
            return false;
        }
    }

    private int a(byte[] bArr) {
        Response response = new Response();
        try {
            new bt(new ci.a()).a(response, bArr);
            if (response.resp_code == 1) {
                this.f7936g.b(response.getImprint());
                this.f7936g.d();
            }
        } catch (Throwable th) {
            UMCrashManager.reportCrash(this.f7943r, th);
        }
        return response.resp_code == 1 ? 2 : 3;
    }
}
