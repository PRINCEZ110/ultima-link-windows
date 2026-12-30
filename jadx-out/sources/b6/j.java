package b6;

import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class j extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2716b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ okio.d f2717c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2718d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f2719e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar, Object[] objArr, int i3, okio.d dVar, int i6, boolean z4) {
        super("OkHttp %s Push Data[%s]", objArr);
        this.f2719e = oVar;
        this.f2716b = i3;
        this.f2717c = dVar;
        this.f2718d = i6;
    }

    @Override // w5.a
    public final void a() {
        try {
            z zVar = this.f2719e.f2737j;
            okio.d dVar = this.f2717c;
            int i3 = this.f2718d;
            zVar.getClass();
            dVar.skip(i3);
            this.f2719e.f2746t.x(this.f2716b, ErrorCode.CANCEL);
            synchronized (this.f2719e) {
                this.f2719e.f2748v.remove(Integer.valueOf(this.f2716b));
            }
        } catch (IOException unused) {
        }
    }
}
