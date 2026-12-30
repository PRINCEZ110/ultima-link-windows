package a3;

import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Menu;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.l0;
import androidx.appcompat.app.r0;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.u1;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.viewpager.widget.ViewPager;
import com.blankj.utilcode.util.NetworkUtils$NetworkChangedReceiver;
import com.blankj.utilcode.util.NetworkUtils$NetworkType;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.locks.Lock;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import n0.a1;
import n0.i0;
import no.nordicsemi.android.support.v18.scanner.ScanResult;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f119a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f120b;

    public /* synthetic */ l(int i3, Object obj) {
        this.f119a = i3;
        this.f120b = obj;
    }

    public SetBuilder a() throws IOException {
        androidx.room.k kVar = (androidx.room.k) this.f120b;
        SetBuilder setBuilder = new SetBuilder();
        Cursor cursorQuery$default = androidx.room.p.query$default(kVar.f2383a, new a0.u("SELECT * FROM room_table_modification_log WHERE invalidated = 1;"), null, 2, null);
        while (cursorQuery$default.moveToNext()) {
            try {
                setBuilder.add(Integer.valueOf(cursorQuery$default.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    m2.a.g(cursorQuery$default, th);
                    throw th2;
                }
            }
        }
        cursorQuery$default.close();
        SetBuilder setBuilderB = setBuilder.b();
        if (setBuilderB.isEmpty()) {
            return setBuilderB;
        }
        if (((androidx.room.k) this.f120b).f2389h == null) {
            throw new IllegalStateException("Required value was null.");
        }
        i1.e eVar = ((androidx.room.k) this.f120b).f2389h;
        if (eVar == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        eVar.p();
        return setBuilderB;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Set setA;
        NetworkInfo networkInfo;
        NetworkInfo.State state;
        View viewD;
        int width;
        switch (this.f119a) {
            case 0:
                ((o) this.f120b).g();
                return;
            case 1:
                com.google.android.gms.common.api.c cVar = ((o) ((a2.c) this.f120b).f68b).f125b;
                cVar.d(cVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            case 2:
                ((w) this.f120b).f161h.b(new ConnectionResult(4));
                return;
            case 3:
                try {
                    super/*android.app.Activity*/.onBackPressed();
                    return;
                } catch (IllegalStateException e7) {
                    if (!TextUtils.equals(e7.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                        throw e7;
                    }
                    return;
                }
            case 4:
                r0 r0Var = (r0) this.f120b;
                Window.Callback callback = r0Var.f404b;
                Menu menuP = r0Var.p();
                j.k kVar = menuP instanceof j.k ? (j.k) menuP : null;
                if (kVar != null) {
                    kVar.y();
                }
                try {
                    menuP.clear();
                    if (!callback.onCreatePanelMenu(0, menuP) || !callback.onPreparePanel(0, null, menuP)) {
                        menuP.clear();
                    }
                    if (kVar != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (kVar != null) {
                        kVar.x();
                    }
                }
                break;
            case 5:
                u1 u1Var = (u1) this.f120b;
                u1Var.f965l = null;
                u1Var.drawableStateChanged();
                return;
            case 6:
                ((Toolbar) this.f120b).v();
                return;
            case 7:
                androidx.core.widget.h hVar = (androidx.core.widget.h) this.f120b;
                u1 u1Var2 = hVar.f1507c;
                androidx.core.widget.a aVar = hVar.f1505a;
                if (hVar.f1517o) {
                    if (hVar.m) {
                        hVar.m = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        aVar.f1498e = jCurrentAnimationTimeMillis;
                        aVar.f1499g = -1L;
                        aVar.f = jCurrentAnimationTimeMillis;
                        aVar.f1500h = 0.5f;
                    }
                    if ((aVar.f1499g > 0 && AnimationUtils.currentAnimationTimeMillis() > aVar.f1499g + ((long) aVar.f1501i)) || !hVar.e()) {
                        hVar.f1517o = false;
                        return;
                    }
                    if (hVar.f1516n) {
                        hVar.f1516n = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        u1Var2.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (aVar.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = aVar.a(jCurrentAnimationTimeMillis2);
                    long j2 = jCurrentAnimationTimeMillis2 - aVar.f;
                    aVar.f = jCurrentAnimationTimeMillis2;
                    androidx.core.widget.i.b(hVar.f1519q, (int) (j2 * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * aVar.f1497d));
                    WeakHashMap weakHashMap = a1.f9068a;
                    i0.m(u1Var2, this);
                    return;
                }
                return;
            case 8:
                synchronized (this) {
                    ((androidx.databinding.x) this.f120b).mPendingRebind = false;
                    break;
                }
                androidx.databinding.x.access$300();
                if (((androidx.databinding.x) this.f120b).mRoot.isAttachedToWindow()) {
                    ((androidx.databinding.x) this.f120b).executePendingBindings();
                    return;
                } else {
                    ((androidx.databinding.x) this.f120b).mRoot.removeOnAttachStateChangeListener(androidx.databinding.x.ROOT_REATTACHED_LISTENER);
                    ((androidx.databinding.x) this.f120b).mRoot.addOnAttachStateChangeListener(androidx.databinding.x.ROOT_REATTACHED_LISTENER);
                    return;
                }
            case 9:
                synchronized (((androidx.lifecycle.x) this.f120b).f1965a) {
                    obj = ((androidx.lifecycle.x) this.f120b).f;
                    ((androidx.lifecycle.x) this.f120b).f = androidx.lifecycle.x.f1964k;
                    break;
                }
                ((androidx.lifecycle.x) this.f120b).k(obj);
                return;
            case 10:
                Lock closeLock$room_runtime_release = ((androidx.room.k) this.f120b).f2383a.getCloseLock$room_runtime_release();
                closeLock$room_runtime_release.lock();
                try {
                    try {
                        if (((androidx.room.k) this.f120b).a() && ((androidx.room.k) this.f120b).f.compareAndSet(true, false) && !((androidx.room.k) this.f120b).f2383a.inTransaction()) {
                            i1.a aVarB = ((androidx.sqlite.db.framework.f) ((androidx.room.k) this.f120b).f2383a.getOpenHelper()).b();
                            aVarB.F();
                            try {
                                setA = a();
                                aVarB.E();
                                aVarB.g();
                                closeLock$room_runtime_release.unlock();
                                if (setA.isEmpty()) {
                                    return;
                                }
                                androidx.room.k kVar2 = (androidx.room.k) this.f120b;
                                synchronized (kVar2.f2392k) {
                                    Iterator it = kVar2.f2392k.iterator();
                                    while (true) {
                                        l.b bVar = (l.b) it;
                                        if (bVar.hasNext()) {
                                            ((androidx.room.i) ((Map.Entry) bVar.next()).getValue()).a(setA);
                                        }
                                    }
                                }
                                return;
                            } catch (Throwable th) {
                                aVarB.g();
                                throw th;
                            }
                        }
                        closeLock$room_runtime_release.unlock();
                        return;
                    } catch (Throwable th2) {
                        closeLock$room_runtime_release.unlock();
                        throw th2;
                    }
                } catch (SQLiteException e8) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e8);
                    setA = EmptySet.f8890a;
                } catch (IllegalStateException e9) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e9);
                    setA = EmptySet.f8890a;
                }
                break;
            case 11:
                NetworkUtils$NetworkType networkUtils$NetworkType = NetworkUtils$NetworkType.f3150h;
                int i3 = com.blankj.utilcode.util.g.f3185a;
                NetworkUtils$NetworkType networkUtils$NetworkType2 = NetworkUtils$NetworkType.f3149g;
                NetworkUtils$NetworkType networkUtils$NetworkType3 = NetworkUtils$NetworkType.f3148e;
                ConnectivityManager connectivityManager = (ConnectivityManager) com.blankj.utilcode.util.b.c().getSystemService("connectivity");
                if (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(9)) == null || (state = networkInfo.getState()) == null || !(state == NetworkInfo.State.CONNECTED || state == NetworkInfo.State.CONNECTING)) {
                    ConnectivityManager connectivityManager2 = (ConnectivityManager) com.blankj.utilcode.util.b.c().getSystemService("connectivity");
                    NetworkInfo activeNetworkInfo = connectivityManager2 != null ? connectivityManager2.getActiveNetworkInfo() : null;
                    if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                        if (activeNetworkInfo.getType() != 1) {
                            if (activeNetworkInfo.getType() == 0) {
                                switch (activeNetworkInfo.getSubtype()) {
                                    case 1:
                                    case 2:
                                    case 4:
                                    case 7:
                                    case 11:
                                    case 16:
                                        networkUtils$NetworkType2 = NetworkUtils$NetworkType.f;
                                        break;
                                    case 3:
                                    case 5:
                                    case 6:
                                    case 8:
                                    case 9:
                                    case 10:
                                    case 12:
                                    case 14:
                                    case 15:
                                    case 17:
                                        networkUtils$NetworkType2 = networkUtils$NetworkType3;
                                        break;
                                    case 13:
                                    case 18:
                                        networkUtils$NetworkType2 = NetworkUtils$NetworkType.f3147d;
                                        break;
                                    case 19:
                                    default:
                                        String subtypeName = activeNetworkInfo.getSubtypeName();
                                        if (subtypeName.equalsIgnoreCase("TD-SCDMA") || subtypeName.equalsIgnoreCase("WCDMA") || subtypeName.equalsIgnoreCase("CDMA2000")) {
                                            networkUtils$NetworkType2 = networkUtils$NetworkType3;
                                        }
                                        break;
                                    case 20:
                                        networkUtils$NetworkType2 = NetworkUtils$NetworkType.f3146c;
                                        break;
                                }
                            }
                        } else {
                            networkUtils$NetworkType2 = NetworkUtils$NetworkType.f3145b;
                        }
                    } else {
                        networkUtils$NetworkType2 = networkUtils$NetworkType;
                    }
                } else {
                    networkUtils$NetworkType2 = NetworkUtils$NetworkType.f3144a;
                }
                NetworkUtils$NetworkChangedReceiver networkUtils$NetworkChangedReceiver = (NetworkUtils$NetworkChangedReceiver) this.f120b;
                HashSet hashSet = networkUtils$NetworkChangedReceiver.f3143b;
                if (networkUtils$NetworkChangedReceiver.f3142a == networkUtils$NetworkType2) {
                    return;
                }
                networkUtils$NetworkChangedReceiver.f3142a = networkUtils$NetworkType2;
                if (networkUtils$NetworkType2 == networkUtils$NetworkType) {
                    Iterator it2 = hashSet.iterator();
                    if (it2.hasNext()) {
                        throw n.d(it2);
                    }
                    return;
                } else {
                    Iterator it3 = hashSet.iterator();
                    if (it3.hasNext()) {
                        throw n.d(it3);
                    }
                    return;
                }
            case 12:
                View view = (View) this.f120b;
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 1);
                return;
            case 13:
                x xVar = (x) this.f120b;
                xVar.f164c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) xVar.f166e;
                s0.d dVar = bottomSheetBehavior.M;
                if (dVar != null && dVar.g()) {
                    xVar.a(xVar.f163b);
                    return;
                } else {
                    if (bottomSheetBehavior.L == 2) {
                        bottomSheetBehavior.D(xVar.f163b);
                        return;
                    }
                    return;
                }
            case 14:
                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                synchronized (((no.nordicsemi.android.support.v18.scanner.a) this.f120b).f9305a) {
                    try {
                        Iterator it4 = ((no.nordicsemi.android.support.v18.scanner.a) this.f120b).f9315l.values().iterator();
                        while (it4.hasNext()) {
                            ScanResult scanResult = (ScanResult) it4.next();
                            if (scanResult.f9284d < jElapsedRealtimeNanos - ((no.nordicsemi.android.support.v18.scanner.a) this.f120b).f9310g.f9299k) {
                                it4.remove();
                                ((no.nordicsemi.android.support.v18.scanner.a) this.f120b).f9312i.post(new l0(14, this, scanResult));
                            }
                        }
                        if (!((no.nordicsemi.android.support.v18.scanner.a) this.f120b).f9315l.isEmpty()) {
                            no.nordicsemi.android.support.v18.scanner.a aVar2 = (no.nordicsemi.android.support.v18.scanner.a) this.f120b;
                            aVar2.f9312i.postDelayed(this, aVar2.f9310g.f9300l);
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                    break;
                }
                return;
            case 15:
                ((ViewPager) this.f120b).setScrollState(0);
                return;
            case 16:
                ((s0.d) this.f120b).p(0);
                return;
            default:
                v0.d dVar2 = (v0.d) this.f120b;
                DrawerLayout drawerLayout = dVar2.f10632k;
                int i6 = dVar2.f10630i.f10118o;
                int i7 = dVar2.f10629h;
                boolean z4 = i7 == 3;
                if (z4) {
                    viewD = drawerLayout.d(3);
                    width = (viewD != null ? -viewD.getWidth() : 0) + i6;
                } else {
                    viewD = drawerLayout.d(5);
                    width = drawerLayout.getWidth() - i6;
                }
                if (viewD != null) {
                    if (((!z4 || viewD.getLeft() >= width) && (z4 || viewD.getLeft() <= width)) || drawerLayout.f(viewD) != 0) {
                        return;
                    }
                    v0.c cVar2 = (v0.c) viewD.getLayoutParams();
                    dVar2.f10630i.s(viewD, width, viewD.getTop());
                    cVar2.f10627c = true;
                    drawerLayout.invalidate();
                    View viewD2 = drawerLayout.d(i7 == 3 ? 5 : 3);
                    if (viewD2 != null) {
                        drawerLayout.b(viewD2);
                    }
                    if (drawerLayout.f1564r) {
                        return;
                    }
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 3, 0.0f, 0.0f, 0);
                    int childCount = drawerLayout.getChildCount();
                    for (int i8 = 0; i8 < childCount; i8++) {
                        drawerLayout.getChildAt(i8).dispatchTouchEvent(motionEventObtain2);
                    }
                    motionEventObtain2.recycle();
                    drawerLayout.f1564r = true;
                    return;
                }
                return;
        }
    }
}
