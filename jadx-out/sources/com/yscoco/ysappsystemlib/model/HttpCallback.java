package com.yscoco.ysappsystemlib.model;

/* JADX INFO: loaded from: classes.dex */
public interface HttpCallback<T> {
    void onFailure(int i3, String str);

    void onSuccess(T t6);
}
