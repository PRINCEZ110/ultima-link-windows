package com.umeng.analytics.pro;

import android.text.TextUtils;
import com.umeng.ccg.ActionInfo;
import com.umeng.ccg.CcgAgent;
import com.umeng.commonsdk.debug.UMRTLog;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class ab implements aj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6959a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<ac> f6960b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6961c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6962d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6963e;
    private String f;

    public ab(String str, ArrayList<ac> arrayList) {
        this.f6959a = null;
        new ArrayList();
        this.f6961c = "";
        this.f6962d = "";
        this.f6963e = "";
        this.f = "";
        this.f6959a = str;
        this.f6960b = arrayList;
    }

    public String a() {
        return this.f6959a;
    }

    @Override // com.umeng.analytics.pro.aj
    public void b(String str, JSONObject jSONObject) {
    }

    public String c() {
        return this.f6962d;
    }

    private String c(String str) {
        String[] strArrSplit = str.split(",");
        String str2 = "";
        if (strArrSplit.length > 0) {
            ArrayList<String> forbidSdkArray = CcgAgent.getForbidSdkArray(this.f6959a);
            if (forbidSdkArray == null || forbidSdkArray.size() <= 0) {
                for (String str3 : strArrSplit) {
                    ActionInfo actionInfo = CcgAgent.getActionInfo(str3);
                    if (actionInfo != null) {
                        String[] supportAction = actionInfo.getSupportAction(UMGlobalContext.getAppContext());
                        if (supportAction.length > 0) {
                            for (String str4 : supportAction) {
                                if (this.f6959a.equals(str4)) {
                                    str2 = str3;
                                    break;
                                }
                            }
                            if (!TextUtils.isEmpty(str2)) {
                                return str2;
                            }
                        } else {
                            continue;
                        }
                    }
                }
            } else {
                this.f = forbidSdkArray.toString();
                for (String str5 : strArrSplit) {
                    if (CcgAgent.getActionInfo(str5) != null && !forbidSdkArray.contains(str5)) {
                        return str5;
                    }
                }
            }
        }
        return str2;
    }

    public void a(String str) {
        this.f6961c = str;
    }

    public String b() {
        return this.f6961c;
    }

    @Override // com.umeng.analytics.pro.aj
    public JSONObject a(String str, JSONObject jSONObject) {
        try {
            int size = this.f6960b.size();
            if (size == 0) {
                return null;
            }
            for (int i3 = 0; i3 < size; i3++) {
                if (this.f6960b.get(i3).b()) {
                    return null;
                }
            }
            if (CcgAgent.hasRegistedActionInfo() && !TextUtils.isEmpty(this.f6962d)) {
                String strC = c(this.f6962d);
                this.f6963e = strC;
                if (TextUtils.isEmpty(strC)) {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "采集项：" + this.f6959a + "; 未选中可用Module ; sdk: " + this.f6962d);
                } else {
                    UMRTLog.i(UMRTLog.RTLOG_TAG, "采集项：" + this.f6959a + "; 选中Module: " + this.f6963e + "; sdk: " + this.f6962d);
                }
            }
            ac acVar = this.f6960b.get(size - 1);
            if (acVar == null || !(acVar instanceof af)) {
                return null;
            }
            long jC = acVar.c();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("actionName", this.f6959a);
                jSONObject2.put(com.umeng.ccg.a.f7638u, this.f6962d);
                jSONObject2.put(com.umeng.ccg.a.f7635r, this.f6961c);
                jSONObject2.put("delay", jC);
                jSONObject2.put(com.umeng.ccg.a.f7636s, this.f6963e);
                jSONObject2.put(com.umeng.ccg.a.f7637t, this.f);
                return jSONObject2;
            } catch (Throwable unused) {
                return jSONObject2;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public void b(String str) {
        this.f6962d = str;
    }
}
