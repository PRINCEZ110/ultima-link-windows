package com.airbnb.lottie;

import android.content.Context;
import android.util.Pair;
import com.airbnb.lottie.network.FileExtension;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.util.concurrent.Callable;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements Callable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f2998a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f2999b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f3000c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f3001d;

    public /* synthetic */ k(Context context, String str, String str2, int i3) {
        this.f2998a = i3;
        this.f2999b = context;
        this.f3000c = str;
        this.f3001d = str2;
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00b2  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [a2.c] */
    /* JADX WARN: Type inference failed for: r1v10, types: [com.airbnb.lottie.a0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.airbnb.lottie.a0] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.airbnb.lottie.a0] */
    /* JADX WARN: Type inference failed for: r1v5 */
    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
        j jVar;
        Throwable th;
        a0 a0Var;
        Object obj;
        Pair pair;
        a2.b bVar;
        switch (this.f2998a) {
            case 0:
                Context context = this.f2999b;
                String str = this.f3000c;
                String str2 = this.f3001d;
                a2.c cVar = u3.f.f10530j;
                if (cVar == null) {
                    synchronized (a2.c.class) {
                        try {
                            cVar = u3.f.f10530j;
                            if (cVar == null) {
                                Context applicationContext = context.getApplicationContext();
                                a2.b bVar2 = u3.f.f10531k;
                                if (bVar2 == null) {
                                    synchronized (a2.b.class) {
                                        try {
                                            bVar = u3.f.f10531k;
                                            if (bVar == null) {
                                                bVar = new a2.b(0, new c(applicationContext));
                                                u3.f.f10531k = bVar;
                                            }
                                        } catch (Throwable th2) {
                                            throw th2;
                                        }
                                        break;
                                    }
                                    bVar2 = bVar;
                                }
                                cVar = new a2.c(bVar2, new y4.f(3));
                                u3.f.f10530j = cVar;
                            }
                        } catch (Throwable th3) {
                            throw th3;
                        }
                    }
                }
                ?? a0Var2 = cVar;
                FileExtension fileExtension = FileExtension.ZIP;
                boolean z4 = false;
                a2.a aVar = null;
                if (str2 != null) {
                    a2.b bVar3 = (a2.b) a0Var2.f68b;
                    try {
                        File fileX = bVar3.x();
                        FileExtension fileExtension2 = FileExtension.JSON;
                        File file = new File(fileX, a2.b.v(str, fileExtension2, false));
                        if (!file.exists()) {
                            file = new File(bVar3.x(), a2.b.v(str, fileExtension, false));
                            if (!file.exists()) {
                                file = null;
                            }
                        }
                        if (file == null) {
                            pair = null;
                        } else {
                            FileInputStream fileInputStream = new FileInputStream(file);
                            if (file.getAbsolutePath().endsWith(".zip")) {
                                fileExtension2 = fileExtension;
                            }
                            file.getAbsolutePath();
                            d2.c.a();
                            pair = new Pair(fileExtension2, fileInputStream);
                        }
                    } catch (FileNotFoundException unused) {
                    }
                    if (pair == null) {
                        jVar = null;
                    } else {
                        FileExtension fileExtension3 = (FileExtension) pair.first;
                        InputStream inputStream = (InputStream) pair.second;
                        Object obj2 = (fileExtension3 == fileExtension ? o.f(context, new ZipInputStream(inputStream), str2) : o.c(inputStream, str2)).f2966a;
                        if (obj2 != null) {
                            jVar = (j) obj2;
                        } else {
                            jVar = null;
                        }
                    }
                } else {
                    jVar = null;
                }
                if (jVar == null) {
                    d2.c.a();
                    d2.c.a();
                    try {
                        try {
                            try {
                                a2.a aVarJ = y4.f.j(str);
                                try {
                                    HttpURLConnection httpURLConnection = aVarJ.f63a;
                                    try {
                                        if (httpURLConnection.getResponseCode() / 100 == 2) {
                                            z4 = true;
                                        }
                                    } catch (IOException unused2) {
                                    }
                                    if (z4) {
                                        a0 a0VarW = a0Var2.w(context, str, httpURLConnection.getInputStream(), httpURLConnection.getContentType(), str2);
                                        Object obj3 = a0VarW.f2966a;
                                        d2.c.a();
                                        a0Var = a0VarW;
                                    } else {
                                        a0Var = new a0((Throwable) new IllegalArgumentException(aVarJ.b()));
                                    }
                                    aVarJ.close();
                                    a0Var2 = a0Var;
                                } catch (Exception e7) {
                                    e = e7;
                                    aVar = aVarJ;
                                    a0Var2 = new a0((Throwable) e);
                                    if (aVar != null) {
                                        aVar.close();
                                        a0Var2 = a0Var2;
                                    }
                                    if (str2 != null) {
                                        w1.g.f10728b.f10729a.b(str2, (j) obj);
                                    }
                                    return a0Var2;
                                } catch (Throwable th4) {
                                    th = th4;
                                    aVar = aVarJ;
                                    if (aVar == null) {
                                        throw th;
                                    }
                                    try {
                                        aVar.close();
                                        throw th;
                                    } catch (IOException e8) {
                                        d2.c.c("LottieFetchResult close failed ", e8);
                                        throw th;
                                    }
                                }
                            } catch (IOException e9) {
                                d2.c.c("LottieFetchResult close failed ", e9);
                            }
                        } catch (Exception e10) {
                            e = e10;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                    break;
                } else {
                    a0Var2 = new a0(jVar);
                }
                if (str2 != null && (obj = a0Var2.f2966a) != null) {
                    w1.g.f10728b.f10729a.b(str2, (j) obj);
                }
                return a0Var2;
            default:
                return o.b(this.f2999b, this.f3000c, this.f3001d);
        }
    }
}
