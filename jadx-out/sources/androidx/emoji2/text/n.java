package androidx.emoji2.text;

import android.content.Context;
import java.io.IOException;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import okhttp3.a0;

/* JADX INFO: loaded from: classes.dex */
public final class n implements j, okhttp3.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f1603a;

    public /* synthetic */ n(Context context, boolean z4) {
        this.f1603a = context;
    }

    @Override // androidx.emoji2.text.j
    public void a(no.nordicsemi.android.support.v18.scanner.b bVar) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("EmojiCompatInitializer"));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new l(this, bVar, threadPoolExecutor, 0));
    }

    @Override // okhttp3.e
    public void onResponse(okhttp3.d dVar, a0 a0Var) {
        com.bytedance.tools.codelocator.config.a aVar;
        Context context = this.f1603a;
        try {
            String strQ = a0Var.f9442g.q();
            if (!strQ.trim().isEmpty() && (aVar = (com.bytedance.tools.codelocator.config.a) o2.c.f9395a.fromJson(strQ, com.bytedance.tools.codelocator.config.a.class)) != null) {
                com.bytedance.tools.codelocator.config.a aVar2 = i2.c.f8641e;
                if (aVar2 == null) {
                    i2.c.f8641e = aVar;
                } else {
                    aVar2.n(aVar);
                }
                context.getSharedPreferences("CodeLocatorConfigFetcher", 0).edit().putString(m3.a.l(context) ? "key_fetch_config_debug" : "key_fetch_config_release", strQ).commit();
            }
            a0Var.close();
        } catch (Throwable unused) {
        }
    }

    public n(Context context) {
        this.f1603a = context.getApplicationContext();
    }

    @Override // okhttp3.e
    public void onFailure(okhttp3.d dVar, IOException iOException) {
    }
}
