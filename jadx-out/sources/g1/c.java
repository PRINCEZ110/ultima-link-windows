package g1;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8469a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8470b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8471c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f8472d;

    public c(int i3, String str, int i6, String str2) {
        this.f8469a = i3;
        this.f8470b = i6;
        this.f8471c = str;
        this.f8472d = str2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        c cVar = (c) obj;
        s5.d.e(cVar, "other");
        int i3 = this.f8469a - cVar.f8469a;
        return i3 == 0 ? this.f8470b - cVar.f8470b : i3;
    }
}
