package m3;

import android.content.Context;
import androidx.emoji2.text.n;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final b f9052b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public n f9053a;

    static {
        b bVar = new b();
        bVar.f9053a = null;
        f9052b = bVar;
    }

    public static n a(Context context) {
        n nVar;
        b bVar = f9052b;
        synchronized (bVar) {
            try {
                if (bVar.f9053a == null) {
                    if (context.getApplicationContext() != null) {
                        context = context.getApplicationContext();
                    }
                    bVar.f9053a = new n(context, false);
                }
                nVar = bVar.f9053a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return nVar;
    }
}
