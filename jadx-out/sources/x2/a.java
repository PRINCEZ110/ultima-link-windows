package x2;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ReentrantLock f10767c = new ReentrantLock();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static a f10768d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReentrantLock f10769a = new ReentrantLock();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SharedPreferences f10770b;

    public a(Context context) {
        this.f10770b = context.getSharedPreferences("com.google.android.gms.signin", 0);
    }

    public final String a(String str) {
        ReentrantLock reentrantLock = this.f10769a;
        reentrantLock.lock();
        try {
            return this.f10770b.getString(str, null);
        } finally {
            reentrantLock.unlock();
        }
    }
}
