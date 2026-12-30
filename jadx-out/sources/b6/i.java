package b6;

import java.io.IOException;
import java.util.ArrayList;
import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class i extends w5.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f2713b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f2714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f2715d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, Object[] objArr, int i3, ArrayList arrayList) {
        super("OkHttp %s Push Request[%s]", objArr);
        this.f2715d = oVar;
        this.f2714c = i3;
    }

    @Override // w5.a
    public final void a() {
        switch (this.f2713b) {
            case 0:
                this.f2715d.f2737j.getClass();
                try {
                    this.f2715d.f2746t.x(this.f2714c, ErrorCode.CANCEL);
                    synchronized (this.f2715d) {
                        this.f2715d.f2748v.remove(Integer.valueOf(this.f2714c));
                        break;
                    }
                    return;
                } catch (IOException unused) {
                    return;
                }
            case 1:
                this.f2715d.f2737j.getClass();
                try {
                    this.f2715d.f2746t.x(this.f2714c, ErrorCode.CANCEL);
                    synchronized (this.f2715d) {
                        this.f2715d.f2748v.remove(Integer.valueOf(this.f2714c));
                        break;
                    }
                    return;
                } catch (IOException unused2) {
                    return;
                }
            default:
                this.f2715d.f2737j.getClass();
                synchronized (this.f2715d) {
                    this.f2715d.f2748v.remove(Integer.valueOf(this.f2714c));
                    break;
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, Object[] objArr, int i3, ArrayList arrayList, boolean z4) {
        super("OkHttp %s Push Headers[%s]", objArr);
        this.f2715d = oVar;
        this.f2714c = i3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(o oVar, Object[] objArr, int i3, ErrorCode errorCode) {
        super("OkHttp %s Push Reset[%s]", objArr);
        this.f2715d = oVar;
        this.f2714c = i3;
    }
}
