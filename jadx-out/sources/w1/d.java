package w1;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f10720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final char f10721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f10722c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10723d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10724e;

    public d(ArrayList arrayList, char c2, double d3, String str, String str2) {
        this.f10720a = arrayList;
        this.f10721b = c2;
        this.f10722c = d3;
        this.f10723d = str;
        this.f10724e = str2;
    }

    public static int a(char c2, String str, String str2) {
        return str2.hashCode() + ((str.hashCode() + (c2 * 31)) * 31);
    }

    public final int hashCode() {
        return a(this.f10721b, this.f10724e, this.f10723d);
    }
}
