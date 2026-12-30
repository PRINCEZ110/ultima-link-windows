package e0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.system.OsConstants;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public class h extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Class f8382h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static Constructor f8383i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Method f8384j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static Method f8385k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static boolean f8386l = false;

    public static boolean Y(Object obj, String str, int i3, boolean z4) throws NoSuchMethodException {
        Z();
        try {
            return ((Boolean) f8384j.invoke(obj, str, Integer.valueOf(i3), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException e7) {
            throw new RuntimeException(e7);
        }
    }

    public static void Z() throws NoSuchMethodException {
        Method method;
        Class<?> cls;
        Method method2;
        if (f8386l) {
            return;
        }
        f8386l = true;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            method2 = cls.getMethod("addFontWeightStyle", String.class, Integer.TYPE, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e7) {
            Log.e("TypefaceCompatApi21Impl", e7.getClass().getName(), e7);
            method = null;
            cls = null;
            method2 = null;
        }
        f8383i = constructor;
        f8382h = cls;
        f8384j = method2;
        f8385k = method;
    }

    @Override // m2.a
    public Typeface j(Context context, d0.f fVar, Resources resources, int i3) throws NoSuchMethodException {
        Z();
        try {
            Object objNewInstance = f8383i.newInstance(null);
            for (d0.g gVar : fVar.f8262a) {
                File fileI = no.nordicsemi.android.support.v18.scanner.b.I(context);
                if (fileI == null) {
                    return null;
                }
                try {
                    if (!no.nordicsemi.android.support.v18.scanner.b.l(fileI, resources, gVar.f)) {
                        return null;
                    }
                    if (!Y(objNewInstance, fileI.getPath(), gVar.f8264b, gVar.f8265c)) {
                        return null;
                    }
                    fileI.delete();
                } catch (RuntimeException unused) {
                    return null;
                } finally {
                    fileI.delete();
                }
            }
            Z();
            try {
                Object objNewInstance2 = Array.newInstance((Class<?>) f8382h, 1);
                Array.set(objNewInstance2, 0, objNewInstance);
                return (Typeface) f8385k.invoke(null, objNewInstance2);
            } catch (IllegalAccessException | InvocationTargetException e7) {
                throw new RuntimeException(e7);
            }
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException e8) {
            throw new RuntimeException(e8);
        }
    }

    @Override // m2.a
    public Typeface k(Context context, k0.g[] gVarArr, int i3) {
        File file;
        if (gVarArr.length >= 1) {
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(t(i3, gVarArr).f8874a, "r", null);
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    try {
                        try {
                            String str = Os.readlink("/proc/self/fd/" + parcelFileDescriptorOpenFileDescriptor.getFd());
                            file = OsConstants.S_ISREG(Os.stat(str).st_mode) ? new File(str) : null;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (ErrnoException unused) {
                    }
                    if (file != null && file.canRead()) {
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceCreateFromFile;
                    }
                    FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                    try {
                        Typeface typefaceL = l(context, fileInputStream);
                        fileInputStream.close();
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return typefaceL;
                    } catch (Throwable th3) {
                        try {
                            fileInputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                }
                if (parcelFileDescriptorOpenFileDescriptor != null) {
                    parcelFileDescriptorOpenFileDescriptor.close();
                    return null;
                }
            } catch (IOException unused2) {
            }
        }
        return null;
    }
}
