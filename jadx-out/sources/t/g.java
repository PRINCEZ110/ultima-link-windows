package t;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public final class g implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public i f10174a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f10175b;

    public g(h hVar) {
        this.f10175b = hVar;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f10174a.f10180b - ((i) obj).f10180b;
    }

    public final String toString() {
        String string = "[ ";
        if (this.f10174a != null) {
            for (int i3 = 0; i3 < 9; i3++) {
                StringBuilder sbQ = n.q(string);
                sbQ.append(this.f10174a.f10185h[i3]);
                sbQ.append(" ");
                string = sbQ.toString();
            }
        }
        return string + "] " + this.f10174a;
    }
}
