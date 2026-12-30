package androidx.appcompat.view.menu;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.n;
import e.a;
import j.b;
import j.j;
import j.k;
import j.m;
import j.y;

/* JADX INFO: loaded from: classes.dex */
public class ActionMenuItemView extends AppCompatTextView implements y, View.OnClickListener, n {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f461h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CharSequence f462i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Drawable f463j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public j f464k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public androidx.appcompat.widget.j f465l;
    public b m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f466n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f467o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f468p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f469q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final int f470r;

    public ActionMenuItemView(Context context) {
        this(context, null);
    }

    @Override // androidx.appcompat.widget.n
    public final boolean a() {
        return !TextUtils.isEmpty(getText());
    }

    @Override // j.y
    public final void b(m mVar) {
        this.f461h = mVar;
        setIcon(mVar.getIcon());
        setTitle(mVar.getTitleCondensed());
        setId(mVar.f8786a);
        setVisibility(mVar.isVisible() ? 0 : 8);
        setEnabled(mVar.isEnabled());
        if (mVar.hasSubMenu() && this.f465l == null) {
            this.f465l = new androidx.appcompat.widget.j(this);
        }
    }

    @Override // androidx.appcompat.widget.n
    public final boolean c() {
        return !TextUtils.isEmpty(getText()) && this.f461h.getIcon() == null;
    }

    public final boolean f() {
        Configuration configuration = getContext().getResources().getConfiguration();
        int i3 = configuration.screenWidthDp;
        int i6 = configuration.screenHeightDp;
        if (i3 < 480) {
            return (i3 >= 640 && i6 >= 480) || configuration.orientation == 2;
        }
        return true;
    }

    public final void g() {
        boolean z4 = true;
        boolean z6 = !TextUtils.isEmpty(this.f462i);
        if (this.f463j != null && ((this.f461h.f8808y & 4) != 4 || (!this.f466n && !this.f467o))) {
            z4 = false;
        }
        boolean z7 = z6 & z4;
        setText(z7 ? this.f462i : null);
        CharSequence charSequence = this.f461h.f8800q;
        if (TextUtils.isEmpty(charSequence)) {
            setContentDescription(z7 ? null : this.f461h.f8790e);
        } else {
            setContentDescription(charSequence);
        }
        CharSequence charSequence2 = this.f461h.f8801r;
        if (TextUtils.isEmpty(charSequence2)) {
            no.nordicsemi.android.support.v18.scanner.b.m0(this, z7 ? null : this.f461h.f8790e);
        } else {
            no.nordicsemi.android.support.v18.scanner.b.m0(this, charSequence2);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        return Button.class.getName();
    }

    @Override // j.y
    public m getItemData() {
        return this.f461h;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        j jVar = this.f464k;
        if (jVar != null) {
            jVar.c(this.f461h);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.f466n = f();
        g();
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i6) {
        int i7;
        boolean zIsEmpty = TextUtils.isEmpty(getText());
        if (!zIsEmpty && (i7 = this.f469q) >= 0) {
            super.setPadding(i7, getPaddingTop(), getPaddingRight(), getPaddingBottom());
        }
        super.onMeasure(i3, i6);
        int mode = View.MeasureSpec.getMode(i3);
        int size = View.MeasureSpec.getSize(i3);
        int measuredWidth = getMeasuredWidth();
        int i8 = this.f468p;
        int iMin = mode == Integer.MIN_VALUE ? Math.min(size, i8) : i8;
        if (mode != 1073741824 && i8 > 0 && measuredWidth < iMin) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(iMin, 1073741824), i6);
        }
        if (!zIsEmpty || this.f463j == null) {
            return;
        }
        super.setPadding((getMeasuredWidth() - this.f463j.getBounds().width()) / 2, getPaddingTop(), getPaddingRight(), getPaddingBottom());
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        super.onRestoreInstanceState(null);
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        androidx.appcompat.widget.j jVar;
        if (this.f461h.hasSubMenu() && (jVar = this.f465l) != null && jVar.onTouch(this, motionEvent)) {
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setCheckable(boolean z4) {
    }

    public void setChecked(boolean z4) {
    }

    public void setExpandedFormat(boolean z4) {
        if (this.f467o != z4) {
            this.f467o = z4;
            m mVar = this.f461h;
            if (mVar != null) {
                k kVar = mVar.f8797n;
                kVar.f8770k = true;
                kVar.p(true);
            }
        }
    }

    public void setIcon(Drawable drawable) {
        this.f463j = drawable;
        if (drawable != null) {
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            int i3 = this.f470r;
            if (intrinsicWidth > i3) {
                intrinsicHeight = (int) (intrinsicHeight * (i3 / intrinsicWidth));
                intrinsicWidth = i3;
            }
            if (intrinsicHeight > i3) {
                intrinsicWidth = (int) (intrinsicWidth * (i3 / intrinsicHeight));
            } else {
                i3 = intrinsicHeight;
            }
            drawable.setBounds(0, 0, intrinsicWidth, i3);
        }
        setCompoundDrawables(drawable, null, null, null);
        g();
    }

    public void setItemInvoker(j jVar) {
        this.f464k = jVar;
    }

    @Override // android.widget.TextView, android.view.View
    public final void setPadding(int i3, int i6, int i7, int i8) {
        this.f469q = i3;
        super.setPadding(i3, i6, i7, i8);
    }

    public void setPopupCallback(b bVar) {
        this.m = bVar;
    }

    public void setTitle(CharSequence charSequence) {
        this.f462i = charSequence;
        g();
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ActionMenuItemView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        Resources resources = context.getResources();
        this.f466n = f();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f8349c, i3, 0);
        this.f468p = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        this.f470r = (int) ((resources.getDisplayMetrics().density * 32.0f) + 0.5f);
        setOnClickListener(this);
        this.f469q = -1;
        setSaveEnabled(false);
    }
}
