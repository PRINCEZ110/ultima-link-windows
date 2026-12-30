package com.umeng.commonsdk.config;

import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: loaded from: classes.dex */
public class g implements e {
    @Override // com.umeng.commonsdk.config.e
    public void a(String str, Object obj, String[] strArr) {
        if (str == null || str.length() <= 0) {
            return;
        }
        try {
            long j2 = Long.parseLong(str);
            if (j2 == -1) {
                UMRTLog.e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: invalid config value.");
                return;
            }
            UMRTLog.i("Config", "--->>> CollectFieldJudgment: handleConfigItem: item : ".concat(str));
            if (obj == null || !(obj instanceof b)) {
                return;
            }
            for (int i3 = 0; i3 < strArr.length; i3++) {
                try {
                    String str2 = strArr[i3];
                    if (d.a(str2)) {
                        ((b) obj).a(str2, Boolean.valueOf(a.a(j2, i3)));
                    }
                } catch (Throwable unused) {
                    return;
                }
            }
        } catch (Throwable unused2) {
            UMRTLog.e("Config", "--->>> SensitiveFieldHandler: handleConfigItem: parseLong exception.");
        }
    }
}
