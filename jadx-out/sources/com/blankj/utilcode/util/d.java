package com.blankj.utilcode.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.yscoco.ysappsystemlib.model.HttpData;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ConcurrentHashMap f3178a = new ConcurrentHashMap();

    public static Object a(String str) {
        ConcurrentHashMap concurrentHashMap = f3178a;
        Gson gson = (Gson) concurrentHashMap.get("delegateGson");
        if (gson == null) {
            Gson gsonCreate = (Gson) concurrentHashMap.get("defaultGson");
            if (gsonCreate == null) {
                gsonCreate = new GsonBuilder().serializeNulls().disableHtmlEscaping().create();
                concurrentHashMap.put("defaultGson", gsonCreate);
            }
            gson = gsonCreate;
        }
        return gson.fromJson(str, HttpData.class);
    }
}
