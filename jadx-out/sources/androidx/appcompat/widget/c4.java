package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.yscoco.kanha.R;
import java.lang.reflect.Method;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class c4 implements View.OnLongClickListener, View.OnHoverListener, View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static c4 f740k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static c4 f741l;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f742a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CharSequence f743b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f744c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final b4 f745d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final b4 f746e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f747g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public d4 f748h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f749i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f750j;

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.b4] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.appcompat.widget.b4] */
    public c4(View view, CharSequence charSequence) {
        final int i3 = 0;
        this.f745d = new Runnable(this) { // from class: androidx.appcompat.widget.b4

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c4 f733b;

            {
                this.f733b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i3) {
                    case 0:
                        this.f733b.c(false);
                        break;
                    default:
                        this.f733b.a();
                        break;
                }
            }
        };
        final int i6 = 1;
        this.f746e = new Runnable(this) { // from class: androidx.appcompat.widget.b4

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ c4 f733b;

            {
                this.f733b = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                switch (i6) {
                    case 0:
                        this.f733b.c(false);
                        break;
                    default:
                        this.f733b.a();
                        break;
                }
            }
        };
        this.f742a = view;
        this.f743b = charSequence;
        ViewConfiguration viewConfiguration = ViewConfiguration.get(view.getContext());
        Method method = n0.d1.f9083a;
        this.f744c = Build.VERSION.SDK_INT >= 28 ? n0.c1.a(viewConfiguration) : viewConfiguration.getScaledTouchSlop() / 2;
        this.f750j = true;
        view.setOnLongClickListener(this);
        view.setOnHoverListener(this);
    }

    public static void b(c4 c4Var) {
        c4 c4Var2 = f740k;
        if (c4Var2 != null) {
            c4Var2.f742a.removeCallbacks(c4Var2.f745d);
        }
        f740k = c4Var;
        if (c4Var != null) {
            c4Var.f742a.postDelayed(c4Var.f745d, ViewConfiguration.getLongPressTimeout());
        }
    }

    public final void a() {
        c4 c4Var = f741l;
        View view = this.f742a;
        if (c4Var == this) {
            f741l = null;
            d4 d4Var = this.f748h;
            if (d4Var != null) {
                View view2 = d4Var.f760b;
                if (view2.getParent() != null) {
                    ((WindowManager) d4Var.f759a.getSystemService("window")).removeView(view2);
                }
                this.f748h = null;
                this.f750j = true;
                view.removeOnAttachStateChangeListener(this);
            } else {
                Log.e("TooltipCompatHandler", "sActiveHandler.mPopup == null");
            }
        }
        if (f740k == this) {
            b(null);
        }
        view.removeCallbacks(this.f746e);
    }

    public final void c(boolean z4) {
        int height;
        int i3;
        int i6;
        int i7;
        long longPressTimeout;
        long j2;
        long j5;
        WeakHashMap weakHashMap = n0.a1.f9068a;
        View view = this.f742a;
        if (n0.l0.b(view)) {
            b(null);
            c4 c4Var = f741l;
            if (c4Var != null) {
                c4Var.a();
            }
            f741l = this;
            this.f749i = z4;
            d4 d4Var = new d4(view.getContext());
            this.f748h = d4Var;
            int width = this.f;
            int i8 = this.f747g;
            boolean z6 = this.f749i;
            View view2 = d4Var.f760b;
            ViewParent parent = view2.getParent();
            Context context = d4Var.f759a;
            if (parent != null && view2.getParent() != null) {
                ((WindowManager) context.getSystemService("window")).removeView(view2);
            }
            d4Var.f761c.setText(this.f743b);
            IBinder applicationWindowToken = view.getApplicationWindowToken();
            WindowManager.LayoutParams layoutParams = d4Var.f762d;
            layoutParams.token = applicationWindowToken;
            int dimensionPixelOffset = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_threshold);
            if (view.getWidth() < dimensionPixelOffset) {
                width = view.getWidth() / 2;
            }
            if (view.getHeight() >= dimensionPixelOffset) {
                int dimensionPixelOffset2 = context.getResources().getDimensionPixelOffset(R.dimen.tooltip_precise_anchor_extra_offset);
                height = i8 + dimensionPixelOffset2;
                i3 = i8 - dimensionPixelOffset2;
            } else {
                height = view.getHeight();
                i3 = 0;
            }
            layoutParams.gravity = 49;
            int dimensionPixelOffset3 = context.getResources().getDimensionPixelOffset(z6 ? R.dimen.tooltip_y_offset_touch : R.dimen.tooltip_y_offset_non_touch);
            View rootView = view.getRootView();
            ViewGroup.LayoutParams layoutParams2 = rootView.getLayoutParams();
            if (!(layoutParams2 instanceof WindowManager.LayoutParams) || ((WindowManager.LayoutParams) layoutParams2).type != 2) {
                for (Context context2 = view.getContext(); context2 instanceof ContextWrapper; context2 = ((ContextWrapper) context2).getBaseContext()) {
                    if (context2 instanceof Activity) {
                        rootView = ((Activity) context2).getWindow().getDecorView();
                        break;
                    }
                }
            }
            if (rootView == null) {
                Log.e("TooltipPopup", "Cannot find app view");
                i7 = 1;
            } else {
                Rect rect = d4Var.f763e;
                rootView.getWindowVisibleDisplayFrame(rect);
                if (rect.left >= 0 || rect.top >= 0) {
                    i6 = 0;
                    i7 = 1;
                } else {
                    Resources resources = context.getResources();
                    i7 = 1;
                    int identifier = resources.getIdentifier("status_bar_height", "dimen", "android");
                    int dimensionPixelSize = identifier != 0 ? resources.getDimensionPixelSize(identifier) : 0;
                    DisplayMetrics displayMetrics = resources.getDisplayMetrics();
                    i6 = 0;
                    rect.set(0, dimensionPixelSize, displayMetrics.widthPixels, displayMetrics.heightPixels);
                }
                int[] iArr = d4Var.f764g;
                rootView.getLocationOnScreen(iArr);
                int[] iArr2 = d4Var.f;
                view.getLocationOnScreen(iArr2);
                int i9 = iArr2[i6] - iArr[i6];
                iArr2[i6] = i9;
                iArr2[i7] = iArr2[i7] - iArr[i7];
                layoutParams.x = (i9 + width) - (rootView.getWidth() / 2);
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, i6);
                view2.measure(iMakeMeasureSpec, iMakeMeasureSpec);
                int measuredHeight = view2.getMeasuredHeight();
                int i10 = iArr2[i7];
                int i11 = ((i10 + i3) - dimensionPixelOffset3) - measuredHeight;
                int i12 = i10 + height + dimensionPixelOffset3;
                if (z6) {
                    if (i11 >= 0) {
                        layoutParams.y = i11;
                    } else {
                        layoutParams.y = i12;
                    }
                } else if (measuredHeight + i12 <= rect.height()) {
                    layoutParams.y = i12;
                } else {
                    layoutParams.y = i11;
                }
            }
            ((WindowManager) context.getSystemService("window")).addView(view2, layoutParams);
            view.addOnAttachStateChangeListener(this);
            if (this.f749i) {
                j5 = 2500;
            } else {
                if ((n0.i0.g(view) & 1) == i7) {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 3000;
                } else {
                    longPressTimeout = ViewConfiguration.getLongPressTimeout();
                    j2 = 15000;
                }
                j5 = j2 - longPressTimeout;
            }
            b4 b4Var = this.f746e;
            view.removeCallbacks(b4Var);
            view.postDelayed(b4Var, j5);
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0066  */
    @Override // android.view.View.OnHoverListener
    public final boolean onHover(View view, MotionEvent motionEvent) {
        if (this.f748h == null || !this.f749i) {
            View view2 = this.f742a;
            AccessibilityManager accessibilityManager = (AccessibilityManager) view2.getContext().getSystemService("accessibility");
            if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
                int action = motionEvent.getAction();
                if (action != 7) {
                    if (action == 10) {
                        this.f750j = true;
                        a();
                        return false;
                    }
                } else if (view2.isEnabled() && this.f748h == null) {
                    int x6 = (int) motionEvent.getX();
                    int y6 = (int) motionEvent.getY();
                    if (this.f750j) {
                        this.f = x6;
                        this.f747g = y6;
                        this.f750j = false;
                        b(this);
                    } else {
                        int iAbs = Math.abs(x6 - this.f);
                        int i3 = this.f744c;
                        if (iAbs > i3 || Math.abs(y6 - this.f747g) > i3) {
                            this.f = x6;
                            this.f747g = y6;
                            this.f750j = false;
                            b(this);
                        }
                    }
                }
            }
        }
        return false;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        this.f = view.getWidth() / 2;
        this.f747g = view.getHeight() / 2;
        c(true);
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        a();
    }
}
