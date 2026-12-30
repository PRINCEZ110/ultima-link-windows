package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public class ck {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f7271b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final short f7272c;

    public ck() {
        this("", (byte) 0, (short) 0);
    }

    public boolean a(ck ckVar) {
        return this.f7271b == ckVar.f7271b && this.f7272c == ckVar.f7272c;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<TField name:'");
        sb.append(this.f7270a);
        sb.append("' type:");
        sb.append((int) this.f7271b);
        sb.append(" field-id:");
        return a3.n.l(sb, this.f7272c, ">");
    }

    public ck(String str, byte b3, short s4) {
        this.f7270a = str;
        this.f7271b = b3;
        this.f7272c = s4;
    }
}
