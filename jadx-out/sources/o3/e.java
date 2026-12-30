package o3;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Spanned;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EdgeEffect;
import android.widget.TextView;
import androidx.appcompat.app.u0;
import b2.m;
import b2.r;
import com.airbnb.lottie.j;
import com.blankj.utilcode.util.n;
import com.google.android.material.datepicker.e0;
import com.umeng.analytics.pro.bc;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.zip.GZIPOutputStream;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlSerializer;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static ClassLoader f9410a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Thread f9411b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Context f9412c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile String f9413d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f9414e;

    public static x0.b A(MappedByteBuffer mappedByteBuffer) throws IOException {
        long j2;
        ByteBuffer byteBufferDuplicate = mappedByteBuffer.duplicate();
        byteBufferDuplicate.order(ByteOrder.BIG_ENDIAN);
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
        int i3 = byteBufferDuplicate.getShort() & 65535;
        if (i3 > 100) {
            throw new IOException("Cannot read metadata.");
        }
        byteBufferDuplicate.position(byteBufferDuplicate.position() + 6);
        int i6 = 0;
        while (true) {
            if (i6 >= i3) {
                j2 = -1;
                break;
            }
            int i7 = byteBufferDuplicate.getInt();
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            j2 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 4);
            if (1835365473 == i7) {
                break;
            }
            i6++;
        }
        if (j2 != -1) {
            byteBufferDuplicate.position(byteBufferDuplicate.position() + ((int) (j2 - ((long) byteBufferDuplicate.position()))));
            byteBufferDuplicate.position(byteBufferDuplicate.position() + 12);
            long j5 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
            for (int i8 = 0; i8 < j5; i8++) {
                int i9 = byteBufferDuplicate.getInt();
                long j6 = ((long) byteBufferDuplicate.getInt()) & 4294967295L;
                byteBufferDuplicate.getInt();
                if (1164798569 == i9 || 1701669481 == i9) {
                    byteBufferDuplicate.position((int) (j6 + j2));
                    x0.b bVar = new x0.b();
                    byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
                    int iPosition = byteBufferDuplicate.position() + byteBufferDuplicate.getInt(byteBufferDuplicate.position());
                    bVar.f9094d = byteBufferDuplicate;
                    bVar.f9091a = iPosition;
                    int i10 = iPosition - byteBufferDuplicate.getInt(iPosition);
                    bVar.f9092b = i10;
                    bVar.f9093c = ((ByteBuffer) bVar.f9094d).getShort(i10);
                    return bVar;
                }
            }
        }
        throw new IOException("Cannot read metadata.");
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0045 A[EXC_TOP_SPLITTER, PHI: r2
  0x0045: PHI (r2v2 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:25:0x004e, B:21:0x0043] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String B(Context context) {
        String attributeValue = "";
        try {
            FileInputStream fileInputStreamOpenFileInput = context.openFileInput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            try {
                try {
                    XmlPullParser xmlPullParserNewPullParser = Xml.newPullParser();
                    xmlPullParserNewPullParser.setInput(fileInputStreamOpenFileInput, "UTF-8");
                    int depth = xmlPullParserNewPullParser.getDepth();
                    while (true) {
                        int next = xmlPullParserNewPullParser.next();
                        if (next != 1 && (next != 3 || xmlPullParserNewPullParser.getDepth() > depth)) {
                            if (next != 3 && next != 4 && xmlPullParserNewPullParser.getName().equals("locales")) {
                                attributeValue = xmlPullParserNewPullParser.getAttributeValue(null, "application_locales");
                                break;
                            }
                        } else {
                            break;
                        }
                    }
                    if (fileInputStreamOpenFileInput != null) {
                        try {
                            fileInputStreamOpenFileInput.close();
                        } catch (IOException unused) {
                        }
                    }
                } catch (IOException | XmlPullParserException unused2) {
                    Log.w("AppLocalesStorageHelper", "Reading app Locales : Unable to parse through file :androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                    if (fileInputStreamOpenFileInput != null) {
                        fileInputStreamOpenFileInput.close();
                    }
                }
                if (attributeValue.isEmpty()) {
                    context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
                } else {
                    Log.d("AppLocalesStorageHelper", "Reading app Locales : Locales read from file: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file , appLocales: ".concat(attributeValue));
                }
                return attributeValue;
            } catch (Throwable th) {
                if (fileInputStreamOpenFileInput != null) {
                    try {
                        fileInputStreamOpenFileInput.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (FileNotFoundException unused4) {
            Log.w("AppLocalesStorageHelper", "Reading app Locales : Locales record file not found: androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return "";
        }
    }

    public static TypedValue C(Context context, int i3) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i3, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    public static boolean D(Context context, int i3, boolean z4) {
        TypedValue typedValueC = C(context, i3);
        if (typedValueC == null || typedValueC.type != 18) {
            return z4;
        }
        return typedValueC.data != 0;
    }

    public static TypedValue E(Context context, int i3, String str) {
        TypedValue typedValueC = C(context, i3);
        if (typedValueC != null) {
            return typedValueC;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i3)));
    }

    public static void F(Context context, boolean z4) {
        if (context == null) {
            return;
        }
        try {
            f9414e = Boolean.valueOf(z4);
            SharedPreferences sharedPreferences = context.getSharedPreferences("AsyncBroadcastHelper", 0);
            if (sharedPreferences.getBoolean("key_enable_async_broadcast", false) == z4) {
                return;
            }
            sharedPreferences.edit().putBoolean("key_enable_async_broadcast", z4).apply();
        } catch (Throwable unused) {
        }
    }

    public static void G(TextView textView, String str) {
        CharSequence text = textView.getText();
        if (str != text) {
            if (str == null && text.length() == 0) {
                return;
            }
            if (!(str instanceof Spanned)) {
                if ((str == null) == (text == null)) {
                    if (str == null) {
                        return;
                    }
                    int length = str.length();
                    if (length == text.length()) {
                        for (int i3 = 0; i3 < length; i3++) {
                            if (str.charAt(i3) == text.charAt(i3)) {
                            }
                        }
                        return;
                    }
                }
            } else if (str.equals(text)) {
                return;
            }
            textView.setText(str);
        }
    }

    public static String H(int i3) {
        return h(Integer.toHexString(i3));
    }

    public static void I(View view) {
        Object tag = view.getTag(2131204499);
        Object tag2 = view.getTag(2131204497);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (tag instanceof SparseArray) {
                SparseArray sparseArray = (SparseArray) tag;
                for (int i3 = 0; i3 < sparseArray.size(); i3++) {
                    int iKeyAt = sparseArray.keyAt(i3);
                    if (iKeyAt < viewGroup.getChildCount()) {
                        viewGroup.getChildAt(iKeyAt).setTag(2131204498, (String) sparseArray.get(iKeyAt));
                    }
                }
                viewGroup.setTag(2131204499, null);
            }
            if (tag2 instanceof SparseArray) {
                SparseArray sparseArray2 = (SparseArray) tag2;
                for (int i6 = 0; i6 < sparseArray2.size(); i6++) {
                    int iKeyAt2 = sparseArray2.keyAt(i6);
                    if (iKeyAt2 < viewGroup.getChildCount()) {
                        viewGroup.getChildAt(iKeyAt2).setTag(2131204496, (String) sparseArray2.get(iKeyAt2));
                    }
                }
                viewGroup.setTag(2131204497, null);
            }
            for (int i7 = 0; i7 < viewGroup.getChildCount(); i7++) {
                I(viewGroup.getChildAt(i7));
            }
        }
    }

    public static void J(Parcel parcel, int i3, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int iT = T(parcel, i3);
        parcel.writeBundle(bundle);
        V(parcel, iT);
    }

    public static void K(Parcel parcel, int i3, Float f) {
        if (f == null) {
            return;
        }
        X(parcel, i3, 4);
        parcel.writeFloat(f.floatValue());
    }

    public static void L(Parcel parcel, int i3, IBinder iBinder) {
        if (iBinder == null) {
            return;
        }
        int iT = T(parcel, i3);
        parcel.writeStrongBinder(iBinder);
        V(parcel, iT);
    }

    public static void M(Parcel parcel, int i3, int[] iArr) {
        if (iArr == null) {
            return;
        }
        int iT = T(parcel, i3);
        parcel.writeIntArray(iArr);
        V(parcel, iT);
    }

    public static void N(Parcel parcel, int i3, Integer num) {
        if (num == null) {
            return;
        }
        X(parcel, i3, 4);
        parcel.writeInt(num.intValue());
    }

    public static void O(Parcel parcel, int i3, Parcelable parcelable, int i6) {
        if (parcelable == null) {
            return;
        }
        int iT = T(parcel, i3);
        parcelable.writeToParcel(parcel, i6);
        V(parcel, iT);
    }

    public static void P(Parcel parcel, int i3, String str) {
        if (str == null) {
            return;
        }
        int iT = T(parcel, i3);
        parcel.writeString(str);
        V(parcel, iT);
    }

    public static void Q(Parcel parcel, int i3, List list) {
        if (list == null) {
            return;
        }
        int iT = T(parcel, i3);
        parcel.writeStringList(list);
        V(parcel, iT);
    }

    public static void R(Parcel parcel, int i3, Parcelable[] parcelableArr, int i6) {
        if (parcelableArr == null) {
            return;
        }
        int iT = T(parcel, i3);
        parcel.writeInt(parcelableArr.length);
        for (Parcelable parcelable : parcelableArr) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, i6);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        V(parcel, iT);
    }

    public static void S(Parcel parcel, int i3, List list) {
        if (list == null) {
            return;
        }
        int iT = T(parcel, i3);
        int size = list.size();
        parcel.writeInt(size);
        for (int i6 = 0; i6 < size; i6++) {
            Parcelable parcelable = (Parcelable) list.get(i6);
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                int iDataPosition = parcel.dataPosition();
                parcel.writeInt(1);
                int iDataPosition2 = parcel.dataPosition();
                parcelable.writeToParcel(parcel, 0);
                int iDataPosition3 = parcel.dataPosition();
                parcel.setDataPosition(iDataPosition);
                parcel.writeInt(iDataPosition3 - iDataPosition2);
                parcel.setDataPosition(iDataPosition3);
            }
        }
        V(parcel, iT);
    }

    public static int T(Parcel parcel, int i3) {
        parcel.writeInt(i3 | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00ab A[Catch: all -> 0x00a7, PHI: r1
  0x00ab: PHI (r1v4 java.lang.Thread) = (r1v3 java.lang.Thread), (r1v15 java.lang.Thread) binds: [B:7:0x000a, B:47:0x00a4] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #4 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000c, B:46:0x00a2, B:61:0x00d1, B:12:0x001f, B:52:0x00aa, B:53:0x00ab, B:64:0x00d5, B:65:0x00d6, B:54:0x00ac, B:60:0x00d0, B:59:0x00b6, B:13:0x0020, B:15:0x002d, B:25:0x0047, B:26:0x004e, B:28:0x0059, B:34:0x006e, B:35:0x0075, B:43:0x0086, B:44:0x00a0, B:18:0x003c), top: B:77:0x0003, inners: #2, #6 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x00ac A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static synchronized ClassLoader U() {
        SecurityException e7;
        Thread thread;
        ThreadGroup threadGroup;
        if (f9410a == null) {
            Thread thread2 = f9411b;
            ClassLoader contextClassLoader = null;
            if (thread2 != null) {
                synchronized (thread2) {
                    try {
                        contextClassLoader = f9411b.getContextClassLoader();
                    } catch (SecurityException e8) {
                        Log.w("DynamiteLoaderV2CL", "Failed to get thread context classloader " + e8.getMessage());
                    }
                }
                f9410a = contextClassLoader;
            } else {
                ThreadGroup threadGroup2 = Looper.getMainLooper().getThread().getThreadGroup();
                if (threadGroup2 == null) {
                    thread2 = null;
                } else {
                    synchronized (Void.class) {
                        try {
                            try {
                                int iActiveGroupCount = threadGroup2.activeGroupCount();
                                ThreadGroup[] threadGroupArr = new ThreadGroup[iActiveGroupCount];
                                threadGroup2.enumerate(threadGroupArr);
                                int i3 = 0;
                                int i6 = 0;
                                while (true) {
                                    if (i6 >= iActiveGroupCount) {
                                        threadGroup = null;
                                        break;
                                    }
                                    threadGroup = threadGroupArr[i6];
                                    if ("dynamiteLoader".equals(threadGroup.getName())) {
                                        break;
                                    }
                                    i6++;
                                }
                                if (threadGroup == null) {
                                    threadGroup = new ThreadGroup(threadGroup2, "dynamiteLoader");
                                }
                                int iActiveCount = threadGroup.activeCount();
                                Thread[] threadArr = new Thread[iActiveCount];
                                threadGroup.enumerate(threadArr);
                                while (true) {
                                    if (i3 >= iActiveCount) {
                                        thread = null;
                                        break;
                                    }
                                    thread = threadArr[i3];
                                    if ("GmsDynamite".equals(thread.getName())) {
                                        break;
                                    }
                                    i3++;
                                }
                                if (thread == null) {
                                    try {
                                        n nVar = new n(threadGroup, "GmsDynamite");
                                        try {
                                            nVar.setContextClassLoader(null);
                                            nVar.start();
                                            thread = nVar;
                                        } catch (SecurityException e9) {
                                            e7 = e9;
                                            thread = nVar;
                                            Log.w("DynamiteLoaderV2CL", "Failed to enumerate thread/threadgroup " + e7.getMessage());
                                        }
                                    } catch (SecurityException e10) {
                                        e7 = e10;
                                    }
                                }
                            } catch (SecurityException e11) {
                                e7 = e11;
                                thread = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    thread2 = thread;
                }
                f9411b = thread2;
                if (thread2 != null) {
                    synchronized (thread2) {
                        contextClassLoader = f9411b.getContextClassLoader();
                    }
                }
                f9410a = contextClassLoader;
            }
        }
        return f9410a;
    }

    public static void V(Parcel parcel, int i3) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i3 - 4);
        parcel.writeInt(iDataPosition - i3);
        parcel.setDataPosition(iDataPosition);
    }

    public static void W(int i3, int i6) {
        String strB0;
        if (i3 < 0 || i3 >= i6) {
            if (i3 < 0) {
                strB0 = u3.f.b0("%s (%s) must not be negative", "index", Integer.valueOf(i3));
            } else {
                if (i6 < 0) {
                    StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 15);
                    sb.append("negative size: ");
                    sb.append(i6);
                    throw new IllegalArgumentException(sb.toString());
                }
                strB0 = u3.f.b0("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(strB0);
        }
    }

    public static void X(Parcel parcel, int i3, int i6) {
        parcel.writeInt(i3 | (i6 << 16));
    }

    public static void Y(int i3, int i6, int i7) {
        String strZ;
        if (i3 < 0 || i6 < i3 || i6 > i7) {
            if (i3 < 0 || i3 > i7) {
                strZ = Z(i3, i7, "start index");
            } else {
                strZ = (i6 < 0 || i6 > i7) ? Z(i6, i7, "end index") : u3.f.b0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i6), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strZ);
        }
    }

    public static String Z(int i3, int i6, String str) {
        if (i3 < 0) {
            return u3.f.b0("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i6 >= 0) {
            return u3.f.b0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i6));
        }
        StringBuilder sb = new StringBuilder(String.valueOf(i6).length() + 15);
        sb.append("negative size: ");
        sb.append(i6);
        throw new IllegalArgumentException(sb.toString());
    }

    public static void a(String str) {
        try {
            f9412c = ((Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null)).getApplicationContext();
        } catch (Exception unused) {
        }
        Context context = f9412c;
        if (!TextUtils.isEmpty(str)) {
            try {
                System.loadLibrary(str);
                return;
            } catch (Throwable th) {
                StringBuilder sbR = a3.n.r("loadLibrary ", str, " fail! Error: ");
                sbR.append(th.getMessage());
                Log.i(bc.aB, sbR.toString());
            }
        }
        if (context != null && !TextUtils.isEmpty(str)) {
            try {
                System.load((context.getApplicationInfo().dataDir + "/lib") + File.separator + "lib" + str + ".so");
                return;
            } catch (Throwable th2) {
                Log.i(bc.aB, "load  fail! Error: " + th2.getMessage());
            }
        }
        if (context == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            u0 u0Var = new u0(10);
            if (str.length() == 0) {
                throw new IllegalArgumentException("Given library is either null or empty");
            }
            u0.i("Beginning load of %s...", str);
            u0Var.o(context, str);
        } catch (Throwable unused2) {
        }
    }

    public static byte[] c(String str) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes(Charset.forName("UTF-8")));
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public static boolean d(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return obj == obj2;
        }
        if ((obj instanceof Object[]) && (obj2 instanceof Object[])) {
            return Arrays.deepEquals((Object[]) obj, (Object[]) obj2);
        }
        if ((obj instanceof boolean[]) && (obj2 instanceof boolean[])) {
            return Arrays.equals((boolean[]) obj, (boolean[]) obj2);
        }
        if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
            return Arrays.equals((byte[]) obj, (byte[]) obj2);
        }
        if ((obj instanceof char[]) && (obj2 instanceof char[])) {
            return Arrays.equals((char[]) obj, (char[]) obj2);
        }
        if ((obj instanceof double[]) && (obj2 instanceof double[])) {
            return Arrays.equals((double[]) obj, (double[]) obj2);
        }
        if ((obj instanceof float[]) && (obj2 instanceof float[])) {
            return Arrays.equals((float[]) obj, (float[]) obj2);
        }
        if ((obj instanceof int[]) && (obj2 instanceof int[])) {
            return Arrays.equals((int[]) obj, (int[]) obj2);
        }
        if ((obj instanceof long[]) && (obj2 instanceof long[])) {
            return Arrays.equals((long[]) obj, (long[]) obj2);
        }
        return ((obj instanceof short[]) && (obj2 instanceof short[])) ? Arrays.equals((short[]) obj, (short[]) obj2) : obj.equals(obj2);
    }

    public static boolean e(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public static boolean f(Object obj, String str) {
        if (obj != str) {
            return obj != null && obj.equals(str);
        }
        return true;
    }

    public static View g(View view, int i3) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View viewFindViewById = viewGroup.getChildAt(i6).findViewById(i3);
            if (viewFindViewById != null) {
                return viewFindViewById;
            }
        }
        return null;
    }

    public static String h(String str) {
        return String.format("%8s", str).replace("-", "0").replace(" ", "0").toUpperCase();
    }

    public static final int i(Cursor cursor, String str) {
        String strB0;
        s5.d.e(cursor, bc.aL);
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex < 0) {
            columnIndex = cursor.getColumnIndex("`" + str + '`');
            if (columnIndex < 0) {
                if (Build.VERSION.SDK_INT <= 25 && str.length() != 0) {
                    String[] columnNames = cursor.getColumnNames();
                    s5.d.d(columnNames, "columnNames");
                    String strConcat = ".".concat(str);
                    String str2 = "." + str + '`';
                    int length = columnNames.length;
                    int i3 = 0;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            String str3 = columnNames[i6];
                            int i7 = i3 + 1;
                            if (str3.length() >= str.length() + 2) {
                                s5.d.e(strConcat, "suffix");
                                if (!str3.endsWith(strConcat)) {
                                    if (str3.charAt(0) == '`') {
                                        s5.d.e(str2, "suffix");
                                        if (str3.endsWith(str2)) {
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                                columnIndex = i3;
                            }
                            i6++;
                            i3 = i7;
                        } else {
                            columnIndex = -1;
                        }
                    }
                } else {
                    columnIndex = -1;
                }
            }
        }
        if (columnIndex >= 0) {
            return columnIndex;
        }
        try {
            String[] columnNames2 = cursor.getColumnNames();
            s5.d.d(columnNames2, "c.columnNames");
            strB0 = l5.d.b0(columnNames2);
        } catch (Exception e7) {
            Log.d("RoomCursorUtil", "Cannot collect column names for debug purposes", e7);
            strB0 = "unknown";
        }
        throw new IllegalArgumentException("column '" + str + "' does not exist. Available columns: " + strB0);
    }

    public static m0.c j(Long l6, Long l7) {
        if (l6 == null && l7 == null) {
            return new m0.c(null, null);
        }
        if (l6 == null) {
            return new m0.c(null, k(l7.longValue()));
        }
        if (l7 == null) {
            return new m0.c(k(l6.longValue()), null);
        }
        Calendar calendarF = e0.f();
        Calendar calendarG = e0.g(null);
        calendarG.setTimeInMillis(l6.longValue());
        Calendar calendarG2 = e0.g(null);
        calendarG2.setTimeInMillis(l7.longValue());
        if (calendarG.get(1) == calendarG2.get(1)) {
            return calendarG.get(1) == calendarF.get(1) ? new m0.c(n(l6.longValue(), Locale.getDefault()), n(l7.longValue(), Locale.getDefault())) : new m0.c(n(l6.longValue(), Locale.getDefault()), p(l7.longValue(), Locale.getDefault()));
        }
        return new m0.c(p(l6.longValue(), Locale.getDefault()), p(l7.longValue(), Locale.getDefault()));
    }

    public static String k(long j2) {
        Calendar calendarF = e0.f();
        Calendar calendarG = e0.g(null);
        calendarG.setTimeInMillis(j2);
        return calendarF.get(1) == calendarG.get(1) ? n(j2, Locale.getDefault()) : p(j2, Locale.getDefault());
    }

    public static float l(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return androidx.core.widget.f.b(edgeEffect);
        }
        return 0.0f;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class m(u5.a aVar) {
        s5.d.e(aVar, "<this>");
        Class clsA = ((s5.b) aVar).a();
        if (clsA.isPrimitive()) {
            String name = clsA.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return clsA;
    }

    public static String n(long j2, Locale locale) {
        return e0.b("MMMd", locale).format(new Date(j2));
    }

    public static String o(Object obj) {
        return obj == null ? H(0) : H(System.identityHashCode(obj));
    }

    public static String p(long j2, Locale locale) {
        return e0.b("yMMMd", locale).format(new Date(j2));
    }

    public static boolean q(Context context) {
        Boolean bool = f9414e;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (context == null) {
            return false;
        }
        try {
            Boolean boolValueOf = Boolean.valueOf(context.getSharedPreferences("AsyncBroadcastHelper", 0).getBoolean("key_enable_async_broadcast", false));
            f9414e = boolValueOf;
            return boolValueOf.booleanValue();
        } catch (Throwable unused) {
            return false;
        }
    }

    public static boolean r(MotionEvent motionEvent, int i3) {
        return (motionEvent.getSource() & i3) == i3;
    }

    public static float s(EdgeEffect edgeEffect, float f, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return androidx.core.widget.f.c(edgeEffect, f, f3);
        }
        androidx.core.widget.e.a(edgeEffect, f, f3);
        return f;
    }

    public static x1.a t(com.airbnb.lottie.parser.moshi.b bVar, j jVar) {
        return new x1.a(0, r.a(bVar, jVar, 1.0f, b2.f.f2598b, false));
    }

    public static x1.b u(com.airbnb.lottie.parser.moshi.a aVar, j jVar, boolean z4) {
        return new x1.b(r.a(aVar, jVar, z4 ? d2.g.c() : 1.0f, b2.f.f2599c, false));
    }

    public static x1.a v(com.airbnb.lottie.parser.moshi.b bVar, j jVar, int i3) {
        m mVar = new m();
        mVar.f2621a = i3;
        ArrayList arrayListA = r.a(bVar, jVar, 1.0f, mVar, false);
        for (int i6 = 0; i6 < arrayListA.size(); i6++) {
            e2.a aVar = (e2.a) arrayListA.get(i6);
            y1.c cVar = (y1.c) aVar.f8399b;
            y1.c cVar2 = (y1.c) aVar.f8400c;
            if (cVar != null && cVar2 != null) {
                float[] fArr = cVar.f10827a;
                int length = fArr.length;
                float[] fArr2 = cVar2.f10827a;
                if (length != fArr2.length) {
                    int length2 = fArr.length + fArr2.length;
                    float[] fArr3 = new float[length2];
                    System.arraycopy(fArr, 0, fArr3, 0, fArr.length);
                    System.arraycopy(fArr2, 0, fArr3, fArr.length, fArr2.length);
                    Arrays.sort(fArr3);
                    float f = Float.NaN;
                    int i7 = 0;
                    for (int i8 = 0; i8 < length2; i8++) {
                        float f3 = fArr3[i8];
                        if (f3 != f) {
                            fArr3[i7] = f3;
                            i7++;
                            f = fArr3[i8];
                        }
                    }
                    float[] fArrCopyOfRange = Arrays.copyOfRange(fArr3, 0, i7);
                    aVar = new e2.a(cVar.a(fArrCopyOfRange), cVar2.a(fArrCopyOfRange));
                }
            }
            arrayListA.set(i6, aVar);
        }
        return new x1.a(1, arrayListA);
    }

    public static x1.a w(com.airbnb.lottie.parser.moshi.b bVar, j jVar) {
        return new x1.a(2, r.a(bVar, jVar, 1.0f, b2.f.f2600d, false));
    }

    public static x1.a x(com.airbnb.lottie.parser.moshi.b bVar, j jVar) {
        return new x1.a(3, r.a(bVar, jVar, d2.g.c(), b2.f.f, true));
    }

    public static boolean y(String str) {
        return (str.equals("GET") || str.equals("HEAD")) ? false : true;
    }

    public static void z(Context context, String str) {
        if (str.equals("")) {
            context.deleteFile("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file");
            return;
        }
        try {
            FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput("androidx.appcompat.app.AppCompatDelegate.application_locales_record_file", 0);
            XmlSerializer xmlSerializerNewSerializer = Xml.newSerializer();
            try {
                try {
                    try {
                        xmlSerializerNewSerializer.setOutput(fileOutputStreamOpenFileOutput, null);
                        xmlSerializerNewSerializer.startDocument("UTF-8", Boolean.TRUE);
                        xmlSerializerNewSerializer.startTag(null, "locales");
                        xmlSerializerNewSerializer.attribute(null, "application_locales", str);
                        xmlSerializerNewSerializer.endTag(null, "locales");
                        xmlSerializerNewSerializer.endDocument();
                        Log.d("AppLocalesStorageHelper", "Storing App Locales : app-locales: " + str + " persisted successfully.");
                        if (fileOutputStreamOpenFileOutput != null) {
                            fileOutputStreamOpenFileOutput.close();
                        }
                    } catch (Throwable th) {
                        if (fileOutputStreamOpenFileOutput != null) {
                            try {
                                fileOutputStreamOpenFileOutput.close();
                            } catch (IOException unused) {
                            }
                        }
                        throw th;
                    }
                } catch (Exception e7) {
                    Log.w("AppLocalesStorageHelper", "Storing App Locales : Failed to persist app-locales: ".concat(str), e7);
                    if (fileOutputStreamOpenFileOutput != null) {
                        fileOutputStreamOpenFileOutput.close();
                    }
                }
            } catch (IOException unused2) {
            }
        } catch (FileNotFoundException unused3) {
            Log.w("AppLocalesStorageHelper", "Storing App Locales : FileNotFoundException: Cannot open file androidx.appcompat.app.AppCompatDelegate.application_locales_record_file for writing ");
        }
    }

    public abstract List b(String str, List list);
}
