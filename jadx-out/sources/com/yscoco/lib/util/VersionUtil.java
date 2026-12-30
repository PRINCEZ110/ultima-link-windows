package com.yscoco.lib.util;

/* JADX INFO: loaded from: classes.dex */
public class VersionUtil {
    public static int compareVersions(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
        int i3 = 0;
        while (i3 < iMax) {
            int i6 = i3 < strArrSplit.length ? Integer.parseInt(strArrSplit[i3]) : 0;
            int i7 = i3 < strArrSplit2.length ? Integer.parseInt(strArrSplit2[i3]) : 0;
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
            i3++;
        }
        return 0;
    }

    public static boolean isValidVersion(String str) {
        if (str == null) {
            return false;
        }
        for (String str2 : str.split("\\.")) {
            if (!str2.matches("\\d+")) {
                return false;
            }
        }
        return true;
    }
}
