package androidx.appcompat.widget;

import android.R;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.InputFilter;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TransformationMethod;
import android.util.AttributeSet;
import android.view.ActionMode;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.yscoco.lib.util.LicenseUtil;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class SwitchCompat extends CompoundButton {
    public static final k3 R = new k3(Float.class, "thumbPos", 0);
    public static final int[] S = {R.attr.state_checked};
    public int A;
    public int B;
    public int C;
    public int D;
    public int E;
    public int F;
    public int G;
    public boolean H;
    public final TextPaint I;
    public final ColorStateList J;
    public StaticLayout K;
    public StaticLayout L;
    public final h.a M;
    public ObjectAnimator N;
    public c0 O;
    public m3 P;
    public final Rect Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Drawable f669a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ColorStateList f670b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public PorterDuff.Mode f671c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f672d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f673e;
    public Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f674g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f675h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f676i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f677j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f678k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f679l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f680n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public CharSequence f681o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f682p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public CharSequence f683q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f684r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f685s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f686t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final int f687u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public float f688v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f689w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final VelocityTracker f690x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final int f691y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public float f692z;

    public SwitchCompat(Context context) {
        this(context, null);
    }

    private c0 getEmojiTextViewHelper() {
        if (this.O == null) {
            this.O = new c0(this);
        }
        return this.O;
    }

    private boolean getTargetCheckedState() {
        return this.f692z > 0.5f;
    }

    private int getThumbOffset() {
        return (int) (((g4.a(this) ? 1.0f - this.f692z : this.f692z) * getThumbScrollRange()) + 0.5f);
    }

    private int getThumbScrollRange() {
        Drawable drawable = this.f;
        if (drawable == null) {
            return 0;
        }
        Rect rect = this.Q;
        drawable.getPadding(rect);
        Drawable drawable2 = this.f669a;
        Rect rectB = drawable2 != null ? o1.b(drawable2) : o1.f908c;
        return ((((this.A - this.C) - rect.left) - rect.right) - rectB.left) - rectB.right;
    }

    private void setTextOffInternal(CharSequence charSequence) {
        this.f683q = charSequence;
        TransformationMethod transformationMethodY = ((u3.f) getEmojiTextViewHelper().f737b.f10817a).Y(this.M);
        if (transformationMethodY != null) {
            charSequence = transformationMethodY.getTransformation(charSequence, this);
        }
        this.f684r = charSequence;
        this.L = null;
        if (this.f685s) {
            d();
        }
    }

    private void setTextOnInternal(CharSequence charSequence) {
        this.f681o = charSequence;
        TransformationMethod transformationMethodY = ((u3.f) getEmojiTextViewHelper().f737b.f10817a).Y(this.M);
        if (transformationMethodY != null) {
            charSequence = transformationMethodY.getTransformation(charSequence, this);
        }
        this.f682p = charSequence;
        this.K = null;
        if (this.f685s) {
            d();
        }
    }

    public final void a() {
        Drawable drawable = this.f669a;
        if (drawable != null) {
            if (this.f672d || this.f673e) {
                Drawable drawableMutate = drawable.mutate();
                this.f669a = drawableMutate;
                if (this.f672d) {
                    f0.b.h(drawableMutate, this.f670b);
                }
                if (this.f673e) {
                    f0.b.i(this.f669a, this.f671c);
                }
                if (this.f669a.isStateful()) {
                    this.f669a.setState(getDrawableState());
                }
            }
        }
    }

    public final void b() {
        Drawable drawable = this.f;
        if (drawable != null) {
            if (this.f676i || this.f677j) {
                Drawable drawableMutate = drawable.mutate();
                this.f = drawableMutate;
                if (this.f676i) {
                    f0.b.h(drawableMutate, this.f674g);
                }
                if (this.f677j) {
                    f0.b.i(this.f, this.f675h);
                }
                if (this.f.isStateful()) {
                    this.f.setState(getDrawableState());
                }
            }
        }
    }

    public final void c() {
        setTextOnInternal(this.f681o);
        setTextOffInternal(this.f683q);
        requestLayout();
    }

    public final void d() {
        if (this.P == null && ((u3.f) this.O.f737b.f10817a).F() && androidx.emoji2.text.k.f1589j != null) {
            androidx.emoji2.text.k kVarA = androidx.emoji2.text.k.a();
            int iB = kVarA.b();
            if (iB == 3 || iB == 0) {
                m3 m3Var = new m3(this);
                this.P = m3Var;
                kVarA.f(m3Var);
            }
        }
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        int i3;
        int i6;
        int i7 = this.D;
        int i8 = this.E;
        int i9 = this.F;
        int i10 = this.G;
        int thumbOffset = getThumbOffset() + i7;
        Drawable drawable = this.f669a;
        Rect rectB = drawable != null ? o1.b(drawable) : o1.f908c;
        Drawable drawable2 = this.f;
        Rect rect = this.Q;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            int i11 = rect.left;
            thumbOffset += i11;
            if (rectB != null) {
                int i12 = rectB.left;
                if (i12 > i11) {
                    i7 += i12 - i11;
                }
                int i13 = rectB.top;
                int i14 = rect.top;
                i3 = i13 > i14 ? (i13 - i14) + i8 : i8;
                int i15 = rectB.right;
                int i16 = rect.right;
                if (i15 > i16) {
                    i9 -= i15 - i16;
                }
                int i17 = rectB.bottom;
                int i18 = rect.bottom;
                if (i17 > i18) {
                    i6 = i10 - (i17 - i18);
                }
                this.f.setBounds(i7, i3, i9, i6);
            } else {
                i3 = i8;
            }
            i6 = i10;
            this.f.setBounds(i7, i3, i9, i6);
        }
        Drawable drawable3 = this.f669a;
        if (drawable3 != null) {
            drawable3.getPadding(rect);
            int i19 = thumbOffset - rect.left;
            int i20 = thumbOffset + this.C + rect.right;
            this.f669a.setBounds(i19, i8, i20, i10);
            Drawable background = getBackground();
            if (background != null) {
                f0.b.f(background, i19, i8, i20, i10);
            }
        }
        super.draw(canvas);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableHotspotChanged(float f, float f3) {
        super.drawableHotspotChanged(f, f3);
        Drawable drawable = this.f669a;
        if (drawable != null) {
            f0.b.e(drawable, f, f3);
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            f0.b.e(drawable2, f, f3);
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        Drawable drawable = this.f669a;
        boolean state = (drawable == null || !drawable.isStateful()) ? false : drawable.setState(drawableState);
        Drawable drawable2 = this.f;
        if (drawable2 != null && drawable2.isStateful()) {
            state |= drawable2.setState(drawableState);
        }
        if (state) {
            invalidate();
        }
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingLeft() {
        if (!g4.a(this)) {
            return super.getCompoundPaddingLeft();
        }
        int compoundPaddingLeft = super.getCompoundPaddingLeft() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingLeft + this.m : compoundPaddingLeft;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView
    public int getCompoundPaddingRight() {
        if (g4.a(this)) {
            return super.getCompoundPaddingRight();
        }
        int compoundPaddingRight = super.getCompoundPaddingRight() + this.A;
        return !TextUtils.isEmpty(getText()) ? compoundPaddingRight + this.m : compoundPaddingRight;
    }

    @Override // android.widget.TextView
    public ActionMode.Callback getCustomSelectionActionModeCallback() {
        return u3.f.W(super.getCustomSelectionActionModeCallback());
    }

    public boolean getShowText() {
        return this.f685s;
    }

    public boolean getSplitTrack() {
        return this.f680n;
    }

    public int getSwitchMinWidth() {
        return this.f679l;
    }

    public int getSwitchPadding() {
        return this.m;
    }

    public CharSequence getTextOff() {
        return this.f683q;
    }

    public CharSequence getTextOn() {
        return this.f681o;
    }

    public Drawable getThumbDrawable() {
        return this.f669a;
    }

    public final float getThumbPosition() {
        return this.f692z;
    }

    public int getThumbTextPadding() {
        return this.f678k;
    }

    public ColorStateList getThumbTintList() {
        return this.f670b;
    }

    public PorterDuff.Mode getThumbTintMode() {
        return this.f671c;
    }

    public Drawable getTrackDrawable() {
        return this.f;
    }

    public ColorStateList getTrackTintList() {
        return this.f674g;
    }

    public PorterDuff.Mode getTrackTintMode() {
        return this.f675h;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.f669a;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator == null || !objectAnimator.isStarted()) {
            return;
        }
        this.N.end();
        this.N = null;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, S);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width;
        super.onDraw(canvas);
        Drawable drawable = this.f;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
        } else {
            rect.setEmpty();
        }
        int i3 = this.E;
        int i6 = this.G;
        int i7 = i3 + rect.top;
        int i8 = i6 - rect.bottom;
        Drawable drawable2 = this.f669a;
        if (drawable != null) {
            if (!this.f680n || drawable2 == null) {
                drawable.draw(canvas);
            } else {
                Rect rectB = o1.b(drawable2);
                drawable2.copyBounds(rect);
                rect.left += rectB.left;
                rect.right -= rectB.right;
                int iSave = canvas.save();
                canvas.clipRect(rect, Region.Op.DIFFERENCE);
                drawable.draw(canvas);
                canvas.restoreToCount(iSave);
            }
        }
        int iSave2 = canvas.save();
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
        StaticLayout staticLayout = getTargetCheckedState() ? this.K : this.L;
        if (staticLayout != null) {
            int[] drawableState = getDrawableState();
            TextPaint textPaint = this.I;
            ColorStateList colorStateList = this.J;
            if (colorStateList != null) {
                textPaint.setColor(colorStateList.getColorForState(drawableState, 0));
            }
            textPaint.drawableState = drawableState;
            if (drawable2 != null) {
                Rect bounds = drawable2.getBounds();
                width = bounds.left + bounds.right;
            } else {
                width = getWidth();
            }
            canvas.translate((width / 2) - (staticLayout.getWidth() / 2), ((i7 + i8) / 2) - (staticLayout.getHeight() / 2));
            staticLayout.draw(canvas);
        }
        canvas.restoreToCount(iSave2);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName("android.widget.Switch");
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        if (Build.VERSION.SDK_INT < 30) {
            CharSequence charSequence = isChecked() ? this.f681o : this.f683q;
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            CharSequence text = accessibilityNodeInfo.getText();
            if (TextUtils.isEmpty(text)) {
                accessibilityNodeInfo.setText(charSequence);
                return;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(text);
            sb.append(' ');
            sb.append(charSequence);
            accessibilityNodeInfo.setText(sb);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int iMax;
        int width;
        int paddingLeft;
        int height;
        int paddingTop;
        super.onLayout(z4, i3, i6, i7, i8);
        int iMax2 = 0;
        if (this.f669a != null) {
            Drawable drawable = this.f;
            Rect rect = this.Q;
            if (drawable != null) {
                drawable.getPadding(rect);
            } else {
                rect.setEmpty();
            }
            Rect rectB = o1.b(this.f669a);
            iMax = Math.max(0, rectB.left - rect.left);
            iMax2 = Math.max(0, rectB.right - rect.right);
        } else {
            iMax = 0;
        }
        if (g4.a(this)) {
            paddingLeft = getPaddingLeft() + iMax;
            width = ((this.A + paddingLeft) - iMax) - iMax2;
        } else {
            width = (getWidth() - getPaddingRight()) - iMax2;
            paddingLeft = (width - this.A) + iMax + iMax2;
        }
        int gravity = getGravity() & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (gravity == 16) {
            int height2 = ((getHeight() + getPaddingTop()) - getPaddingBottom()) / 2;
            int i9 = this.B;
            int i10 = height2 - (i9 / 2);
            height = i9 + i10;
            paddingTop = i10;
        } else if (gravity != 80) {
            paddingTop = getPaddingTop();
            height = this.B + paddingTop;
        } else {
            height = getHeight() - getPaddingBottom();
            paddingTop = height - this.B;
        }
        this.D = paddingLeft;
        this.E = paddingTop;
        this.G = height;
        this.F = width;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onMeasure(int i3, int i6) {
        int intrinsicWidth;
        int intrinsicHeight;
        int iMax;
        int intrinsicHeight2 = 0;
        if (this.f685s) {
            StaticLayout staticLayout = this.K;
            TextPaint textPaint = this.I;
            if (staticLayout == null) {
                CharSequence charSequence = this.f682p;
                this.K = new StaticLayout(charSequence, textPaint, charSequence != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
            if (this.L == null) {
                CharSequence charSequence2 = this.f684r;
                this.L = new StaticLayout(charSequence2, textPaint, charSequence2 != null ? (int) Math.ceil(Layout.getDesiredWidth(charSequence2, textPaint)) : 0, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, true);
            }
        }
        Drawable drawable = this.f669a;
        Rect rect = this.Q;
        if (drawable != null) {
            drawable.getPadding(rect);
            intrinsicWidth = (this.f669a.getIntrinsicWidth() - rect.left) - rect.right;
            intrinsicHeight = this.f669a.getIntrinsicHeight();
        } else {
            intrinsicWidth = 0;
            intrinsicHeight = 0;
        }
        if (this.f685s) {
            iMax = (this.f678k * 2) + Math.max(this.K.getWidth(), this.L.getWidth());
        } else {
            iMax = 0;
        }
        this.C = Math.max(iMax, intrinsicWidth);
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.getPadding(rect);
            intrinsicHeight2 = this.f.getIntrinsicHeight();
        } else {
            rect.setEmpty();
        }
        int iMax2 = rect.left;
        int iMax3 = rect.right;
        Drawable drawable3 = this.f669a;
        if (drawable3 != null) {
            Rect rectB = o1.b(drawable3);
            iMax2 = Math.max(iMax2, rectB.left);
            iMax3 = Math.max(iMax3, rectB.right);
        }
        int iMax4 = this.H ? Math.max(this.f679l, (this.C * 2) + iMax2 + iMax3) : this.f679l;
        int iMax5 = Math.max(intrinsicHeight2, intrinsicHeight);
        this.A = iMax4;
        this.B = iMax5;
        super.onMeasure(i3, i6);
        if (getMeasuredHeight() < iMax5) {
            setMeasuredDimension(getMeasuredWidthAndState(), iMax5);
        }
    }

    @Override // android.view.View
    public final void onPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onPopulateAccessibilityEvent(accessibilityEvent);
        CharSequence charSequence = isChecked() ? this.f681o : this.f683q;
        if (charSequence != null) {
            accessibilityEvent.getText().add(charSequence);
        }
    }

    /* JADX WARN: Code duplicated, block: B:40:0x008c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0091  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:62:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ee  */
    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        boolean zIsChecked;
        boolean targetCheckedState;
        float xVelocity;
        float f;
        VelocityTracker velocityTracker = this.f690x;
        velocityTracker.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int i3 = this.f687u;
        if (actionMasked != 0) {
            float f3 = 0.0f;
            if (actionMasked == 1) {
                if (this.f686t == 2) {
                    this.f686t = 0;
                    if (motionEvent.getAction() == 1 || !isEnabled()) {
                        z4 = false;
                    } else {
                        z4 = true;
                    }
                    zIsChecked = isChecked();
                    if (z4) {
                        velocityTracker.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f691y) {
                            targetCheckedState = g4.a(this) ? xVelocity > 0.0f : xVelocity < 0.0f;
                        } else {
                            targetCheckedState = getTargetCheckedState();
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
                    motionEventObtain.setAction(3);
                    super.onTouchEvent(motionEventObtain);
                    motionEventObtain.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f686t = 0;
                velocityTracker.clear();
            } else if (actionMasked == 2) {
                int i6 = this.f686t;
                if (i6 == 1) {
                    float x6 = motionEvent.getX();
                    float y6 = motionEvent.getY();
                    float f7 = i3;
                    if (Math.abs(x6 - this.f688v) > f7 || Math.abs(y6 - this.f689w) > f7) {
                        this.f686t = 2;
                        getParent().requestDisallowInterceptTouchEvent(true);
                        this.f688v = x6;
                        this.f689w = y6;
                        return true;
                    }
                } else if (i6 == 2) {
                    float x7 = motionEvent.getX();
                    int thumbScrollRange = getThumbScrollRange();
                    float f8 = x7 - this.f688v;
                    if (thumbScrollRange != 0) {
                        f = f8 / thumbScrollRange;
                    } else {
                        f = f8 > 0.0f ? 1.0f : -1.0f;
                    }
                    if (g4.a(this)) {
                        f = -f;
                    }
                    float f9 = this.f692z;
                    float f10 = f + f9;
                    if (f10 >= 0.0f) {
                        f3 = f10 > 1.0f ? 1.0f : f10;
                    }
                    if (f3 != f9) {
                        this.f688v = x7;
                        setThumbPosition(f3);
                    }
                    return true;
                }
            } else if (actionMasked == 3) {
                if (this.f686t == 2) {
                    this.f686t = 0;
                    if (motionEvent.getAction() == 1) {
                        z4 = false;
                    } else {
                        z4 = false;
                    }
                    zIsChecked = isChecked();
                    if (z4) {
                        velocityTracker.computeCurrentVelocity(LicenseUtil.VALIDATE_LINE);
                        xVelocity = velocityTracker.getXVelocity();
                        if (Math.abs(xVelocity) <= this.f691y) {
                            targetCheckedState = getTargetCheckedState();
                        } else if (g4.a(this)) {
                        }
                    } else {
                        targetCheckedState = zIsChecked;
                    }
                    if (targetCheckedState != zIsChecked) {
                        playSoundEffect(0);
                    }
                    setChecked(targetCheckedState);
                    MotionEvent motionEventObtain2 = MotionEvent.obtain(motionEvent);
                    motionEventObtain2.setAction(3);
                    super.onTouchEvent(motionEventObtain2);
                    motionEventObtain2.recycle();
                    super.onTouchEvent(motionEvent);
                    return true;
                }
                this.f686t = 0;
                velocityTracker.clear();
            }
        } else {
            float x8 = motionEvent.getX();
            float y7 = motionEvent.getY();
            if (isEnabled() && this.f669a != null) {
                int thumbOffset = getThumbOffset();
                Drawable drawable = this.f669a;
                Rect rect = this.Q;
                drawable.getPadding(rect);
                int i7 = this.E - i3;
                int i8 = (this.D + thumbOffset) - i3;
                int i9 = this.C + i8 + rect.left + rect.right + i3;
                int i10 = this.G + i3;
                if (x8 > i8 && x8 < i9 && y7 > i7 && y7 < i10) {
                    this.f686t = 1;
                    this.f688v = x8;
                    this.f689w = y7;
                }
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.widget.TextView
    public void setAllCaps(boolean z4) {
        super.setAllCaps(z4);
        getEmojiTextViewHelper().c(z4);
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        super.setChecked(z4);
        boolean zIsChecked = isChecked();
        if (zIsChecked) {
            if (Build.VERSION.SDK_INT >= 30) {
                Object string = this.f681o;
                if (string == null) {
                    string = getResources().getString(com.yscoco.kanha.R.string.abc_capital_on);
                }
                Object obj = string;
                WeakHashMap weakHashMap = n0.a1.f9068a;
                new n0.e0(com.yscoco.kanha.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, obj);
            }
        } else if (Build.VERSION.SDK_INT >= 30) {
            Object string2 = this.f683q;
            if (string2 == null) {
                string2 = getResources().getString(com.yscoco.kanha.R.string.abc_capital_off);
            }
            Object obj2 = string2;
            WeakHashMap weakHashMap2 = n0.a1.f9068a;
            new n0.e0(com.yscoco.kanha.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, obj2);
        }
        if (getWindowToken() != null) {
            WeakHashMap weakHashMap3 = n0.a1.f9068a;
            if (n0.l0.c(this)) {
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, R, zIsChecked ? 1.0f : 0.0f);
                this.N = objectAnimatorOfFloat;
                objectAnimatorOfFloat.setDuration(250L);
                l3.a(this.N, true);
                this.N.start();
                return;
            }
        }
        ObjectAnimator objectAnimator = this.N;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        setThumbPosition(zIsChecked ? 1.0f : 0.0f);
    }

    @Override // android.widget.TextView
    public void setCustomSelectionActionModeCallback(ActionMode.Callback callback) {
        super.setCustomSelectionActionModeCallback(u3.f.X(callback, this));
    }

    public void setEmojiCompatEnabled(boolean z4) {
        getEmojiTextViewHelper().d(z4);
        setTextOnInternal(this.f681o);
        setTextOffInternal(this.f683q);
        requestLayout();
    }

    public final void setEnforceSwitchWidth(boolean z4) {
        this.H = z4;
        invalidate();
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        super.setFilters(getEmojiTextViewHelper().a(inputFilterArr));
    }

    public void setShowText(boolean z4) {
        if (this.f685s != z4) {
            this.f685s = z4;
            requestLayout();
            if (z4) {
                d();
            }
        }
    }

    public void setSplitTrack(boolean z4) {
        this.f680n = z4;
        invalidate();
    }

    public void setSwitchMinWidth(int i3) {
        this.f679l = i3;
        requestLayout();
    }

    public void setSwitchPadding(int i3) {
        this.m = i3;
        requestLayout();
    }

    public void setSwitchTypeface(Typeface typeface) {
        TextPaint textPaint = this.I;
        if ((textPaint.getTypeface() == null || textPaint.getTypeface().equals(typeface)) && (textPaint.getTypeface() != null || typeface == null)) {
            return;
        }
        textPaint.setTypeface(typeface);
        requestLayout();
        invalidate();
    }

    public void setTextOff(CharSequence charSequence) {
        setTextOffInternal(charSequence);
        requestLayout();
        if (isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f683q;
        if (string == null) {
            string = getResources().getString(com.yscoco.kanha.R.string.abc_capital_off);
        }
        WeakHashMap weakHashMap = n0.a1.f9068a;
        new n0.e0(com.yscoco.kanha.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, string);
    }

    public void setTextOn(CharSequence charSequence) {
        setTextOnInternal(charSequence);
        requestLayout();
        if (!isChecked() || Build.VERSION.SDK_INT < 30) {
            return;
        }
        Object string = this.f681o;
        if (string == null) {
            string = getResources().getString(com.yscoco.kanha.R.string.abc_capital_on);
        }
        WeakHashMap weakHashMap = n0.a1.f9068a;
        new n0.e0(com.yscoco.kanha.R.id.tag_state_description, CharSequence.class, 64, 30, 2).d(this, string);
    }

    public void setThumbDrawable(Drawable drawable) {
        Drawable drawable2 = this.f669a;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f669a = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setThumbPosition(float f) {
        this.f692z = f;
        invalidate();
    }

    public void setThumbResource(int i3) {
        setThumbDrawable(u3.f.t(getContext(), i3));
    }

    public void setThumbTextPadding(int i3) {
        this.f678k = i3;
        requestLayout();
    }

    public void setThumbTintList(ColorStateList colorStateList) {
        this.f670b = colorStateList;
        this.f672d = true;
        a();
    }

    public void setThumbTintMode(PorterDuff.Mode mode) {
        this.f671c = mode;
        this.f673e = true;
        a();
    }

    public void setTrackDrawable(Drawable drawable) {
        Drawable drawable2 = this.f;
        if (drawable2 != null) {
            drawable2.setCallback(null);
        }
        this.f = drawable;
        if (drawable != null) {
            drawable.setCallback(this);
        }
        requestLayout();
    }

    public void setTrackResource(int i3) {
        setTrackDrawable(u3.f.t(getContext(), i3));
    }

    public void setTrackTintList(ColorStateList colorStateList) {
        this.f674g = colorStateList;
        this.f676i = true;
        b();
    }

    public void setTrackTintMode(PorterDuff.Mode mode) {
        this.f675h = mode;
        this.f677j = true;
        b();
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public final void toggle() {
        setChecked(!isChecked());
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return super.verifyDrawable(drawable) || drawable == this.f669a || drawable == this.f;
    }

    public SwitchCompat(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.switchStyle);
    }

    public SwitchCompat(Context context, AttributeSet attributeSet, int i3) {
        Typeface typeface;
        Typeface typefaceCreate;
        int resourceId;
        super(context, attributeSet, i3);
        this.f670b = null;
        this.f671c = null;
        this.f672d = false;
        this.f673e = false;
        this.f674g = null;
        this.f675h = null;
        this.f676i = false;
        this.f677j = false;
        this.f690x = VelocityTracker.obtain();
        this.H = true;
        this.Q = new Rect();
        n3.a(this, getContext());
        TextPaint textPaint = new TextPaint(1);
        this.I = textPaint;
        textPaint.density = getResources().getDisplayMetrics().density;
        int[] iArr = e.a.f8369y;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context, attributeSet, iArr, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        n0.a1.o(this, context, iArr, attributeSet, typedArray, i3);
        Drawable drawableY = u0VarJ.y(2);
        this.f669a = drawableY;
        if (drawableY != null) {
            drawableY.setCallback(this);
        }
        Drawable drawableY2 = u0VarJ.y(11);
        this.f = drawableY2;
        if (drawableY2 != null) {
            drawableY2.setCallback(this);
        }
        setTextOnInternal(typedArray.getText(0));
        setTextOffInternal(typedArray.getText(1));
        this.f685s = typedArray.getBoolean(3, true);
        this.f678k = typedArray.getDimensionPixelSize(8, 0);
        this.f679l = typedArray.getDimensionPixelSize(5, 0);
        this.m = typedArray.getDimensionPixelSize(6, 0);
        this.f680n = typedArray.getBoolean(4, false);
        ColorStateList colorStateListX = u0VarJ.x(9);
        if (colorStateListX != null) {
            this.f670b = colorStateListX;
            this.f672d = true;
        }
        PorterDuff.Mode modeC = o1.c(typedArray.getInt(10, -1), null);
        if (this.f671c != modeC) {
            this.f671c = modeC;
            this.f673e = true;
        }
        if (this.f672d || this.f673e) {
            a();
        }
        ColorStateList colorStateListX2 = u0VarJ.x(12);
        if (colorStateListX2 != null) {
            this.f674g = colorStateListX2;
            this.f676i = true;
        }
        PorterDuff.Mode modeC2 = o1.c(typedArray.getInt(13, -1), null);
        if (this.f675h != modeC2) {
            this.f675h = modeC2;
            this.f677j = true;
        }
        if (this.f676i || this.f677j) {
            b();
        }
        int resourceId2 = typedArray.getResourceId(7, 0);
        if (resourceId2 != 0) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(resourceId2, e.a.f8370z);
            ColorStateList colorStateList = (!typedArrayObtainStyledAttributes.hasValue(3) || (resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0)) == 0 || (colorStateList = c0.e.c(context, resourceId)) == null) ? typedArrayObtainStyledAttributes.getColorStateList(3) : colorStateList;
            if (colorStateList != null) {
                this.J = colorStateList;
            } else {
                this.J = getTextColors();
            }
            int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
            if (dimensionPixelSize != 0) {
                float f = dimensionPixelSize;
                if (f != textPaint.getTextSize()) {
                    textPaint.setTextSize(f);
                    requestLayout();
                }
            }
            int i6 = typedArrayObtainStyledAttributes.getInt(1, -1);
            int i7 = typedArrayObtainStyledAttributes.getInt(2, -1);
            if (i6 == 1) {
                typeface = Typeface.SANS_SERIF;
            } else if (i6 != 2) {
                typeface = i6 != 3 ? null : Typeface.MONOSPACE;
            } else {
                typeface = Typeface.SERIF;
            }
            if (i7 > 0) {
                if (typeface == null) {
                    typefaceCreate = Typeface.defaultFromStyle(i7);
                } else {
                    typefaceCreate = Typeface.create(typeface, i7);
                }
                setSwitchTypeface(typefaceCreate);
                int i8 = (~(typefaceCreate != null ? typefaceCreate.getStyle() : 0)) & i7;
                textPaint.setFakeBoldText((i8 & 1) != 0);
                textPaint.setTextSkewX((2 & i8) != 0 ? -0.25f : 0.0f);
            } else {
                textPaint.setFakeBoldText(false);
                textPaint.setTextSkewX(0.0f);
                setSwitchTypeface(typeface);
            }
            if (typedArrayObtainStyledAttributes.getBoolean(14, false)) {
                Context context2 = getContext();
                h.a aVar = new h.a();
                aVar.f8532a = context2.getResources().getConfiguration().locale;
                this.M = aVar;
            } else {
                this.M = null;
            }
            setTextOnInternal(this.f681o);
            setTextOffInternal(this.f683q);
            typedArrayObtainStyledAttributes.recycle();
        }
        new z0(this).f(attributeSet, i3);
        u0VarJ.L();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f687u = viewConfiguration.getScaledTouchSlop();
        this.f691y = viewConfiguration.getScaledMinimumFlingVelocity();
        getEmojiTextViewHelper().b(attributeSet, i3);
        refreshDrawableState();
        setChecked(isChecked());
    }
}
