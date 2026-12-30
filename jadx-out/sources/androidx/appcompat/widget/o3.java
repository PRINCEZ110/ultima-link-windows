package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;

/* JADX INFO: loaded from: classes.dex */
public abstract class o3 extends ContextWrapper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f909a = null;

    public static void a(Context context) {
        if (context.getResources() instanceof q3) {
            return;
        }
        context.getResources();
        int i3 = e4.f769a;
    }
}
