package k0;

import android.content.Context;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f8862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f8863c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2.i f8864d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f8865e;

    public /* synthetic */ c(String str, Context context, b2.i iVar, int i3, int i6) {
        this.f8861a = i6;
        this.f8862b = str;
        this.f8863c = context;
        this.f8864d = iVar;
        this.f8865e = i3;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.f8861a) {
            case 0:
                return f.a(this.f8862b, this.f8863c, this.f8864d, this.f8865e);
            default:
                try {
                    return f.a(this.f8862b, this.f8863c, this.f8864d, this.f8865e);
                } catch (Throwable unused) {
                    return new e(-3);
                }
        }
    }
}
