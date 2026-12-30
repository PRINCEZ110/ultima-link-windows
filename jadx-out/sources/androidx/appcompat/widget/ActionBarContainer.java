package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.yscoco.kanha.R;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class ActionBarContainer extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f488a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ScrollingTabContainerView f489b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f490c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View f491d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Drawable f492e;
    public Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Drawable f493g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f494h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f495i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f496j;

    public ActionBarContainer(Context context) {
        this(context, null);
    }

    public static int a(View view) {
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        return view.getMeasuredHeight() + layoutParams.topMargin + layoutParams.bottomMargin;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.f492e;
        if (drawable != null && drawable.isStateful()) {
            this.f492e.setState(getDrawableState());
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null && drawable2.isStateful()) {
            this.f.setState(getDrawableState());
        }
        Drawable drawable3 = this.f493g;
        if (drawable3 == null || !drawable3.isStateful()) {
            return;
        }
        this.f493g.setState(getDrawableState());
    }

    public View getTabContainer() {
        return this.f489b;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f492e;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        Drawable drawable3 = this.f493g;
        if (drawable3 != null) {
            drawable3.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.f490c = findViewById(R.id.action_bar);
        this.f491d = findViewById(R.id.action_context_bar);
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        super.onHoverEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return this.f488a || super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0049 A[PHI: r1
  0x0049: PHI (r1v8 boolean) = (r1v1 boolean), (r1v1 boolean), (r1v0 boolean) binds: [B:31:0x00a6, B:33:0x00aa, B:15:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        Drawable drawable;
        super.onLayout(z4, i3, i6, i7, i8);
        ScrollingTabContainerView scrollingTabContainerView = this.f489b;
        boolean z6 = true;
        boolean z7 = false;
        boolean z8 = (scrollingTabContainerView == null || scrollingTabContainerView.getVisibility() == 8) ? false : true;
        if (scrollingTabContainerView != null && scrollingTabContainerView.getVisibility() != 8) {
            int measuredHeight = getMeasuredHeight();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) scrollingTabContainerView.getLayoutParams();
            int measuredHeight2 = measuredHeight - scrollingTabContainerView.getMeasuredHeight();
            int i9 = layoutParams.bottomMargin;
            scrollingTabContainerView.layout(i3, measuredHeight2 - i9, i7, measuredHeight - i9);
        }
        if (this.f494h) {
            Drawable drawable2 = this.f493g;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            } else {
                z6 = z7;
            }
        } else {
            if (this.f492e != null) {
                if (this.f490c.getVisibility() == 0) {
                    this.f492e.setBounds(this.f490c.getLeft(), this.f490c.getTop(), this.f490c.getRight(), this.f490c.getBottom());
                } else {
                    View view = this.f491d;
                    if (view == null || view.getVisibility() != 0) {
                        this.f492e.setBounds(0, 0, 0, 0);
                    } else {
                        this.f492e.setBounds(this.f491d.getLeft(), this.f491d.getTop(), this.f491d.getRight(), this.f491d.getBottom());
                    }
                }
                z7 = true;
            }
            this.f495i = z8;
            if (!z8 || (drawable = this.f) == null) {
                z6 = z7;
            } else {
                drawable.setBounds(scrollingTabContainerView.getLeft(), scrollingTabContainerView.getTop(), scrollingTabContainerView.getRight(), scrollingTabContainerView.getBottom());
            }
        }
        if (z6) {
            invalidate();
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i6) {
        int iA;
        int i7;
        if (this.f490c == null && View.MeasureSpec.getMode(i6) == Integer.MIN_VALUE && (i7 = this.f496j) >= 0) {
            i6 = View.MeasureSpec.makeMeasureSpec(Math.min(i7, View.MeasureSpec.getSize(i6)), Integer.MIN_VALUE);
        }
        super.onMeasure(i3, i6);
        if (this.f490c == null) {
            return;
        }
        int mode = View.MeasureSpec.getMode(i6);
        ScrollingTabContainerView scrollingTabContainerView = this.f489b;
        if (scrollingTabContainerView == null || scrollingTabContainerView.getVisibility() == 8 || mode == 1073741824) {
            return;
        }
        View view = this.f490c;
        if (view == null || view.getVisibility() == 8 || view.getMeasuredHeight() == 0) {
            View view2 = this.f491d;
            iA = (view2 == null || view2.getVisibility() == 8 || view2.getMeasuredHeight() == 0) ? 0 : a(this.f491d);
        } else {
            iA = a(this.f490c);
        }
        setMeasuredDimension(getMeasuredWidth(), Math.min(a(this.f489b) + iA, mode == Integer.MIN_VALUE ? View.MeasureSpec.getSize(i6) : Integer.MAX_VALUE));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        super.onTouchEvent(motionEvent);
        return true;
    }

    public void setPrimaryBackground(Drawable drawable) {
        Drawable drawable2 = this.f492e;
        if (drawable2 != null) {
            drawable2.setCallback(null);
            unscheduleDrawable(this.f492e);
        }
        this.f492e = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            View view = this.f490c;
            if (view != null) {
                this.f492e.setBounds(view.getLeft(), this.f490c.getTop(), this.f490c.getRight(), this.f490c.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f494h ? !(this.f492e != null || this.f != null) : this.f493g == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setSplitBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f493g;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f493g);
        }
        this.f493g = drawable;
        boolean z4 = this.f494h;
        boolean z6 = false;
        if (drawable != null) {
            drawable.setCallback(this);
            if (z4 && (drawable2 = this.f493g) != null) {
                drawable2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            }
        }
        if (!z4 ? !(this.f492e != null || this.f != null) : this.f493g == null) {
            z6 = true;
        }
        setWillNotDraw(z6);
        invalidate();
        invalidateOutline();
    }

    public void setStackedBackground(Drawable drawable) {
        Drawable drawable2;
        Drawable drawable3 = this.f;
        if (drawable3 != null) {
            drawable3.setCallback(null);
            unscheduleDrawable(this.f);
        }
        this.f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
            if (this.f495i && (drawable2 = this.f) != null) {
                drawable2.setBounds(this.f489b.getLeft(), this.f489b.getTop(), this.f489b.getRight(), this.f489b.getBottom());
            }
        }
        boolean z4 = false;
        if (!this.f494h ? !(this.f492e != null || this.f != null) : this.f493g == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
        invalidate();
        invalidateOutline();
    }

    public void setTabContainer(ScrollingTabContainerView scrollingTabContainerView) {
        ScrollingTabContainerView scrollingTabContainerView2 = this.f489b;
        if (scrollingTabContainerView2 != null) {
            removeView(scrollingTabContainerView2);
        }
        this.f489b = scrollingTabContainerView;
        if (scrollingTabContainerView != null) {
            addView(scrollingTabContainerView);
            ViewGroup.LayoutParams layoutParams = scrollingTabContainerView.getLayoutParams();
            layoutParams.width = -1;
            layoutParams.height = -2;
            scrollingTabContainerView.setAllowCollapse(false);
        }
    }

    public void setTransitioning(boolean z4) {
        this.f488a = z4;
        setDescendantFocusability(z4 ? 393216 : 262144);
    }

    @Override // android.view.View
    public void setVisibility(int i3) {
        super.setVisibility(i3);
        boolean z4 = i3 == 0;
        Drawable drawable = this.f492e;
        if (drawable != null) {
            drawable.setVisible(z4, false);
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.setVisible(z4, false);
        }
        Drawable drawable3 = this.f493g;
        if (drawable3 != null) {
            drawable3.setVisible(z4, false);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback) {
        return null;
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        Drawable drawable2 = this.f492e;
        boolean z4 = this.f494h;
        if (drawable == drawable2 && !z4) {
            return true;
        }
        if (drawable == this.f && this.f495i) {
            return true;
        }
        return (drawable == this.f493g && z4) || super.verifyDrawable(drawable);
    }

    public ActionBarContainer(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b(this);
        WeakHashMap weakHashMap = n0.a1.f9068a;
        n0.i0.q(this, bVar);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f8347a);
        boolean z4 = false;
        this.f492e = typedArrayObtainStyledAttributes.getDrawable(0);
        this.f = typedArrayObtainStyledAttributes.getDrawable(2);
        this.f496j = typedArrayObtainStyledAttributes.getDimensionPixelSize(13, -1);
        if (getId() == R.id.split_action_bar) {
            this.f494h = true;
            this.f493g = typedArrayObtainStyledAttributes.getDrawable(1);
        }
        typedArrayObtainStyledAttributes.recycle();
        if (!this.f494h ? !(this.f492e != null || this.f != null) : this.f493g == null) {
            z4 = true;
        }
        setWillNotDraw(z4);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final ActionMode startActionModeForChild(View view, ActionMode.Callback callback, int i3) {
        if (i3 != 0) {
            return super.startActionModeForChild(view, callback, i3);
        }
        return null;
    }
}
