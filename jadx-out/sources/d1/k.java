package d1;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q.h f8318a = new q.h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f8319b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static y4.f f8320c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? i.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static y4.f b() {
        y4.f fVar = new y4.f(14);
        f8320c = fVar;
        q.h hVar = f8318a;
        hVar.getClass();
        if (q.g.f.d(hVar, null, fVar)) {
            q.g.b(hVar);
        }
        return f8320c;
    }

    public static void c(Context context, boolean z4) {
        j jVarA;
        int i3;
        if (z4 || f8320c == null) {
            synchronized (f8319b) {
                if (!z4) {
                    try {
                        if (f8320c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                int i6 = Build.VERSION.SDK_INT;
                if (i6 >= 28 && i6 != 30) {
                    File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                    long length = file.length();
                    int i7 = 0;
                    boolean z6 = file.exists() && length > 0;
                    File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                    long length2 = file2.length();
                    boolean z7 = file2.exists() && length2 > 0;
                    try {
                        long jA = a(context);
                        File file3 = new File(context.getFilesDir(), "profileInstalled");
                        if (file3.exists()) {
                            try {
                                jVarA = j.a(file3);
                            } catch (IOException unused) {
                                b();
                                return;
                            }
                        } else {
                            jVarA = null;
                        }
                        if (jVarA != null && jVarA.f8316c == jA && (i3 = jVarA.f8315b) != 2) {
                            i7 = i3;
                        } else if (z6) {
                            i7 = 1;
                        } else if (z7) {
                            i7 = 2;
                        }
                        if (z4 && z7 && i7 != 1) {
                            i7 = 2;
                        }
                        if (jVarA != null && jVarA.f8315b == 2 && i7 == 1 && length < jVarA.f8317d) {
                            i7 = 3;
                        }
                        j jVar = new j(1, i7, jA, length2);
                        if (jVarA == null || !jVarA.equals(jVar)) {
                            try {
                                jVar.b(file3);
                            } catch (IOException unused2) {
                            }
                        }
                        b();
                        return;
                    } catch (PackageManager.NameNotFoundException unused3) {
                        b();
                        return;
                    }
                }
                b();
            }
        }
    }
}
