package b6;

import okhttp3.internal.http2.ErrorCode;

/* JADX INFO: loaded from: classes.dex */
public final class k extends l {
    @Override // b6.l
    public final void b(v vVar) {
        vVar.c(ErrorCode.REFUSED_STREAM, null);
    }
}
