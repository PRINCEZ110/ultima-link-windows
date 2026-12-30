package h1;

import androidx.lifecycle.Lifecycle$Event;
import androidx.lifecycle.p;
import androidx.lifecycle.r;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8534b;

    public /* synthetic */ a(int i3, Object obj) {
        this.f8533a = i3;
        this.f8534b = obj;
    }

    @Override // androidx.lifecycle.p
    public final void b(r rVar, Lifecycle$Event lifecycle$Event) {
        switch (this.f8533a) {
            case 0:
                d dVar = (d) this.f8534b;
                s5.d.e(dVar, "this$0");
                if (lifecycle$Event == Lifecycle$Event.ON_START) {
                    dVar.f = true;
                } else if (lifecycle$Event == Lifecycle$Event.ON_STOP) {
                    dVar.f = false;
                }
                break;
            default:
                n0.r rVar2 = (n0.r) this.f8534b;
                if (lifecycle$Event != Lifecycle$Event.ON_DESTROY) {
                    rVar2.getClass();
                } else {
                    rVar2.a();
                }
                break;
        }
    }
}
