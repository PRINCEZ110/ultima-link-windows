package w1;

import a3.n;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f10725c = new e("COMPOSITION");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f10726a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f f10727b;

    public e(String... strArr) {
        this.f10726a = Arrays.asList(strArr);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0088 A[RETURN] */
    public final boolean a(int i3, String str) {
        List list = this.f10726a;
        if (i3 < list.size()) {
            boolean z4 = i3 == list.size() - 1;
            String str2 = (String) list.get(i3);
            if (!str2.equals("**")) {
                boolean z6 = str2.equals(str) || str2.equals("*");
                if ((z4 || (i3 == list.size() - 2 && ((String) list.get(list.size() - 1)).equals("**"))) && z6) {
                    return true;
                }
            } else {
                if (z4 || !((String) list.get(i3 + 1)).equals(str)) {
                    if (!z4) {
                        int i6 = i3 + 1;
                        if (i6 >= list.size() - 1) {
                            return ((String) list.get(i6)).equals(str);
                        }
                    }
                    return true;
                }
                if (i3 == list.size() - 2 || (i3 == list.size() - 3 && ((String) list.get(list.size() - 1)).equals("**"))) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int b(int i3, String str) {
        if ("__container".equals(str)) {
            return 0;
        }
        List list = this.f10726a;
        if (((String) list.get(i3)).equals("**")) {
            return (i3 != list.size() - 1 && ((String) list.get(i3 + 1)).equals(str)) ? 2 : 0;
        }
        return 1;
    }

    public final boolean c(int i3, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f10726a;
        if (i3 >= list.size()) {
            return false;
        }
        return ((String) list.get(i3)).equals(str) || ((String) list.get(i3)).equals("**") || ((String) list.get(i3)).equals("*");
    }

    public final boolean d(int i3, String str) {
        if ("__container".equals(str)) {
            return true;
        }
        List list = this.f10726a;
        return i3 < list.size() - 1 || ((String) list.get(i3)).equals("**");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && e.class == obj.getClass()) {
            e eVar = (e) obj;
            if (!this.f10726a.equals(eVar.f10726a)) {
                return false;
            }
            f fVar = this.f10727b;
            f fVar2 = eVar.f10727b;
            if (fVar != null) {
                return fVar.equals(fVar2);
            }
            if (fVar2 == null) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = this.f10726a.hashCode() * 31;
        f fVar = this.f10727b;
        return iHashCode + (fVar != null ? fVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("KeyPath{keys=");
        sb.append(this.f10726a);
        sb.append(",resolved=");
        return n.n(sb, this.f10727b != null, '}');
    }

    public e(e eVar) {
        this.f10726a = new ArrayList(eVar.f10726a);
        this.f10727b = eVar.f10727b;
    }
}
