package androidx.appcompat.widget;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;

/* JADX INFO: loaded from: classes.dex */
public class ActivityChooserView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final v f551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f553c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final FrameLayout f554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ImageView f555e;
    public final FrameLayout f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public n0.d f556g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final t f557h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public g2 f558i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public PopupWindow.OnDismissListener f559j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f560k;

    public static class InnerLayout extends LinearLayout {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final int[] f561a = {R.attr.background};

        public InnerLayout(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            androidx.appcompat.app.u0 u0VarI = androidx.appcompat.app.u0.I(context, attributeSet, f561a);
            setBackgroundDrawable(u0VarI.y(0));
            u0VarI.L();
        }
    }

    public ActivityChooserView(Context context) {
        this(context, null);
    }

    public final void a() {
        if (b()) {
            getListPopupWindow().dismiss();
            ViewTreeObserver viewTreeObserver = getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeGlobalOnLayoutListener(this.f557h);
            }
        }
    }

    public final boolean b() {
        return getListPopupWindow().f799z.isShowing();
    }

    public r getDataModel() {
        this.f551a.getClass();
        return null;
    }

    public g2 getListPopupWindow() {
        if (this.f558i == null) {
            g2 g2Var = new g2(getContext());
            this.f558i = g2Var;
            g2Var.q(this.f551a);
            g2 g2Var2 = this.f558i;
            g2Var2.f788o = this;
            g2Var2.f798y = true;
            g2Var2.f799z.setFocusable(true);
            g2 g2Var3 = this.f558i;
            w wVar = this.f552b;
            g2Var3.f789p = wVar;
            g2Var3.f799z.setOnDismissListener(wVar);
        }
        return this.f558i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f551a.getClass();
        this.f560k = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f551a.getClass();
        ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeGlobalOnLayoutListener(this.f557h);
        }
        if (b()) {
            a();
        }
        this.f560k = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        this.f553c.layout(0, 0, i7 - i3, i8 - i6);
        if (b()) {
            return;
        }
        a();
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        if (this.f.getVisibility() != 0) {
            i6 = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i6), 1073741824);
        }
        View view = this.f553c;
        measureChild(view, i3, i6);
        setMeasuredDimension(view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public void setActivityChooserModel(r rVar) {
        v vVar = this.f551a;
        vVar.f970a.f551a.getClass();
        vVar.notifyDataSetChanged();
        if (b()) {
            a();
            if (b() || !this.f560k) {
                return;
            }
            vVar.getClass();
            throw new IllegalStateException("No data model. Did you call #setDataModel?");
        }
    }

    public void setDefaultActionButtonContentDescription(int i3) {
    }

    public void setExpandActivityOverflowButtonContentDescription(int i3) {
        this.f555e.setContentDescription(getContext().getString(i3));
    }

    public void setExpandActivityOverflowButtonDrawable(Drawable drawable) {
        this.f555e.setImageDrawable(drawable);
    }

    public void setInitialActivityCount(int i3) {
    }

    public void setOnDismissListener(PopupWindow.OnDismissListener onDismissListener) {
        this.f559j = onDismissListener;
    }

    public void setProvider(n0.d dVar) {
        this.f556g = dVar;
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActivityChooserView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        int i6 = 0;
        new s(this, i6);
        this.f557h = new t(i6, this);
        int[] iArr = e.a.f8351e;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, iArr, i3, 0);
        n0.a1.o(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes, i3);
        typedArrayObtainStyledAttributes.getInt(1, 4);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        typedArrayObtainStyledAttributes.recycle();
        LayoutInflater.from(getContext()).inflate(com.yscoco.kanha.R.layout.abc_activity_chooser_view, (ViewGroup) this, true);
        w wVar = new w(this);
        this.f552b = wVar;
        View viewFindViewById = findViewById(com.yscoco.kanha.R.id.activity_chooser_view_content);
        this.f553c = viewFindViewById;
        viewFindViewById.getBackground();
        FrameLayout frameLayout = (FrameLayout) findViewById(com.yscoco.kanha.R.id.default_activity_button);
        this.f = frameLayout;
        frameLayout.setOnClickListener(wVar);
        frameLayout.setOnLongClickListener(wVar);
        FrameLayout frameLayout2 = (FrameLayout) findViewById(com.yscoco.kanha.R.id.expand_activities_button);
        frameLayout2.setOnClickListener(wVar);
        frameLayout2.setAccessibilityDelegate(new u());
        frameLayout2.setOnTouchListener(new j(this, frameLayout2, 1));
        this.f554d = frameLayout2;
        ImageView imageView = (ImageView) frameLayout2.findViewById(com.yscoco.kanha.R.id.image);
        this.f555e = imageView;
        imageView.setImageDrawable(drawable);
        v vVar = new v(this);
        this.f551a = vVar;
        vVar.registerDataSetObserver(new s(this, 1));
        Resources resources = context.getResources();
        Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.abc_config_prefDialogWidth));
    }
}
