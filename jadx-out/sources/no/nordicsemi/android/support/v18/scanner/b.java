package no.nordicsemi.android.support.v18.scanner;

import a3.n;
import a3.o;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.ActionBar;
import android.app.Activity;
import android.app.Dialog;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Path;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import android.os.Process;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.view.animation.AnimationUtils;
import androidx.appcompat.widget.a4;
import androidx.appcompat.widget.c4;
import androidx.appcompat.widget.z;
import androidx.emoji2.text.u;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader$ParseException;
import com.yscoco.kanha.R;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import kotlin.collections.builders.ListBuilder;
import n0.a1;
import n0.l0;
import n0.o0;
import n0.z0;
import okhttp3.s;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static e f9316a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f9317b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Method f9318c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static boolean f9319d = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Field f9320e;
    public static com.google.android.gms.internal.maps.j f;

    public static byte[] A(byte[] bArr) {
        int length = bArr.length;
        byte[] bArr2 = o2.a.f9392i;
        int i3 = (length / 3) * 4;
        int i6 = length % 3;
        if (i6 == 1) {
            i3 += 2;
        } else if (i6 == 2) {
            i3 += 3;
        }
        byte[] bArr3 = new byte[i3];
        int i7 = 0;
        int i8 = 0;
        int i9 = -1;
        while (true) {
            int i10 = i7 + 3;
            if (i10 > length) {
                break;
            }
            int i11 = (bArr[i7 + 2] & 255) | ((bArr[i7] & 255) << 16) | ((bArr[i7 + 1] & 255) << 8);
            bArr3[i8] = bArr2[(i11 >> 18) & 63];
            bArr3[i8 + 1] = bArr2[(i11 >> 12) & 63];
            bArr3[i8 + 2] = bArr2[(i11 >> 6) & 63];
            bArr3[i8 + 3] = bArr2[i11 & 63];
            int i12 = i8 + 4;
            i9--;
            if (i9 == 0) {
                i8 += 5;
                bArr3[i12] = 10;
                i9 = 19;
            } else {
                i8 = i12;
            }
            i7 = i10;
        }
        if (i7 == length - 1) {
            int i13 = (bArr[i7] & 255) << 4;
            bArr3[i8] = bArr2[(i13 >> 6) & 63];
            bArr3[i8 + 1] = bArr2[i13 & 63];
            return bArr3;
        }
        if (i7 == length - 2) {
            int i14 = ((bArr[i7 + 1] & 255) << 2) | ((bArr[i7] & 255) << 10);
            bArr3[i8] = bArr2[(i14 >> 12) & 63];
            bArr3[i8 + 1] = bArr2[(i14 >> 6) & 63];
            bArr3[i8 + 2] = bArr2[i14 & 63];
        }
        return bArr3;
    }

    public static String B(byte[] bArr) {
        try {
            return new String(A(bArr), "US-ASCII");
        } catch (UnsupportedEncodingException e7) {
            throw new AssertionError(e7);
        }
    }

    public static void C(Parcel parcel, int i3) {
        if (parcel.dataPosition() != i3) {
            throw new SafeParcelReader$ParseException(n.e(i3, "Overread allowed size end="), parcel);
        }
    }

    public static float D(String[] strArr, int i3) {
        float f3 = Float.parseFloat(strArr[i3]);
        if (f3 >= 0.0f && f3 <= 1.0f) {
            return f3;
        }
        throw new IllegalArgumentException("Motion easing control point value must be between 0 and 1; instead got: " + f3);
    }

    public static String E() {
        StackTraceElement stackTraceElement = new Throwable().getStackTrace()[1];
        return ".(" + stackTraceElement.getFileName() + ":" + stackTraceElement.getLineNumber() + ")";
    }

    public static String F(Context context, int i3) {
        if (i3 == -1) {
            return "UNKNOWN";
        }
        try {
            return context.getResources().getResourceEntryName(i3);
        } catch (Exception unused) {
            return n.e(i3, "?");
        }
    }

    public static String G(View view) {
        try {
            return view.getContext().getResources().getResourceEntryName(view.getId());
        } catch (Exception unused) {
            return "UNKNOWN";
        }
    }

    public static synchronized b H() {
        e eVar = f9316a;
        if (eVar != null) {
            return eVar;
        }
        if (Build.VERSION.SDK_INT >= 26) {
            g gVar = new g();
            f9316a = gVar;
            return gVar;
        }
        e eVar2 = new e();
        f9316a = eVar2;
        return eVar2;
    }

    public static File I(Context context) {
        File cacheDir = context.getCacheDir();
        if (cacheDir == null) {
            return null;
        }
        String str = ".font" + Process.myPid() + "-" + Process.myTid() + "-";
        for (int i3 = 0; i3 < 100; i3++) {
            File file = new File(cacheDir, str + i3);
            try {
                if (file.createNewFile()) {
                    return file;
                }
            } catch (IOException unused) {
            }
        }
        return null;
    }

    public static androidx.sqlite.db.framework.b J(androidx.sqlite.db.framework.c cVar, SQLiteDatabase sQLiteDatabase) {
        s5.d.e(cVar, "refHolder");
        androidx.sqlite.db.framework.b bVar = cVar.f2446a;
        if (bVar != null && bVar.f2445a.equals(sQLiteDatabase)) {
            return bVar;
        }
        androidx.sqlite.db.framework.b bVar2 = new androidx.sqlite.db.framework.b(sQLiteDatabase);
        cVar.f2446a = bVar2;
        return bVar2;
    }

    public static boolean L() {
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 33) {
            return true;
        }
        if (i3 < 32) {
            return false;
        }
        String str = Build.VERSION.CODENAME;
        if ("REL".equals(str)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        return str.toUpperCase(locale).compareTo("Tiramisu".toUpperCase(locale)) >= 0;
    }

    public static boolean M(String str, String str2) {
        return str.startsWith(str2.concat("(")) && str.endsWith(")");
    }

    public static MappedByteBuffer N(Context context, Uri uri) {
        try {
            ParcelFileDescriptor parcelFileDescriptorA = e0.m.a(context.getContentResolver(), uri, "r", null);
            if (parcelFileDescriptorA == null) {
                if (parcelFileDescriptorA != null) {
                    parcelFileDescriptorA.close();
                    return null;
                }
                return null;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptorA.getFileDescriptor());
                try {
                    FileChannel channel = fileInputStream.getChannel();
                    MappedByteBuffer map = channel.map(FileChannel.MapMode.READ_ONLY, 0L, channel.size());
                    fileInputStream.close();
                    parcelFileDescriptorA.close();
                    return map;
                } catch (Throwable th) {
                    try {
                        fileInputStream.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                try {
                    parcelFileDescriptorA.close();
                    throw th3;
                } catch (Throwable th4) {
                    th3.addSuppressed(th4);
                    throw th3;
                }
            }
        } catch (IOException unused) {
        }
    }

    public static void Q(AnimatorSet animatorSet, ArrayList arrayList) {
        int size = arrayList.size();
        long jMax = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Animator animator = (Animator) arrayList.get(i3);
            jMax = Math.max(jMax, animator.getDuration() + animator.getStartDelay());
        }
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, 0);
        valueAnimatorOfInt.setDuration(jMax);
        arrayList.add(0, valueAnimatorOfInt);
        animatorSet.playTogether(arrayList);
    }

    public static boolean T(Parcel parcel, int i3) {
        w0(parcel, i3, 4);
        return parcel.readInt() != 0;
    }

    public static byte U(Parcel parcel, int i3) {
        w0(parcel, i3, 4);
        return (byte) parcel.readInt();
    }

    public static double V(Parcel parcel, int i3) {
        w0(parcel, i3, 8);
        return parcel.readDouble();
    }

    public static float W(Parcel parcel, int i3) {
        w0(parcel, i3, 4);
        return parcel.readFloat();
    }

    public static Float X(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        if (iE0 == 0) {
            return null;
        }
        v0(parcel, iE0, 4);
        return Float.valueOf(parcel.readFloat());
    }

    public static final List Y(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("id");
        int columnIndex2 = cursor.getColumnIndex("seq");
        int columnIndex3 = cursor.getColumnIndex("from");
        int columnIndex4 = cursor.getColumnIndex("to");
        ListBuilder listBuilder = new ListBuilder();
        while (cursor.moveToNext()) {
            int i3 = cursor.getInt(columnIndex);
            int i6 = cursor.getInt(columnIndex2);
            String string = cursor.getString(columnIndex3);
            s5.d.d(string, "cursor.getString(fromColumnIndex)");
            String string2 = cursor.getString(columnIndex4);
            s5.d.d(string2, "cursor.getString(toColumnIndex)");
            listBuilder.add(new g1.c(i3, string, i6, string2));
        }
        ListBuilder listBuilderH = listBuilder.h();
        s5.d.e(listBuilderH, "<this>");
        if (listBuilderH.a() <= 1) {
            return l5.e.f0(listBuilderH);
        }
        Object[] array = listBuilderH.toArray(new Comparable[0]);
        Comparable[] comparableArr = (Comparable[]) array;
        if (comparableArr.length > 1) {
            Arrays.sort(comparableArr);
        }
        List listAsList = Arrays.asList(array);
        s5.d.d(listAsList, "asList(this)");
        return listAsList;
    }

    public static IBinder Z(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        IBinder strongBinder = parcel.readStrongBinder();
        parcel.setDataPosition(iDataPosition + iE0);
        return strongBinder;
    }

    public static final g1.d a0(i1.a aVar, String str, boolean z4) throws IOException {
        Cursor cursorM = aVar.M("PRAGMA index_xinfo(`" + str + "`)");
        try {
            int columnIndex = cursorM.getColumnIndex("seqno");
            int columnIndex2 = cursorM.getColumnIndex("cid");
            int columnIndex3 = cursorM.getColumnIndex("name");
            int columnIndex4 = cursorM.getColumnIndex("desc");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1) {
                TreeMap treeMap = new TreeMap();
                TreeMap treeMap2 = new TreeMap();
                while (cursorM.moveToNext()) {
                    if (cursorM.getInt(columnIndex2) >= 0) {
                        int i3 = cursorM.getInt(columnIndex);
                        String string = cursorM.getString(columnIndex3);
                        String str2 = cursorM.getInt(columnIndex4) > 0 ? "DESC" : "ASC";
                        Integer numValueOf = Integer.valueOf(i3);
                        s5.d.d(string, "columnName");
                        treeMap.put(numValueOf, string);
                        treeMap2.put(Integer.valueOf(i3), str2);
                    }
                }
                Collection collectionValues = treeMap.values();
                s5.d.d(collectionValues, "columnsMap.values");
                List listF0 = l5.e.f0(collectionValues);
                Collection collectionValues2 = treeMap2.values();
                s5.d.d(collectionValues2, "ordersMap.values");
                g1.d dVar = new g1.d(str, z4, listF0, l5.e.f0(collectionValues2));
                cursorM.close();
                return dVar;
            }
            cursorM.close();
            return null;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                m2.a.g(cursorM, th);
                throw th2;
            }
        }
    }

    public static int b0(Parcel parcel, int i3) {
        w0(parcel, i3, 4);
        return parcel.readInt();
    }

    public static Integer c0(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        if (iE0 == 0) {
            return null;
        }
        v0(parcel, iE0, 4);
        return Integer.valueOf(parcel.readInt());
    }

    public static long d0(Parcel parcel, int i3) {
        w0(parcel, i3, 8);
        return parcel.readLong();
    }

    public static int e0(Parcel parcel, int i3) {
        return (i3 & (-65536)) != -65536 ? (char) (i3 >> 16) : parcel.readInt();
    }

    public static void f(String str, boolean z4) {
        if (!z4) {
            throw new IllegalArgumentException(str);
        }
    }

    public static int f0(Context context, int i3, int i6) {
        TypedValue typedValueC = o3.e.C(context, i3);
        return (typedValueC == null || typedValueC.type != 16) ? i6 : typedValueC.data;
    }

    public static void g(int i3) {
        if (i3 < 0) {
            throw new IllegalArgumentException();
        }
    }

    public static TimeInterpolator g0(Context context, int i3, TimeInterpolator timeInterpolator) {
        TypedValue typedValue = new TypedValue();
        if (!context.getTheme().resolveAttribute(i3, typedValue, true)) {
            return timeInterpolator;
        }
        if (typedValue.type != 3) {
            throw new IllegalArgumentException("Motion easing theme attribute must be an @interpolator resource for ?attr/motionEasing*Interpolator attributes or a string for ?attr/motionEasing* attributes.");
        }
        String strValueOf = String.valueOf(typedValue.string);
        if (!M(strValueOf, "cubic-bezier") && !M(strValueOf, "path")) {
            return AnimationUtils.loadInterpolator(context, typedValue.resourceId);
        }
        if (M(strValueOf, "cubic-bezier")) {
            String[] strArrSplit = strValueOf.substring(13, strValueOf.length() - 1).split(",");
            if (strArrSplit.length == 4) {
                return p0.a.b(D(strArrSplit, 0), D(strArrSplit, 1), D(strArrSplit, 2), D(strArrSplit, 3));
            }
            throw new IllegalArgumentException("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: " + strArrSplit.length);
        }
        if (!M(strValueOf, "path")) {
            throw new IllegalArgumentException("Invalid motion easing type: ".concat(strValueOf));
        }
        String strSubstring = strValueOf.substring(5, strValueOf.length() - 1);
        Path path = new Path();
        e0.f[] fVarArrJ = u3.f.j(strSubstring);
        if (fVarArrJ != null) {
            try {
                e0.f.b(fVarArrJ, path);
            } catch (RuntimeException e7) {
                throw new RuntimeException(n.h("Error in parsing ", strSubstring), e7);
            }
        } else {
            path = null;
        }
        return p0.a.c(path);
    }

    public static void h(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static void i(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void j0(ViewGroup viewGroup, float f3) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof y4.j) {
            ((y4.j) background).l(f3);
        }
    }

    public static void k0(View view, y4.j jVar) {
        n4.a aVar = jVar.f10934a.f10918b;
        if (aVar == null || !aVar.f9266a) {
            return;
        }
        float fI = 0.0f;
        for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
            WeakHashMap weakHashMap = a1.f9068a;
            fI += o0.i((View) parent);
        }
        y4.i iVar = jVar.f10934a;
        if (iVar.f10927l != fI) {
            iVar.f10927l = fI;
            jVar.v();
        }
    }

    public static boolean l(File file, Resources resources, int i3) throws Throwable {
        InputStream inputStreamOpenRawResource;
        try {
            inputStreamOpenRawResource = resources.openRawResource(i3);
            try {
                boolean zM = m(file, inputStreamOpenRawResource);
                i(inputStreamOpenRawResource);
                return zM;
            } catch (Throwable th) {
                th = th;
                i(inputStreamOpenRawResource);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpenRawResource = null;
        }
    }

    public static void l0(ViewGroup viewGroup) {
        Drawable background = viewGroup.getBackground();
        if (background instanceof y4.j) {
            k0(viewGroup, (y4.j) background);
        }
    }

    public static boolean m(File file, InputStream inputStream) throws Throwable {
        StrictMode.ThreadPolicy threadPolicyAllowThreadDiskWrites = StrictMode.allowThreadDiskWrites();
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file, false);
                try {
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i3 = inputStream.read(bArr);
                        if (i3 == -1) {
                            i(fileOutputStream2);
                            StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                            return true;
                        }
                        fileOutputStream2.write(bArr, 0, i3);
                    }
                } catch (IOException e7) {
                    e = e7;
                    fileOutputStream = fileOutputStream2;
                    Log.e("TypefaceCompatUtil", "Error copying resource contents to temp file: " + e.getMessage());
                    i(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    i(fileOutputStream);
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskWrites);
                    throw th;
                }
            } catch (IOException e8) {
                e = e8;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void m0(View view, CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 26) {
            a4.a(view, charSequence);
            return;
        }
        c4 c4Var = c4.f740k;
        if (c4Var != null && c4Var.f742a == view) {
            c4.b(null);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            new c4(view, charSequence);
            return;
        }
        c4 c4Var2 = c4.f741l;
        if (c4Var2 != null && c4Var2.f742a == view) {
            c4Var2.a();
        }
        view.setOnLongClickListener(null);
        view.setLongClickable(false);
        view.setOnHoverListener(null);
    }

    public static BigDecimal n(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        int i6 = parcel.readInt();
        parcel.setDataPosition(iDataPosition + iE0);
        return new BigDecimal(new BigInteger(bArrCreateByteArray), i6);
    }

    public static Bundle o(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        Bundle bundle = parcel.readBundle();
        parcel.setDataPosition(iDataPosition + iE0);
        return bundle;
    }

    public static void o0(Parcel parcel, int i3) {
        parcel.setDataPosition(parcel.dataPosition() + e0(parcel, i3));
    }

    public static byte[] p(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        byte[] bArrCreateByteArray = parcel.createByteArray();
        parcel.setDataPosition(iDataPosition + iE0);
        return bArrCreateByteArray;
    }

    public static m2.a q(int i3) {
        if (i3 != 0) {
            return i3 != 1 ? new y4.m() : new y4.e();
        }
        return new y4.m();
    }

    public static int[] r(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        int[] iArrCreateIntArray = parcel.createIntArray();
        parcel.setDataPosition(iDataPosition + iE0);
        return iArrCreateIntArray;
    }

    public static int r0(Parcel parcel) {
        int i3 = parcel.readInt();
        int iE0 = e0(parcel, i3);
        char c2 = (char) i3;
        int iDataPosition = parcel.dataPosition();
        if (c2 != 20293) {
            throw new SafeParcelReader$ParseException("Expected object header. Got 0x".concat(String.valueOf(Integer.toHexString(i3))), parcel);
        }
        int i6 = iE0 + iDataPosition;
        if (i6 >= iDataPosition && i6 <= parcel.dataSize()) {
            return i6;
        }
        throw new SafeParcelReader$ParseException("Size read is invalid start=" + iDataPosition + " end=" + i6, parcel);
    }

    public static Parcelable s(Parcel parcel, int i3, Parcelable.Creator creator) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        Parcelable parcelable = (Parcelable) creator.createFromParcel(parcel);
        parcel.setDataPosition(iDataPosition + iE0);
        return parcelable;
    }

    public static void s0(StringBuilder sb, HashMap map) {
        sb.append("{");
        boolean z4 = true;
        for (String str : map.keySet()) {
            if (!z4) {
                sb.append(",");
            }
            String str2 = (String) map.get(str);
            sb.append("\"");
            sb.append(str);
            sb.append("\":");
            if (str2 == null) {
                sb.append("null");
            } else {
                sb.append("\"");
                sb.append(str2);
                sb.append("\"");
            }
            z4 = false;
        }
        sb.append("}");
    }

    public static String t(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        String string = parcel.readString();
        parcel.setDataPosition(iDataPosition + iE0);
        return string;
    }

    public static ArrayList u(Parcel parcel, int i3) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
        parcel.setDataPosition(iDataPosition + iE0);
        return arrayListCreateStringArrayList;
    }

    public static String u0(String str, Object... objArr) {
        int length;
        int length2;
        int iIndexOf;
        String string;
        int i3 = 0;
        int i6 = 0;
        while (true) {
            length = objArr.length;
            if (i6 >= length) {
                break;
            }
            Object obj = objArr[i6];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e7) {
                    String str2 = obj.getClass().getName() + "@" + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(str2), (Throwable) e7);
                    string = "<" + str2 + " threw " + e7.getClass().getName() + ">";
                }
            }
            objArr[i6] = string;
            i6++;
        }
        StringBuilder sb = new StringBuilder(str.length() + (length * 16));
        int i7 = 0;
        while (true) {
            length2 = objArr.length;
            if (i3 >= length2 || (iIndexOf = str.indexOf("%s", i7)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i7, iIndexOf);
            sb.append(objArr[i3]);
            i3++;
            i7 = iIndexOf + 2;
        }
        sb.append((CharSequence) str, i7, str.length());
        if (i3 < length2) {
            sb.append(" [");
            sb.append(objArr[i3]);
            for (int i8 = i3 + 1; i8 < objArr.length; i8++) {
                sb.append(", ");
                sb.append(objArr[i8]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static Object[] v(Parcel parcel, int i3, Parcelable.Creator creator) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        Object[] objArrCreateTypedArray = parcel.createTypedArray(creator);
        parcel.setDataPosition(iDataPosition + iE0);
        return objArrCreateTypedArray;
    }

    public static void v0(Parcel parcel, int i3, int i6) {
        if (i3 == i6) {
            return;
        }
        String hexString = Integer.toHexString(i3);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i6);
        sb.append(" got ");
        sb.append(i3);
        sb.append(" (0x");
        throw new SafeParcelReader$ParseException(n.m(sb, hexString, ")"), parcel);
    }

    public static ArrayList w(Parcel parcel, int i3, Parcelable.Creator creator) {
        int iE0 = e0(parcel, i3);
        int iDataPosition = parcel.dataPosition();
        if (iE0 == 0) {
            return null;
        }
        ArrayList arrayListCreateTypedArrayList = parcel.createTypedArrayList(creator);
        parcel.setDataPosition(iDataPosition + iE0);
        return arrayListCreateTypedArrayList;
    }

    public static void w0(Parcel parcel, int i3, int i6) {
        int iE0 = e0(parcel, i3);
        if (iE0 == i6) {
            return;
        }
        String hexString = Integer.toHexString(iE0);
        StringBuilder sb = new StringBuilder("Expected size ");
        sb.append(i6);
        sb.append(" got ");
        sb.append(iE0);
        sb.append(" (0x");
        throw new SafeParcelReader$ParseException(n.m(sb, hexString, ")"), parcel);
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00b3  */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00dc, code lost:
    
        if (r7 != 4) goto L58;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static byte[] x(byte[] r15) {
        /*
            Method dump skipped, instruction units count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: no.nordicsemi.android.support.v18.scanner.b.x(byte[]):byte[]");
    }

    public static boolean y(View view, KeyEvent keyEvent) {
        ArrayList arrayList;
        int size;
        int iIndexOfKey;
        WeakHashMap weakHashMap = a1.f9068a;
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList2 = z0.f9155d;
        z0 z0Var = (z0) view.getTag(R.id.tag_unhandled_key_event_manager);
        WeakReference weakReference = null;
        if (z0Var == null) {
            z0Var = new z0();
            z0Var.f9156a = null;
            z0Var.f9157b = null;
            z0Var.f9158c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, z0Var);
        }
        WeakReference weakReference2 = z0Var.f9158c;
        if (weakReference2 != null && weakReference2.get() == keyEvent) {
            return false;
        }
        z0Var.f9158c = new WeakReference(keyEvent);
        if (z0Var.f9157b == null) {
            z0Var.f9157b = new SparseArray();
        }
        SparseArray sparseArray = z0Var.f9157b;
        if (keyEvent.getAction() == 1 && (iIndexOfKey = sparseArray.indexOfKey(keyEvent.getKeyCode())) >= 0) {
            weakReference = (WeakReference) sparseArray.valueAt(iIndexOfKey);
            sparseArray.removeAt(iIndexOfKey);
        }
        if (weakReference == null) {
            weakReference = (WeakReference) sparseArray.get(keyEvent.getKeyCode());
        }
        if (weakReference == null) {
            return false;
        }
        View view2 = (View) weakReference.get();
        if (view2 == null || !l0.b(view2) || (arrayList = (ArrayList) view2.getTag(R.id.tag_unhandled_key_listeners)) == null || (size = arrayList.size() - 1) < 0) {
            return true;
        }
        arrayList.get(size).getClass();
        throw new ClassCastException();
    }

    public static boolean z(n0.n nVar, View view, Window.Callback callback, KeyEvent keyEvent) {
        DialogInterface.OnKeyListener onKeyListener;
        boolean zBooleanValue = false;
        if (nVar != null) {
            if (Build.VERSION.SDK_INT >= 28) {
                return nVar.superDispatchKeyEvent(keyEvent);
            }
            if (callback instanceof Activity) {
                Activity activity = (Activity) callback;
                activity.onUserInteraction();
                Window window = activity.getWindow();
                if (window.hasFeature(8)) {
                    ActionBar actionBar = activity.getActionBar();
                    if (keyEvent.getKeyCode() == 82 && actionBar != null) {
                        if (!f9317b) {
                            try {
                                f9318c = actionBar.getClass().getMethod("onMenuKeyEvent", KeyEvent.class);
                            } catch (NoSuchMethodException unused) {
                            }
                            f9317b = true;
                        }
                        Method method = f9318c;
                        if (method != null) {
                            try {
                                Object objInvoke = method.invoke(actionBar, keyEvent);
                                if (objInvoke != null) {
                                    zBooleanValue = ((Boolean) objInvoke).booleanValue();
                                }
                            } catch (IllegalAccessException | InvocationTargetException unused2) {
                            }
                        }
                        if (zBooleanValue) {
                            return true;
                        }
                    }
                }
                if (window.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView = window.getDecorView();
                if (a1.c(decorView, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(activity, decorView != null ? decorView.getKeyDispatcherState() : null, activity);
            }
            if (callback instanceof Dialog) {
                Dialog dialog = (Dialog) callback;
                if (!f9319d) {
                    try {
                        Field declaredField = Dialog.class.getDeclaredField("mOnKeyListener");
                        f9320e = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException unused3) {
                    }
                    f9319d = true;
                }
                Field field = f9320e;
                if (field != null) {
                    try {
                        onKeyListener = (DialogInterface.OnKeyListener) field.get(dialog);
                    } catch (IllegalAccessException unused4) {
                        onKeyListener = null;
                    }
                } else {
                    onKeyListener = null;
                }
                if (onKeyListener != null && onKeyListener.onKey(dialog, keyEvent.getKeyCode(), keyEvent)) {
                    return true;
                }
                Window window2 = dialog.getWindow();
                if (window2.superDispatchKeyEvent(keyEvent)) {
                    return true;
                }
                View decorView2 = window2.getDecorView();
                if (a1.c(decorView2, keyEvent)) {
                    return true;
                }
                return keyEvent.dispatch(dialog, decorView2 != null ? decorView2.getKeyDispatcherState() : null, dialog);
            }
            if ((view != null && a1.c(view, keyEvent)) || nVar.superDispatchKeyEvent(keyEvent)) {
                return true;
            }
        }
        return false;
    }

    public abstract void K();

    public abstract void O(Throwable th);

    public abstract void P(u uVar);

    public abstract void R(q.f fVar, q.f fVar2);

    public abstract void S(q.f fVar, Thread thread);

    public com.google.android.gms.common.api.c a(Context context, Looper looper, z zVar, Object obj, com.google.android.gms.common.api.f fVar, com.google.android.gms.common.api.g gVar) {
        return b(context, looper, zVar, obj, (o) fVar, (o) gVar);
    }

    public com.google.android.gms.common.api.c b(Context context, Looper looper, z zVar, Object obj, o oVar, o oVar2) {
        throw new UnsupportedOperationException("buildClient must be implemented");
    }

    public abstract boolean c(q.g gVar, q.c cVar);

    public abstract boolean d(q.g gVar, Object obj, Object obj2);

    public abstract boolean e(q.g gVar, q.f fVar, q.f fVar2);

    public abstract void i0(boolean z4);

    public abstract long j();

    public abstract s k();

    public abstract void n0();

    public abstract void p0(List list, ScanSettings scanSettings, j jVar, Handler handler);

    public void q0(j jVar) {
        d dVar;
        BluetoothLeScanner bluetoothLeScanner;
        if (jVar == null) {
            throw new IllegalArgumentException("callback is null");
        }
        e eVar = (e) this;
        synchronized (eVar.f9324g) {
            dVar = (d) eVar.f9324g.y(jVar);
        }
        if (dVar == null) {
            return;
        }
        dVar.f9309e = true;
        dVar.f9312i.removeCallbacksAndMessages(null);
        synchronized (dVar.f9305a) {
            dVar.f9315l.clear();
            dVar.f9314k.clear();
            dVar.f9313j.clear();
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || (bluetoothLeScanner = defaultAdapter.getBluetoothLeScanner()) == null) {
            return;
        }
        bluetoothLeScanner.stopScan(dVar.f9323n);
    }

    public abstract void t0(okio.m mVar);

    public void h0(boolean z4) {
    }
}
