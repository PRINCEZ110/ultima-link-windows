package x1;

import java.util.List;
import u1.j;
import u1.n;

/* JADX INFO: loaded from: classes.dex */
public final class a extends f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f10755b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ a(int i3, List list) {
        super(list);
        this.f10755b = i3;
    }

    @Override // x1.e
    public final u1.e a() {
        switch (this.f10755b) {
            case 0:
                return new u1.f(0, this.f10766a);
            case 1:
                return new j(0, this.f10766a);
            case 2:
                return new u1.f(1, this.f10766a);
            case 3:
                return new j(1, this.f10766a);
            case 4:
                return new j(2, this.f10766a);
            case 5:
                return new n(this.f10766a);
            default:
                return new u1.f(2, this.f10766a);
        }
    }
}
