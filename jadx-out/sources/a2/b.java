package a2;

import a3.n;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.content.ClipDescription;
import android.content.Intent;
import android.graphics.Typeface;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.app.p0;
import androidx.appcompat.app.r0;
import androidx.appcompat.app.u0;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.h2;
import androidx.appcompat.widget.q;
import androidx.appcompat.widget.v3;
import androidx.databinding.o;
import androidx.databinding.x;
import androidx.emoji2.text.u;
import androidx.lifecycle.n0;
import androidx.lifecycle.q0;
import androidx.lifecycle.r;
import androidx.profileinstaller.ProfileInstallReceiver;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.network.FileExtension;
import com.blankj.utilcode.util.l;
import com.github.gzuliyujiang.wheelpicker.widget.TimeWheelLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.google.android.material.bottomappbar.BottomAppBar;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.internal.f;
import com.google.android.material.internal.f0;
import com.google.android.material.internal.g0;
import com.google.android.material.navigation.NavigationView;
import com.yscoco.ysappsystemlib.model.HttpCallback;
import com.yscoco.ysappsystemlib.model.HttpData;
import d1.d;
import g5.v;
import j.i;
import j.k;
import j.m;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.ReferenceQueue;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import n0.a1;
import n0.g2;
import n0.i0;
import n0.y;
import o0.t;
import okhttp3.a0;
import okhttp3.e;
import r2.j;

/* JADX INFO: loaded from: classes.dex */
public final class b implements e, HttpCallback, i, q, o, t, q0, y, f0, f, v4.a, d, v, h2, p4.f, v2.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f64a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f65b;

    public /* synthetic */ b(int i3, Object obj) {
        this.f64a = i3;
        this.f65b = obj;
    }

    public static String v(String str, FileExtension fileExtension, boolean z4) {
        String str2 = z4 ? ".temp" + fileExtension.extension : fileExtension.extension;
        String strReplaceAll = str.replaceAll("\\W+", "");
        int length = 242 - str2.length();
        if (strReplaceAll.length() > length) {
            try {
                byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(strReplaceAll.getBytes());
                StringBuilder sb = new StringBuilder();
                for (byte b3 : bArrDigest) {
                    sb.append(String.format("%02x", Byte.valueOf(b3)));
                }
                strReplaceAll = sb.toString();
            } catch (NoSuchAlgorithmException unused) {
                strReplaceAll = strReplaceAll.substring(0, length);
            }
        }
        return n.i("lottie_cache_", strReplaceAll, str2);
    }

    @Override // o0.t
    public boolean b(View view) {
        u uVar = (u) this.f65b;
        int currentItem = ((ViewPager2) view).getCurrentItem() + 1;
        ViewPager2 viewPager2 = (ViewPager2) uVar.f1628d;
        if (viewPager2.f2545r) {
            viewPager2.d(currentItem, true);
        }
        return true;
    }

    @Override // p4.f
    public int c() {
        return ((ExtendedFloatingActionButton) this.f65b).getMeasuredHeight();
    }

    @Override // androidx.lifecycle.q0
    public n0 d(Class cls, b1.c cVar) {
        n0 n0Var = null;
        for (b1.d dVar : (b1.d[]) this.f65b) {
            if (dVar.f2582a.equals(cls)) {
                Object objB = dVar.f2583b.b(cVar);
                n0Var = objB instanceof n0 ? (n0) objB : null;
            }
        }
        if (n0Var != null) {
            return n0Var;
        }
        throw new IllegalArgumentException("No initializer set for given class ".concat(cls.getName()));
    }

    @Override // androidx.appcompat.widget.h2
    public void e(k kVar, MenuItem menuItem) {
        ((j.e) this.f65b).f.removeCallbacksAndMessages(kVar);
    }

    @Override // p4.f
    public int f() {
        return ((ExtendedFloatingActionButton) this.f65b).f4379x;
    }

    @Override // n0.y
    public g2 g(View view, g2 g2Var) {
        CollapsingToolbarLayout collapsingToolbarLayout = (CollapsingToolbarLayout) this.f65b;
        WeakHashMap weakHashMap = a1.f9068a;
        g2 g2Var2 = i0.b(collapsingToolbarLayout) ? g2Var : null;
        if (!m0.b.a(collapsingToolbarLayout.A, g2Var2)) {
            collapsingToolbarLayout.A = g2Var2;
            collapsingToolbarLayout.requestLayout();
        }
        return g2Var.f9096a.c();
    }

    @Override // p4.f
    public int h() {
        return ((ExtendedFloatingActionButton) this.f65b).f4378w;
    }

    @Override // androidx.databinding.o
    public void i(Object obj) {
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // j.i
    public void j(k kVar) {
        switch (this.f64a) {
            case 3:
                r0 r0Var = (r0) this.f65b;
                Window.Callback callback = r0Var.f404b;
                if (r0Var.f403a.f1022a.p()) {
                    callback.onPanelClosed(108, kVar);
                } else if (callback.onPreparePanel(0, null, kVar)) {
                    callback.onMenuOpened(108, kVar);
                }
                break;
            case 5:
                i iVar = ((ActionMenuView) this.f65b).f546v;
                if (iVar != null) {
                    iVar.j(kVar);
                }
                break;
        }
    }

    @Override // j.i
    public boolean k(k kVar, MenuItem menuItem) {
        switch (this.f64a) {
            case 3:
                return false;
            case 4:
            default:
                ((NavigationView) this.f65b).getClass();
                return false;
            case 5:
                q qVar = ((ActionMenuView) this.f65b).A;
                if (qVar == null) {
                    return false;
                }
                Toolbar toolbar = (Toolbar) ((b) qVar).f65b;
                Iterator it = toolbar.G.f9130b.iterator();
                if (it.hasNext()) {
                    throw n.d(it);
                }
                v3 v3Var = toolbar.I;
                return v3Var != null ? ((p0) v3Var).f390a.f404b.onMenuItemSelected(0, menuItem) : false;
        }
    }

    @Override // androidx.appcompat.widget.h2
    public void l(k kVar, m mVar) {
        j.e eVar = (j.e) this.f65b;
        Handler handler = eVar.f;
        handler.removeCallbacksAndMessages(null);
        ArrayList arrayList = eVar.f8730h;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (kVar == ((j.d) arrayList.get(i3)).f8722b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 == -1) {
            return;
        }
        int i6 = i3 + 1;
        handler.postAtTime(new j.c(this, i6 < arrayList.size() ? (j.d) arrayList.get(i6) : null, mVar, kVar), kVar, SystemClock.uptimeMillis() + 200);
    }

    @Override // v2.c
    public String m(Object obj) {
        switch (this.f64a) {
            case 28:
                return ((r2.a) this.f65b).a(((Integer) obj).intValue());
            default:
                j jVar = (j) this.f65b;
                int iIntValue = ((Integer) obj).intValue();
                if (((TimeWheelLayout) ((c) jVar).f68b).l()) {
                    if (iIntValue == 0) {
                        iIntValue = 24;
                    }
                    if (iIntValue > 12) {
                        iIntValue -= 12;
                    }
                }
                return n.e(iIntValue, iIntValue < 10 ? "0" : "");
        }
    }

    @Override // androidx.databinding.o
    public void n(Object obj) {
        throw new ClassCastException();
    }

    @Override // d1.d
    public void o() {
        Log.d("ProfileInstaller", "DIAGNOSTIC_PROFILE_IS_COMPRESSED");
    }

    @Override // com.yscoco.ysappsystemlib.model.HttpCallback
    public void onFailure(int i3, String str) {
    }

    @Override // okhttp3.e
    public void onResponse(okhttp3.d dVar, a0 a0Var) {
        HttpCallback httpCallback = (HttpCallback) this.f65b;
        int i3 = a0Var.f9439c;
        boolean z4 = i3 >= 200 && i3 < 300;
        String str = a0Var.f9440d;
        if (!z4) {
            com.blankj.utilcode.util.e.b("Request failed " + i3 + "_" + str);
            if (httpCallback != null) {
                httpCallback.onFailure(i3, str);
                return;
            }
            return;
        }
        try {
            HttpData httpData = (HttpData) com.blankj.utilcode.util.d.a(a0Var.f9442g.q());
            com.blankj.utilcode.util.e.a("Request", httpData);
            if (httpData.isRequestSucceed()) {
                if (httpCallback != null) {
                    httpCallback.onSuccess(httpData);
                    return;
                }
                return;
            }
            com.blankj.utilcode.util.e.b("Request failed " + httpData.getCode() + "_" + httpData.getMessage());
            if (httpCallback != null) {
                httpCallback.onFailure(httpData.getCode(), httpData.getMessage());
            }
        } catch (Exception e7) {
            if (httpCallback != null) {
                httpCallback.onFailure(-1, "Request data error " + e7.getMessage());
            }
        }
    }

    @Override // com.yscoco.ysappsystemlib.model.HttpCallback
    public void onSuccess(Object obj) {
        String str = (String) this.f65b;
        l.a("ysapp").f3192a.edit().putBoolean("appDeviceMac" + str.replaceAll(":", ""), true).apply();
    }

    @Override // p4.f
    public int p() {
        ExtendedFloatingActionButton extendedFloatingActionButton = (ExtendedFloatingActionButton) this.f65b;
        return (extendedFloatingActionButton.getMeasuredWidth() - (extendedFloatingActionButton.getCollapsedPadding() * 2)) + extendedFloatingActionButton.f4378w + extendedFloatingActionButton.f4379x;
    }

    @Override // d1.d
    public void q(int i3, Object obj) {
        String str;
        switch (i3) {
            case 1:
                str = "RESULT_INSTALL_SUCCESS";
                break;
            case 2:
                str = "RESULT_ALREADY_INSTALLED";
                break;
            case 3:
                str = "RESULT_UNSUPPORTED_ART_VERSION";
                break;
            case 4:
                str = "RESULT_NOT_WRITABLE";
                break;
            case 5:
                str = "RESULT_DESIRED_FORMAT_UNSUPPORTED";
                break;
            case 6:
                str = "RESULT_BASELINE_PROFILE_NOT_FOUND";
                break;
            case 7:
                str = "RESULT_IO_EXCEPTION";
                break;
            case 8:
                str = "RESULT_PARSE_EXCEPTION";
                break;
            case 9:
            default:
                str = "";
                break;
            case 10:
                str = "RESULT_INSTALL_SKIP_FILE_SUCCESS";
                break;
            case 11:
                str = "RESULT_DELETE_SKIP_FILE_SUCCESS";
                break;
        }
        if (i3 == 6 || i3 == 7 || i3 == 8) {
            Log.e("ProfileInstaller", str, (Throwable) obj);
        } else {
            Log.d("ProfileInstaller", str);
        }
        ((ProfileInstallReceiver) this.f65b).setResultCode(i3);
    }

    @Override // p4.f
    public ViewGroup.LayoutParams r() {
        return new ViewGroup.LayoutParams(-2, -2);
    }

    @Override // g5.v
    public void startActivityForResult(Intent intent, int i3) {
        switch (this.f64a) {
            case 19:
                ((Activity) this.f65b).startActivityForResult(intent, i3);
                break;
            default:
                ((g5.t) this.f65b).startActivityForResult(intent, i3);
                break;
        }
    }

    @Override // com.google.android.material.internal.f0
    public g2 t(View view, g2 g2Var, g0 g0Var) {
        boolean z4;
        BottomAppBar bottomAppBar = (BottomAppBar) this.f65b;
        if (bottomAppBar.f4032k0) {
            bottomAppBar.f4038q0 = g2Var.a();
        }
        boolean z6 = false;
        if (bottomAppBar.f4033l0) {
            z4 = bottomAppBar.f4040s0 != g2Var.b();
            bottomAppBar.f4040s0 = g2Var.b();
        } else {
            z4 = false;
        }
        if (bottomAppBar.f4034m0) {
            boolean z7 = bottomAppBar.f4039r0 != g2Var.c();
            bottomAppBar.f4039r0 = g2Var.c();
            z6 = z7;
        }
        if (!z4 && !z6) {
            return g2Var;
        }
        AnimatorSet animatorSet = bottomAppBar.f4024b0;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        AnimatorSet animatorSet2 = bottomAppBar.f4023a0;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        bottomAppBar.I();
        bottomAppBar.H();
        return g2Var;
    }

    @Override // v4.a
    public void u(Typeface typeface) {
        com.google.android.material.internal.c cVar = (com.google.android.material.internal.c) this.f65b;
        if (cVar.o(typeface)) {
            cVar.i(false);
        }
    }

    public File x() {
        com.airbnb.lottie.c cVar = (com.airbnb.lottie.c) this.f65b;
        cVar.getClass();
        File file = new File(cVar.f2969a.getCacheDir(), "lottie_network_cache");
        if (file.isFile()) {
            file.delete();
        }
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public no.nordicsemi.android.support.v18.scanner.a y(no.nordicsemi.android.support.v18.scanner.j jVar) {
        HashSet<no.nordicsemi.android.support.v18.scanner.a> hashSet = (HashSet) this.f65b;
        for (no.nordicsemi.android.support.v18.scanner.a aVar : hashSet) {
            no.nordicsemi.android.support.v18.scanner.j jVar2 = aVar.f9311h;
            if (jVar2 == jVar) {
                return aVar;
            }
            if ((jVar2 instanceof no.nordicsemi.android.support.v18.scanner.m) && ((no.nordicsemi.android.support.v18.scanner.j) ((no.nordicsemi.android.support.v18.scanner.m) jVar2).f9348a.get()) == jVar) {
                hashSet.remove(aVar);
                return aVar;
            }
        }
        LinkedList linkedList = new LinkedList();
        for (no.nordicsemi.android.support.v18.scanner.a aVar2 : hashSet) {
            no.nordicsemi.android.support.v18.scanner.j jVar3 = aVar2.f9311h;
            if ((jVar3 instanceof no.nordicsemi.android.support.v18.scanner.m) && ((no.nordicsemi.android.support.v18.scanner.m) jVar3).f9348a.get() == null) {
                linkedList.add(aVar2);
            }
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            hashSet.remove((no.nordicsemi.android.support.v18.scanner.a) it.next());
        }
        return null;
    }

    public File z(String str, InputStream inputStream, FileExtension fileExtension) throws IOException {
        File file = new File(x(), v(str, fileExtension, true));
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                byte[] bArr = new byte[1024];
                while (true) {
                    int i3 = inputStream.read(bArr);
                    if (i3 == -1) {
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        inputStream.close();
                        return file;
                    }
                    fileOutputStream.write(bArr, 0, i3);
                }
            } catch (Throwable th) {
                fileOutputStream.close();
                throw th;
            }
        } catch (Throwable th2) {
            inputStream.close();
            throw th2;
        }
    }

    public /* synthetic */ b(int i3, boolean z4) {
        this.f64a = i3;
    }

    @Override // okhttp3.e
    public void onFailure(okhttp3.d dVar, IOException iOException) {
        iOException.printStackTrace();
        com.blankj.utilcode.util.e.b("Request failed " + iOException.getMessage());
        HttpCallback httpCallback = (HttpCallback) this.f65b;
        if (httpCallback != null) {
            httpCallback.onFailure(-1, iOException.getMessage());
        }
    }

    public b(ViewGroup viewGroup) {
        this.f64a = 15;
        this.f65b = viewGroup.getOverlay();
    }

    public b(x xVar, int i3, ReferenceQueue referenceQueue) {
        this.f64a = 7;
        this.f65b = new androidx.databinding.y(xVar, i3, this, referenceQueue);
    }

    public b(b1.d[] dVarArr) {
        this.f64a = 10;
        s5.d.e(dVarArr, "initializers");
        this.f65b = dVarArr;
    }

    public b(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f64a = 27;
        if (Build.VERSION.SDK_INT >= 25) {
            this.f65b = new q0.e(uri, clipDescription, uri2);
        } else {
            this.f65b = new u0((Comparable) uri, (Object) clipDescription, (Comparable) uri2, 13);
        }
    }

    public b(int i3) {
        this.f64a = i3;
        switch (i3) {
            case 23:
                this.f65b = new HashSet();
                break;
            case 24:
                TimeUnit timeUnit = TimeUnit.MINUTES;
                this.f65b = new y5.f();
                break;
            default:
                this.f65b = new LinkedHashMap();
                break;
        }
    }

    private final void w(k kVar) {
    }

    @Override // androidx.databinding.o
    public void s(r rVar) {
    }
}
