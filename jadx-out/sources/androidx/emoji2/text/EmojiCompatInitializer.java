package androidx.emoji2.text;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.ProcessLifecycleInitializer;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class EmojiCompatInitializer implements k1.b {
    @Override // k1.b
    public final List a() {
        return Collections.singletonList(ProcessLifecycleInitializer.class);
    }

    @Override // k1.b
    public final Object b(Context context) {
        Object objB;
        s sVar = new s(new n(context));
        sVar.f1585a = 1;
        if (k.f1589j == null) {
            synchronized (k.f1588i) {
                try {
                    if (k.f1589j == null) {
                        k.f1589j = new k(sVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        k1.a aVarC = k1.a.c(context);
        aVarC.getClass();
        synchronized (k1.a.f8881e) {
            try {
                objB = aVarC.f8882a.get(ProcessLifecycleInitializer.class);
                if (objB == null) {
                    objB = aVarC.b(ProcessLifecycleInitializer.class, new HashSet());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        final androidx.lifecycle.m lifecycle = ((androidx.lifecycle.r) objB).getLifecycle();
        lifecycle.a(new androidx.lifecycle.e(this) { // from class: androidx.emoji2.text.EmojiCompatInitializer.1
            @Override // androidx.lifecycle.e
            public final void a() {
                (Build.VERSION.SDK_INT >= 28 ? b.a(Looper.getMainLooper()) : new Handler(Looper.getMainLooper())).postDelayed(new o(0), 500L);
                lifecycle.b(this);
            }
        });
        return Boolean.TRUE;
    }
}
