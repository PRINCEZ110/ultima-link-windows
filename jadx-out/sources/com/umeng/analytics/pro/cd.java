package com.umeng.analytics.pro;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class cd implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f7218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f7219b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f7220c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f7221d;

    public cd(byte b3, boolean z4) {
        this.f7219b = b3;
        this.f7218a = false;
        this.f7220c = null;
        this.f7221d = z4;
    }

    public boolean a() {
        return this.f7218a;
    }

    public String b() {
        return this.f7220c;
    }

    public boolean c() {
        return this.f7219b == 12;
    }

    public boolean d() {
        byte b3 = this.f7219b;
        return b3 == 15 || b3 == 13 || b3 == 14;
    }

    public boolean e() {
        return this.f7221d;
    }

    public cd(byte b3) {
        this(b3, false);
    }

    public cd(byte b3, String str) {
        this.f7219b = b3;
        this.f7218a = true;
        this.f7220c = str;
        this.f7221d = false;
    }
}
