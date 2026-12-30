package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Class f2399b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2400c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ArrayList f2401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ArrayList f2402e;
    public final ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Executor f2403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Executor f2404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f2405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RoomDatabase$JournalMode f2406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f2407k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final long f2408l;
    public final a2.b m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final LinkedHashSet f2409n;

    public n(Context context, Class cls, String str) {
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        this.f2398a = context;
        this.f2399b = cls;
        this.f2400c = str;
        this.f2401d = new ArrayList();
        this.f2402e = new ArrayList();
        this.f = new ArrayList();
        this.f2406j = RoomDatabase$JournalMode.f2354a;
        this.f2407k = true;
        this.f2408l = -1L;
        this.m = new a2.b(8);
        this.f2409n = new LinkedHashSet();
    }

    public final p a() {
        RoomDatabase$JournalMode roomDatabase$JournalMode;
        String str;
        Executor executor = this.f2403g;
        if (executor == null && this.f2404h == null) {
            d1.c cVar = k.a.f8854i;
            this.f2404h = cVar;
            this.f2403g = cVar;
        } else if (executor != null && this.f2404h == null) {
            this.f2404h = executor;
        } else if (executor == null) {
            this.f2403g = this.f2404h;
        }
        z2.e eVar = new z2.e(8);
        if (this.f2408l > 0) {
            throw new IllegalArgumentException("Required value was null.");
        }
        boolean z4 = this.f2405i;
        RoomDatabase$JournalMode roomDatabase$JournalMode2 = this.f2406j;
        roomDatabase$JournalMode2.getClass();
        Context context = this.f2398a;
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        if (roomDatabase$JournalMode2 != RoomDatabase$JournalMode.f2354a) {
            roomDatabase$JournalMode = roomDatabase$JournalMode2;
        } else {
            Object systemService = context.getSystemService("activity");
            ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
            roomDatabase$JournalMode = (activityManager == null || activityManager.isLowRamDevice()) ? RoomDatabase$JournalMode.f2355b : RoomDatabase$JournalMode.f2356c;
        }
        Executor executor2 = this.f2403g;
        if (executor2 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Executor executor3 = this.f2404h;
        if (executor3 == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        c cVar2 = new c(context, this.f2400c, eVar, this.m, this.f2401d, z4, roomDatabase$JournalMode, executor2, executor3, this.f2407k, this.f2409n, this.f2402e, this.f);
        Class cls = this.f2399b;
        Package r3 = cls.getPackage();
        s5.d.b(r3);
        String name = r3.getName();
        String canonicalName = cls.getCanonicalName();
        s5.d.b(canonicalName);
        s5.d.d(name, "fullPackage");
        if (name.length() != 0) {
            canonicalName = canonicalName.substring(name.length() + 1);
            s5.d.d(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String strReplace = canonicalName.replace('.', '_');
        s5.d.d(strReplace, "this as java.lang.String…replace(oldChar, newChar)");
        String strConcat = strReplace.concat("_Impl");
        try {
            if (name.length() == 0) {
                str = strConcat;
            } else {
                str = name + '.' + strConcat;
            }
            Class<?> cls2 = Class.forName(str, true, cls.getClassLoader());
            s5.d.c(cls2, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            p pVar = (p) cls2.newInstance();
            pVar.init(cVar2);
            return pVar;
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + cls.getCanonicalName() + ". " + strConcat + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + cls + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + cls + ".canonicalName");
        }
    }
}
