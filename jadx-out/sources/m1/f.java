package m1;

import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class f extends o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8978a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8979b;

    public /* synthetic */ f() {
        this.f8978a = 2;
    }

    @Override // m1.o, m1.m
    public void a() {
        switch (this.f8978a) {
            case 2:
                s sVar = (s) this.f8979b;
                if (!sVar.A) {
                    sVar.F();
                    sVar.A = true;
                }
                break;
        }
    }

    @Override // m1.m
    public final void e(n nVar) {
        switch (this.f8978a) {
            case 0:
                View view = (View) this.f8979b;
                x xVar = v.f9032a;
                xVar.g0(view, 1.0f);
                xVar.getClass();
                nVar.v(this);
                break;
            case 1:
                ((n) this.f8979b).y();
                nVar.v(this);
                break;
            default:
                s sVar = (s) this.f8979b;
                int i3 = sVar.f9025z - 1;
                sVar.f9025z = i3;
                if (i3 == 0) {
                    sVar.A = false;
                    sVar.m();
                }
                nVar.v(this);
                break;
        }
    }

    public /* synthetic */ f(int i3, Object obj) {
        this.f8978a = i3;
        this.f8979b = obj;
    }
}
