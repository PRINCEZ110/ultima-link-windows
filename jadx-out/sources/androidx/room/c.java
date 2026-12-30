package androidx.room;

import android.content.Context;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f2358a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2359b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z2.e f2360c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a2.b f2361d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f2362e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final RoomDatabase$JournalMode f2363g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Executor f2364h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Executor f2365i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f2366j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set f2367k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final List f2368l;
    public final List m;

    public c(Context context, String str, z2.e eVar, a2.b bVar, ArrayList arrayList, boolean z4, RoomDatabase$JournalMode roomDatabase$JournalMode, Executor executor, Executor executor2, boolean z6, LinkedHashSet linkedHashSet, ArrayList arrayList2, ArrayList arrayList3) {
        s5.d.e(context, com.umeng.analytics.pro.f.X);
        s5.d.e(bVar, "migrationContainer");
        s5.d.e(executor, "queryExecutor");
        s5.d.e(executor2, "transactionExecutor");
        s5.d.e(arrayList2, "typeConverters");
        s5.d.e(arrayList3, "autoMigrationSpecs");
        this.f2358a = context;
        this.f2359b = str;
        this.f2360c = eVar;
        this.f2361d = bVar;
        this.f2362e = arrayList;
        this.f = z4;
        this.f2363g = roomDatabase$JournalMode;
        this.f2364h = executor;
        this.f2365i = executor2;
        this.f2366j = z6;
        this.f2367k = linkedHashSet;
        this.f2368l = arrayList2;
        this.m = arrayList3;
    }
}
