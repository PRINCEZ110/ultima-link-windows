package androidx.lifecycle;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public final class ProcessLifecycleInitializer implements k1.b {
    @Override // k1.b
    public final List a() {
        return EmptyList.f8888a;
    }

    @Override // k1.b
    public final Object b(Context context) {
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        k1.a aVarC = k1.a.c(context);
        s5.d.d(aVarC, "getInstance(context)");
        if (!aVarC.f8883b.contains(ProcessLifecycleInitializer.class)) {
            throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
        }
        if (!o.f1942a.getAndSet(true)) {
            Context applicationContext = context.getApplicationContext();
            s5.d.c(applicationContext, "null cannot be cast to non-null type android.app.Application");
            ((Application) applicationContext).registerActivityLifecycleCallbacks(new n());
        }
        d0 d0Var = d0.f1910i;
        d0Var.getClass();
        d0Var.f1915e = new Handler();
        d0Var.f.e(Lifecycle$Event.ON_CREATE);
        Context applicationContext2 = context.getApplicationContext();
        s5.d.c(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        ((Application) applicationContext2).registerActivityLifecycleCallbacks(new c0(d0Var));
        return d0Var;
    }
}
