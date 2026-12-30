package k0;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p.k;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p.f f8870a = new p.f(16);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final ThreadPoolExecutor f8871b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f8872c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final k f8873d;

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 10000, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new i());
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f8871b = threadPoolExecutor;
        f8872c = new Object();
        f8873d = new k();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0020 A[EDGE_INSN: B:10:0x0020->B:24:0x003d BREAK  A[LOOP:0: B:17:0x002d->B:23:0x003a]] */
    public static e a(String str, Context context, b2.i iVar, int i3) {
        p.f fVar = f8870a;
        Typeface typeface = (Typeface) fVar.a(str);
        if (typeface != null) {
            return new e(typeface);
        }
        try {
            androidx.appcompat.app.i iVarA = b.a(context, iVar);
            g[] gVarArr = (g[]) iVarA.f362b;
            int i6 = iVarA.f361a;
            int i7 = 1;
            if (i6 != 0) {
                if (i6 != 1) {
                    i7 = -3;
                    break;
                }
                i7 = -2;
            } else if (gVarArr != null && gVarArr.length != 0) {
                i7 = 0;
                for (g gVar : gVarArr) {
                    int i8 = gVar.f8878e;
                    if (i8 != 0) {
                        if (i8 >= 0) {
                            i7 = i8;
                            break;
                        }
                        i7 = -3;
                        break;
                    }
                }
            }
            if (i7 != 0) {
                return new e(i7);
            }
            Typeface typefaceK = e0.g.f8380a.k(context, gVarArr, i3);
            if (typefaceK == null) {
                return new e(-3);
            }
            fVar.b(str, typefaceK);
            return new e(typefaceK);
        } catch (PackageManager.NameNotFoundException unused) {
            return new e(-1);
        }
    }
}
