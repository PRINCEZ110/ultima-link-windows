package com.airbnb.lottie;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Typeface;
import android.util.Base64;
import com.bluetrum.fota.OtaConstants;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f3043a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashSet f3044b = new HashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f3045c = {80, 75, 3, 4};

    public static c0 a(final String str, Callable callable) {
        j jVar = str == null ? null : (j) w1.g.f10728b.f10729a.a(str);
        if (jVar != null) {
            return new c0(new l(1, jVar), false);
        }
        HashMap map = f3043a;
        if (str != null && map.containsKey(str)) {
            return (c0) map.get(str);
        }
        c0 c0Var = new c0(callable, false);
        if (str != null) {
            final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            final int i3 = 0;
            c0Var.b(new y() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.y
                public final void onResult(Object obj) {
                    switch (i3) {
                        case 0:
                            HashMap map2 = o.f3043a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                o.h();
                            }
                            break;
                        default:
                            HashMap map3 = o.f3043a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                o.h();
                            }
                            break;
                    }
                }
            });
            final int i6 = 1;
            c0Var.a(new y() { // from class: com.airbnb.lottie.m
                @Override // com.airbnb.lottie.y
                public final void onResult(Object obj) {
                    switch (i6) {
                        case 0:
                            HashMap map2 = o.f3043a;
                            map2.remove(str);
                            atomicBoolean.set(true);
                            if (map2.size() == 0) {
                                o.h();
                            }
                            break;
                        default:
                            HashMap map3 = o.f3043a;
                            map3.remove(str);
                            atomicBoolean.set(true);
                            if (map3.size() == 0) {
                                o.h();
                            }
                            break;
                    }
                }
            });
            if (!atomicBoolean.get()) {
                map.put(str, c0Var);
                if (map.size() == 1) {
                    h();
                }
            }
        }
        return c0Var;
    }

    public static a0 b(Context context, String str, String str2) {
        try {
            if (!str.endsWith(".zip") && !str.endsWith(".lottie")) {
                return c(context.getAssets().open(str), str2);
            }
            return f(context, new ZipInputStream(context.getAssets().open(str)), str2);
        } catch (IOException e7) {
            return new a0((Throwable) e7);
        }
    }

    public static a0 c(InputStream inputStream, String str) {
        try {
            Logger logger = okio.j.f9646a;
            okio.u uVar = new okio.u();
            if (inputStream == null) {
                throw new IllegalArgumentException("in == null");
            }
            okio.o oVar = new okio.o(new okio.b(uVar, inputStream));
            String[] strArr = com.airbnb.lottie.parser.moshi.a.f3059e;
            a0 a0VarD = d(new com.airbnb.lottie.parser.moshi.b(oVar), str, true);
            d2.g.b(inputStream);
            return a0VarD;
        } catch (Throwable th) {
            d2.g.b(inputStream);
            throw th;
        }
    }

    public static a0 d(com.airbnb.lottie.parser.moshi.b bVar, String str, boolean z4) {
        try {
            j jVarA = b2.t.a(bVar);
            if (str != null) {
                w1.g.f10728b.f10729a.b(str, jVarA);
            }
            return new a0(jVarA);
        } catch (Exception e7) {
            return new a0((Throwable) e7);
        } finally {
            if (z4) {
                d2.g.b(bVar);
            }
        }
    }

    public static a0 e(Context context, int i3, String str) {
        Boolean bool;
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i3);
            Logger logger = okio.j.f9646a;
            okio.u uVar = new okio.u();
            if (inputStreamOpenRawResource == null) {
                throw new IllegalArgumentException("in == null");
            }
            okio.o oVar = new okio.o(new okio.b(uVar, inputStreamOpenRawResource));
            try {
                okio.o oVar2 = new okio.o(new okio.l(oVar));
                byte[] bArr = f3045c;
                int length = bArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        oVar2.close();
                        bool = Boolean.TRUE;
                        break;
                    }
                    if (oVar2.readByte() != bArr[i6]) {
                        bool = Boolean.FALSE;
                        break;
                    }
                    i6++;
                }
            } catch (Exception unused) {
                d2.c.f8325a.getClass();
                bool = Boolean.FALSE;
            } catch (NoSuchMethodError unused2) {
                bool = Boolean.FALSE;
            }
            return bool.booleanValue() ? f(context, new ZipInputStream(new okio.n(oVar)), str) : c(new okio.n(oVar), str);
        } catch (Resources.NotFoundException e7) {
            return new a0((Throwable) e7);
        }
    }

    public static a0 f(Context context, ZipInputStream zipInputStream, String str) {
        try {
            return g(context, zipInputStream, str);
        } finally {
            d2.g.b(zipInputStream);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x0110 A[Catch: IOException -> 0x02bd, TryCatch #4 {IOException -> 0x02bd, blocks: (B:3:0x000a, B:6:0x0014, B:8:0x0020, B:56:0x0140, B:9:0x0025, B:11:0x0031, B:12:0x0036, B:14:0x0042, B:15:0x0065, B:18:0x006f, B:20:0x0077, B:22:0x007f, B:25:0x0089, B:27:0x0091, B:30:0x009a, B:31:0x009f, B:51:0x0106, B:53:0x0110, B:54:0x012d, B:50:0x00e5, B:55:0x0131, B:32:0x00bd, B:41:0x00d6, B:49:0x00e4, B:48:0x00e1, B:45:0x00dc, B:34:0x00c4, B:35:0x00c6, B:37:0x00cd, B:40:0x00d3), top: B:130:0x000a, inners: #3 }] */
    /* JADX WARN: Instruction removed from duplicated block: B:53:0x0110, please report this as an issue */
    public static a0 g(Context context, ZipInputStream zipInputStream, String str) {
        x xVar;
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        try {
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            j jVar = null;
            while (nextEntry != null) {
                String name = nextEntry.getName();
                if (name.contains("__MACOSX")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().equalsIgnoreCase("manifest.json")) {
                    zipInputStream.closeEntry();
                } else if (nextEntry.getName().contains(".json")) {
                    Logger logger = okio.j.f9646a;
                    okio.o oVar = new okio.o(new okio.b(new okio.u(), zipInputStream));
                    String[] strArr = com.airbnb.lottie.parser.moshi.a.f3059e;
                    jVar = (j) d(new com.airbnb.lottie.parser.moshi.b(oVar), null, false).f2966a;
                } else if (name.contains(".png") || name.contains(".webp") || name.contains(".jpg") || name.contains(".jpeg")) {
                    String[] strArrSplit = name.split("/");
                    map.put(strArrSplit[strArrSplit.length - 1], BitmapFactory.decodeStream(zipInputStream));
                } else if (name.contains(".ttf") || name.contains(".otf")) {
                    String[] strArrSplit2 = name.split("/");
                    String str2 = strArrSplit2[strArrSplit2.length - 1];
                    String str3 = str2.split("\\.")[0];
                    File file = new File(context.getCacheDir(), str2);
                    new FileOutputStream(file);
                    try {
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            byte[] bArr = new byte[OtaConstants.DEFAULT_BLOCK_SIZE];
                            while (true) {
                                int i3 = zipInputStream.read(bArr);
                                if (i3 == -1) {
                                    break;
                                }
                                fileOutputStream.write(bArr, 0, i3);
                            }
                            fileOutputStream.flush();
                            fileOutputStream.close();
                        } catch (Throwable th) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        d2.c.c("Unable to save font " + str3 + " to the temporary file: " + str2 + ". ", th3);
                        Typeface typefaceCreateFromFile = Typeface.createFromFile(file);
                        if (!file.delete()) {
                            d2.c.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                        }
                        map2.put(str3, typefaceCreateFromFile);
                        nextEntry = zipInputStream.getNextEntry();
                    }
                    Typeface typefaceCreateFromFile2 = Typeface.createFromFile(file);
                    if (!file.delete()) {
                        d2.c.b("Failed to delete temp font file " + file.getAbsolutePath() + ".");
                    }
                    map2.put(str3, typefaceCreateFromFile2);
                } else {
                    zipInputStream.closeEntry();
                }
                nextEntry = zipInputStream.getNextEntry();
            }
            if (jVar == null) {
                return new a0((Throwable) new IllegalArgumentException("Unable to parse composition"));
            }
            for (Map.Entry entry : map.entrySet()) {
                String str4 = (String) entry.getKey();
                Iterator it = jVar.f2988d.values().iterator();
                do {
                    if (!it.hasNext()) {
                        xVar = null;
                        break;
                    }
                    xVar = (x) it.next();
                } while (!xVar.f3112c.equals(str4));
                if (xVar != null) {
                    Bitmap bitmap = (Bitmap) entry.getValue();
                    int i6 = xVar.f3110a;
                    int i7 = xVar.f3111b;
                    com.blankj.utilcode.util.r rVar = d2.g.f8337a;
                    if (bitmap.getWidth() != i6 || bitmap.getHeight() != i7) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i6, i7, true);
                        bitmap.recycle();
                        bitmap = bitmapCreateScaledBitmap;
                    }
                    xVar.f3113d = bitmap;
                }
            }
            for (Map.Entry entry2 : map2.entrySet()) {
                boolean z4 = false;
                for (w1.c cVar : jVar.f2989e.values()) {
                    if (cVar.f10716a.equals(entry2.getKey())) {
                        cVar.f10719d = (Typeface) entry2.getValue();
                        z4 = true;
                    }
                }
                if (!z4) {
                    d2.c.b("Parsed font for " + ((String) entry2.getKey()) + " however it was not found in the animation.");
                }
            }
            if (map.isEmpty()) {
                Iterator it2 = jVar.f2988d.entrySet().iterator();
                while (it2.hasNext()) {
                    x xVar2 = (x) ((Map.Entry) it2.next()).getValue();
                    if (xVar2 == null) {
                        return null;
                    }
                    String str5 = xVar2.f3112c;
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inScaled = true;
                    options.inDensity = 160;
                    if (str5.startsWith("data:") && str5.indexOf("base64,") > 0) {
                        try {
                            byte[] bArrDecode = Base64.decode(str5.substring(str5.indexOf(44) + 1), 0);
                            xVar2.f3113d = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length, options);
                        } catch (IllegalArgumentException e7) {
                            d2.c.c("data URL did not have correct base64 format.", e7);
                            return null;
                        }
                    }
                }
            }
            for (Map.Entry entry3 : jVar.f2988d.entrySet()) {
                if (((x) entry3.getValue()).f3113d == null) {
                    return new a0((Throwable) new IllegalStateException("There is no image for ".concat(((x) entry3.getValue()).f3112c)));
                }
            }
            if (str != null) {
                w1.g.f10728b.f10729a.b(str, jVar);
            }
            return new a0(jVar);
        } catch (IOException e8) {
            return new a0((Throwable) e8);
        }
    }

    public static void h() {
        ArrayList arrayList = new ArrayList(f3044b);
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    public static String i(Context context, int i3) {
        StringBuilder sb = new StringBuilder("rawRes");
        sb.append((context.getResources().getConfiguration().uiMode & 48) == 32 ? "_night_" : "_day_");
        sb.append(i3);
        return sb.toString();
    }
}
