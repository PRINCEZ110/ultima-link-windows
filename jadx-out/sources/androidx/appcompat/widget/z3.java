package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class z3 implements l1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Toolbar f1022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1023b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f1024c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f1025d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f1026e;
    public final Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f1027g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CharSequence f1028h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CharSequence f1029i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final CharSequence f1030j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Window.Callback f1031k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f1032l;
    public m m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f1033n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Drawable f1034o;

    public z3(Toolbar toolbar, boolean z4) {
        Drawable drawable;
        this.f1033n = 0;
        this.f1022a = toolbar;
        this.f1028h = toolbar.getTitle();
        this.f1029i = toolbar.getSubtitle();
        this.f1027g = this.f1028h != null;
        this.f = toolbar.getNavigationIcon();
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(toolbar.getContext(), null, e.a.f8347a, R.attr.actionBarStyle);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        int i3 = 15;
        this.f1034o = u0VarJ.y(15);
        if (z4) {
            CharSequence text = typedArray.getText(27);
            if (!TextUtils.isEmpty(text)) {
                this.f1027g = true;
                this.f1028h = text;
                if ((this.f1023b & 8) != 0) {
                    toolbar.setTitle(text);
                    if (this.f1027g) {
                        n0.a1.q(toolbar.getRootView(), text);
                    }
                }
            }
            CharSequence text2 = typedArray.getText(25);
            if (!TextUtils.isEmpty(text2)) {
                this.f1029i = text2;
                if ((this.f1023b & 8) != 0) {
                    toolbar.setSubtitle(text2);
                }
            }
            Drawable drawableY = u0VarJ.y(20);
            if (drawableY != null) {
                this.f1026e = drawableY;
                c();
            }
            Drawable drawableY2 = u0VarJ.y(17);
            if (drawableY2 != null) {
                this.f1025d = drawableY2;
                c();
            }
            if (this.f == null && (drawable = this.f1034o) != null) {
                this.f = drawable;
                if ((this.f1023b & 4) != 0) {
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            a(typedArray.getInt(10, 0));
            int resourceId = typedArray.getResourceId(9, 0);
            if (resourceId != 0) {
                View viewInflate = LayoutInflater.from(toolbar.getContext()).inflate(resourceId, (ViewGroup) toolbar, false);
                View view = this.f1024c;
                if (view != null && (this.f1023b & 16) != 0) {
                    toolbar.removeView(view);
                }
                this.f1024c = viewInflate;
                if (viewInflate != null && (this.f1023b & 16) != 0) {
                    toolbar.addView(viewInflate);
                }
                a(this.f1023b | 16);
            }
            int layoutDimension = typedArray.getLayoutDimension(13, 0);
            if (layoutDimension > 0) {
                ViewGroup.LayoutParams layoutParams = toolbar.getLayoutParams();
                layoutParams.height = layoutDimension;
                toolbar.setLayoutParams(layoutParams);
            }
            int dimensionPixelOffset = typedArray.getDimensionPixelOffset(7, -1);
            int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(3, -1);
            if (dimensionPixelOffset >= 0 || dimensionPixelOffset2 >= 0) {
                int iMax = Math.max(dimensionPixelOffset, 0);
                int iMax2 = Math.max(dimensionPixelOffset2, 0);
                toolbar.d();
                toolbar.f710t.a(iMax, iMax2);
            }
            int resourceId2 = typedArray.getResourceId(28, 0);
            if (resourceId2 != 0) {
                Context context = toolbar.getContext();
                toolbar.f703l = resourceId2;
                AppCompatTextView appCompatTextView = toolbar.f694b;
                if (appCompatTextView != null) {
                    appCompatTextView.setTextAppearance(context, resourceId2);
                }
            }
            int resourceId3 = typedArray.getResourceId(26, 0);
            if (resourceId3 != 0) {
                Context context2 = toolbar.getContext();
                toolbar.m = resourceId3;
                AppCompatTextView appCompatTextView2 = toolbar.f695c;
                if (appCompatTextView2 != null) {
                    appCompatTextView2.setTextAppearance(context2, resourceId3);
                }
            }
            int resourceId4 = typedArray.getResourceId(22, 0);
            if (resourceId4 != 0) {
                toolbar.setPopupTheme(resourceId4);
            }
        } else {
            if (toolbar.getNavigationIcon() != null) {
                this.f1034o = toolbar.getNavigationIcon();
            } else {
                i3 = 11;
            }
            this.f1023b = i3;
        }
        u0VarJ.L();
        if (R.string.abc_action_bar_up_description != this.f1033n) {
            this.f1033n = R.string.abc_action_bar_up_description;
            if (TextUtils.isEmpty(toolbar.getNavigationContentDescription())) {
                int i6 = this.f1033n;
                this.f1030j = i6 != 0 ? toolbar.getContext().getString(i6) : null;
                b();
            }
        }
        this.f1030j = toolbar.getNavigationContentDescription();
        toolbar.setNavigationOnClickListener(new x3(this));
    }

    public final void a(int i3) {
        View view;
        int i6 = this.f1023b ^ i3;
        this.f1023b = i3;
        if (i6 != 0) {
            int i7 = i6 & 4;
            Toolbar toolbar = this.f1022a;
            if (i7 != 0) {
                if ((i3 & 4) != 0) {
                    b();
                }
                if ((this.f1023b & 4) != 0) {
                    Drawable drawable = this.f;
                    if (drawable == null) {
                        drawable = this.f1034o;
                    }
                    toolbar.setNavigationIcon(drawable);
                } else {
                    toolbar.setNavigationIcon((Drawable) null);
                }
            }
            if ((i6 & 3) != 0) {
                c();
            }
            if ((i6 & 8) != 0) {
                if ((i3 & 8) != 0) {
                    toolbar.setTitle(this.f1028h);
                    toolbar.setSubtitle(this.f1029i);
                } else {
                    toolbar.setTitle((CharSequence) null);
                    toolbar.setSubtitle((CharSequence) null);
                }
            }
            if ((i6 & 16) == 0 || (view = this.f1024c) == null) {
                return;
            }
            if ((i3 & 16) != 0) {
                toolbar.addView(view);
            } else {
                toolbar.removeView(view);
            }
        }
    }

    public final void b() {
        if ((this.f1023b & 4) != 0) {
            boolean zIsEmpty = TextUtils.isEmpty(this.f1030j);
            Toolbar toolbar = this.f1022a;
            if (zIsEmpty) {
                toolbar.setNavigationContentDescription(this.f1033n);
            } else {
                toolbar.setNavigationContentDescription(this.f1030j);
            }
        }
    }

    public final void c() {
        Drawable drawable;
        int i3 = this.f1023b;
        if ((i3 & 2) == 0) {
            drawable = null;
        } else if ((i3 & 1) == 0 || (drawable = this.f1026e) == null) {
            drawable = this.f1025d;
        }
        this.f1022a.setLogo(drawable);
    }
}
