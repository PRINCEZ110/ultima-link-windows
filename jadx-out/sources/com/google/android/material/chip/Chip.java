package com.google.android.material.chip;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.PointerIcon;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.appcompat.app.q0;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.google.android.material.chip.Chip;
import com.google.android.material.internal.d0;
import com.google.android.material.internal.f;
import com.google.android.material.internal.g;
import com.google.android.material.internal.y;
import i4.b;
import i4.c;
import i4.d;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Locale;
import java.util.WeakHashMap;
import l0.h;
import l0.i;
import n0.a1;
import n0.i0;
import n0.j0;
import n0.o0;
import v4.e;
import w4.a;
import y4.a0;
import y4.p;

/* JADX INFO: loaded from: classes.dex */
public class Chip extends AppCompatCheckBox implements c, a0, g {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final Rect f4200x = new Rect();

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int[] f4201y = {R.attr.state_selected};

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final int[] f4202z = {R.attr.state_checkable};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public d f4203e;
    public InsetDrawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public RippleDrawable f4204g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public View.OnClickListener f4205h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public CompoundButton.OnCheckedChangeListener f4206i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public f f4207j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f4208k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f4209l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f4210n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f4211o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f4212p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4213q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f4214r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b f4215s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4216t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Rect f4217u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final RectF f4218v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final y f4219w;

    public Chip(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RectF getCloseIconTouchBounds() {
        RectF rectF = this.f4218v;
        rectF.setEmpty();
        if (d() && this.f4205h != null) {
            d dVar = this.f4203e;
            Rect bounds = dVar.getBounds();
            rectF.setEmpty();
            if (dVar.b0()) {
                float f = dVar.f8654e0 + dVar.f8653d0 + dVar.O + dVar.f8652c0 + dVar.f8651b0;
                if (f0.c.a(dVar) == 0) {
                    float f3 = bounds.right;
                    rectF.right = f3;
                    rectF.left = f3 - f;
                } else {
                    float f7 = bounds.left;
                    rectF.left = f7;
                    rectF.right = f7 + f;
                }
                rectF.top = bounds.top;
                rectF.bottom = bounds.bottom;
            }
        }
        return rectF;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Rect getCloseIconTouchBoundsInt() {
        RectF closeIconTouchBounds = getCloseIconTouchBounds();
        int i3 = (int) closeIconTouchBounds.left;
        int i6 = (int) closeIconTouchBounds.top;
        int i7 = (int) closeIconTouchBounds.right;
        int i8 = (int) closeIconTouchBounds.bottom;
        Rect rect = this.f4217u;
        rect.set(i3, i6, i7, i8);
        return rect;
    }

    private e getTextAppearance() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8660l0.f;
        }
        return null;
    }

    private void setCloseIconHovered(boolean z4) {
        if (this.m != z4) {
            this.m = z4;
            refreshDrawableState();
        }
    }

    private void setCloseIconPressed(boolean z4) {
        if (this.f4209l != z4) {
            this.f4209l = z4;
            refreshDrawableState();
        }
    }

    public final void c(int i3) {
        this.f4213q = i3;
        if (!this.f4211o) {
            InsetDrawable insetDrawable = this.f;
            if (insetDrawable == null) {
                int[] iArr = a.f10735a;
                f();
                return;
            } else {
                if (insetDrawable != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr2 = a.f10735a;
                    f();
                    return;
                }
                return;
            }
        }
        int iMax = Math.max(0, i3 - ((int) this.f4203e.f8675z));
        int iMax2 = Math.max(0, i3 - this.f4203e.getIntrinsicWidth());
        if (iMax2 <= 0 && iMax <= 0) {
            InsetDrawable insetDrawable2 = this.f;
            if (insetDrawable2 == null) {
                int[] iArr3 = a.f10735a;
                f();
                return;
            } else {
                if (insetDrawable2 != null) {
                    this.f = null;
                    setMinWidth(0);
                    setMinHeight((int) getChipMinHeight());
                    int[] iArr4 = a.f10735a;
                    f();
                    return;
                }
                return;
            }
        }
        int i6 = iMax2 > 0 ? iMax2 / 2 : 0;
        int i7 = iMax > 0 ? iMax / 2 : 0;
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            if (rect.top == i7 && rect.bottom == i7 && rect.left == i6 && rect.right == i6) {
                int[] iArr5 = a.f10735a;
                f();
                return;
            }
        }
        if (getMinHeight() != i3) {
            setMinHeight(i3);
        }
        if (getMinWidth() != i3) {
            setMinWidth(i3);
        }
        this.f = new InsetDrawable((Drawable) this.f4203e, i6, i7, i6, i7);
        int[] iArr6 = a.f10735a;
        f();
    }

    public final boolean d() {
        d dVar = this.f4203e;
        if (dVar == null) {
            return false;
        }
        Drawable drawable = dVar.L;
        return (drawable != null ? m2.a.R(drawable) : null) != null;
    }

    @Override // android.view.View
    public final boolean dispatchHoverEvent(MotionEvent motionEvent) {
        if (this.f4216t) {
            return this.f4215s.m(motionEvent) || super.dispatchHoverEvent(motionEvent);
        }
        return super.dispatchHoverEvent(motionEvent);
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0057  */
    /* JADX WARN: Code duplicated, block: B:37:0x0067  */
    @Override // android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        int i3;
        if (!this.f4216t) {
            return super.dispatchKeyEvent(keyEvent);
        }
        b bVar = this.f4215s;
        bVar.getClass();
        boolean zQ = false;
        int i6 = 0;
        zQ = false;
        zQ = false;
        zQ = false;
        zQ = false;
        zQ = false;
        if (keyEvent.getAction() != 1) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode != 61) {
                int i7 = 66;
                if (keyCode != 66) {
                    switch (keyCode) {
                        case 19:
                        case 20:
                        case 21:
                        case 22:
                            if (keyEvent.hasNoModifiers()) {
                                if (keyCode == 19) {
                                    i7 = 33;
                                } else if (keyCode == 21) {
                                    i7 = 17;
                                } else if (keyCode != 22) {
                                    i7 = 130;
                                }
                                int repeatCount = keyEvent.getRepeatCount() + 1;
                                boolean z4 = false;
                                while (i6 < repeatCount && bVar.q(i7, null)) {
                                    i6++;
                                    z4 = true;
                                }
                                zQ = z4;
                            }
                            break;
                        case 23:
                            if (keyEvent.hasNoModifiers() && keyEvent.getRepeatCount() == 0) {
                                i3 = bVar.f10100l;
                                if (i3 != Integer.MIN_VALUE) {
                                    bVar.s(i3, 16, null);
                                }
                                zQ = true;
                            }
                            break;
                    }
                } else if (keyEvent.hasNoModifiers()) {
                    i3 = bVar.f10100l;
                    if (i3 != Integer.MIN_VALUE) {
                        bVar.s(i3, 16, null);
                    }
                    zQ = true;
                }
            } else if (keyEvent.hasNoModifiers()) {
                zQ = bVar.q(2, null);
            } else if (keyEvent.hasModifiers(1)) {
                zQ = bVar.q(1, null);
            }
        }
        if (!zQ || bVar.f10100l == Integer.MIN_VALUE) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [boolean, int] */
    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final void drawableStateChanged() {
        int i3;
        super.drawableStateChanged();
        d dVar = this.f4203e;
        boolean zE = false;
        if (dVar != null && d.C(dVar.L)) {
            d dVar2 = this.f4203e;
            ?? IsEnabled = isEnabled();
            int i6 = IsEnabled;
            if (this.f4210n) {
                i6 = IsEnabled + 1;
            }
            int i7 = i6;
            if (this.m) {
                i7 = i6 + 1;
            }
            int i8 = i7;
            if (this.f4209l) {
                i8 = i7 + 1;
            }
            int i9 = i8;
            if (isChecked()) {
                i9 = i8 + 1;
            }
            int[] iArr = new int[i9];
            if (isEnabled()) {
                iArr[0] = 16842910;
                i3 = 1;
            } else {
                i3 = 0;
            }
            if (this.f4210n) {
                iArr[i3] = 16842908;
                i3++;
            }
            if (this.m) {
                iArr[i3] = 16843623;
                i3++;
            }
            if (this.f4209l) {
                iArr[i3] = 16842919;
                i3++;
            }
            if (isChecked()) {
                iArr[i3] = 16842913;
            }
            if (!Arrays.equals(dVar2.f8676z0, iArr)) {
                dVar2.f8676z0 = iArr;
                if (dVar2.b0()) {
                    zE = dVar2.E(dVar2.getState(), iArr);
                }
            }
        }
        if (zE) {
            invalidate();
        }
    }

    public final void e() {
        d dVar;
        if (!d() || (dVar = this.f4203e) == null || !dVar.K || this.f4205h == null) {
            a1.p(this, null);
            this.f4216t = false;
        } else {
            a1.p(this, this.f4215s);
            this.f4216t = true;
        }
    }

    public final void f() {
        this.f4204g = new RippleDrawable(a.c(this.f4203e.D), getBackgroundDrawable(), null);
        this.f4203e.getClass();
        RippleDrawable rippleDrawable = this.f4204g;
        WeakHashMap weakHashMap = a1.f9068a;
        i0.q(this, rippleDrawable);
        g();
    }

    public final void g() {
        d dVar;
        if (TextUtils.isEmpty(getText()) || (dVar = this.f4203e) == null) {
            return;
        }
        int iZ = (int) (dVar.z() + dVar.f8654e0 + dVar.f8651b0);
        d dVar2 = this.f4203e;
        int iY = (int) (dVar2.y() + dVar2.X + dVar2.f8650a0);
        if (this.f != null) {
            Rect rect = new Rect();
            this.f.getPadding(rect);
            iY += rect.left;
            iZ += rect.right;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        WeakHashMap weakHashMap = a1.f9068a;
        j0.k(this, iY, paddingTop, iZ, paddingBottom);
    }

    @Override // android.widget.CheckBox, android.widget.CompoundButton, android.widget.Button, android.widget.TextView, android.view.View
    public CharSequence getAccessibilityClassName() {
        if (!TextUtils.isEmpty(this.f4214r)) {
            return this.f4214r;
        }
        d dVar = this.f4203e;
        if (dVar == null || !dVar.Q) {
            return isClickable() ? "android.widget.Button" : "android.view.View";
        }
        ViewParent parent = getParent();
        return ((parent instanceof ChipGroup) && ((ChipGroup) parent).f4222h.f4448d) ? "android.widget.RadioButton" : "android.widget.Button";
    }

    public Drawable getBackgroundDrawable() {
        InsetDrawable insetDrawable = this.f;
        return insetDrawable == null ? this.f4203e : insetDrawable;
    }

    public Drawable getCheckedIcon() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.S;
        }
        return null;
    }

    public ColorStateList getCheckedIconTint() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.T;
        }
        return null;
    }

    public ColorStateList getChipBackgroundColor() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8673y;
        }
        return null;
    }

    public float getChipCornerRadius() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return Math.max(0.0f, dVar.A());
        }
        return 0.0f;
    }

    public Drawable getChipDrawable() {
        return this.f4203e;
    }

    public float getChipEndPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8654e0;
        }
        return 0.0f;
    }

    public Drawable getChipIcon() {
        Drawable drawable;
        d dVar = this.f4203e;
        if (dVar == null || (drawable = dVar.G) == null) {
            return null;
        }
        return m2.a.R(drawable);
    }

    public float getChipIconSize() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.I;
        }
        return 0.0f;
    }

    public ColorStateList getChipIconTint() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.H;
        }
        return null;
    }

    public float getChipMinHeight() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8675z;
        }
        return 0.0f;
    }

    public float getChipStartPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.X;
        }
        return 0.0f;
    }

    public ColorStateList getChipStrokeColor() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.B;
        }
        return null;
    }

    public float getChipStrokeWidth() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.C;
        }
        return 0.0f;
    }

    @Deprecated
    public CharSequence getChipText() {
        return getText();
    }

    public Drawable getCloseIcon() {
        Drawable drawable;
        d dVar = this.f4203e;
        if (dVar == null || (drawable = dVar.L) == null) {
            return null;
        }
        return m2.a.R(drawable);
    }

    public CharSequence getCloseIconContentDescription() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.P;
        }
        return null;
    }

    public float getCloseIconEndPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8653d0;
        }
        return 0.0f;
    }

    public float getCloseIconSize() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.O;
        }
        return 0.0f;
    }

    public float getCloseIconStartPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8652c0;
        }
        return 0.0f;
    }

    public ColorStateList getCloseIconTint() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.N;
        }
        return null;
    }

    @Override // android.widget.TextView
    public TextUtils.TruncateAt getEllipsize() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.C0;
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void getFocusedRect(Rect rect) {
        if (this.f4216t) {
            b bVar = this.f4215s;
            if (bVar.f10100l == 1 || bVar.f10099k == 1) {
                rect.set(getCloseIconTouchBoundsInt());
                return;
            }
        }
        super.getFocusedRect(rect);
    }

    public a4.f getHideMotionSpec() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.V;
        }
        return null;
    }

    public float getIconEndPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.Z;
        }
        return 0.0f;
    }

    public float getIconStartPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.Y;
        }
        return 0.0f;
    }

    public ColorStateList getRippleColor() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.D;
        }
        return null;
    }

    public p getShapeAppearanceModel() {
        return this.f4203e.f10934a.f10917a;
    }

    public a4.f getShowMotionSpec() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.U;
        }
        return null;
    }

    public float getTextEndPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8651b0;
        }
        return 0.0f;
    }

    public float getTextStartPadding() {
        d dVar = this.f4203e;
        if (dVar != null) {
            return dVar.f8650a0;
        }
        return 0.0f;
    }

    public final void h() {
        TextPaint paint = getPaint();
        d dVar = this.f4203e;
        if (dVar != null) {
            paint.drawableState = dVar.getState();
        }
        e textAppearance = getTextAppearance();
        if (textAppearance != null) {
            textAppearance.e(getContext(), paint, this.f4219w);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.k0(this, this.f4203e);
    }

    @Override // android.widget.CompoundButton, android.widget.TextView, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 2);
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4201y);
        }
        d dVar = this.f4203e;
        if (dVar != null && dVar.Q) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f4202z);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onFocusChanged(boolean z4, int i3, Rect rect) {
        super.onFocusChanged(z4, i3, rect);
        if (this.f4216t) {
            b bVar = this.f4215s;
            int i6 = bVar.f10100l;
            if (i6 != Integer.MIN_VALUE) {
                bVar.j(i6);
            }
            if (z4) {
                bVar.q(i3, rect);
            }
        }
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 7) {
            setCloseIconHovered(getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()));
        } else if (actionMasked == 10) {
            setCloseIconHovered(false);
        }
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        int i3;
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getAccessibilityClassName());
        d dVar = this.f4203e;
        int i6 = 0;
        accessibilityNodeInfo.setCheckable(dVar != null && dVar.Q);
        accessibilityNodeInfo.setClickable(isClickable());
        if (getParent() instanceof ChipGroup) {
            ChipGroup chipGroup = (ChipGroup) getParent();
            if (chipGroup.f4424c) {
                int i7 = 0;
                while (true) {
                    if (i6 >= chipGroup.getChildCount()) {
                        i7 = -1;
                        break;
                    }
                    View childAt = chipGroup.getChildAt(i6);
                    if ((childAt instanceof Chip) && chipGroup.getChildAt(i6).getVisibility() == 0) {
                        if (((Chip) childAt) == this) {
                            break;
                        } else {
                            i7++;
                        }
                    }
                    i6++;
                }
                i3 = i7;
            } else {
                i3 = -1;
            }
            Object tag = getTag(com.yscoco.kanha.R.id.row_index_key);
            accessibilityNodeInfo.setCollectionItemInfo((AccessibilityNodeInfo.CollectionItemInfo) a5.e.a(tag instanceof Integer ? ((Integer) tag).intValue() : -1, 1, i3, 1, false, isChecked()).f193a);
        }
    }

    @Override // android.widget.Button, android.widget.TextView, android.view.View
    public final PointerIcon onResolvePointerIcon(MotionEvent motionEvent, int i3) {
        if (getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY()) && isEnabled()) {
            return PointerIcon.getSystemIcon(getContext(), 1002);
        }
        return null;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        if (this.f4212p != i3) {
            this.f4212p = i3;
            g();
        }
    }

    @Override // android.widget.TextView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z4;
        int actionMasked = motionEvent.getActionMasked();
        boolean zContains = getCloseIconTouchBounds().contains(motionEvent.getX(), motionEvent.getY());
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                    }
                } else if (this.f4209l) {
                    if (!zContains) {
                        setCloseIconPressed(false);
                    }
                    z4 = true;
                }
                z4 = false;
            } else {
                if (this.f4209l) {
                    playSoundEffect(0);
                    View.OnClickListener onClickListener = this.f4205h;
                    if (onClickListener != null) {
                        onClickListener.onClick(this);
                    }
                    if (this.f4216t) {
                        this.f4215s.x(1, 1);
                    }
                    z4 = true;
                }
                setCloseIconPressed(false);
            }
            z4 = false;
            setCloseIconPressed(false);
        } else if (zContains) {
            setCloseIconPressed(true);
            z4 = true;
        } else {
            z4 = false;
        }
        return z4 || super.onTouchEvent(motionEvent);
    }

    public void setAccessibilityClassName(CharSequence charSequence) {
        this.f4214r = charSequence;
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4204g) {
            super.setBackground(drawable);
        } else {
            Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
        }
    }

    @Override // android.view.View
    public void setBackgroundColor(int i3) {
        Log.w("Chip", "Do not set the background color; Chip manages its own background drawable.");
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (drawable == getBackgroundDrawable() || drawable == this.f4204g) {
            super.setBackgroundDrawable(drawable);
        } else {
            Log.w("Chip", "Do not set the background drawable; Chip manages its own background drawable.");
        }
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.view.View
    public void setBackgroundResource(int i3) {
        Log.w("Chip", "Do not set the background resource; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        Log.w("Chip", "Do not set the background tint list; Chip manages its own background drawable.");
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        Log.w("Chip", "Do not set the background tint mode; Chip manages its own background drawable.");
    }

    public void setCheckable(boolean z4) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.F(z4);
        }
    }

    public void setCheckableResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.F(dVar.f8655f0.getResources().getBoolean(i3));
        }
    }

    @Override // android.widget.CompoundButton, android.widget.Checkable
    public void setChecked(boolean z4) {
        d dVar = this.f4203e;
        if (dVar == null) {
            this.f4208k = z4;
        } else if (dVar.Q) {
            super.setChecked(z4);
        }
    }

    public void setCheckedIcon(Drawable drawable) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.G(drawable);
        }
    }

    @Deprecated
    public void setCheckedIconEnabled(boolean z4) {
        setCheckedIconVisible(z4);
    }

    @Deprecated
    public void setCheckedIconEnabledResource(int i3) {
        setCheckedIconVisible(i3);
    }

    public void setCheckedIconResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.G(u3.f.t(dVar.f8655f0, i3));
        }
    }

    public void setCheckedIconTint(ColorStateList colorStateList) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.H(colorStateList);
        }
    }

    public void setCheckedIconTintResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.H(c0.e.c(dVar.f8655f0, i3));
        }
    }

    public void setCheckedIconVisible(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.I(dVar.f8655f0.getResources().getBoolean(i3));
        }
    }

    public void setChipBackgroundColor(ColorStateList colorStateList) {
        d dVar = this.f4203e;
        if (dVar == null || dVar.f8673y == colorStateList) {
            return;
        }
        dVar.f8673y = colorStateList;
        dVar.onStateChange(dVar.getState());
    }

    public void setChipBackgroundColorResource(int i3) {
        ColorStateList colorStateListC;
        d dVar = this.f4203e;
        if (dVar == null || dVar.f8673y == (colorStateListC = c0.e.c(dVar.f8655f0, i3))) {
            return;
        }
        dVar.f8673y = colorStateListC;
        dVar.onStateChange(dVar.getState());
    }

    @Deprecated
    public void setChipCornerRadius(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.J(f);
        }
    }

    @Deprecated
    public void setChipCornerRadiusResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.J(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    public void setChipDrawable(d dVar) {
        d dVar2 = this.f4203e;
        if (dVar2 != dVar) {
            if (dVar2 != null) {
                dVar2.B0 = new WeakReference(null);
            }
            this.f4203e = dVar;
            dVar.D0 = false;
            dVar.B0 = new WeakReference(this);
            c(this.f4213q);
        }
    }

    public void setChipEndPadding(float f) {
        d dVar = this.f4203e;
        if (dVar == null || dVar.f8654e0 == f) {
            return;
        }
        dVar.f8654e0 = f;
        dVar.invalidateSelf();
        dVar.D();
    }

    public void setChipEndPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            float dimension = dVar.f8655f0.getResources().getDimension(i3);
            if (dVar.f8654e0 != dimension) {
                dVar.f8654e0 = dimension;
                dVar.invalidateSelf();
                dVar.D();
            }
        }
    }

    public void setChipIcon(Drawable drawable) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.K(drawable);
        }
    }

    @Deprecated
    public void setChipIconEnabled(boolean z4) {
        setChipIconVisible(z4);
    }

    @Deprecated
    public void setChipIconEnabledResource(int i3) {
        setChipIconVisible(i3);
    }

    public void setChipIconResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.K(u3.f.t(dVar.f8655f0, i3));
        }
    }

    public void setChipIconSize(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.L(f);
        }
    }

    public void setChipIconSizeResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.L(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    public void setChipIconTint(ColorStateList colorStateList) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.M(colorStateList);
        }
    }

    public void setChipIconTintResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.M(c0.e.c(dVar.f8655f0, i3));
        }
    }

    public void setChipIconVisible(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.N(dVar.f8655f0.getResources().getBoolean(i3));
        }
    }

    public void setChipMinHeight(float f) {
        d dVar = this.f4203e;
        if (dVar == null || dVar.f8675z == f) {
            return;
        }
        dVar.f8675z = f;
        dVar.invalidateSelf();
        dVar.D();
    }

    public void setChipMinHeightResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            float dimension = dVar.f8655f0.getResources().getDimension(i3);
            if (dVar.f8675z != dimension) {
                dVar.f8675z = dimension;
                dVar.invalidateSelf();
                dVar.D();
            }
        }
    }

    public void setChipStartPadding(float f) {
        d dVar = this.f4203e;
        if (dVar == null || dVar.X == f) {
            return;
        }
        dVar.X = f;
        dVar.invalidateSelf();
        dVar.D();
    }

    public void setChipStartPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            float dimension = dVar.f8655f0.getResources().getDimension(i3);
            if (dVar.X != dimension) {
                dVar.X = dimension;
                dVar.invalidateSelf();
                dVar.D();
            }
        }
    }

    public void setChipStrokeColor(ColorStateList colorStateList) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.O(colorStateList);
        }
    }

    public void setChipStrokeColorResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.O(c0.e.c(dVar.f8655f0, i3));
        }
    }

    public void setChipStrokeWidth(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.P(f);
        }
    }

    public void setChipStrokeWidthResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.P(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    @Deprecated
    public void setChipText(CharSequence charSequence) {
        setText(charSequence);
    }

    @Deprecated
    public void setChipTextResource(int i3) {
        setText(getResources().getString(i3));
    }

    public void setCloseIcon(Drawable drawable) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.Q(drawable);
        }
        e();
    }

    public void setCloseIconContentDescription(CharSequence charSequence) {
        d dVar = this.f4203e;
        if (dVar == null || dVar.P == charSequence) {
            return;
        }
        String str = l0.b.f8914b;
        Locale locale = Locale.getDefault();
        int i3 = i.f8928a;
        l0.b bVar = h.a(locale) == 1 ? l0.b.f8917e : l0.b.f8916d;
        bVar.getClass();
        q0 q0Var = l0.g.f8924a;
        dVar.P = bVar.c(charSequence);
        dVar.invalidateSelf();
    }

    @Deprecated
    public void setCloseIconEnabled(boolean z4) {
        setCloseIconVisible(z4);
    }

    @Deprecated
    public void setCloseIconEnabledResource(int i3) {
        setCloseIconVisible(i3);
    }

    public void setCloseIconEndPadding(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.R(f);
        }
    }

    public void setCloseIconEndPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.R(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.Q(u3.f.t(dVar.f8655f0, i3));
        }
        e();
    }

    public void setCloseIconSize(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.S(f);
        }
    }

    public void setCloseIconSizeResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.S(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconStartPadding(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.T(f);
        }
    }

    public void setCloseIconStartPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.T(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    public void setCloseIconTint(ColorStateList colorStateList) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.U(colorStateList);
        }
    }

    public void setCloseIconTintResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.U(c0.e.c(dVar.f8655f0, i3));
        }
    }

    public void setCloseIconVisible(int i3) {
        setCloseIconVisible(getResources().getBoolean(i3));
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawables(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
    }

    @Override // androidx.appcompat.widget.AppCompatCheckBox, android.widget.TextView
    public final void setCompoundDrawablesRelative(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 != null) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelative(drawable, drawable2, drawable3, drawable4);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(int i3, int i6, int i7, int i8) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesRelativeWithIntrinsicBounds(i3, i6, i7, i8);
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(int i3, int i6, int i7, int i8) {
        if (i3 != 0) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (i7 != 0) {
            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
        }
        super.setCompoundDrawablesWithIntrinsicBounds(i3, i6, i7, i8);
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.l(f);
        }
    }

    @Override // android.widget.TextView
    public void setEllipsize(TextUtils.TruncateAt truncateAt) {
        if (this.f4203e == null) {
            return;
        }
        if (truncateAt == TextUtils.TruncateAt.MARQUEE) {
            throw new UnsupportedOperationException("Text within a chip are not allowed to scroll.");
        }
        super.setEllipsize(truncateAt);
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.C0 = truncateAt;
        }
    }

    public void setEnsureMinTouchTargetSize(boolean z4) {
        this.f4211o = z4;
        c(this.f4213q);
    }

    @Override // android.widget.TextView
    public void setGravity(int i3) {
        if (i3 != 8388627) {
            Log.w("Chip", "Chip text must be vertically center and start aligned");
        } else {
            super.setGravity(i3);
        }
    }

    public void setHideMotionSpec(a4.f fVar) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.V = fVar;
        }
    }

    public void setHideMotionSpecResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.V = a4.f.b(dVar.f8655f0, i3);
        }
    }

    public void setIconEndPadding(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.W(f);
        }
    }

    public void setIconEndPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.W(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    public void setIconStartPadding(float f) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.X(f);
        }
    }

    public void setIconStartPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.X(dVar.f8655f0.getResources().getDimension(i3));
        }
    }

    @Override // com.google.android.material.internal.g
    public void setInternalOnCheckedChangeListener(f fVar) {
        this.f4207j = fVar;
    }

    @Override // android.view.View
    public void setLayoutDirection(int i3) {
        if (this.f4203e == null) {
            return;
        }
        super.setLayoutDirection(i3);
    }

    @Override // android.widget.TextView
    public void setLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMaxLines(i3);
    }

    @Override // android.widget.TextView
    public void setMaxWidth(int i3) {
        super.setMaxWidth(i3);
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.E0 = i3;
        }
    }

    @Override // android.widget.TextView
    public void setMinLines(int i3) {
        if (i3 > 1) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setMinLines(i3);
    }

    @Override // android.widget.CompoundButton
    public void setOnCheckedChangeListener(CompoundButton.OnCheckedChangeListener onCheckedChangeListener) {
        this.f4206i = onCheckedChangeListener;
    }

    public void setOnCloseIconClickListener(View.OnClickListener onClickListener) {
        this.f4205h = onClickListener;
        e();
    }

    public void setRippleColor(ColorStateList colorStateList) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.Y(colorStateList);
        }
        this.f4203e.getClass();
        f();
    }

    public void setRippleColorResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.Y(c0.e.c(dVar.f8655f0, i3));
            this.f4203e.getClass();
            f();
        }
    }

    @Override // y4.a0
    public void setShapeAppearanceModel(p pVar) {
        this.f4203e.setShapeAppearanceModel(pVar);
    }

    public void setShowMotionSpec(a4.f fVar) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.U = fVar;
        }
    }

    public void setShowMotionSpecResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.U = a4.f.b(dVar.f8655f0, i3);
        }
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z4) {
        if (!z4) {
            throw new UnsupportedOperationException("Chip does not support multi-line text");
        }
        super.setSingleLine(z4);
    }

    @Override // android.widget.TextView
    public final void setText(CharSequence charSequence, TextView.BufferType bufferType) {
        d dVar = this.f4203e;
        if (dVar == null) {
            return;
        }
        if (charSequence == null) {
            charSequence = "";
        }
        super.setText(dVar.D0 ? null : charSequence, bufferType);
        d dVar2 = this.f4203e;
        if (dVar2 == null || TextUtils.equals(dVar2.E, charSequence)) {
            return;
        }
        dVar2.E = charSequence;
        dVar2.f8660l0.f4453d = true;
        dVar2.invalidateSelf();
        dVar2.D();
    }

    public void setTextAppearance(e eVar) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.f8660l0.b(eVar, dVar.f8655f0);
        }
        h();
    }

    public void setTextAppearanceResource(int i3) {
        setTextAppearance(getContext(), i3);
    }

    public void setTextEndPadding(float f) {
        d dVar = this.f4203e;
        if (dVar == null || dVar.f8651b0 == f) {
            return;
        }
        dVar.f8651b0 = f;
        dVar.invalidateSelf();
        dVar.D();
    }

    public void setTextEndPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            float dimension = dVar.f8655f0.getResources().getDimension(i3);
            if (dVar.f8651b0 != dimension) {
                dVar.f8651b0 = dimension;
                dVar.invalidateSelf();
                dVar.D();
            }
        }
    }

    @Override // android.widget.TextView
    public final void setTextSize(int i3, float f) {
        super.setTextSize(i3, f);
        d dVar = this.f4203e;
        if (dVar != null) {
            float fApplyDimension = TypedValue.applyDimension(i3, f, getResources().getDisplayMetrics());
            com.google.android.material.internal.a0 a0Var = dVar.f8660l0;
            e eVar = a0Var.f;
            if (eVar != null) {
                eVar.f10656k = fApplyDimension;
                a0Var.f4450a.setTextSize(fApplyDimension);
                dVar.a();
            }
        }
        h();
    }

    public void setTextStartPadding(float f) {
        d dVar = this.f4203e;
        if (dVar == null || dVar.f8650a0 == f) {
            return;
        }
        dVar.f8650a0 = f;
        dVar.invalidateSelf();
        dVar.D();
    }

    public void setTextStartPaddingResource(int i3) {
        d dVar = this.f4203e;
        if (dVar != null) {
            float dimension = dVar.f8655f0.getResources().getDimension(i3);
            if (dVar.f8650a0 != dimension) {
                dVar.f8650a0 = dimension;
                dVar.invalidateSelf();
                dVar.D();
            }
        }
    }

    public Chip(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, com.yscoco.kanha.R.attr.chipStyle);
    }

    public void setCloseIconVisible(boolean z4) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.V(z4);
        }
        e();
    }

    public Chip(Context context, AttributeSet attributeSet, int i3) {
        int resourceId;
        super(d5.a.a(context, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action), attributeSet, i3);
        this.f4217u = new Rect();
        this.f4218v = new RectF();
        int i6 = 1;
        this.f4219w = new y(i6, this);
        Context context2 = getContext();
        if (attributeSet != null) {
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "background") != null) {
                Log.w("Chip", "Do not set the background; Chip manages its own background drawable.");
            }
            if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableLeft") == null) {
                if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableStart") == null) {
                    if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableEnd") == null) {
                        if (attributeSet.getAttributeValue("http://schemas.android.com/apk/res/android", "drawableRight") == null) {
                            if (attributeSet.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "singleLine", true) && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "lines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minLines", 1) == 1 && attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxLines", 1) == 1) {
                                if (attributeSet.getAttributeIntValue("http://schemas.android.com/apk/res/android", "gravity", 8388627) != 8388627) {
                                    Log.w("Chip", "Chip text must be vertically center and start aligned");
                                }
                            } else {
                                throw new UnsupportedOperationException("Chip does not support multi-line text");
                            }
                        } else {
                            throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                        }
                    } else {
                        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
                    }
                } else {
                    throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
                }
            } else {
                throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
            }
        }
        d dVar = new d(context2, attributeSet, i3);
        Context context3 = dVar.f8655f0;
        int[] iArr = z3.a.f11175i;
        TypedArray typedArrayM = d0.m(context3, attributeSet, iArr, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        dVar.F0 = typedArrayM.hasValue(37);
        Context context4 = dVar.f8655f0;
        ColorStateList colorStateListQ = u3.f.q(context4, typedArrayM, 24);
        if (dVar.f8671x != colorStateListQ) {
            dVar.f8671x = colorStateListQ;
            dVar.onStateChange(dVar.getState());
        }
        ColorStateList colorStateListQ2 = u3.f.q(context4, typedArrayM, 11);
        if (dVar.f8673y != colorStateListQ2) {
            dVar.f8673y = colorStateListQ2;
            dVar.onStateChange(dVar.getState());
        }
        float dimension = typedArrayM.getDimension(19, 0.0f);
        if (dVar.f8675z != dimension) {
            dVar.f8675z = dimension;
            dVar.invalidateSelf();
            dVar.D();
        }
        if (typedArrayM.hasValue(12)) {
            dVar.J(typedArrayM.getDimension(12, 0.0f));
        }
        dVar.O(u3.f.q(context4, typedArrayM, 22));
        dVar.P(typedArrayM.getDimension(23, 0.0f));
        dVar.Y(u3.f.q(context4, typedArrayM, 36));
        String text = typedArrayM.getText(5);
        text = text == null ? "" : text;
        boolean zEquals = TextUtils.equals(dVar.E, text);
        com.google.android.material.internal.a0 a0Var = dVar.f8660l0;
        if (!zEquals) {
            dVar.E = text;
            a0Var.f4453d = true;
            dVar.invalidateSelf();
            dVar.D();
        }
        e eVar = (!typedArrayM.hasValue(0) || (resourceId = typedArrayM.getResourceId(0, 0)) == 0) ? null : new e(context4, resourceId);
        eVar.f10656k = typedArrayM.getDimension(1, eVar.f10656k);
        a0Var.b(eVar, context4);
        int i7 = typedArrayM.getInt(3, 0);
        if (i7 == 1) {
            dVar.C0 = TextUtils.TruncateAt.START;
        } else if (i7 == 2) {
            dVar.C0 = TextUtils.TruncateAt.MIDDLE;
        } else if (i7 == 3) {
            dVar.C0 = TextUtils.TruncateAt.END;
        }
        dVar.N(typedArrayM.getBoolean(18, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "chipIconVisible") == null) {
            dVar.N(typedArrayM.getBoolean(15, false));
        }
        dVar.K(u3.f.u(context4, typedArrayM, 14));
        if (typedArrayM.hasValue(17)) {
            dVar.M(u3.f.q(context4, typedArrayM, 17));
        }
        dVar.L(typedArrayM.getDimension(16, -1.0f));
        dVar.V(typedArrayM.getBoolean(31, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "closeIconVisible") == null) {
            dVar.V(typedArrayM.getBoolean(26, false));
        }
        dVar.Q(u3.f.u(context4, typedArrayM, 25));
        dVar.U(u3.f.q(context4, typedArrayM, 30));
        dVar.S(typedArrayM.getDimension(28, 0.0f));
        dVar.F(typedArrayM.getBoolean(6, false));
        dVar.I(typedArrayM.getBoolean(10, false));
        if (attributeSet != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconEnabled") != null && attributeSet.getAttributeValue("http://schemas.android.com/apk/res-auto", "checkedIconVisible") == null) {
            dVar.I(typedArrayM.getBoolean(8, false));
        }
        dVar.G(u3.f.u(context4, typedArrayM, 7));
        if (typedArrayM.hasValue(9)) {
            dVar.H(u3.f.q(context4, typedArrayM, 9));
        }
        dVar.U = a4.f.a(context4, typedArrayM, 39);
        dVar.V = a4.f.a(context4, typedArrayM, 33);
        float dimension2 = typedArrayM.getDimension(21, 0.0f);
        if (dVar.X != dimension2) {
            dVar.X = dimension2;
            dVar.invalidateSelf();
            dVar.D();
        }
        dVar.X(typedArrayM.getDimension(35, 0.0f));
        dVar.W(typedArrayM.getDimension(34, 0.0f));
        float dimension3 = typedArrayM.getDimension(41, 0.0f);
        if (dVar.f8650a0 != dimension3) {
            dVar.f8650a0 = dimension3;
            dVar.invalidateSelf();
            dVar.D();
        }
        float dimension4 = typedArrayM.getDimension(40, 0.0f);
        if (dVar.f8651b0 != dimension4) {
            dVar.f8651b0 = dimension4;
            dVar.invalidateSelf();
            dVar.D();
        }
        dVar.T(typedArrayM.getDimension(29, 0.0f));
        dVar.R(typedArrayM.getDimension(27, 0.0f));
        float dimension5 = typedArrayM.getDimension(13, 0.0f);
        if (dVar.f8654e0 != dimension5) {
            dVar.f8654e0 = dimension5;
            dVar.invalidateSelf();
            dVar.D();
        }
        dVar.E0 = typedArrayM.getDimensionPixelSize(4, Integer.MAX_VALUE);
        typedArrayM.recycle();
        d0.b(context2, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action);
        d0.c(context2, attributeSet, iArr, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes = context2.obtainStyledAttributes(attributeSet, iArr, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action);
        this.f4211o = typedArrayObtainStyledAttributes.getBoolean(32, false);
        this.f4213q = (int) Math.ceil(typedArrayObtainStyledAttributes.getDimension(20, (float) Math.ceil(d0.f(getContext(), 48))));
        typedArrayObtainStyledAttributes.recycle();
        setChipDrawable(dVar);
        WeakHashMap weakHashMap = a1.f9068a;
        dVar.l(o0.i(this));
        d0.b(context2, attributeSet, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action);
        d0.c(context2, attributeSet, iArr, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action, new int[0]);
        TypedArray typedArrayObtainStyledAttributes2 = context2.obtainStyledAttributes(attributeSet, iArr, i3, com.yscoco.kanha.R.style.Widget_MaterialComponents_Chip_Action);
        boolean zHasValue = typedArrayObtainStyledAttributes2.hasValue(37);
        typedArrayObtainStyledAttributes2.recycle();
        this.f4215s = new b(this, this);
        e();
        if (!zHasValue) {
            setOutlineProvider(new h4.i(i6, this));
        }
        setChecked(this.f4208k);
        setText(dVar.E);
        setEllipsize(dVar.C0);
        h();
        if (!this.f4203e.D0) {
            setLines(1);
            setHorizontallyScrolling(true);
        }
        setGravity(8388627);
        g();
        if (this.f4211o) {
            setMinHeight(this.f4213q);
        }
        this.f4212p = j0.d(this);
        super.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: i4.a
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                Chip chip = this.f8648a;
                com.google.android.material.internal.f fVar = chip.f4207j;
                if (fVar != null) {
                    com.google.android.material.internal.a aVar = (com.google.android.material.internal.a) ((a2.b) fVar).f65b;
                    if (!z4 ? aVar.e(chip, aVar.f4449e) : aVar.a(chip)) {
                        aVar.d();
                    }
                }
                CompoundButton.OnCheckedChangeListener onCheckedChangeListener = chip.f4206i;
                if (onCheckedChangeListener != null) {
                    onCheckedChangeListener.onCheckedChanged(compoundButton, z4);
                }
            }
        });
    }

    public void setCheckedIconVisible(boolean z4) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.I(z4);
        }
    }

    public void setChipIconVisible(boolean z4) {
        d dVar = this.f4203e;
        if (dVar != null) {
            dVar.N(z4);
        }
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesRelativeWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set start drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set end drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setCompoundDrawablesWithIntrinsicBounds(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4) {
        if (drawable != null) {
            throw new UnsupportedOperationException("Please set left drawable using R.attr#chipIcon.");
        }
        if (drawable3 == null) {
            super.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
            return;
        }
        throw new UnsupportedOperationException("Please set right drawable using R.attr#closeIcon.");
    }

    @Override // android.widget.TextView
    public final void setTextAppearance(Context context, int i3) {
        super.setTextAppearance(context, i3);
        d dVar = this.f4203e;
        if (dVar != null) {
            Context context2 = dVar.f8655f0;
            dVar.f8660l0.b(new e(context2, i3), context2);
        }
        h();
    }

    @Override // android.widget.TextView
    public void setTextAppearance(int i3) {
        super.setTextAppearance(i3);
        d dVar = this.f4203e;
        if (dVar != null) {
            Context context = dVar.f8655f0;
            dVar.f8660l0.b(new e(context, i3), context);
        }
        h();
    }
}
