package androidx.viewpager.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.TextView;
import c0.d;
import q1.b;

/* JADX INFO: loaded from: classes.dex */
public class PagerTabStrip extends PagerTitleStrip {
    public final int A;
    public boolean B;
    public float C;
    public float D;
    public final int E;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f2463p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final int f2464q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f2465r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final int f2466s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final int f2467t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f2468u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Paint f2469v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final Rect f2470w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public int f2471x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f2472y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f2473z;

    public PagerTabStrip(Context context) {
        this(context, null);
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public final void c(float f, int i3, boolean z4) {
        int height = getHeight();
        TextView textView = this.f2478c;
        int left = textView.getLeft();
        int i6 = this.f2468u;
        int right = textView.getRight() + i6;
        int i7 = height - this.f2464q;
        Rect rect = this.f2470w;
        rect.set(left - i6, i7, right, height);
        super.c(f, i3, z4);
        this.f2471x = (int) (Math.abs(f - 0.5f) * 2.0f * 255.0f);
        rect.union(textView.getLeft() - i6, i7, textView.getRight() + i6, height);
        invalidate(rect);
    }

    public boolean getDrawFullUnderline() {
        return this.f2472y;
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public int getMinHeight() {
        return Math.max(super.getMinHeight(), this.f2467t);
    }

    public int getTabIndicatorColor() {
        return this.f2463p;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int height = getHeight();
        TextView textView = this.f2478c;
        int left = textView.getLeft();
        int i3 = this.f2468u;
        int i6 = left - i3;
        int right = textView.getRight() + i3;
        int i7 = height - this.f2464q;
        int i8 = (this.f2471x << 24) | (this.f2463p & 16777215);
        Paint paint = this.f2469v;
        paint.setColor(i8);
        float f = height;
        canvas.drawRect(i6, i7, right, f, paint);
        if (this.f2472y) {
            paint.setColor((this.f2463p & 16777215) | (-16777216));
            canvas.drawRect(getPaddingLeft(), height - this.A, getWidth() - getPaddingRight(), f, paint);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0 && this.B) {
            return false;
        }
        float x6 = motionEvent.getX();
        float y6 = motionEvent.getY();
        if (action == 0) {
            this.C = x6;
            this.D = y6;
            this.B = false;
            return true;
        }
        if (action == 1) {
            TextView textView = this.f2478c;
            int left = textView.getLeft();
            int i3 = this.f2468u;
            if (x6 < left - i3) {
                ViewPager viewPager = this.f2476a;
                viewPager.setCurrentItem(viewPager.getCurrentItem() - 1);
                return true;
            }
            if (x6 > textView.getRight() + i3) {
                ViewPager viewPager2 = this.f2476a;
                viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
            }
        } else if (action == 2) {
            float fAbs = Math.abs(x6 - this.C);
            float f = this.E;
            if (fAbs > f || Math.abs(y6 - this.D) > f) {
                this.B = true;
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        super.setBackgroundColor(i3);
        if (this.f2473z) {
            return;
        }
        this.f2472y = (i3 & (-16777216)) == 0;
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        if (this.f2473z) {
            return;
        }
        this.f2472y = drawable == null;
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        if (this.f2473z) {
            return;
        }
        this.f2472y = i3 == 0;
    }

    public void setDrawFullUnderline(boolean z4) {
        this.f2472y = z4;
        this.f2473z = true;
        invalidate();
    }

    @Override // android.view.View
    public final void setPadding(int i3, int i6, int i7, int i8) {
        int i9 = this.f2465r;
        if (i8 < i9) {
            i8 = i9;
        }
        super.setPadding(i3, i6, i7, i8);
    }

    public void setTabIndicatorColor(int i3) {
        this.f2463p = i3;
        this.f2469v.setColor(i3);
        invalidate();
    }

    public void setTabIndicatorColorResource(int i3) {
        setTabIndicatorColor(d.a(getContext(), i3));
    }

    @Override // androidx.viewpager.widget.PagerTitleStrip
    public void setTextSpacing(int i3) {
        int i6 = this.f2466s;
        if (i3 < i6) {
            i3 = i6;
        }
        super.setTextSpacing(i3);
    }

    public PagerTabStrip(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint();
        this.f2469v = paint;
        this.f2470w = new Rect();
        this.f2471x = 255;
        this.f2472y = false;
        this.f2473z = false;
        int i3 = this.m;
        this.f2463p = i3;
        paint.setColor(i3);
        float f = context.getResources().getDisplayMetrics().density;
        this.f2464q = (int) ((3.0f * f) + 0.5f);
        this.f2465r = (int) ((6.0f * f) + 0.5f);
        this.f2466s = (int) (64.0f * f);
        this.f2468u = (int) ((16.0f * f) + 0.5f);
        this.A = (int) ((1.0f * f) + 0.5f);
        this.f2467t = (int) ((f * 32.0f) + 0.5f);
        this.E = ViewConfiguration.get(context).getScaledTouchSlop();
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), getPaddingBottom());
        setTextSpacing(getTextSpacing());
        setWillNotDraw(false);
        this.f2477b.setFocusable(true);
        this.f2477b.setOnClickListener(new b(this, 0));
        this.f2479d.setFocusable(true);
        this.f2479d.setOnClickListener(new b(this, 1));
        if (getBackground() == null) {
            this.f2472y = true;
        }
    }
}
