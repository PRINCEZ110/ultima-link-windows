package androidx.recyclerview.widget;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2069a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2070b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f2071c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2072d;

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            int i3 = this.f2069a;
            if (i3 != aVar.f2069a) {
                return false;
            }
            if (i3 != 8 || Math.abs(this.f2072d - this.f2070b) != 1 || this.f2072d != aVar.f2070b || this.f2070b != aVar.f2072d) {
                if (this.f2072d != aVar.f2072d || this.f2070b != aVar.f2070b) {
                    return false;
                }
                Object obj2 = this.f2071c;
                if (obj2 != null) {
                    if (!obj2.equals(aVar.f2071c)) {
                        return false;
                    }
                } else if (aVar.f2071c != null) {
                    return false;
                }
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((this.f2069a * 31) + this.f2070b) * 31) + this.f2072d;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[");
        int i3 = this.f2069a;
        if (i3 == 1) {
            str = "add";
        } else if (i3 == 2) {
            str = "rm";
        } else if (i3 != 4) {
            str = i3 != 8 ? "??" : "mv";
        } else {
            str = com.umeng.analytics.pro.f.R;
        }
        sb.append(str);
        sb.append(",s:");
        sb.append(this.f2070b);
        sb.append("c:");
        sb.append(this.f2072d);
        sb.append(",p:");
        sb.append(this.f2071c);
        sb.append("]");
        return sb.toString();
    }
}
