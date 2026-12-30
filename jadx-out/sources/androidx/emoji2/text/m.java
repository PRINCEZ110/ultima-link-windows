package androidx.emoji2.text;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class m extends no.nordicsemi.android.support.v18.scanner.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ no.nordicsemi.android.support.v18.scanner.b f1601g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1602h;

    public m(no.nordicsemi.android.support.v18.scanner.b bVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f1601g = bVar;
        this.f1602h = threadPoolExecutor;
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void O(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1602h;
        try {
            this.f1601g.O(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // no.nordicsemi.android.support.v18.scanner.b
    public final void P(u uVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f1602h;
        try {
            this.f1601g.P(uVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
