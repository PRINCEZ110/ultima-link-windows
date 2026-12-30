package androidx.lifecycle;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f1960a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f1961b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f1962c = -1;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f1963d;

    public w(x xVar, z zVar) {
        this.f1963d = xVar;
        this.f1960a = zVar;
    }

    public final void c(boolean z4) {
        if (z4 == this.f1961b) {
            return;
        }
        this.f1961b = z4;
        int i3 = z4 ? 1 : -1;
        x xVar = this.f1963d;
        int i6 = xVar.f1967c;
        xVar.f1967c = i3 + i6;
        if (!xVar.f1968d) {
            xVar.f1968d = true;
            while (true) {
                try {
                    int i7 = xVar.f1967c;
                    if (i6 == i7) {
                        break;
                    }
                    boolean z6 = i6 == 0 && i7 > 0;
                    boolean z7 = i6 > 0 && i7 == 0;
                    if (z6) {
                        xVar.g();
                    } else if (z7) {
                        xVar.h();
                    }
                    i6 = i7;
                } catch (Throwable th) {
                    xVar.f1968d = false;
                    throw th;
                }
            }
            xVar.f1968d = false;
        }
        if (this.f1961b) {
            xVar.c(this);
        }
    }

    public void d() {
    }

    public boolean e(r rVar) {
        return false;
    }

    public abstract boolean f();
}
