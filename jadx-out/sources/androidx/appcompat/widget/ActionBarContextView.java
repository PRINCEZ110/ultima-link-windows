package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContextView extends ViewGroup {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f498b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ActionMenuView f499c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public m f500d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f501e;
    public n0.h1 f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f502g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f503h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f504i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public CharSequence f505j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f506k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f507l;
    public View m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinearLayout f508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public TextView f509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public TextView f510p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f511q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f512r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f513s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f514t;

    public ActionBarContextView(Context context) {
        this(context, null);
    }

    public static int f(View view, int i3, int i6) {
        view.measure(View.MeasureSpec.makeMeasureSpec(i3, Integer.MIN_VALUE), i6);
        return Math.max(0, i3 - view.getMeasuredWidth());
    }

    public static int g(int i3, int i6, int i7, View view, boolean z4) {
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int i8 = ((i7 - measuredHeight) / 2) + i6;
        if (z4) {
            view.layout(i3 - measuredWidth, i8, i3, measuredHeight + i8);
        } else {
            view.layout(i3, i8, i3 + measuredWidth, measuredHeight + i8);
        }
        return z4 ? -measuredWidth : measuredWidth;
    }

    public final void c(i.b bVar) {
        View view = this.f506k;
        if (view == null) {
            View viewInflate = LayoutInflater.from(getContext()).inflate(this.f514t, (ViewGroup) this, false);
            this.f506k = viewInflate;
            addView(viewInflate);
        } else if (view.getParent() == null) {
            addView(this.f506k);
        }
        View viewFindViewById = this.f506k.findViewById(R.id.action_mode_close_button);
        this.f507l = viewFindViewById;
        viewFindViewById.setOnClickListener(new androidx.appcompat.app.c(1, bVar));
        j.k kVarC = bVar.c();
        m mVar = this.f500d;
        if (mVar != null) {
            mVar.d();
            g gVar = mVar.f873u;
            if (gVar != null && gVar.b()) {
                gVar.f8828i.dismiss();
            }
        }
        m mVar2 = new m(getContext());
        this.f500d = mVar2;
        mVar2.m = true;
        mVar2.f866n = true;
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -1);
        kVarC.b(this.f500d, this.f498b);
        m mVar3 = this.f500d;
        j.z zVar = mVar3.f861h;
        if (zVar == null) {
            j.z zVar2 = (j.z) mVar3.f858d.inflate(mVar3.f, (ViewGroup) this, false);
            mVar3.f861h = zVar2;
            zVar2.a(mVar3.f857c);
            mVar3.f(true);
        }
        j.z zVar3 = mVar3.f861h;
        if (zVar != zVar3) {
            ((ActionMenuView) zVar3).setPresenter(mVar3);
        }
        ActionMenuView actionMenuView = (ActionMenuView) zVar3;
        this.f499c = actionMenuView;
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.i0.q(actionMenuView, null);
        addView(this.f499c, layoutParams);
    }

    public final void d() {
        if (this.f508n == null) {
            LayoutInflater.from(getContext()).inflate(R.layout.abc_action_bar_title_item, this);
            LinearLayout linearLayout = (LinearLayout) getChildAt(getChildCount() - 1);
            this.f508n = linearLayout;
            this.f509o = (TextView) linearLayout.findViewById(R.id.action_bar_title);
            this.f510p = (TextView) this.f508n.findViewById(R.id.action_bar_subtitle);
            int i3 = this.f511q;
            if (i3 != 0) {
                this.f509o.setTextAppearance(getContext(), i3);
            }
            int i6 = this.f512r;
            if (i6 != 0) {
                this.f510p.setTextAppearance(getContext(), i6);
            }
        }
        this.f509o.setText(this.f504i);
        this.f510p.setText(this.f505j);
        boolean zIsEmpty = TextUtils.isEmpty(this.f504i);
        boolean zIsEmpty2 = TextUtils.isEmpty(this.f505j);
        this.f510p.setVisibility(!zIsEmpty2 ? 0 : 8);
        this.f508n.setVisibility((zIsEmpty && zIsEmpty2) ? 8 : 0);
        if (this.f508n.getParent() == null) {
            addView(this.f508n);
        }
    }

    public final void e() {
        removeAllViews();
        this.m = null;
        this.f499c = null;
        this.f500d = null;
        View view = this.f507l;
        if (view != null) {
            view.setOnClickListener(null);
        }
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new ViewGroup.MarginLayoutParams(-1, -2);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new ViewGroup.MarginLayoutParams(getContext(), attributeSet);
    }

    public int getAnimatedVisibility() {
        return this.f != null ? this.f497a.f724b : getVisibility();
    }

    public int getContentHeight() {
        return this.f501e;
    }

    public CharSequence getSubtitle() {
        return this.f505j;
    }

    public CharSequence getTitle() {
        return this.f504i;
    }

    @Override // android.view.View
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public final void setVisibility(int i3) {
        if (i3 != getVisibility()) {
            n0.h1 h1Var = this.f;
            if (h1Var != null) {
                h1Var.b();
            }
            super.setVisibility(i3);
        }
    }

    public final n0.h1 i(int i3, long j2) {
        n0.h1 h1Var = this.f;
        if (h1Var != null) {
            h1Var.b();
        }
        a aVar = this.f497a;
        if (i3 != 0) {
            n0.h1 h1VarA = n0.a1.a(this);
            h1VarA.a(0.0f);
            h1VarA.c(j2);
            ((ActionBarContextView) aVar.f725c).f = h1VarA;
            aVar.f724b = i3;
            h1VarA.d(aVar);
            return h1VarA;
        }
        if (getVisibility() != 0) {
            setAlpha(0.0f);
        }
        n0.h1 h1VarA2 = n0.a1.a(this);
        h1VarA2.a(1.0f);
        h1VarA2.c(j2);
        ((ActionBarContextView) aVar.f725c).f = h1VarA2;
        aVar.f724b = i3;
        h1VarA2.d(aVar);
        return h1VarA2;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(null, e.a.f8347a, R.attr.actionBarStyle, 0);
        setContentHeight(typedArrayObtainStyledAttributes.getLayoutDimension(13, 0));
        typedArrayObtainStyledAttributes.recycle();
        m mVar = this.f500d;
        if (mVar != null) {
            mVar.f869q = com.airbnb.lottie.c.a(mVar.f856b).b();
            j.k kVar = mVar.f857c;
            if (kVar != null) {
                kVar.p(true);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m mVar = this.f500d;
        if (mVar != null) {
            mVar.d();
            g gVar = this.f500d.f873u;
            if (gVar == null || !gVar.b()) {
                return;
            }
            gVar.f8828i.dismiss();
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.f503h = false;
        }
        if (!this.f503h) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.f503h = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.f503h = false;
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        boolean zA = g4.a(this);
        int paddingRight = zA ? (i7 - i3) - getPaddingRight() : getPaddingLeft();
        int paddingTop = getPaddingTop();
        int paddingTop2 = ((i8 - i6) - getPaddingTop()) - getPaddingBottom();
        View view = this.f506k;
        if (view != null && view.getVisibility() != 8) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f506k.getLayoutParams();
            int i9 = zA ? marginLayoutParams.rightMargin : marginLayoutParams.leftMargin;
            int i10 = zA ? marginLayoutParams.leftMargin : marginLayoutParams.rightMargin;
            int i11 = zA ? paddingRight - i9 : paddingRight + i9;
            int iG = g(i11, paddingTop, paddingTop2, this.f506k, zA) + i11;
            paddingRight = zA ? iG - i10 : iG + i10;
        }
        LinearLayout linearLayout = this.f508n;
        if (linearLayout != null && this.m == null && linearLayout.getVisibility() != 8) {
            paddingRight += g(paddingRight, paddingTop, paddingTop2, this.f508n, zA);
        }
        View view2 = this.m;
        if (view2 != null) {
            g(paddingRight, paddingTop, paddingTop2, view2, zA);
        }
        int paddingLeft = zA ? getPaddingLeft() : (i7 - i3) - getPaddingRight();
        ActionMenuView actionMenuView = this.f499c;
        if (actionMenuView != null) {
            g(paddingLeft, paddingTop, paddingTop2, actionMenuView, !zA);
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i3, int i6) {
        if (View.MeasureSpec.getMode(i3) != 1073741824) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_width=\"match_parent\" (or fill_parent)"));
        }
        if (View.MeasureSpec.getMode(i6) == 0) {
            throw new IllegalStateException(getClass().getSimpleName().concat(" can only be used with android:layout_height=\"wrap_content\""));
        }
        int size = View.MeasureSpec.getSize(i3);
        int size2 = this.f501e;
        if (size2 <= 0) {
            size2 = View.MeasureSpec.getSize(i6);
        }
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int iMin = size2 - paddingBottom;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMin, Integer.MIN_VALUE);
        View view = this.f506k;
        if (view != null) {
            int iF = f(view, paddingLeft, iMakeMeasureSpec);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.f506k.getLayoutParams();
            paddingLeft = iF - (marginLayoutParams.leftMargin + marginLayoutParams.rightMargin);
        }
        ActionMenuView actionMenuView = this.f499c;
        if (actionMenuView != null && actionMenuView.getParent() == this) {
            paddingLeft = f(this.f499c, paddingLeft, iMakeMeasureSpec);
        }
        LinearLayout linearLayout = this.f508n;
        if (linearLayout != null && this.m == null) {
            if (this.f513s) {
                this.f508n.measure(View.MeasureSpec.makeMeasureSpec(0, 0), iMakeMeasureSpec);
                int measuredWidth = this.f508n.getMeasuredWidth();
                boolean z4 = measuredWidth <= paddingLeft;
                if (z4) {
                    paddingLeft -= measuredWidth;
                }
                this.f508n.setVisibility(z4 ? 0 : 8);
            } else {
                paddingLeft = f(linearLayout, paddingLeft, iMakeMeasureSpec);
            }
        }
        View view2 = this.m;
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            int i7 = layoutParams.width;
            int i8 = i7 != -2 ? 1073741824 : Integer.MIN_VALUE;
            if (i7 >= 0) {
                paddingLeft = Math.min(i7, paddingLeft);
            }
            int i9 = layoutParams.height;
            int i10 = i9 == -2 ? Integer.MIN_VALUE : 1073741824;
            if (i9 >= 0) {
                iMin = Math.min(i9, iMin);
            }
            this.m.measure(View.MeasureSpec.makeMeasureSpec(paddingLeft, i8), View.MeasureSpec.makeMeasureSpec(iMin, i10));
        }
        if (this.f501e > 0) {
            setMeasuredDimension(size, size2);
            return;
        }
        int childCount = getChildCount();
        int i11 = 0;
        for (int i12 = 0; i12 < childCount; i12++) {
            int measuredHeight = getChildAt(i12).getMeasuredHeight() + paddingBottom;
            if (measuredHeight > i11) {
                i11 = measuredHeight;
            }
        }
        setMeasuredDimension(size, i11);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.f502g = false;
        }
        if (!this.f502g) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.f502g = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.f502g = false;
        return true;
    }

    public void setContentHeight(int i3) {
        this.f501e = i3;
    }

    public void setCustomView(View view) {
        LinearLayout linearLayout;
        View view2 = this.m;
        if (view2 != null) {
            removeView(view2);
        }
        this.m = view;
        if (view != null && (linearLayout = this.f508n) != null) {
            removeView(linearLayout);
            this.f508n = null;
        }
        if (view != null) {
            addView(view);
        }
        requestLayout();
    }

    public void setSubtitle(CharSequence charSequence) {
        this.f505j = charSequence;
        d();
    }

    public void setTitle(CharSequence charSequence) {
        this.f504i = charSequence;
        d();
        n0.a1.q(this, charSequence);
    }

    public void setTitleOptional(boolean z4) {
        if (z4 != this.f513s) {
            requestLayout();
        }
        this.f513s = z4;
    }

    @Override // android.view.ViewGroup
    public final boolean shouldDelayChildPressedState() {
        return false;
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.actionModeStyle);
    }

    public ActionBarContextView(Context context, AttributeSet attributeSet, int i3) {
        Drawable drawable;
        int resourceId;
        super(context, attributeSet, i3);
        this.f497a = new a(this);
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.actionBarPopupTheme, typedValue, true) && typedValue.resourceId != 0) {
            this.f498b = new ContextThemeWrapper(context, typedValue.resourceId);
        } else {
            this.f498b = context;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f8350d, i3, 0);
        if (typedArrayObtainStyledAttributes.hasValue(0) && (resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0)) != 0) {
            drawable = u3.f.t(context, resourceId);
        } else {
            drawable = typedArrayObtainStyledAttributes.getDrawable(0);
        }
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.i0.q(this, drawable);
        this.f511q = typedArrayObtainStyledAttributes.getResourceId(5, 0);
        this.f512r = typedArrayObtainStyledAttributes.getResourceId(4, 0);
        this.f501e = typedArrayObtainStyledAttributes.getLayoutDimension(3, 0);
        this.f514t = typedArrayObtainStyledAttributes.getResourceId(2, R.layout.abc_action_mode_close_item_material);
        typedArrayObtainStyledAttributes.recycle();
    }
}
