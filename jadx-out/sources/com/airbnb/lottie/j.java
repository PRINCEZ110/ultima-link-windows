package com.airbnb.lottie;

import android.graphics.Rect;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public HashMap f2987c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashMap f2988d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f2989e;
    public ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p.l f2990g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p.e f2991h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f2992i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Rect f2993j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public float f2994k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f2995l;
    public float m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f2996n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d0 f2985a = new d0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashSet f2986b = new HashSet();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f2997o = 0;

    public final void a(String str) {
        d2.c.b(str);
        this.f2986b.add(str);
    }

    public final float b() {
        return (long) (((this.f2995l - this.f2994k) / this.m) * 1000.0f);
    }

    public final w1.h c(String str) {
        int size = this.f.size();
        for (int i3 = 0; i3 < size; i3++) {
            w1.h hVar = (w1.h) this.f.get(i3);
            String str2 = hVar.f10730a;
            if (str2.equalsIgnoreCase(str) || (str2.endsWith("\r") && str2.substring(0, str2.length() - 1).equalsIgnoreCase(str))) {
                return hVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        ArrayList arrayList = this.f2992i;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            sb.append(((z1.e) obj).a("\t"));
        }
        return sb.toString();
    }
}
