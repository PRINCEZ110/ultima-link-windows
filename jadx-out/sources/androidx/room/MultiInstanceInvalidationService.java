package androidx.room;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class MultiInstanceInvalidationService extends Service {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f2350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2351b = new LinkedHashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final m f2352c = new m(this);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final l f2353d = new l(this);

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        s5.d.e(intent, "intent");
        return this.f2353d;
    }
}
