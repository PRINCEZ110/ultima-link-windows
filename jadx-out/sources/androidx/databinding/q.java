package androidx.databinding;

/* JADX INFO: loaded from: classes.dex */
public final class q extends c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1541a;

    public /* synthetic */ q(int i3) {
        this.f1541a = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.databinding.c
    public final void a(Object obj, a aVar, int i3) {
        switch (this.f1541a) {
            case 0:
                y yVar = ((w) ((j) obj)).f1545a;
                x xVar = (x) yVar.get();
                if (xVar == null) {
                    yVar.a();
                }
                if (xVar != null && ((k) yVar.f1548c) == aVar) {
                    xVar.handleFieldChange(yVar.f1547b, aVar, i3);
                    return;
                }
                return;
            default:
                if (obj != null) {
                    throw new ClassCastException();
                }
                if (i3 == 1 || i3 == 2 || i3 == 3) {
                    throw null;
                }
                return;
        }
    }
}
