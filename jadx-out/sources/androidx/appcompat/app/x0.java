package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import androidx.appcompat.widget.ActionBarContainer;
import androidx.appcompat.widget.ActionBarContextView;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.l1;
import androidx.appcompat.widget.t3;
import androidx.appcompat.widget.y3;
import androidx.appcompat.widget.z3;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.g1;
import n0.h1;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends a implements androidx.appcompat.widget.e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final AccelerateInterpolator f432y = new AccelerateInterpolator();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final DecelerateInterpolator f433z = new DecelerateInterpolator();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Context f435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionBarOverlayLayout f436c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ActionBarContainer f437d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public l1 f438e;
    public ActionBarContextView f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final View f439g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f440h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public w0 f441i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public w0 f442j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a0.u f443k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f444l;
    public final ArrayList m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f445n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f446o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f447p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f448q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f449r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public i.k f450s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f451t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f452u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final v0 f453v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final v0 f454w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final a2.b f455x;

    public x0(Activity activity, boolean z4) {
        new ArrayList();
        this.m = new ArrayList();
        this.f445n = 0;
        this.f446o = true;
        this.f449r = true;
        this.f453v = new v0(this, 0);
        this.f454w = new v0(this, 1);
        this.f455x = new a2.b(4, this);
        View decorView = activity.getWindow().getDecorView();
        q(decorView);
        if (z4) {
            return;
        }
        this.f439g = decorView.findViewById(R.id.content);
    }

    @Override // androidx.appcompat.app.a
    public final boolean b() {
        t3 t3Var;
        l1 l1Var = this.f438e;
        if (l1Var == null || (t3Var = ((z3) l1Var).f1022a.M) == null || t3Var.f949b == null) {
            return false;
        }
        t3 t3Var2 = ((z3) l1Var).f1022a.M;
        j.m mVar = t3Var2 == null ? null : t3Var2.f949b;
        if (mVar == null) {
            return true;
        }
        mVar.collapseActionView();
        return true;
    }

    @Override // androidx.appcompat.app.a
    public final void c(boolean z4) {
        if (z4 == this.f444l) {
            return;
        }
        this.f444l = z4;
        ArrayList arrayList = this.m;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        throw new ClassCastException();
    }

    @Override // androidx.appcompat.app.a
    public final int d() {
        return ((z3) this.f438e).f1023b;
    }

    @Override // androidx.appcompat.app.a
    public final Context e() {
        if (this.f435b == null) {
            TypedValue typedValue = new TypedValue();
            this.f434a.getTheme().resolveAttribute(com.yscoco.kanha.R.attr.actionBarWidgetTheme, typedValue, true);
            int i3 = typedValue.resourceId;
            if (i3 != 0) {
                this.f435b = new ContextThemeWrapper(this.f434a, i3);
            } else {
                this.f435b = this.f434a;
            }
        }
        return this.f435b;
    }

    @Override // androidx.appcompat.app.a
    public final void g() {
        r(com.airbnb.lottie.c.a(this.f434a).f2969a.getResources().getBoolean(com.yscoco.kanha.R.bool.abc_action_bar_embed_tabs));
    }

    @Override // androidx.appcompat.app.a
    public final boolean i(int i3, KeyEvent keyEvent) {
        j.k kVar;
        w0 w0Var = this.f441i;
        if (w0Var == null || (kVar = w0Var.f428d) == null) {
            return false;
        }
        kVar.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return kVar.performShortcut(i3, keyEvent, 0);
    }

    @Override // androidx.appcompat.app.a
    public final void l(boolean z4) {
        if (this.f440h) {
            return;
        }
        int i3 = z4 ? 4 : 0;
        z3 z3Var = (z3) this.f438e;
        int i6 = z3Var.f1023b;
        this.f440h = true;
        z3Var.a((i3 & 4) | (i6 & (-5)));
    }

    @Override // androidx.appcompat.app.a
    public final void m(boolean z4) {
        i.k kVar;
        this.f451t = z4;
        if (z4 || (kVar = this.f450s) == null) {
            return;
        }
        kVar.a();
    }

    @Override // androidx.appcompat.app.a
    public final void n(CharSequence charSequence) {
        z3 z3Var = (z3) this.f438e;
        if (z3Var.f1027g) {
            return;
        }
        Toolbar toolbar = z3Var.f1022a;
        z3Var.f1028h = charSequence;
        if ((z3Var.f1023b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (z3Var.f1027g) {
                a1.q(toolbar.getRootView(), charSequence);
            }
        }
    }

    @Override // androidx.appcompat.app.a
    public final i.b o(a0.u uVar) {
        w0 w0Var = this.f441i;
        if (w0Var != null) {
            w0Var.a();
        }
        this.f436c.setHideOnContentScrollEnabled(false);
        this.f.e();
        w0 w0Var2 = new w0(this, this.f.getContext(), uVar);
        j.k kVar = w0Var2.f428d;
        kVar.y();
        try {
            boolean zK = ((i.a) w0Var2.f429e.f38b).k(w0Var2, kVar);
            kVar.x();
            if (!zK) {
                return null;
            }
            this.f441i = w0Var2;
            w0Var2.g();
            this.f.c(w0Var2);
            p(true);
            return w0Var2;
        } catch (Throwable th) {
            kVar.x();
            throw th;
        }
    }

    public final void p(boolean z4) {
        h1 h1VarI;
        h1 h1VarI2;
        if (z4) {
            if (!this.f448q) {
                this.f448q = true;
                ActionBarOverlayLayout actionBarOverlayLayout = this.f436c;
                if (actionBarOverlayLayout != null) {
                    actionBarOverlayLayout.setShowingForActionMode(true);
                }
                s(false);
            }
        } else if (this.f448q) {
            this.f448q = false;
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f436c;
            if (actionBarOverlayLayout2 != null) {
                actionBarOverlayLayout2.setShowingForActionMode(false);
            }
            s(false);
        }
        ActionBarContainer actionBarContainer = this.f437d;
        WeakHashMap weakHashMap = a1.f9068a;
        if (!n0.l0.c(actionBarContainer)) {
            if (z4) {
                ((z3) this.f438e).f1022a.setVisibility(4);
                this.f.setVisibility(0);
                return;
            } else {
                ((z3) this.f438e).f1022a.setVisibility(0);
                this.f.setVisibility(8);
                return;
            }
        }
        if (z4) {
            z3 z3Var = (z3) this.f438e;
            h1VarI = a1.a(z3Var.f1022a);
            h1VarI.a(0.0f);
            h1VarI.c(100L);
            h1VarI.d(new y3(z3Var, 4));
            h1VarI2 = this.f.i(0, 200L);
        } else {
            z3 z3Var2 = (z3) this.f438e;
            h1 h1VarA = a1.a(z3Var2.f1022a);
            h1VarA.a(1.0f);
            h1VarA.c(200L);
            h1VarA.d(new y3(z3Var2, 0));
            h1VarI = this.f.i(8, 100L);
            h1VarI2 = h1VarA;
        }
        i.k kVar = new i.k();
        ArrayList arrayList = kVar.f8631a;
        arrayList.add(h1VarI);
        View view = (View) h1VarI.f9102a.get();
        long duration = view != null ? view.animate().getDuration() : 0L;
        View view2 = (View) h1VarI2.f9102a.get();
        if (view2 != null) {
            view2.animate().setStartDelay(duration);
        }
        arrayList.add(h1VarI2);
        kVar.b();
    }

    public final void q(View view) {
        l1 wrapper;
        ActionBarOverlayLayout actionBarOverlayLayout = (ActionBarOverlayLayout) view.findViewById(com.yscoco.kanha.R.id.decor_content_parent);
        this.f436c = actionBarOverlayLayout;
        if (actionBarOverlayLayout != null) {
            actionBarOverlayLayout.setActionBarVisibilityCallback(this);
        }
        KeyEvent.Callback callbackFindViewById = view.findViewById(com.yscoco.kanha.R.id.action_bar);
        if (callbackFindViewById instanceof l1) {
            wrapper = (l1) callbackFindViewById;
        } else {
            if (!(callbackFindViewById instanceof Toolbar)) {
                throw new IllegalStateException("Can't make a decor toolbar out of ".concat(callbackFindViewById != null ? callbackFindViewById.getClass().getSimpleName() : "null"));
            }
            wrapper = ((Toolbar) callbackFindViewById).getWrapper();
        }
        this.f438e = wrapper;
        this.f = (ActionBarContextView) view.findViewById(com.yscoco.kanha.R.id.action_context_bar);
        ActionBarContainer actionBarContainer = (ActionBarContainer) view.findViewById(com.yscoco.kanha.R.id.action_bar_container);
        this.f437d = actionBarContainer;
        l1 l1Var = this.f438e;
        if (l1Var == null || this.f == null || actionBarContainer == null) {
            throw new IllegalStateException(x0.class.getSimpleName().concat(" can only be used with a compatible window decor layout"));
        }
        Context context = ((z3) l1Var).f1022a.getContext();
        this.f434a = context;
        if ((((z3) this.f438e).f1023b & 4) != 0) {
            this.f440h = true;
        }
        Context context2 = com.airbnb.lottie.c.a(context).f2969a;
        int i3 = context2.getApplicationInfo().targetSdkVersion;
        this.f438e.getClass();
        r(context2.getResources().getBoolean(com.yscoco.kanha.R.bool.abc_action_bar_embed_tabs));
        TypedArray typedArrayObtainStyledAttributes = this.f434a.obtainStyledAttributes(null, e.a.f8347a, com.yscoco.kanha.R.attr.actionBarStyle, 0);
        if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
            ActionBarOverlayLayout actionBarOverlayLayout2 = this.f436c;
            if (!actionBarOverlayLayout2.f521h) {
                throw new IllegalStateException("Action bar must be in overlay mode (Window.FEATURE_OVERLAY_ACTION_BAR) to enable hide on content scroll");
            }
            this.f452u = true;
            actionBarOverlayLayout2.setHideOnContentScrollEnabled(true);
        }
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, 0);
        if (dimensionPixelSize != 0) {
            ActionBarContainer actionBarContainer2 = this.f437d;
            WeakHashMap weakHashMap = a1.f9068a;
            n0.o0.s(actionBarContainer2, dimensionPixelSize);
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public final void r(boolean z4) {
        if (z4) {
            this.f437d.setTabContainer(null);
            ((z3) this.f438e).getClass();
        } else {
            ((z3) this.f438e).getClass();
            this.f437d.setTabContainer(null);
        }
        this.f438e.getClass();
        ((z3) this.f438e).f1022a.setCollapsible(false);
        this.f436c.setHasNonEmbeddedTabs(false);
    }

    public final void s(boolean z4) {
        boolean z6 = this.f447p;
        boolean z7 = this.f448q;
        int i3 = 2;
        a2.b bVar = this.f455x;
        View view = this.f439g;
        if (!z7 && z6) {
            if (this.f449r) {
                this.f449r = false;
                i.k kVar = this.f450s;
                if (kVar != null) {
                    kVar.a();
                }
                int i6 = this.f445n;
                v0 v0Var = this.f453v;
                if (i6 != 0 || (!this.f451t && !z4)) {
                    v0Var.a();
                    return;
                }
                this.f437d.setAlpha(1.0f);
                this.f437d.setTransitioning(true);
                i.k kVar2 = new i.k();
                float f = -this.f437d.getHeight();
                if (z4) {
                    int[] iArr = {0, 0};
                    this.f437d.getLocationInWindow(iArr);
                    f -= iArr[1];
                }
                h1 h1VarA = a1.a(this.f437d);
                h1VarA.e(f);
                View view2 = (View) h1VarA.f9102a.get();
                if (view2 != null) {
                    g1.a(view2.animate(), bVar != null ? new b4.a(i3, bVar, view2) : null);
                }
                boolean z8 = kVar2.f8635e;
                ArrayList arrayList = kVar2.f8631a;
                if (!z8) {
                    arrayList.add(h1VarA);
                }
                if (this.f446o && view != null) {
                    h1 h1VarA2 = a1.a(view);
                    h1VarA2.e(f);
                    if (!kVar2.f8635e) {
                        arrayList.add(h1VarA2);
                    }
                }
                boolean z9 = kVar2.f8635e;
                if (!z9) {
                    kVar2.f8633c = f432y;
                }
                if (!z9) {
                    kVar2.f8632b = 250L;
                }
                if (!z9) {
                    kVar2.f8634d = v0Var;
                }
                this.f450s = kVar2;
                kVar2.b();
                return;
            }
            return;
        }
        if (this.f449r) {
            return;
        }
        this.f449r = true;
        i.k kVar3 = this.f450s;
        if (kVar3 != null) {
            kVar3.a();
        }
        this.f437d.setVisibility(0);
        int i7 = this.f445n;
        v0 v0Var2 = this.f454w;
        if (i7 == 0 && (this.f451t || z4)) {
            this.f437d.setTranslationY(0.0f);
            float f3 = -this.f437d.getHeight();
            if (z4) {
                int[] iArr2 = {0, 0};
                this.f437d.getLocationInWindow(iArr2);
                f3 -= iArr2[1];
            }
            this.f437d.setTranslationY(f3);
            i.k kVar4 = new i.k();
            h1 h1VarA3 = a1.a(this.f437d);
            h1VarA3.e(0.0f);
            View view3 = (View) h1VarA3.f9102a.get();
            if (view3 != null) {
                g1.a(view3.animate(), bVar != null ? new b4.a(i3, bVar, view3) : null);
            }
            boolean z10 = kVar4.f8635e;
            ArrayList arrayList2 = kVar4.f8631a;
            if (!z10) {
                arrayList2.add(h1VarA3);
            }
            if (this.f446o && view != null) {
                view.setTranslationY(f3);
                h1 h1VarA4 = a1.a(view);
                h1VarA4.e(0.0f);
                if (!kVar4.f8635e) {
                    arrayList2.add(h1VarA4);
                }
            }
            boolean z11 = kVar4.f8635e;
            if (!z11) {
                kVar4.f8633c = f433z;
            }
            if (!z11) {
                kVar4.f8632b = 250L;
            }
            if (!z11) {
                kVar4.f8634d = v0Var2;
            }
            this.f450s = kVar4;
            kVar4.b();
        } else {
            this.f437d.setAlpha(1.0f);
            this.f437d.setTranslationY(0.0f);
            if (this.f446o && view != null) {
                view.setTranslationY(0.0f);
            }
            v0Var2.a();
        }
        ActionBarOverlayLayout actionBarOverlayLayout = this.f436c;
        if (actionBarOverlayLayout != null) {
            WeakHashMap weakHashMap = a1.f9068a;
            n0.m0.c(actionBarOverlayLayout);
        }
    }

    public x0(Dialog dialog) {
        new ArrayList();
        this.m = new ArrayList();
        this.f445n = 0;
        this.f446o = true;
        this.f449r = true;
        this.f453v = new v0(this, 0);
        this.f454w = new v0(this, 1);
        this.f455x = new a2.b(4, this);
        q(dialog.getWindow().getDecorView());
    }
}
