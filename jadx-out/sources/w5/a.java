package w5;

import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public abstract class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10740a;

    public a(String str, Object... objArr) {
        byte[] bArr = c.f10743a;
        this.f10740a = String.format(Locale.US, str, objArr);
    }

    public abstract void a();

    @Override // java.lang.Runnable
    public final void run() {
        String name = Thread.currentThread().getName();
        Thread.currentThread().setName(this.f10740a);
        try {
            a();
        } finally {
            Thread.currentThread().setName(name);
        }
    }
}
