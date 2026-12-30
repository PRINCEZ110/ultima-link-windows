package androidx.activity;

import android.window.OnBackInvokedCallback;
import androidx.appcompat.app.g0;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class j implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f237b;

    public /* synthetic */ j(int i3, Object obj) {
        this.f236a = i3;
        this.f237b = obj;
    }

    @Override // android.window.OnBackInvokedCallback
    public final void onBackInvoked() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        switch (this.f236a) {
            case 0:
                ((Runnable) this.f237b).run();
                break;
            default:
                ((g0) this.f237b).F();
                break;
        }
    }
}
