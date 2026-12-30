package z2;

import a0.u;
import a3.n;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.database.Cursor;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import androidx.appcompat.app.u0;
import androidx.databinding.w;
import androidx.databinding.x;
import androidx.databinding.y;
import androidx.room.s;
import com.google.android.gms.dynamite.DynamiteModule$DynamiteLoaderClassLoader;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.yscoco.ysappsystemlib.model.HttpCallback;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.lang.reflect.Field;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: loaded from: classes.dex */
public class e implements HttpCallback, androidx.databinding.e, d1.d, g5.f, o3.b, androidx.core.widget.l, v2.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static e f11142b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static e f11143c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f11144a;

    public /* synthetic */ e(int i3) {
        this.f11144a = i3;
    }

    public static u a(Context context, String[] strArr, String str) {
        String[] strArr2;
        ApplicationInfo applicationInfo = context.getApplicationInfo();
        String[] strArr3 = applicationInfo.splitSourceDirs;
        if (strArr3 == null || strArr3.length == 0) {
            strArr2 = new String[]{applicationInfo.sourceDir};
        } else {
            strArr2 = new String[strArr3.length + 1];
            strArr2[0] = applicationInfo.sourceDir;
            System.arraycopy(strArr3, 0, strArr2, 1, strArr3.length);
        }
        ZipFile zipFile = null;
        for (String str2 : strArr2) {
            int i3 = 0;
            while (true) {
                int i6 = i3 + 1;
                if (i3 >= 5) {
                    break;
                }
                try {
                    zipFile = new ZipFile(new File(str2), 1);
                    break;
                } catch (IOException unused) {
                    i3 = i6;
                }
            }
            if (zipFile != null) {
                int i7 = 0;
                while (true) {
                    int i8 = i7 + 1;
                    if (i7 >= 5) {
                        try {
                            zipFile.close();
                            break;
                        } catch (IOException unused2) {
                            break;
                        }
                    }
                    for (String str3 : strArr) {
                        StringBuilder sb = new StringBuilder("lib");
                        char c2 = File.separatorChar;
                        sb.append(c2);
                        sb.append(str3);
                        sb.append(c2);
                        sb.append(str);
                        String string = sb.toString();
                        u0.i("Looking for %s in APK %s...", string, str2);
                        ZipEntry entry = zipFile.getEntry(string);
                        if (entry != null) {
                            u uVar = new u(18, false);
                            uVar.f38b = zipFile;
                            uVar.f39c = entry;
                            return uVar;
                        }
                    }
                    i7 = i8;
                }
            }
        }
        return null;
    }

    public static void e(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int h(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (Throwable th) {
            n.w(th, new StringBuilder("getVersionName error "), "CodeLocator");
            return 0;
        }
    }

    public static String i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionName;
        } catch (Throwable th) {
            n.w(th, new StringBuilder("getVersionName error "), "CodeLocator");
            return null;
        }
    }

    public static final i k(PackageInfo packageInfo, i... iVarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr != null) {
            if (signatureArr.length != 1) {
                Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
                return null;
            }
            j jVar = new j(packageInfo.signatures[0].toByteArray());
            for (int i3 = 0; i3 < iVarArr.length; i3++) {
                if (iVarArr[i3].equals(jVar)) {
                    return iVarArr[i3];
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    /* JADX WARN: Code duplicated, block: B:24:0x003d  */
    /* JADX WARN: Code duplicated, block: B:26:0x004b A[RETURN] */
    public static final boolean l(PackageInfo packageInfo) {
        PackageInfo packageInfo2;
        boolean z4;
        i iVarK;
        if (packageInfo != null) {
            if ("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) {
                ApplicationInfo applicationInfo = packageInfo.applicationInfo;
                z4 = (applicationInfo == null || (applicationInfo.flags & 129) == 0) ? false : true;
                packageInfo2 = packageInfo;
            } else {
                packageInfo2 = packageInfo;
            }
            if (packageInfo != null && packageInfo2.signatures != null) {
                if (z4) {
                    iVarK = k(packageInfo2, k.f11155a);
                } else {
                    iVarK = k(packageInfo2, k.f11155a[0]);
                }
                if (iVarK != null) {
                    return true;
                }
            }
            return false;
        }
        packageInfo2 = null;
        z4 = true;
        if (packageInfo != null) {
            if (z4) {
                iVarK = k(packageInfo2, k.f11155a);
            } else {
                iVarK = k(packageInfo2, k.f11155a[0]);
            }
            if (iVarK != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.databinding.e
    public y b(x xVar, int i3, ReferenceQueue referenceQueue) {
        switch (this.f11144a) {
            case 4:
                return new w(xVar, i3, referenceQueue).f1545a;
            default:
                return (y) new a2.c(xVar, i3, referenceQueue).f68b;
        }
    }

    @Override // o3.b
    public int c(Context context, String str) {
        try {
            Class<?> clsLoadClass = context.getApplicationContext().getClassLoader().loadClass("com.google.android.gms.dynamite.descriptors." + str + ".ModuleDescriptor");
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (c3.m.g(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            Log.e("DynamiteModule", "Module descriptor id '" + String.valueOf(declaredField.get(null)) + "' didn't match expected id '" + str + "'");
            return 0;
        } catch (ClassNotFoundException unused) {
            Log.w("DynamiteModule", "Local module descriptor class for " + str + " not found.");
            return 0;
        } catch (Exception e7) {
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(e7.getMessage())));
            return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0181  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0 A[Catch: all -> 0x0037, TryCatch #11 {all -> 0x0037, blocks: (B:9:0x0027, B:11:0x0033, B:51:0x00b9, B:16:0x003c, B:18:0x0043, B:20:0x0049, B:25:0x0050, B:27:0x0054, B:30:0x005d, B:32:0x0065, B:35:0x006c, B:42:0x0098, B:43:0x00a0, B:38:0x0073, B:40:0x0079, B:41:0x008a, B:46:0x00a3, B:49:0x00a6, B:50:0x00b0, B:17:0x003f), top: B:146:0x0027, inners: #12 }] */
    @Override // o3.b
    public int d(Context context, String str, boolean z4) {
        Throwable th;
        RemoteException remoteException;
        int i3;
        Cursor cursor;
        try {
            synchronized (o3.d.class) {
                Boolean bool = o3.d.f9400c;
                boolean z6 = true;
                Cursor cursor2 = null;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteModule$DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            try {
                                ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                                if (classLoader == ClassLoader.getSystemClassLoader()) {
                                    bool = Boolean.FALSE;
                                } else if (classLoader != null) {
                                    try {
                                        o3.d.c(classLoader);
                                    } catch (DynamiteModule$LoadingException unused) {
                                    }
                                    bool = Boolean.TRUE;
                                } else {
                                    if (!o3.d.d(context)) {
                                        return 0;
                                    }
                                    if (o3.d.f9402e) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    } else {
                                        Boolean bool2 = Boolean.TRUE;
                                        if (bool2.equals(null)) {
                                            declaredField.set(null, ClassLoader.getSystemClassLoader());
                                            bool = Boolean.FALSE;
                                        } else {
                                            try {
                                                int iB = o3.d.b(context, str, z4, true);
                                                String str2 = o3.d.f9401d;
                                                if (str2 != null && !str2.isEmpty()) {
                                                    ClassLoader classLoaderU = o3.e.U();
                                                    if (classLoaderU == null) {
                                                        if (Build.VERSION.SDK_INT >= 29) {
                                                            o3.a.b();
                                                            String str3 = o3.d.f9401d;
                                                            c3.m.d(str3);
                                                            classLoaderU = o3.a.a(ClassLoader.getSystemClassLoader(), str3);
                                                        } else {
                                                            String str4 = o3.d.f9401d;
                                                            c3.m.d(str4);
                                                            classLoaderU = new o3.f(str4, ClassLoader.getSystemClassLoader());
                                                        }
                                                    }
                                                    o3.d.c(classLoaderU);
                                                    declaredField.set(null, classLoaderU);
                                                    o3.d.f9400c = bool2;
                                                    return iB;
                                                }
                                                return iB;
                                            } catch (DynamiteModule$LoadingException unused2) {
                                                declaredField.set(null, ClassLoader.getSystemClassLoader());
                                                bool = Boolean.FALSE;
                                            }
                                        }
                                    }
                                }
                                o3.d.f9400c = bool;
                            } catch (Throwable th2) {
                                throw th2;
                            }
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e7) {
                        Log.w("DynamiteModule", "Failed to load module via V2: " + e7.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return o3.d.b(context, str, z4, false);
                    } catch (DynamiteModule$LoadingException e8) {
                        Log.w("DynamiteModule", "Failed to retrieve remote module version: " + e8.getMessage());
                        return 0;
                    }
                }
                o3.h hVarE = o3.d.e(context);
                try {
                    if (hVarE == null) {
                        return 0;
                    }
                    try {
                        Parcel parcelA = hVarE.a(hVarE.f(), 6);
                        int i6 = parcelA.readInt();
                        parcelA.recycle();
                        if (i6 >= 3) {
                            ThreadLocal threadLocal = o3.d.f9404h;
                            o3.g gVar = (o3.g) threadLocal.get();
                            if (gVar != null && (cursor = gVar.f9415a) != null) {
                                return cursor.getInt(0);
                            }
                            Cursor cursor3 = (Cursor) n3.d.h(hVarE.k(new n3.d(context), str, z4, ((Long) o3.d.f9405i.get()).longValue()));
                            if (cursor3 != null) {
                                try {
                                    if (cursor3.moveToFirst()) {
                                        i3 = cursor3.getInt(0);
                                        if (i3 > 0) {
                                            o3.g gVar2 = (o3.g) threadLocal.get();
                                            if (gVar2 == null || gVar2.f9415a != null) {
                                                z6 = false;
                                            } else {
                                                gVar2.f9415a = cursor3;
                                            }
                                            cursor2 = z6 ? null : cursor3;
                                        }
                                        if (cursor2 != null) {
                                            cursor2.close();
                                        }
                                    }
                                } catch (RemoteException e9) {
                                    remoteException = e9;
                                    cursor2 = cursor3;
                                    Log.w("DynamiteModule", "Failed to retrieve remote module version: " + remoteException.getMessage());
                                    if (cursor2 == null) {
                                        return 0;
                                    }
                                    cursor2.close();
                                    return 0;
                                } catch (Throwable th3) {
                                    th = th3;
                                    cursor2 = cursor3;
                                    if (cursor2 == null) {
                                        throw th;
                                    }
                                    cursor2.close();
                                    throw th;
                                }
                            }
                            Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                            if (cursor3 == null) {
                                return 0;
                            }
                            cursor3.close();
                            return 0;
                        }
                        if (i6 == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                            n3.d dVar = new n3.d(context);
                            Parcel parcelF = hVarE.f();
                            q3.a.c(parcelF, dVar);
                            parcelF.writeString(str);
                            parcelF.writeInt(z4 ? 1 : 0);
                            Parcel parcelA2 = hVarE.a(parcelF, 5);
                            i3 = parcelA2.readInt();
                            parcelA2.recycle();
                        } else {
                            Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                            n3.d dVar2 = new n3.d(context);
                            Parcel parcelF2 = hVarE.f();
                            q3.a.c(parcelF2, dVar2);
                            parcelF2.writeString(str);
                            parcelF2.writeInt(z4 ? 1 : 0);
                            Parcel parcelA3 = hVarE.a(parcelF2, 3);
                            i3 = parcelA3.readInt();
                            parcelA3.recycle();
                        }
                        return i3;
                    } catch (RemoteException e10) {
                        remoteException = e10;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Throwable th5) {
            try {
                c3.m.d(context);
                throw th5;
            } catch (Exception e11) {
                Log.e("CrashUtils", "Error adding exception to DropBox!", e11);
                throw th5;
            }
        }
    }

    public i1.b f(u0 u0Var) {
        return new androidx.sqlite.db.framework.f((Context) u0Var.f422b, (String) u0Var.f423c, (s) u0Var.f424d);
    }

    public Signature[] g(PackageManager packageManager, String str) {
        return packageManager.getPackageInfo(str, 64).signatures;
    }

    public boolean j(String str) {
        if (str == null || !str.contains(".")) {
            return false;
        }
        try {
            Class<?> cls = Class.forName(str);
            Intent intent = new Intent(i2.c.e(), cls);
            if (Activity.class.isAssignableFrom(cls)) {
                i2.c.e().startActivity(intent);
                return true;
            }
            if (!Service.class.isAssignableFrom(cls)) {
                return true;
            }
            i2.c.e().startService(intent);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    @Override // v2.c
    public String m(Object obj) {
        int iIntValue = ((Integer) obj).intValue();
        return n.e(iIntValue, iIntValue < 10 ? "0" : "");
    }

    @Override // com.yscoco.ysappsystemlib.model.HttpCallback
    public void onFailure(int i3, String str) {
        com.blankj.utilcode.util.e.a("B-onFailure");
    }

    @Override // com.yscoco.ysappsystemlib.model.HttpCallback
    public void onSuccess(Object obj) {
        com.blankj.utilcode.util.e.a("B-onSuccess");
    }

    public e(int[] iArr, ValueAnimator valueAnimator) {
        this.f11144a = 11;
    }

    public e(r2.j jVar) {
        this.f11144a = 22;
    }

    @Override // d1.d
    public void o() {
    }

    @Override // d1.d
    public void q(int i3, Object obj) {
    }
}
