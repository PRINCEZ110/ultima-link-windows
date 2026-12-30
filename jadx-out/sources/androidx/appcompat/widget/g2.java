package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.yscoco.kanha.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class g2 implements j.b0 {
    public static final Method A;
    public static final Method B;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f776a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ListAdapter f777b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public u1 f778c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f780e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f781g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f782h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f783i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f784j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f785k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f786l;
    public final int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public d2 f787n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f788o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AdapterView.OnItemClickListener f789p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public AdapterView.OnItemSelectedListener f790q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final c2 f791r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final f2 f792s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final e2 f793t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final c2 f794u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Handler f795v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f796w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Rect f797x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f798y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final e0 f799z;

    static {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                A = PopupWindow.class.getDeclaredMethod("setClipToScreenEnabled", Boolean.TYPE);
            } catch (NoSuchMethodException unused) {
                Log.i("ListPopupWindow", "Could not find method setClipToScreenEnabled() on PopupWindow. Oh well.");
            }
            try {
                B = PopupWindow.class.getDeclaredMethod("setEpicenterBounds", Rect.class);
            } catch (NoSuchMethodException unused2) {
                Log.i("ListPopupWindow", "Could not find method setEpicenterBounds(Rect) on PopupWindow. Oh well.");
            }
        }
    }

    public g2(Context context) {
        this(context, null, R.attr.listPopupWindowStyle, 0);
    }

    public u1 a(Context context, boolean z4) {
        return new u1(context, z4);
    }

    @Override // j.b0
    public final boolean b() {
        return this.f799z.isShowing();
    }

    public final int c() {
        return this.f;
    }

    @Override // j.b0
    public final void d() {
        int i3;
        int iMakeMeasureSpec;
        int paddingBottom;
        u1 u1Var;
        u1 u1Var2 = this.f778c;
        Context context = this.f776a;
        e0 e0Var = this.f799z;
        if (u1Var2 == null) {
            u1 u1VarA = a(context, !this.f798y);
            this.f778c = u1VarA;
            u1VarA.setAdapter(this.f777b);
            this.f778c.setOnItemClickListener(this.f789p);
            this.f778c.setFocusable(true);
            this.f778c.setFocusableInTouchMode(true);
            this.f778c.setOnItemSelectedListener(new z1(0, this));
            this.f778c.setOnScrollListener(this.f793t);
            AdapterView.OnItemSelectedListener onItemSelectedListener = this.f790q;
            if (onItemSelectedListener != null) {
                this.f778c.setOnItemSelectedListener(onItemSelectedListener);
            }
            e0Var.setContentView(this.f778c);
        }
        Drawable background = e0Var.getBackground();
        Rect rect = this.f796w;
        if (background != null) {
            background.getPadding(rect);
            int i6 = rect.top;
            i3 = rect.bottom + i6;
            if (!this.f783i) {
                this.f781g = -i6;
            }
        } else {
            rect.setEmpty();
            i3 = 0;
        }
        int iA = a2.a(e0Var, this.f788o, this.f781g, e0Var.getInputMethodMode() == 2);
        int i7 = this.f779d;
        if (i7 == -1) {
            paddingBottom = iA + i3;
        } else {
            int i8 = this.f780e;
            if (i8 != -2) {
                iMakeMeasureSpec = i8 != -1 ? View.MeasureSpec.makeMeasureSpec(i8, 1073741824) : View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), 1073741824);
            } else {
                iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(context.getResources().getDisplayMetrics().widthPixels - (rect.left + rect.right), Integer.MIN_VALUE);
            }
            int iA2 = this.f778c.a(iMakeMeasureSpec, iA);
            paddingBottom = iA2 + (iA2 > 0 ? this.f778c.getPaddingBottom() + this.f778c.getPaddingTop() + i3 : 0);
        }
        boolean z4 = e0Var.getInputMethodMode() == 2;
        androidx.core.widget.o.d(e0Var, this.f782h);
        if (e0Var.isShowing()) {
            View view = this.f788o;
            WeakHashMap weakHashMap = n0.a1.f9068a;
            if (n0.l0.b(view)) {
                int width = this.f780e;
                if (width == -1) {
                    width = -1;
                } else if (width == -2) {
                    width = this.f788o.getWidth();
                }
                if (i7 == -1) {
                    i7 = z4 ? paddingBottom : -1;
                    if (z4) {
                        e0Var.setWidth(this.f780e == -1 ? -1 : 0);
                        e0Var.setHeight(0);
                    } else {
                        e0Var.setWidth(this.f780e == -1 ? -1 : 0);
                        e0Var.setHeight(-1);
                    }
                } else if (i7 == -2) {
                    i7 = paddingBottom;
                }
                e0Var.setOutsideTouchable(true);
                View view2 = this.f788o;
                int i9 = width;
                int i10 = this.f;
                int i11 = this.f781g;
                int i12 = i9 < 0 ? -1 : i9;
                if (i7 < 0) {
                    i7 = -1;
                }
                e0Var.update(view2, i10, i11, i12, i7);
                return;
            }
            return;
        }
        int width2 = this.f780e;
        if (width2 == -1) {
            width2 = -1;
        } else if (width2 == -2) {
            width2 = this.f788o.getWidth();
        }
        if (i7 == -1) {
            i7 = -1;
        } else if (i7 == -2) {
            i7 = paddingBottom;
        }
        e0Var.setWidth(width2);
        e0Var.setHeight(i7);
        if (Build.VERSION.SDK_INT <= 28) {
            Method method = A;
            if (method != null) {
                try {
                    method.invoke(e0Var, Boolean.TRUE);
                } catch (Exception unused) {
                    Log.i("ListPopupWindow", "Could not call setClipToScreenEnabled() on PopupWindow. Oh well.");
                }
            }
        } else {
            b2.b(e0Var, true);
        }
        e0Var.setOutsideTouchable(true);
        e0Var.setTouchInterceptor(this.f792s);
        if (this.f785k) {
            androidx.core.widget.o.c(e0Var, this.f784j);
        }
        if (Build.VERSION.SDK_INT <= 28) {
            Method method2 = B;
            if (method2 != null) {
                try {
                    method2.invoke(e0Var, this.f797x);
                } catch (Exception e7) {
                    Log.e("ListPopupWindow", "Could not invoke setEpicenterBounds on PopupWindow", e7);
                }
            }
        } else {
            b2.a(e0Var, this.f797x);
        }
        androidx.core.widget.n.a(e0Var, this.f788o, this.f, this.f781g, this.f786l);
        this.f778c.setSelection(-1);
        if ((!this.f798y || this.f778c.isInTouchMode()) && (u1Var = this.f778c) != null) {
            u1Var.setListSelectionHidden(true);
            u1Var.requestLayout();
        }
        if (this.f798y) {
            return;
        }
        this.f795v.post(this.f794u);
    }

    @Override // j.b0
    public final void dismiss() {
        e0 e0Var = this.f799z;
        e0Var.dismiss();
        e0Var.setContentView(null);
        this.f778c = null;
        this.f795v.removeCallbacks(this.f791r);
    }

    public final Drawable f() {
        return this.f799z.getBackground();
    }

    @Override // j.b0
    public final u1 g() {
        return this.f778c;
    }

    public final void i(Drawable drawable) {
        this.f799z.setBackgroundDrawable(drawable);
    }

    public final void j(int i3) {
        this.f781g = i3;
        this.f783i = true;
    }

    public final void m(int i3) {
        this.f = i3;
    }

    public final int o() {
        if (this.f783i) {
            return this.f781g;
        }
        return 0;
    }

    public void q(ListAdapter listAdapter) {
        d2 d2Var = this.f787n;
        if (d2Var == null) {
            this.f787n = new d2(0, this);
        } else {
            ListAdapter listAdapter2 = this.f777b;
            if (listAdapter2 != null) {
                listAdapter2.unregisterDataSetObserver(d2Var);
            }
        }
        this.f777b = listAdapter;
        if (listAdapter != null) {
            listAdapter.registerDataSetObserver(this.f787n);
        }
        u1 u1Var = this.f778c;
        if (u1Var != null) {
            u1Var.setAdapter(this.f777b);
        }
    }

    public final void r(int i3) {
        Drawable background = this.f799z.getBackground();
        if (background == null) {
            this.f780e = i3;
            return;
        }
        Rect rect = this.f796w;
        background.getPadding(rect);
        this.f780e = rect.left + rect.right + i3;
    }

    public g2(Context context, AttributeSet attributeSet, int i3, int i6) {
        int resourceId;
        this.f779d = -2;
        this.f780e = -2;
        this.f782h = 1002;
        this.f786l = 0;
        this.m = Integer.MAX_VALUE;
        this.f791r = new c2(this, 1);
        this.f792s = new f2(this);
        this.f793t = new e2(this);
        this.f794u = new c2(this, 0);
        this.f796w = new Rect();
        this.f776a = context;
        this.f795v = new Handler(context.getMainLooper());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f8361q, i3, 0);
        this.f = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
        int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
        this.f781g = dimensionPixelOffset;
        if (dimensionPixelOffset != 0) {
            this.f783i = true;
        }
        typedArrayObtainStyledAttributes.recycle();
        e0 e0Var = new e0(context, attributeSet, i3, 0);
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, e.a.f8365u, i3, 0);
        if (typedArrayObtainStyledAttributes2.hasValue(2)) {
            androidx.core.widget.o.c(e0Var, typedArrayObtainStyledAttributes2.getBoolean(2, false));
        }
        e0Var.setBackgroundDrawable((!typedArrayObtainStyledAttributes2.hasValue(0) || (resourceId = typedArrayObtainStyledAttributes2.getResourceId(0, 0)) == 0) ? typedArrayObtainStyledAttributes2.getDrawable(0) : u3.f.t(context, resourceId));
        typedArrayObtainStyledAttributes2.recycle();
        this.f799z = e0Var;
        e0Var.setInputMethodMode(1);
    }
}
