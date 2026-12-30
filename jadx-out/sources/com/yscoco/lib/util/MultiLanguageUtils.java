package com.yscoco.lib.util;

import android.content.Context;
import android.content.res.Configuration;
import android.os.LocaleList;
import android.text.TextUtils;
import com.yscoco.lib.constant.SpConstant;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class MultiLanguageUtils {
    public static Context attachBaseContext(Context context) {
        String string = SpUtil.getInstance().getString("language", "");
        String string2 = SpUtil.getInstance().getString(SpConstant.AREA_SP_KEY, "");
        return (TextUtils.isEmpty(string) && TextUtils.isEmpty(string2)) ? context : setAppLanguage(context, new Locale(string, string2));
    }

    public static void changeLanguage(Context context, String str, String str2) {
        boolean z4;
        Locale sysPreferredLocale;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            sysPreferredLocale = getSysPreferredLocale();
            z4 = true;
        } else {
            Locale locale = new Locale(str, str2);
            z4 = false;
            sysPreferredLocale = locale;
        }
        setAppLanguage(context, sysPreferredLocale);
        if (z4) {
            saveLanguageSetting(new Locale("", ""));
        } else {
            saveLanguageSetting(sysPreferredLocale);
        }
    }

    public static Locale getAppLocale(Context context) {
        return context.getResources().getConfiguration().getLocales().get(0);
    }

    public static Locale getLanguageSetting() {
        return new Locale(SpUtil.getInstance().getString("language", ""), SpUtil.getInstance().getString(SpConstant.AREA_SP_KEY, ""));
    }

    public static Locale getSysPreferredLocale() {
        return LocaleList.getDefault().get(0);
    }

    public static String getVerifyCodeLanguage(Context context) {
        return Locale.CHINESE.getLanguage().equals(getAppLocale(context).getLanguage()) ? "cn" : "en";
    }

    public static boolean isChinese(Context context) {
        return Locale.CHINESE.getLanguage().equals(getAppLocale(context).getLanguage());
    }

    public static boolean isEnglish(Context context) {
        return Locale.ENGLISH.getLanguage().equals(getAppLocale(context).getLanguage());
    }

    public static boolean ishi(Context context) {
        return "hi".equals(getAppLocale(context).getLanguage());
    }

    public static boolean isne(Context context) {
        return "ne".equals(getAppLocale(context).getLanguage());
    }

    public static void saveLanguageSetting(Locale locale) {
        SpUtil.getInstance().putString("language", locale.getLanguage());
        SpUtil.getInstance().putString(SpConstant.AREA_SP_KEY, locale.getCountry());
    }

    private static Context setAppLanguage(Context context, Locale locale) {
        Configuration configuration = new Configuration();
        configuration.setLocale(locale);
        return context.createConfigurationContext(configuration);
    }
}
