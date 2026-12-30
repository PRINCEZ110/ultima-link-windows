package p4;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f9849e;
    public final /* synthetic */ q f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m(q qVar, int i3) {
        super(qVar);
        this.f9849e = i3;
        this.f = qVar;
    }

    @Override // p4.n
    public final float a() {
        float f;
        float f3;
        switch (this.f9849e) {
            case 0:
                q qVar = this.f;
                f = qVar.f9860h;
                f3 = qVar.f9861i;
                break;
            case 1:
                q qVar2 = this.f;
                f = qVar2.f9860h;
                f3 = qVar2.f9862j;
                break;
            default:
                return this.f.f9860h;
        }
        return f + f3;
    }
}
