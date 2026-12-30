package e0;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.FontVariationAxis;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class j extends h {
    public final Class m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Constructor f8391n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Method f8392o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Method f8393p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Method f8394q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final Method f8395r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final Method f8396s;

    public j() throws NoSuchMethodException {
        Method methodE0;
        Constructor<?> constructor;
        Method methodD0;
        Method method;
        Method method2;
        Method method3;
        Class<?> cls = null;
        try {
            Class<?> cls2 = Class.forName("android.graphics.FontFamily");
            constructor = cls2.getConstructor(null);
            methodD0 = d0(cls2);
            Class cls3 = Integer.TYPE;
            method = cls2.getMethod("addFontFromBuffer", ByteBuffer.class, cls3, FontVariationAxis[].class, cls3, cls3);
            method2 = cls2.getMethod("freeze", null);
            method3 = cls2.getMethod("abortCreation", null);
            methodE0 = e0(cls2);
            cls = cls2;
        } catch (ClassNotFoundException | NoSuchMethodException e7) {
            Log.e("TypefaceCompatApi26Impl", "Unable to collect necessary methods for class ".concat(e7.getClass().getName()), e7);
            methodE0 = null;
            constructor = null;
            methodD0 = null;
            method = null;
            method2 = null;
            method3 = null;
        }
        this.m = cls;
        this.f8391n = constructor;
        this.f8392o = methodD0;
        this.f8393p = method;
        this.f8394q = method2;
        this.f8395r = method3;
        this.f8396s = methodE0;
    }

    public static Method d0(Class cls) {
        Class cls2 = Boolean.TYPE;
        Class cls3 = Integer.TYPE;
        return cls.getMethod("addFontFromAssetManager", AssetManager.class, String.class, cls3, cls2, cls3, cls3, cls3, FontVariationAxis[].class);
    }

    public final boolean a0(Context context, Object obj, String str, int i3, int i6, int i7, FontVariationAxis[] fontVariationAxisArr) {
        try {
            return ((Boolean) this.f8392o.invoke(obj, context.getAssets(), str, 0, Boolean.FALSE, Integer.valueOf(i3), Integer.valueOf(i6), Integer.valueOf(i7), fontVariationAxisArr)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Typeface b0(Object obj) {
        try {
            Object objNewInstance = Array.newInstance((Class<?>) this.m, 1);
            Array.set(objNewInstance, 0, obj);
            return (Typeface) this.f8396s.invoke(null, objNewInstance, -1, -1);
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return null;
        }
    }

    public final boolean c0(Object obj) {
        try {
            return ((Boolean) this.f8394q.invoke(obj, null)).booleanValue();
        } catch (IllegalAccessException | InvocationTargetException unused) {
            return false;
        }
    }

    public Method e0(Class cls) throws NoSuchMethodException {
        Class<?> cls2 = Array.newInstance((Class<?>) cls, 1).getClass();
        Class cls3 = Integer.TYPE;
        Method declaredMethod = Typeface.class.getDeclaredMethod("createFromFamiliesWithDefault", cls2, cls3, cls3);
        declaredMethod.setAccessible(true);
        return declaredMethod;
    }

    @Override // e0.h, m2.a
    public final Typeface j(Context context, d0.f fVar, Resources resources, int i3) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f8392o;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.j(context, fVar, resources, i3);
        }
        try {
            objNewInstance = this.f8391n.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            d0.g[] gVarArr = fVar.f8262a;
            int length = gVarArr.length;
            int i6 = 0;
            while (i6 < length) {
                d0.g gVar = gVarArr[i6];
                Context context2 = context;
                if (a0(context2, objNewInstance, gVar.f8263a, gVar.f8267e, gVar.f8264b, gVar.f8265c ? 1 : 0, FontVariationAxis.fromFontVariationSettings(gVar.f8266d))) {
                    i6++;
                    context = context2;
                } else {
                    try {
                        this.f8395r.invoke(objNewInstance, null);
                    } catch (IllegalAccessException | InvocationTargetException unused2) {
                    }
                }
            }
            if (c0(objNewInstance)) {
                return b0(objNewInstance);
            }
        }
        return null;
    }

    @Override // e0.h, m2.a
    public final Typeface k(Context context, k0.g[] gVarArr, int i3) throws IOException {
        Object objNewInstance;
        Typeface typefaceB0;
        boolean zBooleanValue;
        if (gVarArr.length >= 1) {
            Method method = this.f8392o;
            if (method == null) {
                Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
            }
            try {
                if (method != null) {
                    HashMap map = new HashMap();
                    for (k0.g gVar : gVarArr) {
                        if (gVar.f8878e == 0) {
                            Uri uri = gVar.f8874a;
                            if (!map.containsKey(uri)) {
                                map.put(uri, no.nordicsemi.android.support.v18.scanner.b.N(context, uri));
                            }
                        }
                    }
                    Map mapUnmodifiableMap = Collections.unmodifiableMap(map);
                    try {
                        objNewInstance = this.f8391n.newInstance(null);
                    } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
                        objNewInstance = null;
                    }
                    if (objNewInstance != null) {
                        int length = gVarArr.length;
                        int i6 = 0;
                        boolean z4 = false;
                        while (true) {
                            Method method2 = this.f8395r;
                            if (i6 >= length) {
                                if (!z4) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                if (!c0(objNewInstance) || (typefaceB0 = b0(objNewInstance)) == null) {
                                    break;
                                    break;
                                }
                                return Typeface.create(typefaceB0, i3);
                            }
                            k0.g gVar2 = gVarArr[i6];
                            ByteBuffer byteBuffer = (ByteBuffer) mapUnmodifiableMap.get(gVar2.f8874a);
                            if (byteBuffer != null) {
                                try {
                                    zBooleanValue = ((Boolean) this.f8393p.invoke(objNewInstance, byteBuffer, Integer.valueOf(gVar2.f8875b), null, Integer.valueOf(gVar2.f8876c), Integer.valueOf(gVar2.f8877d ? 1 : 0))).booleanValue();
                                } catch (IllegalAccessException | InvocationTargetException unused2) {
                                    zBooleanValue = false;
                                }
                                if (!zBooleanValue) {
                                    method2.invoke(objNewInstance, null);
                                    break;
                                }
                                z4 = true;
                            }
                            i6++;
                            z4 = z4;
                        }
                    }
                } else {
                    k0.g gVarT = t(i3, gVarArr);
                    ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(gVarT.f8874a, "r", null);
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        try {
                            Typeface typefaceBuild = new Typeface.Builder(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).setWeight(gVarT.f8876c).setItalic(gVarT.f8877d).build();
                            parcelFileDescriptorOpenFileDescriptor.close();
                            return typefaceBuild;
                        } catch (Throwable th) {
                            try {
                                parcelFileDescriptorOpenFileDescriptor.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    }
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                        parcelFileDescriptorOpenFileDescriptor.close();
                        return null;
                    }
                }
            } catch (IOException | IllegalAccessException | InvocationTargetException unused3) {
            }
        }
        return null;
    }

    @Override // m2.a
    public final Typeface m(Context context, Resources resources, int i3, String str, int i6) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Object objNewInstance;
        Method method = this.f8392o;
        if (method == null) {
            Log.w("TypefaceCompatApi26Impl", "Unable to collect necessary private methods. Fallback to legacy implementation.");
        }
        if (method == null) {
            return super.m(context, resources, i3, str, i6);
        }
        try {
            objNewInstance = this.f8391n.newInstance(null);
        } catch (IllegalAccessException | InstantiationException | InvocationTargetException unused) {
            objNewInstance = null;
        }
        if (objNewInstance != null) {
            if (!a0(context, objNewInstance, str, 0, -1, -1, null)) {
                try {
                    this.f8395r.invoke(objNewInstance, null);
                } catch (IllegalAccessException | InvocationTargetException unused2) {
                }
            } else if (c0(objNewInstance)) {
                return b0(objNewInstance);
            }
        }
        return null;
    }
}
