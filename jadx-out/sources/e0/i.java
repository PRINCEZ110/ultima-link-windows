package e0;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.net.Uri;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class i extends m2.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Class f8387h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Constructor f8388i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Method f8389j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Method f8390k;

    static {
        Class<?> cls;
        Method method;
        Method method2;
        Constructor<?> constructor = null;
        try {
            cls = Class.forName("android.graphics.FontFamily");
            Constructor<?> constructor2 = cls.getConstructor(null);
            Class cls2 = Integer.TYPE;
            method2 = cls.getMethod("addFontWeightStyle", ByteBuffer.class, cls2, List.class, cls2, Boolean.TYPE);
            method = Typeface.class.getMethod("createFromFamiliesWithDefault", Array.newInstance(cls, 1).getClass());
            constructor = constructor2;
        } catch (ClassNotFoundException | NoSuchMethodException e7) {
            Log.e("TypefaceCompatApi24Impl", e7.getClass().getName(), e7);
            cls = null;
            method = null;
            method2 = null;
        }
        f8388i = constructor;
        f8387h = cls;
        f8389j = method2;
        f8390k = method;
    }

    public static boolean Y(Object obj, ByteBuffer byteBuffer, int i3, int i6, boolean z4) {
        try {
            return ((Boolean) f8389j.invoke(obj, byteBuffer, Integer.valueOf(i3), null, Integer.valueOf(i6), Boolean.valueOf(z4))).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public static Typeface Z(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) f8387h, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) f8390k.invoke(null, objNewInstance);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    @Override // m2.a
    public final Typeface j(Context context, d0.f fVar, Resources resources, int i3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        MappedByteBuffer map;
        try {
            objNewInstance = f8388i.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            for (d0.g gVar : fVar.f8262a) {
                int i6 = gVar.f;
                File fileI = no.nordicsemi.android.support.v18.scanner.b.I(context);
                if (fileI != null) {
                    try {
                        if (no.nordicsemi.android.support.v18.scanner.b.l(fileI, resources, i6)) {
                            try {
                                FileInputStream fileInputStream = new FileInputStream(fileI);
                                try {
                                    FileChannel channel = fileInputStream.getChannel();
                                    map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                                    fileInputStream.close();
                                    fileI.delete();
                                } catch (Throwable th) {
                                    try {
                                        fileInputStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } catch (IOException unused2) {
                                map = null;
                            }
                        } else {
                            fileI.delete();
                        }
                        if (map != null && Y(objNewInstance, map, gVar.f8267e, gVar.f8264b, gVar.f8265c)) {
                        }
                    } catch (Throwable th3) {
                        fileI.delete();
                        throw th3;
                    }
                }
                map = null;
                if (map != null) {
                }
            }
            return Z(objNewInstance);
        }
        return null;
    }

    @Override // m2.a
    public final Typeface k(Context context, k0.g[] gVarArr, int i3) {
        Object objNewInstance;
        try {
            objNewInstance = f8388i.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            p.k kVar = new p.k();
            for (k0.g gVar : gVarArr) {
                Uri uri = gVar.f8874a;
                ByteBuffer byteBufferN = (ByteBuffer) kVar.getOrDefault(uri, null);
                if (byteBufferN == null) {
                    byteBufferN = no.nordicsemi.android.support.v18.scanner.b.N(context, uri);
                    kVar.put(uri, byteBufferN);
                }
                if (byteBufferN != null && Y(objNewInstance, byteBufferN, gVar.f8875b, gVar.f8876c, gVar.f8877d)) {
                }
            }
            Typeface typefaceZ = Z(objNewInstance);
            if (typefaceZ != null) {
                return Typeface.create(typefaceZ, i3);
            }
        }
        return null;
    }
}
