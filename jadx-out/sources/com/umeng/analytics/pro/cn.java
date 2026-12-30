package com.umeng.analytics.pro;

/* JADX INFO: loaded from: classes.dex */
public final class cn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f7278a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte f7279b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f7280c;

    public cn() {
        this("", (byte) 0, 0);
    }

    public boolean a(cn cnVar) {
        return this.f7278a.equals(cnVar.f7278a) && this.f7279b == cnVar.f7279b && this.f7280c == cnVar.f7280c;
    }

    public boolean equals(Object obj) {
        if (obj instanceof cn) {
            return a((cn) obj);
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("<TMessage name:'");
        sb.append(this.f7278a);
        sb.append("' type: ");
        sb.append((int) this.f7279b);
        sb.append(" seqid:");
        return a3.n.l(sb, this.f7280c, ">");
    }

    public cn(String str, byte b3, int i3) {
        this.f7278a = str;
        this.f7279b = b3;
        this.f7280c = i3;
    }
}
