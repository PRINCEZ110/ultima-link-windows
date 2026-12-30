package t2;

import v2.c;

/* JADX INFO: loaded from: classes.dex */
public final class a implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10329a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r2.a f10330b;

    public /* synthetic */ a(r2.a aVar, int i3) {
        this.f10329a = i3;
        this.f10330b = aVar;
    }

    @Override // v2.c
    public final String m(Object obj) {
        switch (this.f10329a) {
            case 0:
                return this.f10330b.b(((Integer) obj).intValue());
            default:
                return this.f10330b.c(((Integer) obj).intValue());
        }
    }
}
