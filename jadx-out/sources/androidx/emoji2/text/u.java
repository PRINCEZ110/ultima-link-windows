package androidx.emoji2.text;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import androidx.viewpager2.widget.ViewPager2;
import j.a0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Field;
import java.nio.ByteBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import n0.a1;
import okhttp3.internal.http2.ConnectionShutdownException;
import okhttp3.internal.http2.ErrorCode;
import okhttp3.internal.http2.StreamResetException;

/* JADX INFO: loaded from: classes.dex */
public final class u implements i.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static z2.e f1624e;
    public static Boolean f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f1625a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f1626b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f1627c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f1628d;

    public u(x1.a aVar, x1.a aVar2, x1.b bVar, x1.b bVar2) {
        this.f1625a = aVar;
        this.f1626b = aVar2;
        this.f1627c = bVar;
        this.f1628d = bVar2;
    }

    public IOException a(boolean z4, boolean z6, IOException iOException) {
        okhttp3.l lVar = (okhttp3.l) this.f1626b;
        if (iOException != null) {
            n(iOException);
        }
        if (z6) {
            if (iOException != null) {
                lVar.getClass();
            } else {
                lVar.getClass();
            }
        }
        if (z4) {
            if (iOException != null) {
                lVar.getClass();
            } else {
                lVar.getClass();
            }
        }
        return ((y5.i) this.f1625a).c(this, z6, z4, iOException);
    }

    @Override // i.a
    public boolean b(i.b bVar, MenuItem menuItem) {
        return ((ActionMode.Callback) this.f1625a).onActionItemClicked(g(bVar), new j.r((Context) this.f1626b, (g0.a) menuItem));
    }

    public void c(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((p.k) this.f1626b).getOrDefault(obj, null);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i3 = 0; i3 < size; i3++) {
                c(arrayList2.get(i3), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    public okhttp3.v d(String str) {
        for (okhttp3.v vVar : (ArrayDeque) this.f1627c) {
            if (vVar.f9593d.f9596c.f9598a.f9541d.equals(str)) {
                return vVar;
            }
        }
        for (okhttp3.v vVar2 : (ArrayDeque) this.f1626b) {
            if (vVar2.f9593d.f9596c.f9598a.f9541d.equals(str)) {
                return vVar2;
            }
        }
        return null;
    }

    @Override // i.a
    public void e(i.b bVar) {
        ((ActionMode.Callback) this.f1625a).onDestroyActionMode(g(bVar));
    }

    public void f(okhttp3.v vVar) {
        vVar.f9592c.decrementAndGet();
        ArrayDeque arrayDeque = (ArrayDeque) this.f1627c;
        synchronized (this) {
            if (!arrayDeque.remove(vVar)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
        }
        i();
    }

    public i.g g(i.b bVar) {
        ArrayList arrayList = (ArrayList) this.f1627c;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            i.g gVar = (i.g) arrayList.get(i3);
            if (gVar != null && gVar.f8598b == bVar) {
                return gVar;
            }
        }
        i.g gVar2 = new i.g((Context) this.f1626b, bVar);
        arrayList.add(gVar2);
        return gVar2;
    }

    public void h(String... strArr) {
        ArrayList arrayListB = g5.u.b(strArr);
        ArrayList arrayList = (ArrayList) this.f1625a;
        if (arrayListB.isEmpty()) {
            return;
        }
        int size = arrayListB.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayListB.get(i3);
            i3++;
            String str = (String) obj;
            if (!g5.u.e(arrayList, str)) {
                arrayList.add(str);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0060  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e A[Catch: all -> 0x008c, TryCatch #4 {all -> 0x008c, blocks: (B:24:0x0068, B:26:0x006e, B:29:0x008e), top: B:55:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0068 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public void i() {
        int size;
        boolean z4;
        int i3;
        okhttp3.v vVar;
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = ((ArrayDeque) this.f1626b).iterator();
                while (it.hasNext()) {
                    okhttp3.v vVar2 = (okhttp3.v) it.next();
                    if (((ArrayDeque) this.f1627c).size() >= 64) {
                        break;
                    }
                    if (vVar2.f9592c.get() < 5) {
                        it.remove();
                        vVar2.f9592c.incrementAndGet();
                        arrayList.add(vVar2);
                        ((ArrayDeque) this.f1627c).add(vVar2);
                    }
                }
                synchronized (this) {
                    ((ArrayDeque) this.f1627c).size();
                    ((ArrayDeque) this.f1628d).size();
                }
                size = arrayList.size();
                z4 = false;
                for (i3 = 0; i3 < size; i3++) {
                    vVar = (okhttp3.v) arrayList.get(i3);
                    synchronized (this) {
                        try {
                            if (((ThreadPoolExecutor) this.f1625a) == null) {
                                TimeUnit timeUnit = TimeUnit.SECONDS;
                                SynchronousQueue synchronousQueue = new SynchronousQueue();
                                byte[] bArr = w5.c.f10743a;
                                this.f1625a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new w5.b("OkHttp Dispatcher", z4));
                            }
                            ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f1625a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    okhttp3.w wVar = vVar.f9593d;
                    try {
                        try {
                            threadPoolExecutor.execute(vVar);
                        } catch (RejectedExecutionException e7) {
                            InterruptedIOException interruptedIOException = new InterruptedIOException("executor rejected");
                            interruptedIOException.initCause(e7);
                            wVar.f9595b.f(interruptedIOException);
                            vVar.f9591b.onFailure(wVar, interruptedIOException);
                            wVar.f9594a.f9570a.f(vVar);
                        }
                    } catch (Throwable th2) {
                        wVar.f9594a.f9570a.f(vVar);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                throw th3;
            }
        }
        size = arrayList.size();
        z4 = false;
        while (i3 < size) {
            vVar = (okhttp3.v) arrayList.get(i3);
            synchronized (this) {
                if (((ThreadPoolExecutor) this.f1625a) == null) {
                    TimeUnit timeUnit2 = TimeUnit.SECONDS;
                    SynchronousQueue synchronousQueue2 = new SynchronousQueue();
                    byte[] bArr2 = w5.c.f10743a;
                    this.f1625a = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit2, synchronousQueue2, new w5.b("OkHttp Dispatcher", z4));
                }
                ThreadPoolExecutor threadPoolExecutor2 = (ThreadPoolExecutor) this.f1625a;
                okhttp3.w wVar2 = vVar.f9593d;
                threadPoolExecutor2.execute(vVar);
            }
        }
    }

    @Override // i.a
    public boolean j(i.b bVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f1625a;
        i.g gVarG = g(bVar);
        p.k kVar = (p.k) this.f1628d;
        Menu a0Var = (Menu) kVar.getOrDefault(menu, null);
        if (a0Var == null) {
            a0Var = new a0((Context) this.f1626b, (j.k) menu);
            kVar.put(menu, a0Var);
        }
        return callback.onPrepareActionMode(gVarG, a0Var);
    }

    @Override // i.a
    public boolean k(i.b bVar, Menu menu) {
        ActionMode.Callback callback = (ActionMode.Callback) this.f1625a;
        i.g gVarG = g(bVar);
        p.k kVar = (p.k) this.f1628d;
        Menu a0Var = (Menu) kVar.getOrDefault(menu, null);
        if (a0Var == null) {
            a0Var = new a0((Context) this.f1626b, (j.k) menu);
            kVar.put(menu, a0Var);
        }
        return callback.onCreateActionMode(gVarG, a0Var);
    }

    public okhttp3.z l(boolean z4) throws IOException {
        try {
            okhttp3.z zVarG = ((z5.b) this.f1628d).g(z4);
            if (zVarG == null) {
                return zVarG;
            }
            okhttp3.l.f9521c.getClass();
            zVarG.m = this;
            return zVarG;
        } catch (IOException e7) {
            ((okhttp3.l) this.f1626b).getClass();
            n(e7);
            throw e7;
        }
    }

    /* JADX WARN: Code duplicated, block: B:118:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:178:0x028f  */
    /* JADX WARN: Code duplicated, block: B:187:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:189:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:199:0x02d9  */
    /* JADX WARN: Code duplicated, block: B:208:0x02f5  */
    /* JADX WARN: Code duplicated, block: B:219:0x032a  */
    /* JADX WARN: Code duplicated, block: B:225:0x0345  */
    /* JADX WARN: Code duplicated, block: B:229:0x0357  */
    /* JADX WARN: Code duplicated, block: B:235:0x036a  */
    /* JADX WARN: Code duplicated, block: B:249:0x039d  */
    /* JADX WARN: Code duplicated, block: B:251:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:254:0x03c0  */
    /* JADX WARN: Code duplicated, block: B:259:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:260:0x03e0  */
    /* JADX WARN: Code duplicated, block: B:316:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:320:0x0510 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:322:0x0520  */
    /* JADX WARN: Code duplicated, block: B:324:0x052a  */
    /* JADX WARN: Code duplicated, block: B:326:0x0539  */
    /* JADX WARN: Code duplicated, block: B:328:0x054f  */
    /* JADX WARN: Code duplicated, block: B:390:0x0681  */
    /* JADX WARN: Code duplicated, block: B:391:0x068a  */
    /* JADX WARN: Code duplicated, block: B:394:0x06a0  */
    /* JADX WARN: Code duplicated, block: B:396:0x06a7  */
    /* JADX WARN: Code duplicated, block: B:398:0x06af  */
    /* JADX WARN: Code duplicated, block: B:400:0x06bd A[LOOP:6: B:233:0x0364->B:400:0x06bd, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:403:0x0709 A[LOOP:7: B:223:0x033f->B:403:0x0709, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:409:0x0778  */
    /* JADX WARN: Code duplicated, block: B:438:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:463:0x0824  */
    /* JADX WARN: Code duplicated, block: B:465:0x082e  */
    /* JADX WARN: Code duplicated, block: B:483:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:484:0x02c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:485:? A[LOOP:2: B:186:0x02a9->B:485:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:498:0x0701 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:499:0x0378 A[EDGE_INSN: B:499:0x0378->B:237:0x0378 BREAK  A[LOOP:6: B:233:0x0364->B:400:0x06bd], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:500:0x0746 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:501:0x034f A[EDGE_INSN: B:501:0x034f->B:227:0x034f BREAK  A[LOOP:7: B:223:0x033f->B:403:0x0709], SYNTHETIC] */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 4 */
    public void m(g5.g gVar) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        g5.b bVar;
        String str9;
        String str10;
        String str11;
        boolean z4;
        int i3;
        String str12;
        String str13;
        String str14;
        String str15;
        ArrayList arrayList;
        String str16;
        int i6;
        String str17;
        ArrayList arrayList2;
        String str18;
        int i7;
        ArrayList arrayList3;
        int size;
        int i8;
        g5.c cVar;
        String strL;
        String str19;
        int i9;
        String str20;
        ArrayList arrayList4;
        int size2;
        int i10;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        int i11;
        String str26;
        int size3;
        int i12;
        String str27;
        int size4;
        int i13;
        String str28;
        Context context = (Context) this.f1626b;
        if (context == null) {
            return;
        }
        if (((z2.e) this.f1627c) == null) {
            if (f1624e == null) {
                f1624e = new z2.e(17);
            }
            this.f1627c = f1624e;
        }
        z2.e eVar = (z2.e) this.f1627c;
        ArrayList arrayList5 = new ArrayList((ArrayList) this.f1625a);
        if (((Boolean) this.f1628d) == null) {
            if (f == null) {
                Handler handler = g5.u.f8531a;
                f = Boolean.valueOf((context.getApplicationInfo().flags & 2) != 0);
            }
            this.f1628d = f;
        }
        boolean zBooleanValue = ((Boolean) this.f1628d).booleanValue();
        Activity activityG = g5.u.g(context);
        if (activityG == null) {
            if (zBooleanValue) {
                throw new IllegalArgumentException("The instance of the context must be an activity object");
            }
            return;
        }
        if (activityG.isFinishing()) {
            if (zBooleanValue) {
                throw new IllegalStateException("The activity has been finishing, please manually determine the status of the activity");
            }
            return;
        }
        if (activityG.isDestroyed()) {
            if (zBooleanValue) {
                throw new IllegalStateException("The activity has been destroyed, please manually determine the status of the activity");
            }
            return;
        }
        if (arrayList5.isEmpty()) {
            if (zBooleanValue) {
                throw new IllegalArgumentException("The requested permission cannot be empty");
            }
            return;
        }
        if (Build.VERSION.SDK_INT <= 33 && zBooleanValue) {
            ArrayList arrayList6 = new ArrayList();
            Field[] declaredFields = g5.h.class.getDeclaredFields();
            if (declaredFields.length != 0) {
                for (Field field : declaredFields) {
                    if (String.class.equals(field.getType())) {
                        try {
                            arrayList6.add((String) field.get(null));
                        } catch (IllegalAccessException e7) {
                            e7.printStackTrace();
                        }
                    }
                }
                int size5 = arrayList5.size();
                int i14 = 0;
                while (i14 < size5) {
                    Object obj = arrayList5.get(i14);
                    i14++;
                    String str29 = (String) obj;
                    if (!g5.u.e(arrayList6, str29)) {
                        throw new IllegalArgumentException(a3.n.i("The ", str29, " is not a dangerous permission or special permission, please do not request dynamically"));
                    }
                }
            }
        }
        String str30 = "android.permission.POST_NOTIFICATIONS";
        String str31 = "android.permission.WRITE_EXTERNAL_STORAGE";
        String str32 = "android.permission.MANAGE_EXTERNAL_STORAGE";
        String str33 = "android.permission.READ_PHONE_STATE";
        if (zBooleanValue) {
            String str34 = "android.permission.NOTIFICATION_SERVICE";
            b2.i iVarH = g5.u.h(context);
            String str35 = "android.permission.READ_PHONE_NUMBERS";
            String str36 = "android.permission.ACCESS_MEDIA_LOCATION";
            if (g5.u.e(arrayList5, "android.permission.ACCESS_MEDIA_LOCATION")) {
                int size6 = arrayList5.size();
                str = "android.permission.ACTIVITY_RECOGNITION";
                int i15 = 0;
                while (i15 < size6) {
                    Object obj2 = arrayList5.get(i15);
                    i15++;
                    int i16 = size6;
                    String str37 = (String) obj2;
                    if (!g5.u.f(str37, "android.permission.ACCESS_MEDIA_LOCATION") && !g5.u.f(str37, "android.permission.READ_MEDIA_IMAGES") && !g5.u.f(str37, "android.permission.READ_EXTERNAL_STORAGE") && !g5.u.f(str37, "android.permission.WRITE_EXTERNAL_STORAGE") && !g5.u.f(str37, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                        throw new IllegalArgumentException("Because it includes access media location permissions, do not apply for permissions unrelated to access media location");
                    }
                    size6 = i16;
                }
                if (context.getApplicationInfo().targetSdkVersion >= 33) {
                    if (!g5.u.e(arrayList5, "android.permission.READ_MEDIA_IMAGES") && !g5.u.e(arrayList5, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                        throw new IllegalArgumentException("You must add android.permission.READ_MEDIA_IMAGES or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
                    }
                } else if (!g5.u.e(arrayList5, "android.permission.READ_EXTERNAL_STORAGE") && !g5.u.e(arrayList5, "android.permission.MANAGE_EXTERNAL_STORAGE")) {
                    throw new IllegalArgumentException("You must add android.permission.READ_EXTERNAL_STORAGE or android.permission.MANAGE_EXTERNAL_STORAGE rights to apply for android.permission.ACCESS_MEDIA_LOCATION rights");
                }
            } else {
                str = "android.permission.ACTIVITY_RECOGNITION";
            }
            if (g5.u.e(arrayList5, "android.permission.READ_MEDIA_IMAGES") || g5.u.e(arrayList5, "android.permission.READ_MEDIA_VIDEO") || g5.u.e(arrayList5, "android.permission.READ_MEDIA_AUDIO") || g5.u.e(arrayList5, "android.permission.MANAGE_EXTERNAL_STORAGE") || g5.u.e(arrayList5, "android.permission.READ_EXTERNAL_STORAGE") || g5.u.e(arrayList5, "android.permission.WRITE_EXTERNAL_STORAGE")) {
                if (context.getApplicationInfo().targetSdkVersion >= 33 && g5.u.e(arrayList5, "android.permission.READ_EXTERNAL_STORAGE")) {
                    throw new IllegalArgumentException("When targetSdkVersion >= 33 should use android.permission.READ_MEDIA_IMAGES, android.permission.READ_MEDIA_VIDEO, android.permission.READ_MEDIA_AUDIO instead of android.permission.READ_EXTERNAL_STORAGE");
                }
                if (g5.u.e(arrayList5, "android.permission.READ_MEDIA_IMAGES") || g5.u.e(arrayList5, "android.permission.ACCESS_MEDIA_LOCATION") || iVarH == null || (bVar = (g5.b) iVarH.f2610d) == null) {
                    str10 = "android.permission.READ_EXTERNAL_STORAGE";
                    str11 = "android.permission.READ_MEDIA_AUDIO";
                    str9 = "android.permission.WRITE_EXTERNAL_STORAGE";
                } else {
                    str9 = "android.permission.WRITE_EXTERNAL_STORAGE";
                    try {
                        str10 = "android.permission.READ_EXTERNAL_STORAGE";
                        try {
                            str11 = "android.permission.READ_MEDIA_AUDIO";
                            try {
                                Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 128).metaData;
                                z4 = (bundle == null || !bundle.containsKey("ScopedStorage")) ? false : Boolean.parseBoolean(String.valueOf(bundle.get("ScopedStorage")));
                            } catch (PackageManager.NameNotFoundException e8) {
                                e = e8;
                                e.printStackTrace();
                            }
                        } catch (PackageManager.NameNotFoundException e9) {
                            e = e9;
                            str11 = "android.permission.READ_MEDIA_AUDIO";
                            e.printStackTrace();
                            i3 = context.getApplicationInfo().targetSdkVersion;
                            boolean z6 = bVar.f8508a;
                            if (i3 < 29) {
                            }
                            if (i3 >= 30) {
                                throw new IllegalArgumentException("The storage permission application is abnormal. If you have adapted the scope storage, please register the <meta-data android:name=\"ScopedStorage\" android:value=\"true\" /> attribute in the AndroidManifest.xml file. If there is no adaptation scope storage, please use android.permission.MANAGE_EXTERNAL_STORAGE to apply for permission");
                            }
                            str12 = "android.permission.BODY_SENSORS_BACKGROUND";
                            str13 = "android.permission.ACCESS_BACKGROUND_LOCATION";
                            if (g5.u.e(arrayList5, "android.permission.BODY_SENSORS_BACKGROUND")) {
                                if (!g5.u.e(arrayList5, "android.permission.BODY_SENSORS_BACKGROUND")) {
                                }
                                size4 = arrayList5.size();
                                i13 = 0;
                                while (i13 < size4) {
                                    Object obj3 = arrayList5.get(i13);
                                    i13++;
                                    str28 = (String) obj3;
                                    if (!g5.u.f(str28, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                                        throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_BACKGROUND_LOCATION at the same time is not supported");
                                    }
                                    if (!g5.u.f(str28, "android.permission.ACCESS_MEDIA_LOCATION")) {
                                        throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_MEDIA_LOCATION at the same time is not supported");
                                    }
                                }
                            }
                            if (g5.u.e(arrayList5, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                                if (!g5.u.e(arrayList5, "android.permission.ACCESS_COARSE_LOCATION")) {
                                }
                                size3 = arrayList5.size();
                                i12 = 0;
                                while (i12 < size3) {
                                    Object obj4 = arrayList5.get(i12);
                                    i12++;
                                    int i17 = size3;
                                    str27 = (String) obj4;
                                    if (g5.u.f(str27, "android.permission.ACCESS_FINE_LOCATION")) {
                                    }
                                    size3 = i17;
                                }
                            }
                            str14 = "android.permission.PICTURE_IN_PICTURE";
                            if (g5.u.e(arrayList5, "android.permission.PICTURE_IN_PICTURE")) {
                                str15 = "";
                                arrayList = (ArrayList) iVarH.f2611e;
                                str16 = "android.permission.BODY_SENSORS";
                                i6 = 0;
                                while (true) {
                                    if (i6 < arrayList.size()) {
                                        throw new IllegalArgumentException(a3.n.i("No activity registered supportsPictureInPicture attribute, please register \n<activity android:name=\"", activityG.getClass().getName().replace(activityG.getPackageName(), str15), "\" android:supportsPictureInPicture=\"true\" > in AndroidManifest.xml"));
                                    }
                                    if (((g5.a) arrayList.get(i6)).f8507a) {
                                        break;
                                    }
                                    str33 = str33;
                                    iVarH = iVarH;
                                    str34 = str34;
                                    str36 = str36;
                                    i6++;
                                    str35 = str35;
                                    str32 = str32;
                                    str13 = str13;
                                    str12 = str12;
                                    str10 = str10;
                                    str16 = str16;
                                    str30 = str30;
                                    str11 = str11;
                                    str14 = str14;
                                }
                            } else {
                                str16 = "android.permission.BODY_SENSORS";
                                str15 = "";
                            }
                            str17 = "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE";
                            if (g5.u.e(arrayList5, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE")) {
                                arrayList2 = (ArrayList) iVarH.f;
                                str18 = str14;
                                i7 = 0;
                                while (true) {
                                    if (i7 < arrayList2.size()) {
                                        throw new IllegalArgumentException("No service registered permission attribute, please register <service android:permission=\"android.permission.BIND_NOTIFICATION_LISTENER_SERVICE\" > in AndroidManifest.xml");
                                    }
                                    if (TextUtils.equals(((g5.d) arrayList2.get(i7)).f8513b, str17)) {
                                        break;
                                    }
                                    String str38 = str13;
                                    i7++;
                                    str35 = str35;
                                    str32 = str32;
                                    str13 = str38;
                                    str10 = str10;
                                    str17 = str17;
                                    str34 = str34;
                                    str36 = str36;
                                    str33 = str33;
                                    iVarH = iVarH;
                                    str9 = str9;
                                    arrayList2 = arrayList2;
                                    str12 = str12;
                                    str16 = str16;
                                    str30 = str30;
                                    str11 = str11;
                                }
                            } else {
                                str18 = str14;
                            }
                            if (g5.u.e(arrayList5, "android.permission.BLUETOOTH_SCAN")) {
                                arrayList3 = (ArrayList) iVarH.f2609c;
                                size = arrayList3.size();
                                i8 = 0;
                                while (i8 < size) {
                                    Object obj5 = arrayList3.get(i8);
                                    int i18 = i8 + 1;
                                    ArrayList arrayList7 = arrayList3;
                                    cVar = (g5.c) obj5;
                                    if (g5.u.f(cVar.f8509a, "android.permission.BLUETOOTH_SCAN")) {
                                        if (cVar.f8510b != Integer.MAX_VALUE) {
                                            strL = a3.n.l(new StringBuilder("android:maxSdkVersion=\""), cVar.f8510b, "\" ");
                                        } else {
                                            strL = str15;
                                        }
                                        StringBuilder sb = new StringBuilder("If your app doesn't use ");
                                        sb.append(cVar.f8509a);
                                        sb.append(" to get physical location, please change the <uses-permission android:name=\"");
                                        sb.append(cVar.f8509a);
                                        sb.append("\" ");
                                        sb.append(strL);
                                        sb.append("/> node in the manifest file to <uses-permission android:name=\"");
                                        sb.append(cVar.f8509a);
                                        sb.append("\" android:usesPermissionFlags=\"neverForLocation\" ");
                                        sb.append(strL);
                                        sb.append("/> node, if your app need use ");
                                        throw new IllegalArgumentException(a3.n.m(sb, cVar.f8509a, " to get physical location, also need to add android.permission.ACCESS_FINE_LOCATION permissions"));
                                    }
                                    if (cVar.f8510b != Integer.MAX_VALUE) {
                                        strL = a3.n.l(new StringBuilder("android:maxSdkVersion=\""), cVar.f8510b, "\" ");
                                    } else {
                                        strL = str15;
                                    }
                                    StringBuilder sb2 = new StringBuilder("If your app doesn't use ");
                                    sb2.append(cVar.f8509a);
                                    sb2.append(" to get physical location, please change the <uses-permission android:name=\"");
                                    sb2.append(cVar.f8509a);
                                    sb2.append("\" ");
                                    sb2.append(strL);
                                    sb2.append("/> node in the manifest file to <uses-permission android:name=\"");
                                    sb2.append(cVar.f8509a);
                                    sb2.append("\" android:usesPermissionFlags=\"neverForLocation\" ");
                                    sb2.append(strL);
                                    sb2.append("/> node, if your app need use ");
                                    throw new IllegalArgumentException(a3.n.m(sb2, cVar.f8509a, " to get physical location, also need to add android.permission.ACCESS_FINE_LOCATION permissions"));
                                    i8 = i18;
                                    arrayList3 = arrayList7;
                                }
                            } else {
                                arrayList3 = (ArrayList) iVarH.f2609c;
                                size = arrayList3.size();
                                i8 = 0;
                                while (i8 < size) {
                                    Object obj6 = arrayList3.get(i8);
                                    int i19 = i8 + 1;
                                    ArrayList arrayList8 = arrayList3;
                                    cVar = (g5.c) obj6;
                                    if (g5.u.f(cVar.f8509a, "android.permission.BLUETOOTH_SCAN")) {
                                        if (cVar.f8510b != Integer.MAX_VALUE) {
                                            strL = a3.n.l(new StringBuilder("android:maxSdkVersion=\""), cVar.f8510b, "\" ");
                                        } else {
                                            strL = str15;
                                        }
                                        StringBuilder sb3 = new StringBuilder("If your app doesn't use ");
                                        sb3.append(cVar.f8509a);
                                        sb3.append(" to get physical location, please change the <uses-permission android:name=\"");
                                        sb3.append(cVar.f8509a);
                                        sb3.append("\" ");
                                        sb3.append(strL);
                                        sb3.append("/> node in the manifest file to <uses-permission android:name=\"");
                                        sb3.append(cVar.f8509a);
                                        sb3.append("\" android:usesPermissionFlags=\"neverForLocation\" ");
                                        sb3.append(strL);
                                        sb3.append("/> node, if your app need use ");
                                        throw new IllegalArgumentException(a3.n.m(sb3, cVar.f8509a, " to get physical location, also need to add android.permission.ACCESS_FINE_LOCATION permissions"));
                                    }
                                    if (cVar.f8510b != Integer.MAX_VALUE) {
                                        strL = a3.n.l(new StringBuilder("android:maxSdkVersion=\""), cVar.f8510b, "\" ");
                                    } else {
                                        strL = str15;
                                    }
                                    StringBuilder sb4 = new StringBuilder("If your app doesn't use ");
                                    sb4.append(cVar.f8509a);
                                    sb4.append(" to get physical location, please change the <uses-permission android:name=\"");
                                    sb4.append(cVar.f8509a);
                                    sb4.append("\" ");
                                    sb4.append(strL);
                                    sb4.append("/> node in the manifest file to <uses-permission android:name=\"");
                                    sb4.append(cVar.f8509a);
                                    sb4.append("\" android:usesPermissionFlags=\"neverForLocation\" ");
                                    sb4.append(strL);
                                    sb4.append("/> node, if your app need use ");
                                    throw new IllegalArgumentException(a3.n.m(sb4, cVar.f8509a, " to get physical location, also need to add android.permission.ACCESS_FINE_LOCATION permissions"));
                                    i8 = i19;
                                    arrayList3 = arrayList8;
                                }
                            }
                            str19 = "android.permission.BLUETOOTH_CONNECT";
                            if (g5.u.e(arrayList5, str30)) {
                                str4 = str11;
                                str20 = str18;
                                str35 = str35;
                                i9 = 33;
                            } else {
                                str4 = str11;
                                str20 = str18;
                                str35 = str35;
                                i9 = 33;
                            }
                            if (context.getApplicationInfo().targetSdkVersion < i9) {
                                throw new RuntimeException(a3.n.f(i9, "The targetSdkVersion SDK must be ", " or more, if you do not want to upgrade targetSdkVersion, please apply with the old permissions"));
                            }
                            if (iVarH != null) {
                                arrayList4 = (ArrayList) iVarH.f2609c;
                                if (arrayList4.isEmpty()) {
                                    throw new IllegalStateException("No permissions are registered in the AndroidManifest.xml file");
                                }
                                int i20 = context.getApplicationInfo().minSdkVersion;
                                size2 = arrayList5.size();
                                i10 = 0;
                                while (i10 < size2) {
                                    i10++;
                                    str21 = (String) arrayList5.get(i10);
                                    int i21 = size2;
                                    str22 = str34;
                                    if (g5.u.f(str21, str22)) {
                                        str23 = str17;
                                        str24 = str20;
                                        str19 = str19;
                                        str17 = str23;
                                        i10 = i10;
                                        str20 = str24;
                                    } else {
                                        str23 = str17;
                                        str24 = str20;
                                        str19 = str19;
                                        str17 = str23;
                                        i10 = i10;
                                        str20 = str24;
                                    }
                                    str34 = str22;
                                    size2 = i21;
                                }
                            }
                            str7 = str34;
                            str8 = str33;
                            str31 = str9;
                            str3 = str10;
                            str2 = str16;
                            str5 = str32;
                            str6 = str35;
                            if (!g5.h.i()) {
                                if (g5.u.e(arrayList5, str30)) {
                                    arrayList5.add(str7);
                                }
                                if (g5.u.e(arrayList5, "android.permission.NEARBY_WIFI_DEVICES")) {
                                    arrayList5.add("android.permission.ACCESS_FINE_LOCATION");
                                }
                                if (g5.u.e(arrayList5, "android.permission.READ_MEDIA_IMAGES")) {
                                    arrayList5.add(str3);
                                } else {
                                    arrayList5.add(str3);
                                }
                            }
                            if (Build.VERSION.SDK_INT < 31) {
                                arrayList5.add("android.permission.ACCESS_FINE_LOCATION");
                            }
                            if (g5.u.e(arrayList5, str5)) {
                                if (g5.u.e(arrayList5, str3)) {
                                }
                                throw new IllegalArgumentException("If you have applied for MANAGE_EXTERNAL_STORAGE permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions");
                            }
                            if (!g5.h.g()) {
                                arrayList5.add(str2);
                            }
                            if (!g5.h.j()) {
                                arrayList5.add(str8);
                            }
                            if (g5.i.a(context, arrayList5)) {
                                eVar.getClass();
                                gVar.onGranted(arrayList5, true);
                            } else {
                                eVar.getClass();
                                g5.t.a(activityG, new ArrayList(arrayList5), eVar, gVar);
                            }
                        }
                    } catch (PackageManager.NameNotFoundException e10) {
                        e = e10;
                        str10 = "android.permission.READ_EXTERNAL_STORAGE";
                    }
                    i3 = context.getApplicationInfo().targetSdkVersion;
                    boolean z7 = bVar.f8508a;
                    if (i3 < 29 && !z7 && (g5.u.e(arrayList5, "android.permission.MANAGE_EXTERNAL_STORAGE") || !z4)) {
                        throw new IllegalStateException("Please register the android:requestLegacyExternalStorage=\"true\" attribute in the AndroidManifest.xml file, otherwise it will cause incompatibility with the old version");
                    }
                    if (i3 >= 30 && !g5.u.e(arrayList5, "android.permission.MANAGE_EXTERNAL_STORAGE") && !z4) {
                        throw new IllegalArgumentException("The storage permission application is abnormal. If you have adapted the scope storage, please register the <meta-data android:name=\"ScopedStorage\" android:value=\"true\" /> attribute in the AndroidManifest.xml file. If there is no adaptation scope storage, please use android.permission.MANAGE_EXTERNAL_STORAGE to apply for permission");
                    }
                }
            } else {
                str10 = "android.permission.READ_EXTERNAL_STORAGE";
                str11 = "android.permission.READ_MEDIA_AUDIO";
                str9 = "android.permission.WRITE_EXTERNAL_STORAGE";
            }
            str12 = "android.permission.BODY_SENSORS_BACKGROUND";
            str13 = "android.permission.ACCESS_BACKGROUND_LOCATION";
            if (g5.u.e(arrayList5, "android.permission.BODY_SENSORS_BACKGROUND")) {
                if (!g5.u.e(arrayList5, "android.permission.BODY_SENSORS_BACKGROUND") && !g5.u.e(arrayList5, "android.permission.BODY_SENSORS")) {
                    throw new IllegalArgumentException("Applying for background sensor permissions must contain android.permission.BODY_SENSORS");
                }
                size4 = arrayList5.size();
                i13 = 0;
                while (i13 < size4) {
                    Object obj7 = arrayList5.get(i13);
                    i13++;
                    str28 = (String) obj7;
                    if (!g5.u.f(str28, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                        throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_BACKGROUND_LOCATION at the same time is not supported");
                    }
                    if (!g5.u.f(str28, "android.permission.ACCESS_MEDIA_LOCATION")) {
                        throw new IllegalArgumentException("Applying for permissions android.permission.BODY_SENSORS_BACKGROUND and android.permission.ACCESS_MEDIA_LOCATION at the same time is not supported");
                    }
                }
            }
            if (g5.u.e(arrayList5, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                if (!g5.u.e(arrayList5, "android.permission.ACCESS_COARSE_LOCATION") && !g5.u.e(arrayList5, "android.permission.ACCESS_FINE_LOCATION")) {
                    throw new IllegalArgumentException("Applying for background positioning permissions must include android.permission.ACCESS_FINE_LOCATION");
                }
                size3 = arrayList5.size();
                i12 = 0;
                while (i12 < size3) {
                    Object obj8 = arrayList5.get(i12);
                    i12++;
                    int i110 = size3;
                    str27 = (String) obj8;
                    if (g5.u.f(str27, "android.permission.ACCESS_FINE_LOCATION") && !g5.u.f(str27, "android.permission.ACCESS_COARSE_LOCATION") && !g5.u.f(str27, "android.permission.ACCESS_BACKGROUND_LOCATION")) {
                        throw new IllegalArgumentException("Because it includes background location permissions, do not apply for permissions unrelated to location");
                    }
                    size3 = i110;
                }
            }
            str14 = "android.permission.PICTURE_IN_PICTURE";
            if (g5.u.e(arrayList5, "android.permission.PICTURE_IN_PICTURE") && iVarH != null) {
                str15 = "";
                arrayList = (ArrayList) iVarH.f2611e;
                str16 = "android.permission.BODY_SENSORS";
                i6 = 0;
                while (true) {
                    if (i6 < arrayList.size()) {
                        throw new IllegalArgumentException(a3.n.i("No activity registered supportsPictureInPicture attribute, please register \n<activity android:name=\"", activityG.getClass().getName().replace(activityG.getPackageName(), str15), "\" android:supportsPictureInPicture=\"true\" > in AndroidManifest.xml"));
                    }
                    if (((g5.a) arrayList.get(i6)).f8507a) {
                        break;
                        break;
                    }
                    str33 = str33;
                    iVarH = iVarH;
                    str34 = str34;
                    str36 = str36;
                    i6++;
                    str35 = str35;
                    str32 = str32;
                    str13 = str13;
                    str12 = str12;
                    str10 = str10;
                    str16 = str16;
                    str30 = str30;
                    str11 = str11;
                    str14 = str14;
                }
            } else {
                str16 = "android.permission.BODY_SENSORS";
                str15 = "";
            }
            str17 = "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE";
            if (g5.u.e(arrayList5, "android.permission.BIND_NOTIFICATION_LISTENER_SERVICE") && iVarH != null) {
                arrayList2 = (ArrayList) iVarH.f;
                str18 = str14;
                i7 = 0;
                while (true) {
                    if (i7 < arrayList2.size()) {
                        throw new IllegalArgumentException("No service registered permission attribute, please register <service android:permission=\"android.permission.BIND_NOTIFICATION_LISTENER_SERVICE\" > in AndroidManifest.xml");
                    }
                    if (TextUtils.equals(((g5.d) arrayList2.get(i7)).f8513b, str17)) {
                        break;
                        break;
                    }
                    String str39 = str13;
                    i7++;
                    str35 = str35;
                    str32 = str32;
                    str13 = str39;
                    str10 = str10;
                    str17 = str17;
                    str34 = str34;
                    str36 = str36;
                    str33 = str33;
                    iVarH = iVarH;
                    str9 = str9;
                    arrayList2 = arrayList2;
                    str12 = str12;
                    str16 = str16;
                    str30 = str30;
                    str11 = str11;
                }
            } else {
                str18 = str14;
            }
            if ((g5.u.e(arrayList5, "android.permission.BLUETOOTH_SCAN") || g5.u.e(arrayList5, "android.permission.NEARBY_WIFI_DEVICES")) && !g5.u.e(arrayList5, "android.permission.ACCESS_FINE_LOCATION") && iVarH != null) {
                arrayList3 = (ArrayList) iVarH.f2609c;
                size = arrayList3.size();
                i8 = 0;
                while (i8 < size) {
                    Object obj9 = arrayList3.get(i8);
                    int i111 = i8 + 1;
                    ArrayList arrayList9 = arrayList3;
                    cVar = (g5.c) obj9;
                    if ((g5.u.f(cVar.f8509a, "android.permission.BLUETOOTH_SCAN") || g5.u.f(cVar.f8509a, "android.permission.NEARBY_WIFI_DEVICES")) && (cVar.f8511c & 65536) == 0) {
                        if (cVar.f8510b != Integer.MAX_VALUE) {
                            strL = a3.n.l(new StringBuilder("android:maxSdkVersion=\""), cVar.f8510b, "\" ");
                        } else {
                            strL = str15;
                        }
                        StringBuilder sb5 = new StringBuilder("If your app doesn't use ");
                        sb5.append(cVar.f8509a);
                        sb5.append(" to get physical location, please change the <uses-permission android:name=\"");
                        sb5.append(cVar.f8509a);
                        sb5.append("\" ");
                        sb5.append(strL);
                        sb5.append("/> node in the manifest file to <uses-permission android:name=\"");
                        sb5.append(cVar.f8509a);
                        sb5.append("\" android:usesPermissionFlags=\"neverForLocation\" ");
                        sb5.append(strL);
                        sb5.append("/> node, if your app need use ");
                        throw new IllegalArgumentException(a3.n.m(sb5, cVar.f8509a, " to get physical location, also need to add android.permission.ACCESS_FINE_LOCATION permissions"));
                    }
                    i8 = i111;
                    arrayList3 = arrayList9;
                }
            }
            str19 = "android.permission.BLUETOOTH_CONNECT";
            if (g5.u.e(arrayList5, str30) || g5.u.e(arrayList5, "android.permission.NEARBY_WIFI_DEVICES") || g5.u.e(arrayList5, str12) || g5.u.e(arrayList5, "android.permission.READ_MEDIA_IMAGES") || g5.u.e(arrayList5, "android.permission.READ_MEDIA_VIDEO")) {
                str4 = str11;
            } else {
                str4 = str11;
                if (!g5.u.e(arrayList5, str4)) {
                    if (g5.u.e(arrayList5, "android.permission.BLUETOOTH_SCAN") || g5.u.e(arrayList5, "android.permission.BLUETOOTH_CONNECT") || g5.u.e(arrayList5, "android.permission.BLUETOOTH_ADVERTISE")) {
                        str30 = str30;
                    } else {
                        str30 = str30;
                        if (!g5.u.e(arrayList5, "android.permission.SCHEDULE_EXACT_ALARM")) {
                            if (g5.u.e(arrayList5, str32)) {
                                str20 = str18;
                                i9 = 30;
                            } else if (g5.u.e(arrayList5, str13)) {
                                str20 = str18;
                                str35 = str35;
                                i9 = 29;
                            } else {
                                String str40 = str;
                                if (g5.u.e(arrayList5, str40) || g5.u.e(arrayList5, str36)) {
                                    str = str40;
                                    str20 = str18;
                                    str35 = str35;
                                    i9 = 29;
                                } else if (g5.u.e(arrayList5, "android.permission.ACCEPT_HANDOVER")) {
                                    i9 = 28;
                                    str = str40;
                                    str20 = str18;
                                } else {
                                    if (g5.u.e(arrayList5, "android.permission.REQUEST_INSTALL_PACKAGES") || g5.u.e(arrayList5, "android.permission.ANSWER_PHONE_CALLS")) {
                                        str = str40;
                                        str26 = str35;
                                        str20 = str18;
                                    } else {
                                        str26 = str35;
                                        str = str40;
                                        str20 = str18;
                                        if (!g5.u.e(arrayList5, str26) && !g5.u.e(arrayList5, str20)) {
                                            str35 = str26;
                                            i9 = 23;
                                        }
                                    }
                                    str35 = str26;
                                    i9 = 26;
                                }
                            }
                        }
                    }
                    str20 = str18;
                    str35 = str35;
                    i9 = 31;
                }
                if (context.getApplicationInfo().targetSdkVersion < i9) {
                    throw new RuntimeException(a3.n.f(i9, "The targetSdkVersion SDK must be ", " or more, if you do not want to upgrade targetSdkVersion, please apply with the old permissions"));
                }
                if (iVarH != null) {
                    arrayList4 = (ArrayList) iVarH.f2609c;
                    if (arrayList4.isEmpty()) {
                        throw new IllegalStateException("No permissions are registered in the AndroidManifest.xml file");
                    }
                    int i22 = context.getApplicationInfo().minSdkVersion;
                    size2 = arrayList5.size();
                    i10 = 0;
                    while (i10 < size2) {
                        i10++;
                        str21 = (String) arrayList5.get(i10);
                        int i23 = size2;
                        str22 = str34;
                        if (g5.u.f(str21, str22) || g5.u.f(str21, str17)) {
                            str23 = str17;
                        } else {
                            str23 = str17;
                            if (!g5.u.f(str21, "android.permission.BIND_VPN_SERVICE")) {
                                if (g5.u.f(str21, str20)) {
                                    str17 = str23;
                                    i10 = i10;
                                } else {
                                    g5.h.a(arrayList4, str21, Integer.MAX_VALUE);
                                    if (g5.u.f(str21, str12)) {
                                        str24 = str20;
                                        g5.h.a(arrayList4, str16, Integer.MAX_VALUE);
                                    } else {
                                        str24 = str20;
                                        str16 = str16;
                                        if (!g5.u.f(str21, str13)) {
                                            if (i22 < 33) {
                                                if (g5.u.f(str21, "android.permission.READ_MEDIA_IMAGES") || g5.u.f(str21, "android.permission.READ_MEDIA_VIDEO") || g5.u.f(str21, str4)) {
                                                    String str41 = str10;
                                                    g5.h.a(arrayList4, str41, 32);
                                                    str10 = str41;
                                                } else {
                                                    if (g5.u.f(str21, "android.permission.NEARBY_WIFI_DEVICES")) {
                                                        g5.h.a(arrayList4, "android.permission.ACCESS_FINE_LOCATION", 32);
                                                    }
                                                    str20 = str24;
                                                }
                                            }
                                            str10 = str10;
                                            str13 = str13;
                                            if (i22 < 31) {
                                                str25 = str12;
                                                if (g5.u.f(str21, "android.permission.BLUETOOTH_SCAN")) {
                                                    g5.h.a(arrayList4, "android.permission.BLUETOOTH_ADMIN", 30);
                                                    g5.h.a(arrayList4, "android.permission.ACCESS_FINE_LOCATION", 30);
                                                } else if (g5.u.f(str21, str19)) {
                                                    g5.h.a(arrayList4, "android.permission.BLUETOOTH", 30);
                                                } else {
                                                    i11 = 30;
                                                    if (g5.u.f(str21, "android.permission.BLUETOOTH_ADVERTISE")) {
                                                        g5.h.a(arrayList4, "android.permission.BLUETOOTH_ADMIN", 30);
                                                    }
                                                }
                                                str12 = str25;
                                                str17 = str23;
                                                str20 = str24;
                                            } else {
                                                str25 = str12;
                                                i11 = 30;
                                            }
                                            if (i22 < i11) {
                                                str32 = str32;
                                                if (g5.u.f(str21, str32)) {
                                                    g5.h.a(arrayList4, str10, 29);
                                                    g5.h.a(arrayList4, str9, 29);
                                                    str19 = str19;
                                                    str32 = str32;
                                                    str12 = str25;
                                                }
                                                str17 = str23;
                                                str20 = str24;
                                            } else {
                                                str32 = str32;
                                            }
                                            String str42 = str19;
                                            String str43 = str9;
                                            int i24 = i22;
                                            if (i22 < 26) {
                                                String str44 = str35;
                                                if (g5.u.f(str21, str44)) {
                                                    str35 = str44;
                                                    g5.h.a(arrayList4, str33, 25);
                                                } else {
                                                    str35 = str44;
                                                    String str45 = str33;
                                                    if (g5.u.f(str21, "com.android.permission.GET_INSTALLED_APPS")) {
                                                        g5.h.a(arrayList4, "android.permission.QUERY_ALL_PACKAGES", Integer.MAX_VALUE);
                                                    }
                                                    str33 = str45;
                                                }
                                            } else {
                                                String str46 = str33;
                                                if (g5.u.f(str21, "com.android.permission.GET_INSTALLED_APPS")) {
                                                    g5.h.a(arrayList4, "android.permission.QUERY_ALL_PACKAGES", Integer.MAX_VALUE);
                                                }
                                                str33 = str46;
                                            }
                                            i22 = i24;
                                            str12 = str25;
                                            str9 = str43;
                                            str19 = str42;
                                            str17 = str23;
                                            str20 = str24;
                                        } else if (context.getApplicationInfo().targetSdkVersion >= 31) {
                                            g5.h.a(arrayList4, "android.permission.ACCESS_FINE_LOCATION", 30);
                                            g5.h.a(arrayList4, "android.permission.ACCESS_COARSE_LOCATION", Integer.MAX_VALUE);
                                        } else {
                                            g5.h.a(arrayList4, "android.permission.ACCESS_FINE_LOCATION", Integer.MAX_VALUE);
                                        }
                                        str16 = str16;
                                    }
                                }
                                str34 = str22;
                                size2 = i23;
                            }
                            str17 = str23;
                            i10 = i10;
                            str20 = str24;
                            str34 = str22;
                            size2 = i23;
                        }
                        str24 = str20;
                        str19 = str19;
                        str17 = str23;
                        i10 = i10;
                        str20 = str24;
                        str34 = str22;
                        size2 = i23;
                    }
                }
                str7 = str34;
                str8 = str33;
                str31 = str9;
                str3 = str10;
                str2 = str16;
                str5 = str32;
                str6 = str35;
            }
            str20 = str18;
            str35 = str35;
            i9 = 33;
            if (context.getApplicationInfo().targetSdkVersion < i9) {
                throw new RuntimeException(a3.n.f(i9, "The targetSdkVersion SDK must be ", " or more, if you do not want to upgrade targetSdkVersion, please apply with the old permissions"));
            }
            if (iVarH != null) {
                arrayList4 = (ArrayList) iVarH.f2609c;
                if (arrayList4.isEmpty()) {
                    throw new IllegalStateException("No permissions are registered in the AndroidManifest.xml file");
                }
                int i25 = context.getApplicationInfo().minSdkVersion;
                size2 = arrayList5.size();
                i10 = 0;
                while (i10 < size2) {
                    i10++;
                    str21 = (String) arrayList5.get(i10);
                    int i26 = size2;
                    str22 = str34;
                    if (g5.u.f(str21, str22)) {
                        str23 = str17;
                        str24 = str20;
                        str19 = str19;
                        str17 = str23;
                        i10 = i10;
                        str20 = str24;
                    } else {
                        str23 = str17;
                        str24 = str20;
                        str19 = str19;
                        str17 = str23;
                        i10 = i10;
                        str20 = str24;
                    }
                    str34 = str22;
                    size2 = i26;
                }
            }
            str7 = str34;
            str8 = str33;
            str31 = str9;
            str3 = str10;
            str2 = str16;
            str5 = str32;
            str6 = str35;
        } else {
            str = "android.permission.ACTIVITY_RECOGNITION";
            str30 = "android.permission.POST_NOTIFICATIONS";
            str2 = "android.permission.BODY_SENSORS";
            str3 = "android.permission.READ_EXTERNAL_STORAGE";
            str4 = "android.permission.READ_MEDIA_AUDIO";
            str5 = "android.permission.MANAGE_EXTERNAL_STORAGE";
            str6 = "android.permission.READ_PHONE_NUMBERS";
            str7 = "android.permission.NOTIFICATION_SERVICE";
            str8 = str33;
        }
        if (!g5.h.i()) {
            if (g5.u.e(arrayList5, str30) && !g5.u.e(arrayList5, str7)) {
                arrayList5.add(str7);
            }
            if (g5.u.e(arrayList5, "android.permission.NEARBY_WIFI_DEVICES") && !g5.u.e(arrayList5, "android.permission.ACCESS_FINE_LOCATION")) {
                arrayList5.add("android.permission.ACCESS_FINE_LOCATION");
            }
            if ((g5.u.e(arrayList5, "android.permission.READ_MEDIA_IMAGES") || g5.u.e(arrayList5, "android.permission.READ_MEDIA_VIDEO") || g5.u.e(arrayList5, str4)) && !g5.u.e(arrayList5, str3)) {
                arrayList5.add(str3);
            }
        }
        if (Build.VERSION.SDK_INT < 31 && g5.u.e(arrayList5, "android.permission.BLUETOOTH_SCAN") && !g5.u.e(arrayList5, "android.permission.ACCESS_FINE_LOCATION")) {
            arrayList5.add("android.permission.ACCESS_FINE_LOCATION");
        }
        if (g5.u.e(arrayList5, str5)) {
            if (!g5.u.e(arrayList5, str3) || g5.u.e(arrayList5, str31)) {
                throw new IllegalArgumentException("If you have applied for MANAGE_EXTERNAL_STORAGE permissions, do not apply for the READ_EXTERNAL_STORAGE and WRITE_EXTERNAL_STORAGE permissions");
            }
            if (!g5.h.h()) {
                arrayList5.add(str3);
                arrayList5.add(str31);
            }
        }
        if (!g5.h.g() && g5.u.e(arrayList5, str) && !g5.u.e(arrayList5, str2)) {
            arrayList5.add(str2);
        }
        if (!g5.h.j() && g5.u.e(arrayList5, str6) && !g5.u.e(arrayList5, str8)) {
            arrayList5.add(str8);
        }
        if (g5.i.a(context, arrayList5)) {
            eVar.getClass();
            gVar.onGranted(arrayList5, true);
        } else {
            eVar.getClass();
            g5.t.a(activityG, new ArrayList(arrayList5), eVar, gVar);
        }
    }

    public void n(IOException iOException) {
        y5.d dVar = (y5.d) this.f1627c;
        synchronized (dVar.f11031c) {
            dVar.f11035h = true;
        }
        y5.e eVarH = ((z5.b) this.f1628d).h();
        synchronized (eVarH.f11037b) {
            try {
                if (iOException instanceof StreamResetException) {
                    ErrorCode errorCode = ((StreamResetException) iOException).errorCode;
                    if (errorCode == ErrorCode.REFUSED_STREAM) {
                        int i3 = eVarH.f11047n + 1;
                        eVarH.f11047n = i3;
                        if (i3 > 1) {
                            eVarH.f11045k = true;
                            eVarH.f11046l++;
                        }
                    } else if (errorCode != ErrorCode.CANCEL) {
                        eVarH.f11045k = true;
                        eVarH.f11046l++;
                    }
                } else {
                    if (!(eVarH.f11042h != null) || (iOException instanceof ConnectionShutdownException)) {
                        eVarH.f11045k = true;
                        if (eVarH.m == 0) {
                            if (iOException != null) {
                                eVarH.f11037b.a(eVarH.f11038c, iOException);
                            }
                            eVarH.f11046l++;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void o() {
        int itemCount;
        a2.c cVar = (a2.c) this.f1626b;
        a2.b bVar = (a2.b) this.f1625a;
        ViewPager2 viewPager2 = (ViewPager2) this.f1628d;
        int i3 = R.id.accessibilityActionPageLeft;
        a1.m(viewPager2, R.id.accessibilityActionPageLeft);
        a1.i(viewPager2, 0);
        a1.m(viewPager2, R.id.accessibilityActionPageRight);
        a1.i(viewPager2, 0);
        a1.m(viewPager2, R.id.accessibilityActionPageUp);
        a1.i(viewPager2, 0);
        a1.m(viewPager2, R.id.accessibilityActionPageDown);
        a1.i(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (itemCount = viewPager2.getAdapter().getItemCount()) == 0 || !viewPager2.f2545r) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.f2533d < itemCount - 1) {
                a1.n(viewPager2, new o0.g(R.id.accessibilityActionPageDown), null, bVar);
            }
            if (viewPager2.f2533d > 0) {
                a1.n(viewPager2, new o0.g(R.id.accessibilityActionPageUp), null, cVar);
                return;
            }
            return;
        }
        boolean z4 = viewPager2.f2535g.z() == 1;
        int i6 = z4 ? 16908360 : 16908361;
        if (z4) {
            i3 = 16908361;
        }
        if (viewPager2.f2533d < itemCount - 1) {
            a1.n(viewPager2, new o0.g(i6), null, bVar);
        }
        if (viewPager2.f2533d > 0) {
            a1.n(viewPager2, new o0.g(i3), null, cVar);
        }
    }

    public u(int i3) {
        switch (i3) {
            case 5:
                this.f1626b = new ArrayDeque();
                this.f1627c = new ArrayDeque();
                this.f1628d = new ArrayDeque();
                break;
            case 8:
                this.f1625a = new m0.d(10);
                this.f1626b = new p.k();
                this.f1627c = new ArrayList();
                this.f1628d = new HashSet();
                break;
            default:
                this.f1625a = new p.b();
                this.f1626b = new SparseArray();
                this.f1627c = new p.e();
                this.f1628d = new p.b();
                break;
        }
    }

    public u(Typeface typeface, x0.b bVar) {
        int i3;
        int i6;
        int i7;
        int i8;
        this.f1628d = typeface;
        this.f1625a = bVar;
        this.f1627c = new t(1024);
        int iA = bVar.a(6);
        if (iA != 0) {
            int i9 = iA + bVar.f9091a;
            i3 = ((ByteBuffer) bVar.f9094d).getInt(((ByteBuffer) bVar.f9094d).getInt(i9) + i9);
        } else {
            i3 = 0;
        }
        this.f1626b = new char[i3 * 2];
        int iA2 = bVar.a(6);
        if (iA2 != 0) {
            int i10 = iA2 + bVar.f9091a;
            i6 = ((ByteBuffer) bVar.f9094d).getInt(((ByteBuffer) bVar.f9094d).getInt(i10) + i10);
        } else {
            i6 = 0;
        }
        for (int i11 = 0; i11 < i6; i11++) {
            p pVar = new p(this, i11);
            x0.a aVarB = pVar.b();
            int iA3 = aVarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) aVarB.f9094d).getInt(iA3 + aVarB.f9091a) : 0, (char[]) this.f1626b, i11 * 2);
            x0.a aVarB2 = pVar.b();
            int iA4 = aVarB2.a(16);
            if (iA4 != 0) {
                int i12 = iA4 + aVarB2.f9091a;
                i7 = ((ByteBuffer) aVarB2.f9094d).getInt(((ByteBuffer) aVarB2.f9094d).getInt(i12) + i12);
            } else {
                i7 = 0;
            }
            no.nordicsemi.android.support.v18.scanner.b.f("invalid metadata codepoint length", i7 > 0);
            t tVar = (t) this.f1627c;
            x0.a aVarB3 = pVar.b();
            int iA5 = aVarB3.a(16);
            if (iA5 != 0) {
                int i13 = iA5 + aVarB3.f9091a;
                i8 = ((ByteBuffer) aVarB3.f9094d).getInt(((ByteBuffer) aVarB3.f9094d).getInt(i13) + i13);
            } else {
                i8 = 0;
            }
            tVar.a(pVar, 0, i8 - 1);
        }
    }

    public u(Context context) {
        this.f1625a = new ArrayList();
        this.f1626b = context;
    }
}
