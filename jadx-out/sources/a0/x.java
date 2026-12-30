package a0;

import android.app.NotificationManager;
import android.content.Context;
import java.util.HashSet;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final NotificationManager f57a;

    static {
        new HashSet();
    }

    public x(Context context) {
        this.f57a = (NotificationManager) context.getSystemService("notification");
    }
}
