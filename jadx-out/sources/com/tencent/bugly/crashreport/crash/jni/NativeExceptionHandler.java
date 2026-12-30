package com.tencent.bugly.crashreport.crash.jni;

import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public interface NativeExceptionHandler {
    void handleNativeException(int i3, int i6, long j2, long j5, String str, String str2, String str3, String str4, int i7, String str5, int i8, int i9, int i10, String str6, String str7);

    void handleNativeException2(int i3, int i6, long j2, long j5, String str, String str2, String str3, String str4, int i7, String str5, int i8, int i9, int i10, String str6, String str7, String[] strArr);

    CrashDetailBean packageCrashDatas(String str, String str2, long j2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, byte[] bArr, Map<String, String> map, boolean z4);
}
