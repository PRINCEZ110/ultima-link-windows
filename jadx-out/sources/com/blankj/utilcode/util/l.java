package com.blankj.utilcode.util;

import android.content.SharedPreferences;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f3191b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public SharedPreferences f3192a;

    public static l a(String str) {
        l lVar;
        int length = str.length();
        int i3 = 0;
        while (true) {
            if (i3 >= length) {
                str = "spUtils";
                break;
            }
            if (!Character.isWhitespace(str.charAt(i3))) {
                break;
            }
            i3++;
        }
        HashMap map = f3191b;
        l lVar2 = (l) map.get(str);
        if (lVar2 != null) {
            return lVar2;
        }
        synchronized (l.class) {
            try {
                lVar = (l) map.get(str);
                if (lVar == null) {
                    lVar = new l();
                    lVar.f3192a = b.c().getSharedPreferences(str, 0);
                    map.put(str, lVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return lVar;
    }

    public final void b(String str, String str2, boolean z4) {
        SharedPreferences sharedPreferences = this.f3192a;
        if (z4) {
            sharedPreferences.edit().putString(str, str2).commit();
        } else {
            sharedPreferences.edit().putString(str, str2).apply();
        }
    }
}
