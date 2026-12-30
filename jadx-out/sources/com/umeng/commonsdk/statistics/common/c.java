package com.umeng.commonsdk.statistics.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.umeng.analytics.pro.ay;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static c f7946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Context f7947b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String f7948c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f7949d = ay.b().b(ay.m);

    public c(Context context) {
    }

    public static synchronized c a(Context context) {
        try {
            f7947b = context.getApplicationContext();
            f7948c = context.getPackageName();
            if (f7946a == null) {
                f7946a = new c(context);
            }
        } catch (Throwable th) {
            throw th;
        }
        return f7946a;
    }

    private SharedPreferences f() {
        return f7947b.getSharedPreferences(f7949d + f7948c, 0);
    }

    public String b() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7947b);
        if (sharedPreferences != null) {
            return sharedPreferences.getString("st", null);
        }
        return null;
    }

    public boolean c() {
        return UMFrUtils.envelopeFileNumber(f7947b) > 0;
    }

    public String[] d() {
        try {
            SharedPreferences sharedPreferencesF = f();
            String string = sharedPreferencesF.getString("au_p", null);
            String string2 = sharedPreferencesF.getString("au_u", null);
            if (string == null || string2 == null) {
                return null;
            }
            return new String[]{string, string2};
        } catch (Exception unused) {
            return null;
        }
    }

    public void e() {
        f().edit().remove("au_p").remove("au_u").commit();
    }

    public void a(int i3) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7947b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putInt("vt", i3).commit();
        }
    }

    public int a() {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7947b);
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("vt", 0);
        }
        return 0;
    }

    public void a(String str) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(f7947b);
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString("st", str).commit();
        }
    }

    public void a(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        SharedPreferences.Editor editorEdit = f().edit();
        editorEdit.putString("au_p", str);
        editorEdit.putString("au_u", str2);
        editorEdit.commit();
    }
}
