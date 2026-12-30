package com.tencent.bugly;

import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class BuglyStrategy {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f6331a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f6332b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f6333c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f6334d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f6335e;
    private String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f6336g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private boolean f6337h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f6338i = false;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f6339j = 3000;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f6340k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Class<?> f6341l = null;
    private boolean m = true;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f6342n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f6343o = false;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private a f6344p;

    public static class a {
        public static final int CRASHTYPE_ANR = 4;
        public static final int CRASHTYPE_BLOCK = 7;
        public static final int CRASHTYPE_COCOS2DX_JS = 5;
        public static final int CRASHTYPE_COCOS2DX_LUA = 6;
        public static final int CRASHTYPE_JAVA_CATCH = 1;
        public static final int CRASHTYPE_JAVA_CRASH = 0;
        public static final int CRASHTYPE_NATIVE = 2;
        public static final int CRASHTYPE_U3D = 3;
        public static final int MAX_USERDATA_KEY_LENGTH = 100;
        public static final int MAX_USERDATA_VALUE_LENGTH = 30000;

        public synchronized Map<String, String> onCrashHandleStart(int i3, String str, String str2, String str3) {
            return null;
        }

        public synchronized byte[] onCrashHandleStart2GetExtraDatas(int i3, String str, String str2, String str3) {
            return null;
        }
    }

    public synchronized String getAppChannel() {
        String str = this.f6332b;
        if (str != null) {
            return str;
        }
        return com.tencent.bugly.crashreport.common.info.a.a().f6410j;
    }

    public synchronized String getAppPackageName() {
        String str = this.f6333c;
        if (str != null) {
            return str;
        }
        return com.tencent.bugly.crashreport.common.info.a.a().f6404c;
    }

    public synchronized long getAppReportDelay() {
        return this.f6334d;
    }

    public synchronized String getAppVersion() {
        String str = this.f6331a;
        if (str != null) {
            return str;
        }
        return com.tencent.bugly.crashreport.common.info.a.a().f6409i;
    }

    public long getBlockThresholdTime() {
        return this.f6339j;
    }

    public synchronized a getCrashHandleCallback() {
        return this.f6344p;
    }

    public synchronized String getDeviceID() {
        return this.f;
    }

    public synchronized String getLibBuglySOFilePath() {
        return this.f6335e;
    }

    public synchronized Class<?> getUserInfoActivity() {
        return this.f6341l;
    }

    public synchronized boolean isBuglyLogUpload() {
        return this.m;
    }

    public synchronized boolean isEnableANRCrashMonitor() {
        return this.f6337h;
    }

    public synchronized boolean isEnableBlockCrashMonitor() {
        return this.f6338i;
    }

    public synchronized boolean isEnableNativeCrashMonitor() {
        return this.f6336g;
    }

    public synchronized boolean isEnableUserInfo() {
        return this.f6340k;
    }

    public boolean isReplaceOldChannel() {
        return this.f6342n;
    }

    public synchronized boolean recordUserInfoOnceADay() {
        return this.f6343o;
    }

    public synchronized BuglyStrategy setAppChannel(String str) {
        this.f6332b = str;
        return this;
    }

    public synchronized BuglyStrategy setAppPackageName(String str) {
        this.f6333c = str;
        return this;
    }

    public synchronized BuglyStrategy setAppReportDelay(long j2) {
        this.f6334d = j2;
        return this;
    }

    public synchronized BuglyStrategy setAppVersion(String str) {
        this.f6331a = str;
        return this;
    }

    public void setBlockThresholdTime(long j2) {
        this.f6339j = j2;
    }

    public synchronized void setBuglyLogUpload(boolean z4) {
        this.m = z4;
    }

    public synchronized BuglyStrategy setCrashHandleCallback(a aVar) {
        this.f6344p = aVar;
        return this;
    }

    public synchronized BuglyStrategy setDeviceID(String str) {
        this.f = str;
        return this;
    }

    public synchronized BuglyStrategy setEnableANRCrashMonitor(boolean z4) {
        this.f6337h = z4;
        return this;
    }

    public synchronized BuglyStrategy setEnableBlockCrashMonitor(boolean z4) {
        this.f6338i = z4;
        return this;
    }

    public synchronized BuglyStrategy setEnableNativeCrashMonitor(boolean z4) {
        this.f6336g = z4;
        return this;
    }

    public synchronized BuglyStrategy setEnableUserInfo(boolean z4) {
        this.f6340k = z4;
        return this;
    }

    public synchronized BuglyStrategy setLibBuglySOFilePath(String str) {
        this.f6335e = str;
        return this;
    }

    public synchronized BuglyStrategy setRecordUserInfoOnceADay(boolean z4) {
        this.f6343o = z4;
        return this;
    }

    public void setReplaceOldChannel(boolean z4) {
        this.f6342n = z4;
    }

    public synchronized BuglyStrategy setUserInfoActivity(Class<?> cls) {
        this.f6341l = cls;
        return this;
    }
}
