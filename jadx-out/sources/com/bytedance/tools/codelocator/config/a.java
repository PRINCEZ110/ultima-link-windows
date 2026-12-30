package com.bytedance.tools.codelocator.config;

import android.app.Application;
import android.util.Log;
import androidx.emoji2.text.o;
import com.google.gson.annotations.SerializedName;
import i2.c;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import y4.f;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @SerializedName("debug")
    private boolean f3240a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("fetchConfig")
    private boolean f3241b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @SerializedName("enable")
    private Boolean f3242c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @SerializedName("enableLancetInfo")
    private Boolean f3243d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SerializedName("lazyInit")
    private boolean f3244e;

    @SerializedName("enableHookInflater")
    private boolean f;

    @SerializedName("viewIgnoreByClazzs")
    private Set<String> m = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$1
        {
            add("androidx.viewbinding.ViewBindings");
        }
    };

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @SerializedName("dialogIgnoreByClazzs")
    private Set<String> f3251n = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$2
        {
            add("androidx.fragment.app.DialogFragment");
            add("androidx.appcompat.app.AlertDialog$Builder");
        }
    };

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @SerializedName("dialogReturnByClazzs")
    private Set<String> f3252o = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$3
        {
            add("androidx.fragment.app.Fragment");
        }
    };

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @SerializedName("toastIgnoreByClazzs")
    private Set<String> f3253p = new HashSet();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @SerializedName("popupIgnoreByClazzs")
    private Set<String> f3254q = new HashSet();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @SerializedName("viewReturnByClazzs")
    private Set<String> f3255r = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$4
        {
            add("androidx.constraintlayout.widget.ConstraintLayout");
        }
    };

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @SerializedName("viewReturnByKeyWords")
    private Set<String> f3256s = new HashSet();

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    @SerializedName("viewIgnoreByKeyWords")
    private Set<String> f3258u = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$5
        {
            add("butterknife");
            add("_$_findCachedViewById");
            add("Lancet_");
            add("_lancet");
        }
    };

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @SerializedName("activityIgnoreByClazzs")
    private Set<String> f3259v = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$6
        {
            add("androidx.fragment.app.FragmentActivity$HostCallbacks");
            add("androidx.fragment.app.FragmentActivity");
            add("android.app.Activity");
            add("com.bytedance.router.route.ActivityRoute");
            add("com.bytedance.router.RouteManager");
            add("com.bytedance.router.route.SysComponentRoute");
            add("com.bytedance.router.SmartRoute");
            add("androidx.fragment.app.BaseFragmentActivityApi16");
            add("androidx.fragment.app.FragmentActivity");
            add("androidx.core.content.ContextCompat");
        }
    };

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @SerializedName("activityIgnoreByKeyWords")
    private Set<String> f3260w = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$7
        {
            add("_lancet");
            add("Lancet_");
        }
    };

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @SerializedName("dialogIgnoreByKeyWords")
    private Set<String> f3261x = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$8
        {
            add("_lancet");
            add("Lancet_");
        }
    };

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    @SerializedName("popupIgnoreByKeyWords")
    private Set<String> f3262y = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$9
        {
            add("_lancet");
            add("Lancet_");
        }
    };

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @SerializedName("toastIgnoreByKeyWords")
    private Set<String> f3263z = new HashSet<String>() { // from class: com.bytedance.tools.codelocator.config.CodeLocatorConfig$10
        {
            add("_lancet");
            add("Lancet_");
        }
    };

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final transient e f3250l = new e(9);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @SerializedName("viewMaxLoopCount")
    private int f3246h = 10;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @SerializedName("activityMaxLoopCount")
    private int f3247i = 20;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SerializedName("skipSystemTraceCount")
    private int f3245g = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @SerializedName("maxShowInfoLogCount")
    private int f3248j = 8;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final transient Set f3257t = Collections.EMPTY_SET;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @SerializedName("maxBroadcastTransferLength")
    private int f3249k = 240000;

    public a(f fVar) {
        this.f3240a = true;
        this.f3241b = true;
        this.f3242c = null;
        this.f3243d = null;
        this.f3240a = true;
        Boolean bool = Boolean.TRUE;
        this.f3242c = bool;
        this.f3243d = bool;
        this.f3244e = false;
        this.f = false;
        this.f3241b = true;
    }

    public final void a(String str) {
        this.f3259v.add(str);
    }

    public final void b(String str) {
        this.f3251n.add(str);
    }

    public final void c(String str) {
        this.f3254q.add(str);
    }

    public final void d(String str) {
        this.f3253p.add(str);
    }

    public final void e(String str) {
        this.m.add(str);
    }

    public final boolean f() {
        return this.f3241b;
    }

    public final int g() {
        return this.f3249k;
    }

    public final boolean h() {
        return this.f3240a;
    }

    public final boolean i() {
        Boolean bool = this.f3242c;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    public final boolean j() {
        return this.f;
    }

    public final boolean k() {
        Boolean bool = this.f3243d;
        return (bool == null || bool.booleanValue()) && i();
    }

    public final boolean l() {
        return this.f3244e;
    }

    public final void m(boolean z4, boolean z6) {
        this.f3242c = Boolean.valueOf(z4);
        this.f3243d = Boolean.valueOf(z6);
        c.f8641e = this;
        Application application = c.f8637a;
        if (application == null) {
            c.f8645j.post(new o(2));
            return;
        }
        c.h(application, this);
        c.j(c.f8637a, c.f8641e);
        if (!c.f8641e.i()) {
            Log.d("CodeLocator", "CodeLocator被禁用, 无法使用全部功能");
            c.k();
            return;
        }
        a aVar = c.f8641e;
        if (aVar != null && !aVar.k()) {
            Log.d("CodeLocator", "CodeLocator已启用, 但无法使用跳转功能");
        }
        c.i();
    }

    public final void n(a aVar) {
        if (aVar == null) {
            return;
        }
        int i3 = aVar.f3246h;
        if (i3 > 0) {
            this.f3246h = i3;
        }
        int i6 = aVar.f3247i;
        if (i6 > 0) {
            this.f3247i = i6;
        }
        int i7 = aVar.f3245g;
        if (i7 > 0) {
            this.f3245g = i7;
        }
        int i8 = aVar.f3248j;
        if (i8 > 0) {
            this.f3248j = i8;
        }
        int i9 = aVar.f3249k;
        if (i9 > 0) {
            this.f3249k = i9;
        }
        Boolean bool = aVar.f3242c;
        if (bool != null) {
            this.f3242c = bool;
        }
        Boolean bool2 = aVar.f3243d;
        if (bool2 != null) {
            this.f3243d = bool2;
        }
        this.f3240a = aVar.f3240a;
        this.f3244e = aVar.f3244e;
        this.f = aVar.f;
        this.f3241b = aVar.f3241b;
        Set<String> set = aVar.m;
        if (set != null) {
            this.m.addAll(set);
        }
        Set<String> set2 = aVar.f3256s;
        if (set2 != null) {
            this.f3256s.addAll(set2);
        }
        Set<String> set3 = aVar.f3253p;
        if (set3 != null) {
            this.f3253p.addAll(set3);
        }
        Set<String> set4 = aVar.f3254q;
        if (set4 != null) {
            this.f3254q.addAll(set4);
        }
        Set<String> set5 = aVar.f3255r;
        if (set5 != null) {
            this.f3255r.addAll(set5);
        }
        Set<String> set6 = aVar.f3251n;
        if (set6 != null) {
            this.f3251n.addAll(set6);
        }
        Set<String> set7 = aVar.f3252o;
        if (set7 != null) {
            this.f3252o.addAll(set7);
        }
        Set<String> set8 = aVar.f3258u;
        if (set8 != null) {
            this.f3258u.addAll(set8);
        }
        Set<String> set9 = aVar.f3260w;
        if (set9 != null) {
            this.f3260w.addAll(set9);
        }
        Set<String> set10 = aVar.f3261x;
        if (set10 != null) {
            this.f3261x.addAll(set10);
        }
        Set<String> set11 = aVar.f3263z;
        if (set11 != null) {
            this.f3263z.addAll(set11);
        }
        Set<String> set12 = aVar.f3259v;
        if (set12 != null) {
            this.f3259v.addAll(set12);
        }
        Set<String> set13 = aVar.f3262y;
        if (set13 != null) {
            this.f3262y.addAll(set13);
        }
    }
}
