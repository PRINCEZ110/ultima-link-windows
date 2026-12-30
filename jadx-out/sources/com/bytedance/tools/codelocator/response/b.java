package com.bytedance.tools.codelocator.response;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("code")
    protected int f3267a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("msg")
    protected String f3268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("data")
    protected Object f3269c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("obj")
    protected Object f3270d;

    public b() {
    }

    public final String a() {
        return this.f3268b;
    }

    public b(String str) {
        this.f3268b = str;
    }
}
