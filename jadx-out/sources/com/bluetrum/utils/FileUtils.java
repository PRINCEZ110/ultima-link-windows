package com.bluetrum.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class FileUtils {
    private static final String PREF_KEY_LAST_POSITION = "last_position";

    public static String getDirFromFilePath(String str) {
        return new File(str).getParent();
    }

    public static String getLastPosition(Context context) {
        return PreferenceManager.getDefaultSharedPreferences(context).getString(PREF_KEY_LAST_POSITION, "");
    }

    public static List<String> listAssetFiles(Context context, String str, String str2) {
        ArrayList arrayList = new ArrayList();
        try {
            String[] list = context.getAssets().list(str);
            if (list != null) {
                for (String str3 : list) {
                    if (str2 == null || str3.endsWith(str2)) {
                        arrayList.add(str + "/" + str3);
                    }
                }
            }
            return arrayList;
        } catch (Exception e7) {
            e7.printStackTrace();
            return arrayList;
        }
    }

    public static byte[] readFile(String str) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(new File(str));
        byte[] bArr = new byte[fileInputStream.available()];
        fileInputStream.read(bArr);
        fileInputStream.close();
        return bArr;
    }

    public static void saveLastPosition(Context context, String str) {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(context).edit();
        editorEdit.putString(PREF_KEY_LAST_POSITION, str);
        editorEdit.apply();
    }
}
