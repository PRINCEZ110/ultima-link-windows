package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.app.UiModeManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.media.AudioManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.AttributeSet;
import android.util.Log;
import android.util.LongSparseArray;
import android.util.TypedValue;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.AppCompatCheckedTextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.AppCompatImageButton;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatMultiAutoCompleteTextView;
import androidx.appcompat.widget.AppCompatRatingBar;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.appcompat.widget.AppCompatSpinner;
import androidx.appcompat.widget.AppCompatToggleButton;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.appcompat.widget.e4;
import androidx.appcompat.widget.g4;
import androidx.appcompat.widget.k1;
import androidx.appcompat.widget.z3;
import androidx.lifecycle.Lifecycle$State;
import com.jieli.bluetooth.bean.message.MessageInfo;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.WeakHashMap;
import n0.a1;
import n0.h1;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends q implements j.i, LayoutInflater.Factory2 {
    public static final p.k i0 = new p.k();

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final int[] f312j0 = {R.attr.windowBackground};

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final boolean f313k0 = !"robolectric".equals(Build.FINGERPRINT);

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final boolean f314l0 = true;
    public ViewGroup A;
    public TextView B;
    public View C;
    public boolean D;
    public boolean E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public f0[] L;
    public f0 M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public Configuration R;
    public final int S;
    public int T;
    public int U;
    public boolean V;
    public a0 X;
    public a0 Y;
    public boolean Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public int f315a0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public boolean f317c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public Rect f318d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public Rect f319e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public j0 f320f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public OnBackInvokedDispatcher f321g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public OnBackInvokedCallback f322h0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f323j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Context f324k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Window f325l;
    public z m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f326n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f327o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public i.j f328p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f329q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public k1 f330r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public s f331s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public t f332t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public i.b f333u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public ActionBarContextView f334v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public PopupWindow f335w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public r f336x;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f338z;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public h1 f337y = null;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final r f316b0 = new r(this, 0);

    public g0(Context context, Window window, m mVar, Object obj) {
        AppCompatActivity appCompatActivity;
        this.S = -100;
        this.f324k = context;
        this.f326n = mVar;
        this.f323j = obj;
        if (obj instanceof Dialog) {
            while (true) {
                if (context != null) {
                    if (context instanceof AppCompatActivity) {
                        appCompatActivity = (AppCompatActivity) context;
                        break;
                    } else if (context instanceof ContextWrapper) {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                appCompatActivity = null;
                break;
            }
            if (appCompatActivity != null) {
                this.S = ((g0) appCompatActivity.getDelegate()).S;
            }
        }
        if (this.S == -100) {
            String name = this.f323j.getClass().getName();
            p.k kVar = i0;
            Integer num = (Integer) kVar.getOrDefault(name, null);
            if (num != null) {
                this.S = num.intValue();
                kVar.remove(this.f323j.getClass().getName());
            }
        }
        if (window != null) {
            q(window);
        }
        androidx.appcompat.widget.a0.d();
    }

    public static j0.i r(Context context) {
        j0.i iVar;
        j0.i iVar2;
        if (Build.VERSION.SDK_INT >= 33 || (iVar = q.f393c) == null) {
            return null;
        }
        j0.j jVar = iVar.f8839a;
        j0.i iVarB = w.b(context.getApplicationContext().getResources().getConfiguration());
        if (jVar.f8840a.isEmpty()) {
            iVar2 = j0.i.f8838b;
        } else {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            int i3 = 0;
            while (i3 < iVarB.f8839a.f8840a.size() + jVar.f8840a.size()) {
                Locale locale = i3 < jVar.f8840a.size() ? jVar.f8840a.get(i3) : iVarB.f8839a.f8840a.get(i3 - jVar.f8840a.size());
                if (locale != null) {
                    linkedHashSet.add(locale);
                }
                i3++;
            }
            iVar2 = new j0.i(new j0.j(j0.h.a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]))));
        }
        return iVar2.f8839a.f8840a.isEmpty() ? iVarB : iVar2;
    }

    public static Configuration v(Context context, int i3, j0.i iVar, Configuration configuration, boolean z4) {
        int i6;
        if (i3 == 1) {
            i6 = 16;
        } else if (i3 != 2) {
            i6 = z4 ? 0 : context.getApplicationContext().getResources().getConfiguration().uiMode & 48;
        } else {
            i6 = 32;
        }
        Configuration configuration2 = new Configuration();
        configuration2.fontScale = 0.0f;
        if (configuration != null) {
            configuration2.setTo(configuration);
        }
        configuration2.uiMode = i6 | (configuration2.uiMode & (-49));
        if (iVar != null) {
            w.d(configuration2, iVar);
        }
        return configuration2;
    }

    public final c0 A(Context context) {
        if (this.X == null) {
            if (u0.f420e == null) {
                Context applicationContext = context.getApplicationContext();
                u0.f420e = new u0(applicationContext, (LocationManager) applicationContext.getSystemService("location"));
            }
            this.X = new a0(this, u0.f420e);
        }
        return this.X;
    }

    public final f0 B(int i3) {
        f0[] f0VarArr = this.L;
        if (f0VarArr == null || f0VarArr.length <= i3) {
            f0[] f0VarArr2 = new f0[i3 + 1];
            if (f0VarArr != null) {
                System.arraycopy(f0VarArr, 0, f0VarArr2, 0, f0VarArr.length);
            }
            this.L = f0VarArr2;
            f0VarArr = f0VarArr2;
        }
        f0 f0Var = f0VarArr[i3];
        if (f0Var != null) {
            return f0Var;
        }
        f0 f0Var2 = new f0();
        f0Var2.f298a = i3;
        f0Var2.f309n = false;
        f0VarArr[i3] = f0Var2;
        return f0Var2;
    }

    public final void C() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        y();
        if (this.F && this.f327o == null) {
            Object obj = this.f323j;
            if (obj instanceof Activity) {
                this.f327o = new x0((Activity) obj, this.G);
            } else if (obj instanceof Dialog) {
                this.f327o = new x0((Dialog) obj);
            }
            a aVar = this.f327o;
            if (aVar != null) {
                aVar.l(this.f317c0);
            }
        }
    }

    public final void D(int i3) {
        this.f315a0 = (1 << i3) | this.f315a0;
        if (this.Z) {
            return;
        }
        View decorView = this.f325l.getDecorView();
        WeakHashMap weakHashMap = a1.f9068a;
        n0.i0.m(decorView, this.f316b0);
        this.Z = true;
    }

    public final int E(Context context, int i3) {
        if (i3 != -100) {
            if (i3 != -1) {
                if (i3 != 0) {
                    if (i3 != 1 && i3 != 2) {
                        if (i3 != 3) {
                            throw new IllegalStateException("Unknown value set for night mode. Please use one of the MODE_NIGHT values from AppCompatDelegate.");
                        }
                        if (this.Y == null) {
                            this.Y = new a0(this, context);
                        }
                        return this.Y.e();
                    }
                } else if (((UiModeManager) context.getApplicationContext().getSystemService("uimode")).getNightMode() != 0) {
                    return A(context).e();
                }
            }
            return i3;
        }
        return -1;
    }

    public final boolean F() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        boolean z4 = this.N;
        this.N = false;
        f0 f0VarB = B(0);
        if (!f0VarB.m) {
            i.b bVar = this.f333u;
            if (bVar != null) {
                bVar.a();
                return true;
            }
            C();
            a aVar = this.f327o;
            if (aVar == null || !aVar.b()) {
                return false;
            }
        } else if (!z4) {
            u(f0VarB, true);
            return true;
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01d2  */
    /* JADX WARN: Code duplicated, block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0175, code lost:
    
        if (r2.f.getCount() > 0) goto L88;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G(androidx.appcompat.app.f0 r18, android.view.KeyEvent r19) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 473
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.G(androidx.appcompat.app.f0, android.view.KeyEvent):void");
    }

    public final boolean H(f0 f0Var, int i3, KeyEvent keyEvent) {
        j.k kVar;
        if (keyEvent.isSystem()) {
            return false;
        }
        if ((f0Var.f307k || I(f0Var, keyEvent)) && (kVar = f0Var.f304h) != null) {
            return kVar.performShortcut(i3, keyEvent, 1);
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:62:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:67:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:71:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:74:0x0104 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:75:0x0106  */
    /* JADX WARN: Code duplicated, block: B:82:0x011b  */
    public final boolean I(f0 f0Var, KeyEvent keyEvent) {
        j.k kVar;
        k1 k1Var;
        k1 k1Var2;
        Resources.Theme themeNewTheme;
        k1 k1Var3;
        k1 k1Var4;
        if (!this.Q) {
            boolean z4 = f0Var.f307k;
            int i3 = f0Var.f298a;
            if (z4) {
                return true;
            }
            f0 f0Var2 = this.M;
            if (f0Var2 != null && f0Var2 != f0Var) {
                u(f0Var2, false);
            }
            Window.Callback callback = this.f325l.getCallback();
            if (callback != null) {
                f0Var.f303g = callback.onCreatePanelView(i3);
            }
            boolean z6 = i3 == 0 || i3 == 108;
            if (z6 && (k1Var4 = this.f330r) != null) {
                ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) k1Var4;
                actionBarOverlayLayout.k();
                ((z3) actionBarOverlayLayout.f519e).f1032l = true;
            }
            if (f0Var.f303g == null && (!z6 || !(this.f327o instanceof r0))) {
                j.k kVar2 = f0Var.f304h;
                if (kVar2 == null || f0Var.f310o) {
                    if (kVar2 == null) {
                        Context context = this.f324k;
                        if ((i3 == 0 || i3 == 108) && this.f330r != null) {
                            TypedValue typedValue = new TypedValue();
                            Resources.Theme theme = context.getTheme();
                            theme.resolveAttribute(com.yscoco.kanha.R.attr.actionBarTheme, typedValue, true);
                            if (typedValue.resourceId != 0) {
                                themeNewTheme = context.getResources().newTheme();
                                themeNewTheme.setTo(theme);
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                                themeNewTheme.resolveAttribute(com.yscoco.kanha.R.attr.actionBarWidgetTheme, typedValue, true);
                            } else {
                                theme.resolveAttribute(com.yscoco.kanha.R.attr.actionBarWidgetTheme, typedValue, true);
                                themeNewTheme = null;
                            }
                            if (typedValue.resourceId != 0) {
                                if (themeNewTheme == null) {
                                    themeNewTheme = context.getResources().newTheme();
                                    themeNewTheme.setTo(theme);
                                }
                                themeNewTheme.applyStyle(typedValue.resourceId, true);
                            }
                            if (themeNewTheme != null) {
                                i.e eVar = new i.e(context, 0);
                                eVar.getTheme().setTo(themeNewTheme);
                                context = eVar;
                            }
                        }
                        j.k kVar3 = new j.k(context);
                        kVar3.f8765e = this;
                        j.k kVar4 = f0Var.f304h;
                        if (kVar3 != kVar4) {
                            if (kVar4 != null) {
                                kVar4.r(f0Var.f305i);
                            }
                            f0Var.f304h = kVar3;
                            j.g gVar = f0Var.f305i;
                            if (gVar != null) {
                                kVar3.b(gVar, kVar3.f8761a);
                            }
                        }
                        if (f0Var.f304h != null) {
                            if (z6 && (k1Var2 = this.f330r) != null) {
                                if (this.f331s == null) {
                                    this.f331s = new s(this);
                                }
                                ((ActionBarOverlayLayout) k1Var2).l(f0Var.f304h, this.f331s);
                            }
                            f0Var.f304h.y();
                            if (callback.onCreatePanelMenu(i3, f0Var.f304h)) {
                                f0Var.f310o = false;
                            } else {
                                kVar = f0Var.f304h;
                                if (kVar != null) {
                                    if (kVar != null) {
                                        kVar.r(f0Var.f305i);
                                    }
                                    f0Var.f304h = null;
                                }
                                if (z6 && (k1Var = this.f330r) != null) {
                                    ((ActionBarOverlayLayout) k1Var).l(null, this.f331s);
                                }
                            }
                        }
                    } else {
                        if (z6) {
                            if (this.f331s == null) {
                                this.f331s = new s(this);
                            }
                            ((ActionBarOverlayLayout) k1Var2).l(f0Var.f304h, this.f331s);
                        }
                        f0Var.f304h.y();
                        if (callback.onCreatePanelMenu(i3, f0Var.f304h)) {
                            kVar = f0Var.f304h;
                            if (kVar != null) {
                                if (kVar != null) {
                                    kVar.r(f0Var.f305i);
                                }
                                f0Var.f304h = null;
                            }
                            if (z6) {
                                ((ActionBarOverlayLayout) k1Var).l(null, this.f331s);
                            }
                        } else {
                            f0Var.f310o = false;
                        }
                    }
                }
                f0Var.f304h.y();
                Bundle bundle = f0Var.f311p;
                if (bundle != null) {
                    f0Var.f304h.s(bundle);
                    f0Var.f311p = null;
                }
                if (!callback.onPreparePanel(0, f0Var.f303g, f0Var.f304h)) {
                    if (z6 && (k1Var3 = this.f330r) != null) {
                        ((ActionBarOverlayLayout) k1Var3).l(null, this.f331s);
                    }
                    f0Var.f304h.x();
                    return false;
                }
                f0Var.f304h.setQwertyMode(KeyCharacterMap.load(keyEvent != null ? keyEvent.getDeviceId() : -1).getKeyboardType() != 1);
                f0Var.f304h.x();
            }
            f0Var.f307k = true;
            f0Var.f308l = false;
            this.M = f0Var;
            return true;
        }
        return false;
    }

    public final void J() {
        if (this.f338z) {
            throw new AndroidRuntimeException("Window feature must be requested before adding content");
        }
    }

    public final void K() {
        OnBackInvokedCallback onBackInvokedCallback;
        if (Build.VERSION.SDK_INT >= 33) {
            boolean z4 = false;
            if (this.f321g0 != null && (B(0).m || this.f333u != null)) {
                z4 = true;
            }
            if (z4 && this.f322h0 == null) {
                this.f322h0 = y.b(this.f321g0, this);
            } else {
                if (z4 || (onBackInvokedCallback = this.f322h0) == null) {
                    return;
                }
                y.c(this.f321g0, onBackInvokedCallback);
            }
        }
    }

    @Override // androidx.appcompat.app.q
    public final void a() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.f324k);
        if (layoutInflaterFrom.getFactory() == null) {
            layoutInflaterFrom.setFactory2(this);
        } else {
            if (layoutInflaterFrom.getFactory2() instanceof g0) {
                return;
            }
            Log.i("AppCompatDelegate", "The Activity's LayoutInflater already has a Factory installed so we can not install AppCompat's");
        }
    }

    @Override // androidx.appcompat.app.q
    public final void b() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (this.f327o != null) {
            C();
            if (this.f327o.f()) {
                return;
            }
            D(0);
        }
    }

    @Override // androidx.appcompat.app.q
    public final void d() throws IllegalAccessException {
        String strX;
        this.O = true;
        p(false, true);
        z();
        Object obj = this.f323j;
        if (obj instanceof Activity) {
            try {
                Activity activity = (Activity) obj;
                try {
                    strX = m2.a.x(activity, activity.getComponentName());
                } catch (PackageManager.NameNotFoundException e7) {
                    throw new IllegalArgumentException(e7);
                }
            } catch (IllegalArgumentException unused) {
                strX = null;
            }
            if (strX != null) {
                a aVar = this.f327o;
                if (aVar == null) {
                    this.f317c0 = true;
                } else {
                    aVar.l(true);
                }
            }
            synchronized (q.f397h) {
                q.f(this);
                q.f396g.add(new WeakReference(this));
            }
        }
        this.R = new Configuration(this.f324k.getResources().getConfiguration());
        this.P = true;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x004d  */
    @Override // androidx.appcompat.app.q
    public final void e() {
        if (this.f323j instanceof Activity) {
            synchronized (q.f397h) {
                q.f(this);
            }
        }
        if (this.Z) {
            this.f325l.getDecorView().removeCallbacks(this.f316b0);
        }
        this.Q = true;
        if (this.S != -100) {
            Object obj = this.f323j;
            if ((obj instanceof Activity) && ((Activity) obj).isChangingConfigurations()) {
                i0.put(this.f323j.getClass().getName(), Integer.valueOf(this.S));
            } else {
                i0.remove(this.f323j.getClass().getName());
            }
        } else {
            i0.remove(this.f323j.getClass().getName());
        }
        a aVar = this.f327o;
        if (aVar != null) {
            aVar.h();
        }
        a0 a0Var = this.X;
        if (a0Var != null) {
            a0Var.c();
        }
        a0 a0Var2 = this.Y;
        if (a0Var2 != null) {
            a0Var2.c();
        }
    }

    @Override // androidx.appcompat.app.q
    public final boolean g(int i3) {
        if (i3 == 8) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR id when requesting this feature.");
            i3 = 108;
        } else if (i3 == 9) {
            Log.i("AppCompatDelegate", "You should now use the AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR_OVERLAY id when requesting this feature.");
            i3 = 109;
        }
        if (this.J && i3 == 108) {
            return false;
        }
        if (this.F && i3 == 1) {
            this.F = false;
        }
        if (i3 == 1) {
            J();
            this.J = true;
            return true;
        }
        if (i3 == 2) {
            J();
            this.D = true;
            return true;
        }
        if (i3 == 5) {
            J();
            this.E = true;
            return true;
        }
        if (i3 == 10) {
            J();
            this.H = true;
            return true;
        }
        if (i3 == 108) {
            J();
            this.F = true;
            return true;
        }
        if (i3 != 109) {
            return this.f325l.requestFeature(i3);
        }
        J();
        this.G = true;
        return true;
    }

    @Override // androidx.appcompat.app.q
    public final void h(int i3) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        y();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        LayoutInflater.from(this.f324k).inflate(i3, viewGroup);
        this.m.a(this.f325l.getCallback());
    }

    @Override // androidx.appcompat.app.q
    public final void i(View view) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        y();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view);
        this.m.a(this.f325l.getCallback());
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0048, code lost:
    
        if (r6.g() != false) goto L20;
     */
    @Override // j.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(j.k r6) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instruction units count: 225
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.app.g0.j(j.k):void");
    }

    /* JADX WARN: Code duplicated, block: B:20:0x002a  */
    @Override // j.i
    public final boolean k(j.k kVar, MenuItem menuItem) {
        f0 f0Var;
        Window.Callback callback = this.f325l.getCallback();
        if (callback != null && !this.Q) {
            j.k kVarK = kVar.k();
            f0[] f0VarArr = this.L;
            int length = f0VarArr != null ? f0VarArr.length : 0;
            for (int i3 = 0; i3 < length; i3++) {
                f0Var = f0VarArr[i3];
                if (f0Var != null && f0Var.f304h == kVarK) {
                    if (f0Var != null) {
                        return callback.onMenuItemSelected(f0Var.f298a, menuItem);
                    }
                }
            }
            f0Var = null;
            if (f0Var != null) {
                return callback.onMenuItemSelected(f0Var.f298a, menuItem);
            }
        }
        return false;
    }

    @Override // androidx.appcompat.app.q
    public final void l(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        y();
        ViewGroup viewGroup = (ViewGroup) this.A.findViewById(R.id.content);
        viewGroup.removeAllViews();
        viewGroup.addView(view, layoutParams);
        this.m.a(this.f325l.getCallback());
    }

    @Override // androidx.appcompat.app.q
    public final void n(CharSequence charSequence) {
        this.f329q = charSequence;
        k1 k1Var = this.f330r;
        if (k1Var != null) {
            k1Var.setWindowTitle(charSequence);
            return;
        }
        a aVar = this.f327o;
        if (aVar != null) {
            aVar.n(charSequence);
            return;
        }
        TextView textView = this.B;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:58:0x016e  */
    /* JADX WARN: Code duplicated, block: B:60:0x0182  */
    /* JADX WARN: Type inference failed for: r1v1, types: [androidx.appcompat.app.m, java.lang.Object] */
    @Override // androidx.appcompat.app.q
    public final i.b o(i.a aVar) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        i.b bVarOnWindowStartingSupportActionMode;
        ViewGroup viewGroup;
        if (aVar == null) {
            throw new IllegalArgumentException("ActionMode callback can not be null.");
        }
        i.b bVar = this.f333u;
        if (bVar != null) {
            bVar.a();
        }
        a0.u uVar = new a0.u(5, this, aVar);
        C();
        a aVar2 = this.f327o;
        ?? r3 = this.f326n;
        if (aVar2 != null) {
            i.b bVarO = aVar2.o(uVar);
            this.f333u = bVarO;
            if (bVarO != null) {
                r3.onSupportActionModeStarted(bVarO);
            }
        }
        if (this.f333u == null) {
            h1 h1Var = this.f337y;
            if (h1Var != null) {
                h1Var.b();
            }
            i.b bVar2 = this.f333u;
            if (bVar2 != null) {
                bVar2.a();
            }
            if (this.Q) {
                bVarOnWindowStartingSupportActionMode = null;
            } else {
                try {
                    bVarOnWindowStartingSupportActionMode = r3.onWindowStartingSupportActionMode(uVar);
                } catch (AbstractMethodError unused) {
                    bVarOnWindowStartingSupportActionMode = null;
                }
            }
            if (bVarOnWindowStartingSupportActionMode != null) {
                this.f333u = bVarOnWindowStartingSupportActionMode;
            } else {
                int i3 = 1;
                if (this.f334v == null) {
                    boolean z4 = this.I;
                    Context context = this.f324k;
                    if (z4) {
                        TypedValue typedValue = new TypedValue();
                        Resources.Theme theme = context.getTheme();
                        theme.resolveAttribute(com.yscoco.kanha.R.attr.actionBarTheme, typedValue, true);
                        if (typedValue.resourceId != 0) {
                            Resources.Theme themeNewTheme = context.getResources().newTheme();
                            themeNewTheme.setTo(theme);
                            themeNewTheme.applyStyle(typedValue.resourceId, true);
                            i.e eVar = new i.e(context, 0);
                            eVar.getTheme().setTo(themeNewTheme);
                            context = eVar;
                        }
                        this.f334v = new ActionBarContextView(context);
                        PopupWindow popupWindow = new PopupWindow(context, (AttributeSet) null, com.yscoco.kanha.R.attr.actionModePopupWindowStyle);
                        this.f335w = popupWindow;
                        androidx.core.widget.o.d(popupWindow, 2);
                        this.f335w.setContentView(this.f334v);
                        this.f335w.setWidth(-1);
                        context.getTheme().resolveAttribute(com.yscoco.kanha.R.attr.actionBarSize, typedValue, true);
                        this.f334v.setContentHeight(TypedValue.complexToDimensionPixelSize(typedValue.data, context.getResources().getDisplayMetrics()));
                        this.f335w.setHeight(-2);
                        this.f336x = new r(this, i3);
                    } else {
                        ViewStubCompat viewStubCompat = (ViewStubCompat) this.A.findViewById(com.yscoco.kanha.R.id.action_mode_bar_stub);
                        if (viewStubCompat != null) {
                            C();
                            a aVar3 = this.f327o;
                            Context contextE = aVar3 != null ? aVar3.e() : null;
                            if (contextE != null) {
                                context = contextE;
                            }
                            viewStubCompat.setLayoutInflater(LayoutInflater.from(context));
                            this.f334v = (ActionBarContextView) viewStubCompat.a();
                        }
                    }
                }
                if (this.f334v != null) {
                    h1 h1Var2 = this.f337y;
                    if (h1Var2 != null) {
                        h1Var2.b();
                    }
                    this.f334v.e();
                    Context context2 = this.f334v.getContext();
                    ActionBarContextView actionBarContextView = this.f334v;
                    i.f fVar = new i.f();
                    fVar.f8592c = context2;
                    fVar.f8593d = actionBarContextView;
                    fVar.f8594e = uVar;
                    j.k kVar = new j.k(actionBarContextView.getContext());
                    kVar.f8771l = 1;
                    fVar.f8596h = kVar;
                    kVar.f8765e = fVar;
                    if (((i.a) uVar.f38b).k(fVar, kVar)) {
                        fVar.g();
                        this.f334v.c(fVar);
                        this.f333u = fVar;
                        if (!this.f338z || (viewGroup = this.A) == null) {
                            this.f334v.setAlpha(1.0f);
                            this.f334v.setVisibility(0);
                            if (this.f334v.getParent() instanceof View) {
                                View view = (View) this.f334v.getParent();
                                WeakHashMap weakHashMap = a1.f9068a;
                                n0.m0.c(view);
                            }
                        } else {
                            WeakHashMap weakHashMap2 = a1.f9068a;
                            if (n0.l0.c(viewGroup)) {
                                this.f334v.setAlpha(0.0f);
                                h1 h1VarA = a1.a(this.f334v);
                                h1VarA.a(1.0f);
                                this.f337y = h1VarA;
                                h1VarA.d(new u(i3, this));
                            } else {
                                this.f334v.setAlpha(1.0f);
                                this.f334v.setVisibility(0);
                                if (this.f334v.getParent() instanceof View) {
                                    View view2 = (View) this.f334v.getParent();
                                    WeakHashMap weakHashMap3 = a1.f9068a;
                                    n0.m0.c(view2);
                                }
                            }
                        }
                        if (this.f335w != null) {
                            this.f325l.getDecorView().post(this.f336x);
                        }
                    } else {
                        this.f333u = null;
                    }
                }
            }
            i.b bVar3 = this.f333u;
            if (bVar3 != null) {
                r3.onSupportActionModeStarted(bVar3);
            }
            K();
            this.f333u = this.f333u;
        }
        K();
        return this.f333u;
    }

    @Override // android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View appCompatRatingBar;
        View view2 = null;
        if (this.f320f0 == null) {
            int[] iArr = e.a.f8356k;
            Context context2 = this.f324k;
            String string = context2.obtainStyledAttributes(iArr).getString(116);
            if (string == null) {
                this.f320f0 = new j0();
            } else {
                try {
                    this.f320f0 = (j0) context2.getClassLoader().loadClass(string).getDeclaredConstructor(null).newInstance(null);
                } catch (Throwable th) {
                    Log.i("AppCompatDelegate", "Failed to instantiate custom view inflater " + string + ". Falling back to default.", th);
                    this.f320f0 = new j0();
                }
            }
        }
        j0 j0Var = this.f320f0;
        int i3 = e4.f769a;
        j0Var.getClass();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.B, 0, 0);
        byte b3 = 4;
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        if (resourceId != 0) {
            Log.i("AppCompatViewInflater", "app:theme is now deprecated. Please move to using android:theme instead.");
        }
        typedArrayObtainStyledAttributes.recycle();
        Context eVar = (resourceId == 0 || ((context instanceof i.e) && ((i.e) context).f8587a == resourceId)) ? context : new i.e(context, resourceId);
        str.getClass();
        switch (str.hashCode()) {
            case -1946472170:
                b3 = !str.equals("RatingBar") ? (byte) -1 : (byte) 0;
                break;
            case -1455429095:
                b3 = !str.equals("CheckedTextView") ? (byte) -1 : (byte) 1;
                break;
            case -1346021293:
                b3 = !str.equals("MultiAutoCompleteTextView") ? (byte) -1 : (byte) 2;
                break;
            case -938935918:
                b3 = !str.equals("TextView") ? (byte) -1 : (byte) 3;
                break;
            case -937446323:
                if (!str.equals("ImageButton")) {
                    b3 = -1;
                }
                break;
            case -658531749:
                b3 = !str.equals("SeekBar") ? (byte) -1 : (byte) 5;
                break;
            case -339785223:
                b3 = !str.equals("Spinner") ? (byte) -1 : (byte) 6;
                break;
            case 776382189:
                b3 = !str.equals("RadioButton") ? (byte) -1 : (byte) 7;
                break;
            case 799298502:
                b3 = !str.equals("ToggleButton") ? (byte) -1 : (byte) 8;
                break;
            case 1125864064:
                b3 = !str.equals("ImageView") ? (byte) -1 : (byte) 9;
                break;
            case 1413872058:
                b3 = !str.equals("AutoCompleteTextView") ? (byte) -1 : (byte) 10;
                break;
            case 1601505219:
                b3 = !str.equals("CheckBox") ? (byte) -1 : (byte) 11;
                break;
            case 1666676343:
                b3 = !str.equals("EditText") ? (byte) -1 : (byte) 12;
                break;
            case 2001146706:
                b3 = !str.equals("Button") ? (byte) -1 : (byte) 13;
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                appCompatRatingBar = new AppCompatRatingBar(eVar, attributeSet);
                break;
            case 1:
                appCompatRatingBar = new AppCompatCheckedTextView(eVar, attributeSet);
                break;
            case 2:
                appCompatRatingBar = new AppCompatMultiAutoCompleteTextView(eVar, attributeSet);
                break;
            case 3:
                appCompatRatingBar = j0Var.e(eVar, attributeSet);
                break;
            case 4:
                appCompatRatingBar = new AppCompatImageButton(eVar, attributeSet);
                break;
            case 5:
                appCompatRatingBar = new AppCompatSeekBar(eVar, attributeSet);
                break;
            case 6:
                appCompatRatingBar = new AppCompatSpinner(eVar, attributeSet);
                break;
            case 7:
                appCompatRatingBar = j0Var.d(eVar, attributeSet);
                break;
            case 8:
                appCompatRatingBar = new AppCompatToggleButton(eVar, attributeSet);
                break;
            case 9:
                appCompatRatingBar = new AppCompatImageView(eVar, attributeSet);
                break;
            case 10:
                appCompatRatingBar = j0Var.a(eVar, attributeSet);
                break;
            case 11:
                appCompatRatingBar = j0Var.c(eVar, attributeSet);
                break;
            case 12:
                appCompatRatingBar = new AppCompatEditText(eVar, attributeSet);
                break;
            case 13:
                appCompatRatingBar = j0Var.b(eVar, attributeSet);
                break;
            default:
                appCompatRatingBar = null;
                break;
        }
        if (appCompatRatingBar != null || context == eVar) {
            view2 = appCompatRatingBar;
        } else {
            Object[] objArr = j0Var.f376a;
            if (str.equals("view")) {
                str = attributeSet.getAttributeValue(null, "class");
            }
            try {
                objArr[0] = eVar;
                objArr[1] = attributeSet;
                if (-1 == str.indexOf(46)) {
                    int i6 = 0;
                    while (true) {
                        String[] strArr = j0.f374g;
                        if (i6 < 3) {
                            View viewF = j0Var.f(eVar, str, strArr[i6]);
                            if (viewF != null) {
                                objArr[0] = null;
                                objArr[1] = null;
                                view2 = viewF;
                            } else {
                                i6++;
                            }
                        } else {
                            objArr[0] = null;
                            objArr[1] = null;
                        }
                    }
                } else {
                    View viewF2 = j0Var.f(eVar, str, null);
                    objArr[0] = null;
                    objArr[1] = null;
                    view2 = viewF2;
                }
            } catch (Exception unused) {
                objArr[0] = view2;
                objArr[1] = view2;
            } catch (Throwable th2) {
                objArr[0] = view2;
                objArr[1] = view2;
                throw th2;
            }
        }
        if (view2 != null) {
            Context context3 = view2.getContext();
            if (context3 instanceof ContextWrapper) {
                WeakHashMap weakHashMap = a1.f9068a;
                if (n0.h0.a(view2)) {
                    TypedArray typedArrayObtainStyledAttributes2 = context3.obtainStyledAttributes(attributeSet, j0.f371c);
                    String string2 = typedArrayObtainStyledAttributes2.getString(0);
                    if (string2 != null) {
                        view2.setOnClickListener(new i0(view2, string2));
                    }
                    typedArrayObtainStyledAttributes2.recycle();
                }
            }
            if (Build.VERSION.SDK_INT <= 28) {
                TypedArray typedArrayObtainStyledAttributes3 = eVar.obtainStyledAttributes(attributeSet, j0.f372d);
                if (typedArrayObtainStyledAttributes3.hasValue(0)) {
                    boolean z4 = typedArrayObtainStyledAttributes3.getBoolean(0, false);
                    WeakHashMap weakHashMap2 = a1.f9068a;
                    new n0.e0(com.yscoco.kanha.R.id.tag_accessibility_heading, Boolean.class, 0, 28, 3).d(view2, Boolean.valueOf(z4));
                }
                typedArrayObtainStyledAttributes3.recycle();
                TypedArray typedArrayObtainStyledAttributes4 = eVar.obtainStyledAttributes(attributeSet, j0.f373e);
                if (typedArrayObtainStyledAttributes4.hasValue(0)) {
                    a1.q(view2, typedArrayObtainStyledAttributes4.getString(0));
                }
                typedArrayObtainStyledAttributes4.recycle();
                TypedArray typedArrayObtainStyledAttributes5 = eVar.obtainStyledAttributes(attributeSet, j0.f);
                if (typedArrayObtainStyledAttributes5.hasValue(0)) {
                    boolean z6 = typedArrayObtainStyledAttributes5.getBoolean(0, false);
                    WeakHashMap weakHashMap3 = a1.f9068a;
                    new n0.e0(com.yscoco.kanha.R.id.tag_screen_reader_focusable, Boolean.class, 0, 28, 0).d(view2, Boolean.valueOf(z6));
                }
                typedArrayObtainStyledAttributes5.recycle();
            }
        }
        return view2;
    }

    /* JADX WARN: Code duplicated, block: B:66:0x00e2  */
    /* JADX WARN: Multi-variable type inference failed */
    public final boolean p(boolean z4, boolean z6) throws IllegalAccessException {
        int i3;
        boolean z7;
        boolean z8;
        boolean z9;
        Object obj;
        Object obj2;
        int i6 = 0;
        if (this.Q) {
            return false;
        }
        int i7 = this.S;
        if (i7 == -100) {
            i7 = q.f392b;
        }
        Context context = this.f324k;
        int iE = E(context, i7);
        int i8 = Build.VERSION.SDK_INT;
        LongSparseArray longSparseArray = null;
        j0.i iVarR = i8 < 33 ? r(context) : null;
        if (!z6 && iVarR != null) {
            iVarR = w.b(context.getResources().getConfiguration());
        }
        Configuration configurationV = v(context, iE, iVarR, null, false);
        boolean z10 = this.V;
        Object obj3 = this.f323j;
        if (z10 || !(obj3 instanceof Activity)) {
            this.V = true;
            i3 = this.U;
        } else {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                i3 = 0;
            } else {
                try {
                    ActivityInfo activityInfo = packageManager.getActivityInfo(new ComponentName(context, obj3.getClass()), i8 >= 29 ? 269221888 : 786432);
                    if (activityInfo != null) {
                        this.U = activityInfo.configChanges;
                    }
                } catch (PackageManager.NameNotFoundException e7) {
                    Log.d("AppCompatDelegate", "Exception while getting ActivityInfo", e7);
                    this.U = 0;
                }
                this.V = true;
                i3 = this.U;
            }
        }
        Configuration configuration = this.R;
        if (configuration == null) {
            configuration = context.getResources().getConfiguration();
        }
        int i9 = configuration.uiMode & 48;
        int i10 = configurationV.uiMode & 48;
        j0.i iVarB = w.b(configuration);
        j0.i iVarB2 = iVarR == null ? null : w.b(configurationV);
        int i11 = i9 != i10 ? MessageInfo.LIMIT_TOTAL_LEN : 0;
        if (iVarB2 != null && !iVarB.equals(iVarB2)) {
            i11 |= com.umeng.analytics.pro.q.a.f7528u;
        }
        if (((~i3) & i11) != 0 && z4 && this.O && ((f313k0 || this.P) && (obj3 instanceof Activity))) {
            Activity activity = (Activity) obj3;
            if (activity.isChild()) {
                z7 = false;
            } else {
                if (Build.VERSION.SDK_INT >= 28) {
                    activity.recreate();
                } else {
                    new Handler(activity.getMainLooper()).post(new a0.a(i6, activity));
                }
                z7 = true;
            }
        } else {
            z7 = false;
        }
        if (z7 || i11 == 0) {
            z8 = z7;
        } else {
            i6 = (i3 & i11) == i11 ? 1 : 0;
            Resources resources = context.getResources();
            Configuration configuration2 = new Configuration(resources.getConfiguration());
            configuration2.uiMode = (resources.getConfiguration().uiMode & (-49)) | i10;
            if (iVarB2 != null) {
                w.d(configuration2, iVarB2);
            }
            resources.updateConfiguration(configuration2, null);
            int i12 = Build.VERSION.SDK_INT;
            if (i12 < 26 && i12 < 28) {
                if (!u3.f.f10528h) {
                    try {
                        Field declaredField = Resources.class.getDeclaredField("mResourcesImpl");
                        u3.f.f10527g = declaredField;
                        declaredField.setAccessible(true);
                    } catch (NoSuchFieldException e8) {
                        Log.e("ResourcesFlusher", "Could not retrieve Resources#mResourcesImpl field", e8);
                    }
                    u3.f.f10528h = true;
                }
                Field field = u3.f.f10527g;
                if (field != null) {
                    try {
                        obj = field.get(resources);
                    } catch (IllegalAccessException e9) {
                        Log.e("ResourcesFlusher", "Could not retrieve value from Resources#mResourcesImpl", e9);
                        obj = null;
                    }
                    if (obj != null) {
                        if (!u3.f.f10523b) {
                            try {
                                Field declaredField2 = obj.getClass().getDeclaredField("mDrawableCache");
                                u3.f.f10522a = declaredField2;
                                declaredField2.setAccessible(true);
                            } catch (NoSuchFieldException e10) {
                                Log.e("ResourcesFlusher", "Could not retrieve ResourcesImpl#mDrawableCache field", e10);
                            }
                            u3.f.f10523b = true;
                        }
                        Field field2 = u3.f.f10522a;
                        if (field2 != null) {
                            try {
                                obj2 = field2.get(obj);
                            } catch (IllegalAccessException e11) {
                                Log.e("ResourcesFlusher", "Could not retrieve value from ResourcesImpl#mDrawableCache", e11);
                                obj2 = null;
                            }
                        } else {
                            obj2 = null;
                        }
                        if (obj2 != null) {
                            if (!u3.f.f10525d) {
                                try {
                                    u3.f.f10524c = Class.forName("android.content.res.ThemedResourceCache");
                                } catch (ClassNotFoundException e12) {
                                    Log.e("ResourcesFlusher", "Could not find ThemedResourceCache class", e12);
                                }
                                u3.f.f10525d = true;
                            }
                            Class cls = u3.f.f10524c;
                            if (cls != null) {
                                if (!u3.f.f) {
                                    try {
                                        Field declaredField3 = cls.getDeclaredField("mUnthemedEntries");
                                        u3.f.f10526e = declaredField3;
                                        declaredField3.setAccessible(true);
                                    } catch (NoSuchFieldException e13) {
                                        Log.e("ResourcesFlusher", "Could not retrieve ThemedResourceCache#mUnthemedEntries field", e13);
                                    }
                                    u3.f.f = true;
                                }
                                Field field3 = u3.f.f10526e;
                                if (field3 != null) {
                                    try {
                                        longSparseArray = (LongSparseArray) field3.get(obj2);
                                    } catch (IllegalAccessException e14) {
                                        Log.e("ResourcesFlusher", "Could not retrieve value from ThemedResourceCache#mUnthemedEntries", e14);
                                    }
                                    if (longSparseArray != null) {
                                        o0.a(longSparseArray);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            int i13 = this.T;
            if (i13 != 0) {
                context.setTheme(i13);
                z9 = true;
                context.getTheme().applyStyle(this.T, true);
            } else {
                z9 = true;
            }
            if (i6 != 0 && (obj3 instanceof Activity)) {
                Activity activity2 = (Activity) obj3;
                if (activity2 instanceof androidx.lifecycle.r) {
                    if (((androidx.lifecycle.t) ((androidx.lifecycle.r) activity2).getLifecycle()).f1953c.compareTo(Lifecycle$State.f1891c) >= 0) {
                        activity2.onConfigurationChanged(configuration2);
                    }
                } else if (this.P && !this.Q) {
                    activity2.onConfigurationChanged(configuration2);
                }
            }
            z8 = z9;
        }
        if (z8 && (obj3 instanceof AppCompatActivity)) {
            if ((i11 & MessageInfo.LIMIT_TOTAL_LEN) != 0) {
                ((AppCompatActivity) obj3).onNightModeChanged(iE);
            }
            if ((i11 & 4) != 0) {
                ((AppCompatActivity) obj3).onLocalesChanged(iVarR);
            }
        }
        if (z8 && iVarB2 != null) {
            w.c(w.b(context.getResources().getConfiguration()));
        }
        if (i7 == 0) {
            A(context).h();
        } else {
            a0 a0Var = this.X;
            if (a0Var != null) {
                a0Var.c();
            }
        }
        if (i7 == 3) {
            if (this.Y == null) {
                this.Y = new a0(this, context);
            }
            this.Y.h();
        } else {
            a0 a0Var2 = this.Y;
            if (a0Var2 != null) {
                a0Var2.c();
            }
        }
        return z8;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005a  */
    public final void q(Window window) {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        OnBackInvokedCallback onBackInvokedCallback;
        if (this.f325l != null) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        Window.Callback callback = window.getCallback();
        if (callback instanceof z) {
            throw new IllegalStateException("AppCompat has already installed itself into the Window");
        }
        z zVar = new z(this, callback);
        this.m = zVar;
        window.setCallback(zVar);
        u0 u0VarI = u0.I(this.f324k, null, f312j0);
        Drawable drawableZ = u0VarI.z(0);
        if (drawableZ != null) {
            window.setBackgroundDrawable(drawableZ);
        }
        u0VarI.L();
        this.f325l = window;
        if (Build.VERSION.SDK_INT < 33 || (onBackInvokedDispatcher = this.f321g0) != null) {
            return;
        }
        if (onBackInvokedDispatcher != null && (onBackInvokedCallback = this.f322h0) != null) {
            y.c(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f322h0 = null;
        }
        Object obj = this.f323j;
        if (obj instanceof Activity) {
            Activity activity = (Activity) obj;
            if (activity.getWindow() != null) {
                this.f321g0 = y.a(activity);
            } else {
                this.f321g0 = null;
            }
        } else {
            this.f321g0 = null;
        }
        K();
    }

    public final void s(int i3, f0 f0Var, j.k kVar) {
        if (kVar == null) {
            if (f0Var == null && i3 >= 0) {
                f0[] f0VarArr = this.L;
                if (i3 < f0VarArr.length) {
                    f0Var = f0VarArr[i3];
                }
            }
            if (f0Var != null) {
                kVar = f0Var.f304h;
            }
        }
        if ((f0Var == null || f0Var.m) && !this.Q) {
            z zVar = this.m;
            Window.Callback callback = this.f325l.getCallback();
            zVar.getClass();
            try {
                zVar.f460e = true;
                callback.onPanelClosed(i3, kVar);
            } finally {
                zVar.f460e = false;
            }
        }
    }

    public final void t(j.k kVar) {
        androidx.appcompat.widget.m mVar;
        if (this.K) {
            return;
        }
        this.K = true;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) this.f330r;
        actionBarOverlayLayout.k();
        ActionMenuView actionMenuView = ((z3) actionBarOverlayLayout.f519e).f1022a.f693a;
        if (actionMenuView != null && (mVar = actionMenuView.f544t) != null) {
            mVar.d();
            androidx.appcompat.widget.g gVar = mVar.f873u;
            if (gVar != null && gVar.b()) {
                gVar.f8828i.dismiss();
            }
        }
        Window.Callback callback = this.f325l.getCallback();
        if (callback != null && !this.Q) {
            callback.onPanelClosed(108, kVar);
        }
        this.K = false;
    }

    public final void u(f0 f0Var, boolean z4) {
        d0 d0Var;
        k1 k1Var;
        if (z4 && f0Var.f298a == 0 && (k1Var = this.f330r) != null) {
            ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) k1Var;
            actionBarOverlayLayout.k();
            if (((z3) actionBarOverlayLayout.f519e).f1022a.p()) {
                t(f0Var.f304h);
                return;
            }
        }
        WindowManager windowManager = (WindowManager) this.f324k.getSystemService("window");
        if (windowManager != null && f0Var.m && (d0Var = f0Var.f302e) != null) {
            windowManager.removeView(d0Var);
            if (z4) {
                s(f0Var.f298a, f0Var, null);
            }
        }
        f0Var.f307k = false;
        f0Var.f308l = false;
        f0Var.m = false;
        f0Var.f = null;
        f0Var.f309n = true;
        if (this.M == f0Var) {
            this.M = null;
        }
        if (f0Var.f298a == 0) {
            K();
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x003f  */
    /* JADX WARN: Code duplicated, block: B:23:0x004a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x004c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0050  */
    /* JADX WARN: Code duplicated, block: B:28:0x0056  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x006b  */
    /* JADX WARN: Code duplicated, block: B:38:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x0071 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x0075  */
    /* JADX WARN: Code duplicated, block: B:44:0x007b  */
    /* JADX WARN: Code duplicated, block: B:46:0x0085  */
    /* JADX WARN: Code duplicated, block: B:68:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:85:0x011b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0129  */
    /* JADX WARN: Code duplicated, block: B:89:0x012d  */
    /* JADX WARN: Code duplicated, block: B:91:0x0135  */
    /* JADX WARN: Code duplicated, block: B:94:0x013c A[RETURN] */
    public final boolean w(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        View decorView;
        int keyCode;
        f0 f0VarB;
        k1 k1Var;
        Context context;
        boolean z4;
        boolean zV;
        boolean zI;
        AudioManager audioManager;
        Toolbar toolbar;
        ActionMenuView actionMenuView;
        androidx.appcompat.widget.m mVar;
        f0 f0VarB2;
        Object obj = this.f323j;
        if ((!(obj instanceof n0.n) && !(obj instanceof j)) || (decorView = this.f325l.getDecorView()) == null || !no.nordicsemi.android.support.v18.scanner.b.y(decorView, keyEvent)) {
            if (keyEvent.getKeyCode() == 82) {
                z zVar = this.m;
                Window.Callback callback = this.f325l.getCallback();
                zVar.getClass();
                try {
                    zVar.f459d = true;
                    boolean zDispatchKeyEvent = callback.dispatchKeyEvent(keyEvent);
                    zVar.f459d = false;
                    if (!zDispatchKeyEvent) {
                        keyCode = keyEvent.getKeyCode();
                        if (keyEvent.getAction() == 0) {
                            if (keyCode != 4) {
                                this.N = (keyEvent.getFlags() & 128) != 0;
                                return false;
                            }
                            if (keyCode == 82) {
                                if (keyEvent.getRepeatCount() == 0) {
                                    f0VarB2 = B(0);
                                    if (!f0VarB2.m) {
                                        I(f0VarB2, keyEvent);
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (keyCode != 4) {
                            if (keyCode == 82) {
                                if (this.f333u == null) {
                                    f0VarB = B(0);
                                    k1Var = this.f330r;
                                    context = this.f324k;
                                    if (k1Var != null) {
                                        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) k1Var;
                                        actionBarOverlayLayout.k();
                                        toolbar = ((z3) actionBarOverlayLayout.f519e).f1022a;
                                        if (toolbar.getVisibility() == 0 || (actionMenuView = toolbar.f693a) == null || !actionMenuView.f543s || ViewConfiguration.get(context).hasPermanentMenuKey()) {
                                            z4 = f0VarB.m;
                                            if (!z4 || f0VarB.f308l) {
                                                u(f0VarB, true);
                                                zV = z4;
                                            } else {
                                                if (f0VarB.f307k) {
                                                    if (f0VarB.f310o) {
                                                        f0VarB.f307k = false;
                                                        zI = I(f0VarB, keyEvent);
                                                    } else {
                                                        zI = true;
                                                    }
                                                    if (zI) {
                                                        G(f0VarB, keyEvent);
                                                        zV = true;
                                                    }
                                                }
                                                zV = false;
                                            }
                                        } else {
                                            ActionBarOverlayLayout actionBarOverlayLayout2 = (ActionBarOverlayLayout) this.f330r;
                                            actionBarOverlayLayout2.k();
                                            if (((z3) actionBarOverlayLayout2.f519e).f1022a.p()) {
                                                ActionBarOverlayLayout actionBarOverlayLayout3 = (ActionBarOverlayLayout) this.f330r;
                                                actionBarOverlayLayout3.k();
                                                ActionMenuView actionMenuView2 = ((z3) actionBarOverlayLayout3.f519e).f1022a.f693a;
                                                if (actionMenuView2 != null && (mVar = actionMenuView2.f544t) != null && mVar.d()) {
                                                    zV = true;
                                                }
                                            } else if (!this.Q && I(f0VarB, keyEvent)) {
                                                ActionBarOverlayLayout actionBarOverlayLayout4 = (ActionBarOverlayLayout) this.f330r;
                                                actionBarOverlayLayout4.k();
                                                zV = ((z3) actionBarOverlayLayout4.f519e).f1022a.v();
                                            }
                                            zV = false;
                                        }
                                    } else {
                                        z4 = f0VarB.m;
                                        if (z4) {
                                        }
                                        u(f0VarB, true);
                                        zV = z4;
                                    }
                                    if (zV) {
                                        audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                        if (audioManager != null) {
                                            audioManager.playSoundEffect(0);
                                            return true;
                                        }
                                        Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                        return true;
                                    }
                                }
                            }
                            return false;
                        }
                        if (F()) {
                            return false;
                        }
                    }
                } catch (Throwable th) {
                    zVar.f459d = false;
                    throw th;
                }
            } else {
                keyCode = keyEvent.getKeyCode();
                if (keyEvent.getAction() == 0) {
                    if (keyCode != 4) {
                        this.N = (keyEvent.getFlags() & 128) != 0;
                        return false;
                    }
                    if (keyCode == 82) {
                        if (keyEvent.getRepeatCount() == 0) {
                            f0VarB2 = B(0);
                            if (!f0VarB2.m) {
                                I(f0VarB2, keyEvent);
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (keyCode != 4) {
                    if (keyCode == 82) {
                        if (this.f333u == null) {
                            f0VarB = B(0);
                            k1Var = this.f330r;
                            context = this.f324k;
                            if (k1Var != null) {
                                ActionBarOverlayLayout actionBarOverlayLayout5 = (ActionBarOverlayLayout) k1Var;
                                actionBarOverlayLayout5.k();
                                toolbar = ((z3) actionBarOverlayLayout5.f519e).f1022a;
                                if (toolbar.getVisibility() == 0) {
                                    z4 = f0VarB.m;
                                    if (z4) {
                                    }
                                    u(f0VarB, true);
                                    zV = z4;
                                } else {
                                    z4 = f0VarB.m;
                                    if (z4) {
                                    }
                                    u(f0VarB, true);
                                    zV = z4;
                                }
                            } else {
                                z4 = f0VarB.m;
                                if (z4) {
                                }
                                u(f0VarB, true);
                                zV = z4;
                            }
                            if (zV) {
                                audioManager = (AudioManager) context.getApplicationContext().getSystemService("audio");
                                if (audioManager != null) {
                                    audioManager.playSoundEffect(0);
                                    return true;
                                }
                                Log.w("AppCompatDelegate", "Couldn't get audio manager");
                                return true;
                            }
                        }
                    }
                    return false;
                }
                if (F()) {
                    return false;
                }
            }
        }
        return true;
    }

    public final void x(int i3) {
        f0 f0VarB = B(i3);
        if (f0VarB.f304h != null) {
            Bundle bundle = new Bundle();
            f0VarB.f304h.u(bundle);
            if (bundle.size() > 0) {
                f0VarB.f311p = bundle;
            }
            f0VarB.f304h.y();
            f0VarB.f304h.clear();
        }
        f0VarB.f310o = true;
        f0VarB.f309n = true;
        if ((i3 == 108 || i3 == 0) && this.f330r != null) {
            f0 f0VarB2 = B(0);
            f0VarB2.f307k = false;
            I(f0VarB2, null);
        }
    }

    public final void y() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        ViewGroup viewGroup;
        if (this.f338z) {
            return;
        }
        Context context = this.f324k;
        int[] iArr = e.a.f8356k;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        if (!typedArrayObtainStyledAttributes.hasValue(117)) {
            typedArrayObtainStyledAttributes.recycle();
            throw new IllegalStateException("You need to use a Theme.AppCompat theme (or descendant) with this activity.");
        }
        if (typedArrayObtainStyledAttributes.getBoolean(126, false)) {
            g(1);
        } else if (typedArrayObtainStyledAttributes.getBoolean(117, false)) {
            g(108);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(118, false)) {
            g(109);
        }
        if (typedArrayObtainStyledAttributes.getBoolean(119, false)) {
            g(10);
        }
        this.I = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        z();
        this.f325l.getDecorView();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        if (this.J) {
            viewGroup = this.H ? (ViewGroup) layoutInflaterFrom.inflate(com.yscoco.kanha.R.layout.abc_screen_simple_overlay_action_mode, (ViewGroup) null) : (ViewGroup) layoutInflaterFrom.inflate(com.yscoco.kanha.R.layout.abc_screen_simple, (ViewGroup) null);
        } else if (this.I) {
            viewGroup = (ViewGroup) layoutInflaterFrom.inflate(com.yscoco.kanha.R.layout.abc_dialog_title_material, (ViewGroup) null);
            this.G = false;
            this.F = false;
        } else if (this.F) {
            TypedValue typedValue = new TypedValue();
            context.getTheme().resolveAttribute(com.yscoco.kanha.R.attr.actionBarTheme, typedValue, true);
            viewGroup = (ViewGroup) LayoutInflater.from(typedValue.resourceId != 0 ? new i.e(context, typedValue.resourceId) : context).inflate(com.yscoco.kanha.R.layout.abc_screen_toolbar, (ViewGroup) null);
            k1 k1Var = (k1) viewGroup.findViewById(com.yscoco.kanha.R.id.decor_content_parent);
            this.f330r = k1Var;
            k1Var.setWindowCallback(this.f325l.getCallback());
            if (this.G) {
                ((ActionBarOverlayLayout) this.f330r).h(109);
            }
            if (this.D) {
                ((ActionBarOverlayLayout) this.f330r).h(2);
            }
            if (this.E) {
                ((ActionBarOverlayLayout) this.f330r).h(5);
            }
        } else {
            viewGroup = null;
        }
        if (viewGroup == null) {
            throw new IllegalArgumentException("AppCompat does not support the current theme features: { windowActionBar: " + this.F + ", windowActionBarOverlay: " + this.G + ", android:windowIsFloating: " + this.I + ", windowActionModeOverlay: " + this.H + ", windowNoTitle: " + this.J + " }");
        }
        s sVar = new s(this);
        WeakHashMap weakHashMap = a1.f9068a;
        n0.o0.u(viewGroup, sVar);
        if (this.f330r == null) {
            this.B = (TextView) viewGroup.findViewById(com.yscoco.kanha.R.id.title);
        }
        Method method = g4.f801a;
        try {
            Method method2 = viewGroup.getClass().getMethod("makeOptionalFitsSystemWindows", null);
            if (!method2.isAccessible()) {
                method2.setAccessible(true);
            }
            method2.invoke(viewGroup, null);
        } catch (IllegalAccessException e7) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e7);
        } catch (NoSuchMethodException unused) {
            Log.d("ViewUtils", "Could not find method makeOptionalFitsSystemWindows. Oh well...");
        } catch (InvocationTargetException e8) {
            Log.d("ViewUtils", "Could not invoke makeOptionalFitsSystemWindows", e8);
        }
        ContentFrameLayout contentFrameLayout = (ContentFrameLayout) viewGroup.findViewById(com.yscoco.kanha.R.id.action_bar_activity_content);
        ViewGroup viewGroup2 = (ViewGroup) this.f325l.findViewById(R.id.content);
        if (viewGroup2 != null) {
            while (viewGroup2.getChildCount() > 0) {
                View childAt = viewGroup2.getChildAt(0);
                viewGroup2.removeViewAt(0);
                contentFrameLayout.addView(childAt);
            }
            viewGroup2.setId(-1);
            contentFrameLayout.setId(R.id.content);
            if (viewGroup2 instanceof FrameLayout) {
                ((FrameLayout) viewGroup2).setForeground(null);
            }
        }
        this.f325l.setContentView(viewGroup);
        contentFrameLayout.setAttachListener(new t(this));
        this.A = viewGroup;
        Object obj = this.f323j;
        CharSequence title = obj instanceof Activity ? ((Activity) obj).getTitle() : this.f329q;
        if (!TextUtils.isEmpty(title)) {
            k1 k1Var2 = this.f330r;
            if (k1Var2 != null) {
                k1Var2.setWindowTitle(title);
            } else {
                a aVar = this.f327o;
                if (aVar != null) {
                    aVar.n(title);
                } else {
                    TextView textView = this.B;
                    if (textView != null) {
                        textView.setText(title);
                    }
                }
            }
        }
        ContentFrameLayout contentFrameLayout2 = (ContentFrameLayout) this.A.findViewById(R.id.content);
        View decorView = this.f325l.getDecorView();
        contentFrameLayout2.f621g.set(decorView.getPaddingLeft(), decorView.getPaddingTop(), decorView.getPaddingRight(), decorView.getPaddingBottom());
        WeakHashMap weakHashMap2 = a1.f9068a;
        if (n0.l0.c(contentFrameLayout2)) {
            contentFrameLayout2.requestLayout();
        }
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(iArr);
        typedArrayObtainStyledAttributes2.getValue(124, contentFrameLayout2.getMinWidthMajor());
        typedArrayObtainStyledAttributes2.getValue(125, contentFrameLayout2.getMinWidthMinor());
        if (typedArrayObtainStyledAttributes2.hasValue(UMErrorCode.E_UM_BE_ERROR_WORK_MODE)) {
            typedArrayObtainStyledAttributes2.getValue(UMErrorCode.E_UM_BE_ERROR_WORK_MODE, contentFrameLayout2.getFixedWidthMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(123)) {
            typedArrayObtainStyledAttributes2.getValue(123, contentFrameLayout2.getFixedWidthMinor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(UMErrorCode.E_UM_BE_NOT_MAINPROCESS)) {
            typedArrayObtainStyledAttributes2.getValue(UMErrorCode.E_UM_BE_NOT_MAINPROCESS, contentFrameLayout2.getFixedHeightMajor());
        }
        if (typedArrayObtainStyledAttributes2.hasValue(UMErrorCode.E_UM_BE_EMPTY_URL_PATH)) {
            typedArrayObtainStyledAttributes2.getValue(UMErrorCode.E_UM_BE_EMPTY_URL_PATH, contentFrameLayout2.getFixedHeightMinor());
        }
        typedArrayObtainStyledAttributes2.recycle();
        contentFrameLayout2.requestLayout();
        this.f338z = true;
        f0 f0VarB = B(0);
        if (this.Q || f0VarB.f304h != null) {
            return;
        }
        D(108);
    }

    public final void z() {
        if (this.f325l == null) {
            Object obj = this.f323j;
            if (obj instanceof Activity) {
                q(((Activity) obj).getWindow());
            }
        }
        if (this.f325l == null) {
            throw new IllegalStateException("We have not been given a Window");
        }
    }

    @Override // android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        return onCreateView(null, str, context, attributeSet);
    }
}
