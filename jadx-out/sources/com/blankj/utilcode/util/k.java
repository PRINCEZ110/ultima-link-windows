package com.blankj.utilcode.util;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3188a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f3189b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f3190c;

    public /* synthetic */ k(int i3) {
        this.f3188a = i3;
    }

    public boolean equals(Object obj) {
        switch (this.f3188a) {
            case 1:
                if (!(obj instanceof m0.c)) {
                    return false;
                }
                m0.c cVar = (m0.c) obj;
                Object obj2 = cVar.f8950a;
                String str = this.f3189b;
                if (obj2 != str && (obj2 == null || !obj2.equals(str))) {
                    return false;
                }
                Object obj3 = cVar.f8951b;
                String str2 = this.f3190c;
                return obj3 == str2 || (obj3 != null && obj3.equals(str2));
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f3188a) {
            case 1:
                String str = this.f3189b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.f3190c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.f3188a) {
            case 0:
                StringBuilder sb = new StringBuilder("RomInfo{name=");
                sb.append(this.f3189b);
                sb.append(", version=");
                return a3.n.m(sb, this.f3190c, "}");
            default:
                return "Pair{" + ((Object) this.f3189b) + " " + ((Object) this.f3190c) + "}";
        }
    }
}
