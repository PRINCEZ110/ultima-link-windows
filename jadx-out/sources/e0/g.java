package e0;

import a0.u;
import a3.b0;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.appcompat.app.l0;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m2.a f8380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final p.f f8381b;

    static {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 29) {
            f8380a = new l();
        } else if (i3 >= 28) {
            f8380a = new k();
        } else if (i3 >= 26) {
            f8380a = new j();
        } else {
            Method method = i.f8389j;
            if (method == null) {
                Log.w("TypefaceCompatApi24Impl", "Unable to collect necessary private methods.Fallback to legacy implementation.");
            }
            if (method != null) {
                f8380a = new i();
            } else {
                f8380a = new h();
            }
        }
        f8381b = new p.f(16);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    /* JADX WARN: Multi-variable type inference failed */
    public static Typeface a(Context context, d0.e eVar, Resources resources, int i3, String str, int i6, int i7, d0.b bVar, boolean z4) {
        Typeface typefaceJ;
        Typeface typefaceCreate;
        int i8 = 11;
        int i9 = -3;
        if (eVar instanceof d0.h) {
            d0.h hVar = (d0.h) eVar;
            String str2 = hVar.f8271d;
            typefaceJ = null;
            boolean z6 = false;
            Object[] objArr = 0;
            Object[] objArr2 = 0;
            if (str2 == null || str2.isEmpty()) {
                typefaceCreate = null;
            } else {
                typefaceCreate = Typeface.create(str2, 0);
                Typeface typefaceCreate2 = Typeface.create(Typeface.DEFAULT, 0);
                if (typefaceCreate == null || typefaceCreate.equals(typefaceCreate2)) {
                    typefaceCreate = null;
                }
            }
            if (typefaceCreate != null) {
                if (bVar != null) {
                    new Handler(Looper.getMainLooper()).post(new l0(i8, bVar, typefaceCreate));
                }
                return typefaceCreate;
            }
            int i10 = 1;
            Object[] objArr3 = !z4 ? bVar != null : hVar.f8270c != 0;
            int i11 = z4 ? hVar.f8269b : -1;
            Handler handler = new Handler(Looper.getMainLooper());
            a2.b bVar2 = new a2.b(18, z6);
            bVar2.f65b = bVar;
            b2.i iVar = hVar.f8268a;
            u uVar = new u(21, bVar2, handler, objArr2 == true ? 1 : 0);
            int i12 = 8;
            if (objArr3 == true) {
                p.f fVar = k0.f.f8870a;
                String str3 = ((String) iVar.f) + "-" + i7;
                Typeface typeface = (Typeface) k0.f.f8870a.a(str3);
                if (typeface != null) {
                    handler.post(new a0.g(i12, bVar2, typeface));
                    typefaceJ = typeface;
                } else if (i11 == -1) {
                    k0.e eVarA = k0.f.a(str3, context, iVar, i7);
                    uVar.x(eVarA);
                    typefaceJ = eVarA.f8868a;
                } else {
                    try {
                        try {
                            k0.e eVar2 = (k0.e) k0.f.f8871b.submit(new k0.c(str3, context, iVar, i7, 0)).get(i11, TimeUnit.MILLISECONDS);
                            uVar.x(eVar2);
                            typefaceJ = eVar2.f8868a;
                        } catch (InterruptedException e7) {
                            throw e7;
                        } catch (ExecutionException e8) {
                            throw new RuntimeException(e8);
                        } catch (TimeoutException unused) {
                            throw new InterruptedException("timeout");
                        }
                    } catch (InterruptedException unused2) {
                        ((Handler) uVar.f39c).post(new a3.m(i9, 6, (a2.b) uVar.f38b));
                    }
                }
            } else {
                p.f fVar2 = k0.f.f8870a;
                String str4 = ((String) iVar.f) + "-" + i7;
                Typeface typeface2 = (Typeface) k0.f.f8870a.a(str4);
                if (typeface2 != null) {
                    handler.post(new a0.g(i12, bVar2, typeface2));
                    typefaceJ = typeface2;
                } else {
                    k0.d dVar = new k0.d(objArr == true ? 1 : 0, uVar);
                    synchronized (k0.f.f8872c) {
                        try {
                            p.k kVar = k0.f.f8873d;
                            ArrayList arrayList = (ArrayList) kVar.getOrDefault(str4, null);
                            if (arrayList != null) {
                                arrayList.add(dVar);
                            } else {
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(dVar);
                                kVar.put(str4, arrayList2);
                                k0.c cVar = new k0.c(str4, context, iVar, i7, 1);
                                ThreadPoolExecutor threadPoolExecutor = k0.f.f8871b;
                                k0.d dVar2 = new k0.d(i10, str4);
                                Handler handler2 = Looper.myLooper() == null ? new Handler(Looper.getMainLooper()) : new Handler();
                                b0 b0Var = new b0();
                                b0Var.f81b = cVar;
                                b0Var.f82c = dVar2;
                                b0Var.f83d = handler2;
                                threadPoolExecutor.execute(b0Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
        } else {
            typefaceJ = f8380a.j(context, (d0.f) eVar, resources, i7);
            if (bVar != null) {
                if (typefaceJ != null) {
                    new Handler(Looper.getMainLooper()).post(new l0(i8, bVar, typefaceJ));
                } else {
                    bVar.a(-3);
                }
            }
        }
        if (typefaceJ != null) {
            f8381b.b(b(resources, i3, str, i6, i7), typefaceJ);
        }
        return typefaceJ;
    }

    public static String b(Resources resources, int i3, String str, int i6, int i7) {
        return resources.getResourcePackageName(i3) + '-' + str + '-' + i6 + '-' + i3 + '-' + i7;
    }
}
