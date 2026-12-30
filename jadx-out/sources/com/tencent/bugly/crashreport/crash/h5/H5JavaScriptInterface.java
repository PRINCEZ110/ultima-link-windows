package com.tencent.bugly.crashreport.crash.h5;

import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tencent.bugly.crashreport.inner.InnerAPI;
import com.tencent.bugly.proguard.w;
import com.umeng.analytics.pro.f;
import com.yscoco.kanha.constant.BundleConstant;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class H5JavaScriptInterface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static HashSet<Integer> f6574a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6575b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Thread f6576c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f6577d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, String> f6578e = null;

    private H5JavaScriptInterface() {
    }

    private static a a(String str) {
        String string;
        if (str != null && str.length() > 0) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a();
                String string2 = jSONObject.getString("projectRoot");
                aVar.f6579a = string2;
                if (string2 == null) {
                    return null;
                }
                String string3 = jSONObject.getString(f.X);
                aVar.f6580b = string3;
                if (string3 == null) {
                    return null;
                }
                String string4 = jSONObject.getString(BundleConstant.URL);
                aVar.f6581c = string4;
                if (string4 == null) {
                    return null;
                }
                String string5 = jSONObject.getString("userAgent");
                aVar.f6582d = string5;
                if (string5 == null) {
                    return null;
                }
                String string6 = jSONObject.getString("language");
                aVar.f6583e = string6;
                if (string6 == null) {
                    return null;
                }
                String string7 = jSONObject.getString("name");
                aVar.f = string7;
                if (string7 == null || string7.equals("null") || (string = jSONObject.getString("stacktrace")) == null) {
                    return null;
                }
                int iIndexOf = string.indexOf("\n");
                if (iIndexOf < 0) {
                    w.d("H5 crash stack's format is wrong!", new Object[0]);
                    return null;
                }
                aVar.f6585h = string.substring(iIndexOf + 1);
                String strSubstring = string.substring(0, iIndexOf);
                aVar.f6584g = strSubstring;
                int iIndexOf2 = strSubstring.indexOf(":");
                if (iIndexOf2 > 0) {
                    aVar.f6584g = aVar.f6584g.substring(iIndexOf2 + 1);
                }
                aVar.f6586i = jSONObject.getString("file");
                if (aVar.f == null) {
                    return null;
                }
                long j2 = jSONObject.getLong("lineNumber");
                aVar.f6587j = j2;
                if (j2 < 0) {
                    return null;
                }
                long j5 = jSONObject.getLong("columnNumber");
                aVar.f6588k = j5;
                if (j5 < 0) {
                    return null;
                }
                w.a("H5 crash information is following: ", new Object[0]);
                w.a("[projectRoot]: " + aVar.f6579a, new Object[0]);
                w.a("[context]: " + aVar.f6580b, new Object[0]);
                w.a("[url]: " + aVar.f6581c, new Object[0]);
                w.a("[userAgent]: " + aVar.f6582d, new Object[0]);
                w.a("[language]: " + aVar.f6583e, new Object[0]);
                w.a("[name]: " + aVar.f, new Object[0]);
                w.a("[message]: " + aVar.f6584g, new Object[0]);
                w.a("[stacktrace]: \n" + aVar.f6585h, new Object[0]);
                w.a("[file]: " + aVar.f6586i, new Object[0]);
                w.a("[lineNumber]: " + aVar.f6587j, new Object[0]);
                w.a("[columnNumber]: " + aVar.f6588k, new Object[0]);
                return aVar;
            } catch (Throwable th) {
                if (!w.a(th)) {
                    th.printStackTrace();
                }
            }
        }
        return null;
    }

    public static H5JavaScriptInterface getInstance(WebView webView) {
        String string = null;
        if (webView == null || f6574a.contains(Integer.valueOf(webView.hashCode()))) {
            return null;
        }
        H5JavaScriptInterface h5JavaScriptInterface = new H5JavaScriptInterface();
        f6574a.add(Integer.valueOf(webView.hashCode()));
        Thread threadCurrentThread = Thread.currentThread();
        h5JavaScriptInterface.f6576c = threadCurrentThread;
        if (threadCurrentThread != null) {
            StringBuilder sb = new StringBuilder("\n");
            for (int i3 = 2; i3 < threadCurrentThread.getStackTrace().length; i3++) {
                StackTraceElement stackTraceElement = threadCurrentThread.getStackTrace()[i3];
                if (!stackTraceElement.toString().contains("crashreport")) {
                    sb.append(stackTraceElement.toString());
                    sb.append("\n");
                }
            }
            string = sb.toString();
        }
        h5JavaScriptInterface.f6577d = string;
        HashMap map = new HashMap();
        StringBuilder sb2 = new StringBuilder();
        sb2.append((Object) webView.getContentDescription());
        map.put("[WebView] ContentDescription", sb2.toString());
        h5JavaScriptInterface.f6578e = map;
        return h5JavaScriptInterface;
    }

    @JavascriptInterface
    public void printLog(String str) {
        w.d("Log from js: %s", str);
    }

    @JavascriptInterface
    public void reportJSException(String str) {
        if (str == null) {
            w.d("Payload from JS is null.", new Object[0]);
            return;
        }
        String strC = com.tencent.bugly.proguard.a.c(str.getBytes());
        String str2 = this.f6575b;
        if (str2 != null && str2.equals(strC)) {
            w.d("Same payload from js. Please check whether you've injected bugly.js more than one times.", new Object[0]);
            return;
        }
        this.f6575b = strC;
        w.d("Handling JS exception ...", new Object[0]);
        a aVarA = a(str);
        if (aVarA == null) {
            w.d("Failed to parse payload.", new Object[0]);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        String str3 = aVarA.f6579a;
        if (str3 != null) {
            linkedHashMap2.put("[JS] projectRoot", str3);
        }
        String str4 = aVarA.f6580b;
        if (str4 != null) {
            linkedHashMap2.put("[JS] context", str4);
        }
        String str5 = aVarA.f6581c;
        if (str5 != null) {
            linkedHashMap2.put("[JS] url", str5);
        }
        String str6 = aVarA.f6582d;
        if (str6 != null) {
            linkedHashMap2.put("[JS] userAgent", str6);
        }
        String str7 = aVarA.f6586i;
        if (str7 != null) {
            linkedHashMap2.put("[JS] file", str7);
        }
        long j2 = aVarA.f6587j;
        if (j2 != 0) {
            linkedHashMap2.put("[JS] lineNumber", Long.toString(j2));
        }
        linkedHashMap.putAll(linkedHashMap2);
        linkedHashMap.putAll(this.f6578e);
        linkedHashMap.put("Java Stack", this.f6577d);
        InnerAPI.postH5CrashAsync(this.f6576c, aVarA.f, aVarA.f6584g, aVarA.f6585h, linkedHashMap);
    }
}
