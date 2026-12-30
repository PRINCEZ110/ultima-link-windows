package com.yscoco.lib.util;

import android.content.SharedPreferences;

/* JADX INFO: loaded from: classes.dex */
public class SpUtil {
    private static SpUtil instance;
    private final SharedPreferences.Editor editor;
    private final SharedPreferences preferences;

    private SpUtil() {
        SharedPreferences sharedPreferences = ContextUtil.getAppContext().getSharedPreferences("app_shared_preferences", 0);
        this.preferences = sharedPreferences;
        this.editor = sharedPreferences.edit();
    }

    public static SpUtil getInstance() {
        if (instance == null) {
            instance = new SpUtil();
        }
        return instance;
    }

    public boolean getBoolean(String str, boolean z4) {
        return this.preferences.getBoolean(str, z4);
    }

    public int getInt(String str, int i3) {
        return this.preferences.getInt(str, i3);
    }

    public String getString(String str, String str2) {
        return this.preferences.getString(str, str2);
    }

    public void putBoolean(String str, boolean z4) {
        this.editor.putBoolean(str, z4);
        this.editor.apply();
    }

    public void putInt(String str, int i3) {
        this.editor.putInt(str, i3);
        this.editor.apply();
    }

    public void putString(String str, String str2) {
        this.editor.putString(str, str2);
        this.editor.apply();
    }

    public void remove(String str) {
        this.editor.remove(str);
        this.editor.apply();
    }
}
