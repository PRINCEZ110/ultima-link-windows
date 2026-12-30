package com.yscoco.kanha.database;

import com.google.gson.reflect.TypeToken;
import com.yscoco.lib.util.GsonUtil;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Converters {
    public static String listFloatToStr(List<Float> list) {
        return GsonUtil.toJson(list, new TypeToken<ArrayList<Float>>() { // from class: com.yscoco.kanha.database.Converters.4
        }.getType());
    }

    public static String listIntToStr(List<Integer> list) {
        return GsonUtil.toJson(list, new TypeToken<ArrayList<Integer>>() { // from class: com.yscoco.kanha.database.Converters.3
        }.getType());
    }

    public static List<Float> strToListFloat(String str) {
        return (List) GsonUtil.fromJson(str, new TypeToken<ArrayList<Float>>() { // from class: com.yscoco.kanha.database.Converters.2
        }.getType());
    }

    public static List<Integer> strToListInt(String str) {
        return (List) GsonUtil.fromJson(str, new TypeToken<ArrayList<Integer>>() { // from class: com.yscoco.kanha.database.Converters.1
        }.getType());
    }
}
