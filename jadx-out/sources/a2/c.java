package a2;

import a3.h;
import a3.n;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.a1;
import androidx.appcompat.widget.m;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.o;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.emoji2.text.u;
import androidx.lifecycle.r;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.a0;
import com.airbnb.lottie.network.FileExtension;
import com.blankj.utilcode.util.l;
import com.blankj.utilcode.util.s;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.behavior.SwipeDismissBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.internal.ScrimInsetsFrameLayout;
import com.google.android.material.navigation.NavigationBarView;
import com.jieli.bluetooth.impl.BluetoothSpp;
import com.yscoco.ysappsystemlib.model.HttpCallback;
import i4.g;
import j.d0;
import j.i;
import j.k;
import j.w;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.lang.ref.ReferenceQueue;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.zip.ZipInputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import n0.e2;
import n0.g2;
import n0.i0;
import n0.j0;
import n0.y;
import o0.t;
import okhttp3.x;
import p4.f;
import r2.j;
import y.e;

/* JADX INFO: loaded from: classes.dex */
public class c implements w, a1, i, o, t, y, com.google.android.material.button.a, v4.a, h, g, f, j {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static c f66c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f67a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f68b;

    public /* synthetic */ c(int i3, Object obj) {
        this.f67a = i3;
        this.f68b = obj;
    }

    public void A(String str) {
        ArrayList arrayList = (ArrayList) this.f68b;
        int i3 = 0;
        while (i3 < arrayList.size()) {
            if (str.equalsIgnoreCase((String) arrayList.get(i3))) {
                arrayList.remove(i3);
                arrayList.remove(i3);
                i3 -= 2;
            }
            i3 += 2;
        }
    }

    public void B(String str, String str2) {
        okhttp3.o.a(str);
        okhttp3.o.b(str2, str);
        A(str);
        q(str, str2);
    }

    @Override // j.w
    public void a(k kVar, boolean z4) {
        if (kVar instanceof d0) {
            ((d0) kVar).f8724z.k().c(false);
        }
        w wVar = ((m) this.f68b).f859e;
        if (wVar != null) {
            wVar.a(kVar, z4);
        }
    }

    @Override // a3.h
    public void accept(Object obj, Object obj2) {
        y3.c cVar = (y3.c) obj2;
        e3.a aVar = (e3.a) ((e3.c) obj).o();
        TelemetryData telemetryData = (TelemetryData) this.f68b;
        Parcel parcelObtain = Parcel.obtain();
        parcelObtain.writeInterfaceToken(aVar.f3564c);
        int i3 = p3.a.f9800a;
        if (telemetryData == null) {
            parcelObtain.writeInt(0);
        } else {
            parcelObtain.writeInt(1);
            telemetryData.writeToParcel(parcelObtain, 0);
        }
        try {
            aVar.f3563b.transact(1, parcelObtain, null, 1);
            parcelObtain.recycle();
            cVar.f10894a.e(null);
        } catch (Throwable th) {
            parcelObtain.recycle();
            throw th;
        }
    }

    @Override // o0.t
    public boolean b(View view) {
        int i3 = this.f67a;
        Object obj = this.f68b;
        switch (i3) {
            case 9:
                int currentItem = ((ViewPager2) view).getCurrentItem() - 1;
                ViewPager2 viewPager2 = (ViewPager2) ((u) obj).f1628d;
                if (viewPager2.f2545r) {
                    viewPager2.d(currentItem, true);
                }
                return true;
            case 16:
                SwipeDismissBehavior swipeDismissBehavior = (SwipeDismissBehavior) obj;
                if (!swipeDismissBehavior.s(view)) {
                    return false;
                }
                WeakHashMap weakHashMap = n0.a1.f9068a;
                boolean z4 = j0.d(view) == 1;
                int i6 = swipeDismissBehavior.f4019d;
                view.offsetLeftAndRight((!(i6 == 0 && z4) && (i6 != 1 || z4)) ? view.getWidth() : -view.getWidth());
                view.setAlpha(0.0f);
                return true;
            default:
                DrawerLayout drawerLayout = (DrawerLayout) obj;
                if (!DrawerLayout.j(view) || drawerLayout.f(view) == 2) {
                    return false;
                }
                drawerLayout.b(view);
                return true;
        }
    }

    @Override // p4.f
    public int c() {
        return ((ExtendedFloatingActionButton) this.f68b).getCollapsedSize();
    }

    @Override // j.w
    public boolean e(k kVar) {
        m mVar = (m) this.f68b;
        if (kVar == mVar.f857c) {
            return false;
        }
        mVar.f877y = ((d0) kVar).A.f8786a;
        w wVar = mVar.f859e;
        if (wVar != null) {
            return wVar.e(kVar);
        }
        return false;
    }

    @Override // p4.f
    public int f() {
        return ((ExtendedFloatingActionButton) this.f68b).getCollapsedPadding();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // n0.y
    public g2 g(View view, g2 g2Var) {
        int i3 = this.f67a;
        boolean z4 = true;
        int i6 = 0;
        Object obj = this.f68b;
        switch (i3) {
            case 10:
                AppBarLayout appBarLayout = (AppBarLayout) obj;
                WeakHashMap weakHashMap = n0.a1.f9068a;
                g2 g2Var2 = i0.b(appBarLayout) ? g2Var : null;
                if (!m0.b.a(appBarLayout.f3922g, g2Var2)) {
                    appBarLayout.f3922g = g2Var2;
                    if (appBarLayout.f3936v != null && appBarLayout.getTopInset() > 0) {
                        i6 = 1;
                    }
                    appBarLayout.setWillNotDraw(i6 ^ 1);
                    appBarLayout.requestLayout();
                }
                return g2Var;
            case 14:
                ScrimInsetsFrameLayout scrimInsetsFrameLayout = (ScrimInsetsFrameLayout) obj;
                if (scrimInsetsFrameLayout.f4438b == null) {
                    scrimInsetsFrameLayout.f4438b = new Rect();
                }
                Rect rect = scrimInsetsFrameLayout.f4438b;
                int iB = g2Var.b();
                e2 e2Var = g2Var.f9096a;
                rect.set(iB, g2Var.d(), g2Var.c(), g2Var.a());
                scrimInsetsFrameLayout.a(g2Var);
                if (!e2Var.j().equals(e0.c.f8372e) && scrimInsetsFrameLayout.f4437a != null) {
                    z4 = false;
                }
                scrimInsetsFrameLayout.setWillNotDraw(z4);
                WeakHashMap weakHashMap2 = n0.a1.f9068a;
                i0.k(scrimInsetsFrameLayout);
                return e2Var.c();
            default:
                e2 e2Var2 = g2Var.f9096a;
                CoordinatorLayout coordinatorLayout = (CoordinatorLayout) obj;
                if (!m0.b.a(coordinatorLayout.f1434n, g2Var)) {
                    coordinatorLayout.f1434n = g2Var;
                    boolean z6 = g2Var.d() > 0;
                    coordinatorLayout.f1435o = z6;
                    coordinatorLayout.setWillNotDraw(!z6 && coordinatorLayout.getBackground() == null);
                    if (!e2Var2.m()) {
                        int childCount = coordinatorLayout.getChildCount();
                        while (i6 < childCount) {
                            View childAt = coordinatorLayout.getChildAt(i6);
                            WeakHashMap weakHashMap3 = n0.a1.f9068a;
                            if (!i0.b(childAt) || ((e) childAt.getLayoutParams()).f10786a == null || !e2Var2.m()) {
                                i6++;
                            }
                        }
                    }
                    coordinatorLayout.requestLayout();
                }
                return g2Var;
        }
    }

    @Override // p4.f
    public int h() {
        return ((ExtendedFloatingActionButton) this.f68b).getCollapsedPadding();
    }

    @Override // androidx.databinding.o
    public void i(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // j.i
    public void j(k kVar) {
        switch (this.f67a) {
            case 5:
                Toolbar toolbar = (Toolbar) this.f68b;
                m mVar = toolbar.f693a.f544t;
                if (mVar == null || !mVar.g()) {
                    Iterator it = toolbar.G.f9130b.iterator();
                    if (it.hasNext()) {
                        throw n.d(it);
                    }
                }
                b bVar = toolbar.O;
                if (bVar != null) {
                    bVar.j(kVar);
                    return;
                }
                return;
            default:
                return;
        }
    }

    @Override // j.i
    public boolean k(k kVar, MenuItem menuItem) {
        switch (this.f67a) {
            case 5:
                return false;
            default:
                NavigationBarView navigationBarView = (NavigationBarView) this.f68b;
                int i3 = NavigationBarView.f;
                navigationBarView.getClass();
                com.google.android.material.navigation.h hVar = navigationBarView.f4628e;
                return (hVar == null || hVar.onNavigationItemSelected(menuItem)) ? false : true;
        }
    }

    public void m(String str, okhttp3.m mVar, HttpCallback httpCallback) {
        String lowerCase;
        int i3 = s.f3200a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        b2.i iVar = new b2.i(4);
        iVar.j("http://service.yscoco.com/index.php/".concat(str));
        ((c) iVar.f2610d).o("timestamp", String.valueOf(jCurrentTimeMillis));
        ((c) iVar.f2610d).o("appId", l.a("ysapp").f3192a.getString("appId", ""));
        ((c) iVar.f2610d).o("appKey", l.a("ysapp").f3192a.getString("appKey", ""));
        String string = l.a("ysapp").f3192a.getString("deviceId", "");
        int i6 = 1;
        if (TextUtils.isEmpty(string)) {
            string = UUID.randomUUID().toString();
            l.a("ysapp").b("deviceId", string, true);
        }
        ((c) iVar.f2610d).o(BluetoothSpp.f5180h, string);
        ((c) iVar.f2610d).o("osType", "0");
        ((c) iVar.f2610d).o("osVersion", String.valueOf(Build.VERSION.SDK_INT));
        String str2 = "593b51e46403e094d53b8fa93af304ed" + jCurrentTimeMillis;
        try {
            SecretKeySpec secretKeySpec = new SecretKeySpec("593b51e46403e094d53b8fa93af304ed".getBytes(), "HmacSHA1");
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(secretKeySpec);
            lowerCase = com.blankj.utilcode.util.b.b(mac.doFinal(str2.getBytes())).toLowerCase();
        } catch (InvalidKeyException | NoSuchAlgorithmException e7) {
            System.err.println(e7.getMessage());
            lowerCase = null;
        }
        ((c) iVar.f2610d).o("sign", lowerCase);
        iVar.e("POST", mVar);
        x xVarA = iVar.a();
        okhttp3.u uVar = (okhttp3.u) this.f68b;
        uVar.getClass();
        okhttp3.w.c(uVar, xVarA).a(new b(i6, httpCallback));
    }

    @Override // androidx.databinding.o
    public void n(Object obj) {
        throw new ClassCastException();
    }

    public void o(String str, String str2) {
        okhttp3.o.a(str);
        okhttp3.o.b(str2, str);
        q(str, str2);
    }

    @Override // p4.f
    public int p() {
        return ((ExtendedFloatingActionButton) this.f68b).getCollapsedSize();
    }

    public void q(String str, String str2) {
        ArrayList arrayList = (ArrayList) this.f68b;
        arrayList.add(str);
        arrayList.add(str2.trim());
    }

    @Override // p4.f
    public ViewGroup.LayoutParams r() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f68b;
        return new ViewGroup.LayoutParams(extendedFloatingActionButton.getCollapsedSize(), extendedFloatingActionButton.getCollapsedSize());
    }

    public o0.h t(int i3) {
        return null;
    }

    @Override // v4.a
    public void u(Typeface typeface) {
        com.google.android.material.internal.c cVar = (com.google.android.material.internal.c) this.f68b;
        if (cVar.m(typeface)) {
            cVar.i(false);
        }
    }

    public o0.h v(int i3) {
        return null;
    }

    public a0 w(Context context, String str, InputStream inputStream, String str2, String str3) {
        a0 a0VarF;
        FileExtension fileExtension;
        b bVar = (b) this.f68b;
        if (str2 == null) {
            str2 = "application/json";
        }
        if (str2.contains("application/zip") || str2.contains("application/x-zip") || str2.contains("application/x-zip-compressed") || str.split("\\?")[0].endsWith(".lottie")) {
            d2.c.a();
            FileExtension fileExtension2 = FileExtension.ZIP;
            a0VarF = str3 != null ? com.airbnb.lottie.o.f(context, new ZipInputStream(new FileInputStream(bVar.z(str, inputStream, fileExtension2))), str) : com.airbnb.lottie.o.f(context, new ZipInputStream(inputStream), null);
            fileExtension = fileExtension2;
        } else {
            d2.c.a();
            fileExtension = FileExtension.JSON;
            a0VarF = str3 != null ? com.airbnb.lottie.o.c(new FileInputStream(bVar.z(str, inputStream, fileExtension).getAbsolutePath()), str) : com.airbnb.lottie.o.c(inputStream, null);
        }
        if (str3 != null && a0VarF.f2966a != null) {
            File file = new File(bVar.x(), b.v(str, fileExtension, true));
            File file2 = new File(file.getAbsolutePath().replace(".temp", ""));
            boolean zRenameTo = file.renameTo(file2);
            file2.toString();
            d2.c.a();
            if (!zRenameTo) {
                d2.c.b("Unable to rename cache file " + file.getAbsolutePath() + " to " + file2.getAbsolutePath() + ".");
            }
        }
        return a0VarF;
    }

    public void x(n3.c cVar) {
        n3.a aVar = (n3.a) this.f68b;
        aVar.f9246a = cVar;
        Iterator it = aVar.f9248c.iterator();
        while (it.hasNext()) {
            ((n3.j) it.next()).b();
        }
        aVar.f9248c.clear();
        aVar.f9247b = null;
    }

    public boolean z(int i3, int i6, Bundle bundle) {
        return false;
    }

    public c(int i3) {
        this.f67a = i3;
        switch (i3) {
            case 21:
                if (Build.VERSION.SDK_INT < 26) {
                    this.f68b = new o0.i(this);
                } else {
                    this.f68b = new o0.j(this);
                }
                break;
            case 22:
                this.f68b = new ArrayList(20);
                break;
            default:
                this.f68b = new okhttp3.u();
                break;
        }
    }

    public c(b bVar, y4.f fVar) {
        this.f67a = 0;
        this.f68b = bVar;
    }

    public c(androidx.databinding.x xVar, int i3, ReferenceQueue referenceQueue) {
        this.f67a = 6;
        this.f68b = new androidx.databinding.y(xVar, i3, this, referenceQueue);
    }

    private final void y(k kVar) {
    }

    @Override // androidx.appcompat.widget.a1
    public void d(int i3) {
    }

    @Override // androidx.appcompat.widget.a1
    public void l(int i3) {
    }

    @Override // androidx.databinding.o
    public void s(r rVar) {
    }
}
