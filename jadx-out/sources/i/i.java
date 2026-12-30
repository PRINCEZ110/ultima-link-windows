package i;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Build;
import android.util.Log;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import j.r;
import java.lang.reflect.Constructor;
import n0.s;

/* JADX INFO: loaded from: classes.dex */
public final class i {
    public CharSequence A;
    public CharSequence B;
    public final /* synthetic */ j E;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Menu f8602a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f8608h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f8609i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f8610j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public CharSequence f8611k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f8612l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public char f8613n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f8614o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public char f8615p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f8616q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f8617r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f8618s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f8619t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8620u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f8621v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f8622w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public String f8623x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f8624y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public n0.d f8625z;
    public ColorStateList C = null;
    public PorterDuff.Mode D = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f8603b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8604c = 0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f8605d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f8606e = 0;
    public boolean f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8607g = true;

    public i(j jVar, Menu menu) {
        this.E = jVar;
        this.f8602a = menu;
    }

    public final Object a(String str, Class[] clsArr, Object[] objArr) {
        try {
            Constructor<?> constructor = Class.forName(str, false, this.E.f8629c.getClassLoader()).getConstructor(clsArr);
            constructor.setAccessible(true);
            return constructor.newInstance(objArr);
        } catch (Exception e7) {
            Log.w("SupportMenuInflater", "Cannot instantiate class: " + str, e7);
            return null;
        }
    }

    public final void b(MenuItem menuItem) {
        j jVar = this.E;
        Context context = jVar.f8629c;
        boolean z4 = false;
        menuItem.setChecked(this.f8618s).setVisible(this.f8619t).setEnabled(this.f8620u).setCheckable(this.f8617r >= 1).setTitleCondensed(this.f8612l).setIcon(this.m);
        int i3 = this.f8621v;
        if (i3 >= 0) {
            menuItem.setShowAsAction(i3);
        }
        if (this.f8624y != null) {
            if (context.isRestricted()) {
                throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
            }
            if (jVar.f8630d == null) {
                jVar.f8630d = j.a(context);
            }
            Object obj = jVar.f8630d;
            String str = this.f8624y;
            h hVar = new h();
            hVar.f8600a = obj;
            Class<?> cls = obj.getClass();
            try {
                hVar.f8601b = cls.getMethod(str, h.f8599c);
                menuItem.setOnMenuItemClickListener(hVar);
            } catch (Exception e7) {
                StringBuilder sbR = a3.n.r("Couldn't resolve menu item onClick handler ", str, " in class ");
                sbR.append(cls.getName());
                InflateException inflateException = new InflateException(sbR.toString());
                inflateException.initCause(e7);
                throw inflateException;
            }
        }
        if (this.f8617r >= 2) {
            if (menuItem instanceof j.m) {
                ((j.m) menuItem).f(true);
            } else if (menuItem instanceof r) {
                r rVar = (r) menuItem;
                g0.a aVar = rVar.f8817c;
                try {
                    if (rVar.f8818d == null) {
                        rVar.f8818d = aVar.getClass().getDeclaredMethod("setExclusiveCheckable", Boolean.TYPE);
                    }
                    rVar.f8818d.invoke(aVar, Boolean.TRUE);
                } catch (Exception e8) {
                    Log.w("MenuItemWrapper", "Error while calling setExclusiveCheckable", e8);
                }
            }
        }
        String str2 = this.f8623x;
        if (str2 != null) {
            menuItem.setActionView((View) a(str2, j.f8626e, jVar.f8627a));
            z4 = true;
        }
        int i6 = this.f8622w;
        if (i6 > 0) {
            if (z4) {
                Log.w("SupportMenuInflater", "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
            } else {
                menuItem.setActionView(i6);
            }
        }
        n0.d dVar = this.f8625z;
        if (dVar != null) {
            if (menuItem instanceof g0.a) {
                ((g0.a) menuItem).b(dVar);
            } else {
                Log.w("MenuItemCompat", "setActionProvider: item does not implement SupportMenuItem; ignoring");
            }
        }
        CharSequence charSequence = this.A;
        boolean z6 = menuItem instanceof g0.a;
        if (z6) {
            ((g0.a) menuItem).setContentDescription(charSequence);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.h(menuItem, charSequence);
        }
        CharSequence charSequence2 = this.B;
        if (z6) {
            ((g0.a) menuItem).setTooltipText(charSequence2);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.m(menuItem, charSequence2);
        }
        char c2 = this.f8613n;
        int i7 = this.f8614o;
        if (z6) {
            ((g0.a) menuItem).setAlphabeticShortcut(c2, i7);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.g(menuItem, c2, i7);
        }
        char c7 = this.f8615p;
        int i8 = this.f8616q;
        if (z6) {
            ((g0.a) menuItem).setNumericShortcut(c7, i8);
        } else if (Build.VERSION.SDK_INT >= 26) {
            s.k(menuItem, c7, i8);
        }
        PorterDuff.Mode mode = this.D;
        if (mode != null) {
            if (z6) {
                ((g0.a) menuItem).setIconTintMode(mode);
            } else if (Build.VERSION.SDK_INT >= 26) {
                s.j(menuItem, mode);
            }
        }
        ColorStateList colorStateList = this.C;
        if (colorStateList != null) {
            if (z6) {
                ((g0.a) menuItem).setIconTintList(colorStateList);
            } else if (Build.VERSION.SDK_INT >= 26) {
                s.i(menuItem, colorStateList);
            }
        }
    }
}
