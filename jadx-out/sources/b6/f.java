package b6;

import java.io.IOException;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class f extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2705b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ErrorCode f2706c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f2707d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(o oVar, Object[] objArr, int i3, ErrorCode errorCode) {
        super("OkHttp %s stream %d", objArr);
        this.f2707d = oVar;
        this.f2705b = i3;
        this.f2706c = errorCode;
    }

    @Override // w5.a
    public final void a() {
        o oVar = this.f2707d;
        try {
            oVar.f2746t.x(this.f2705b, this.f2706c);
        } catch (IOException e7) {
            oVar.d(e7);
        }
    }
}
