package com.google.android.material.internal;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckedTextView;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.y1;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;

/* JADX INFO: loaded from: classes.dex */
public class NavigationMenuItemView extends ForegroundLinearLayout implements j.y {
    public static final int[] F = {R.attr.state_checked};
    public j.m A;
    public ColorStateList B;
    public boolean C;
    public Drawable D;
    public final com.google.android.material.button.e E;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f4432v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4433w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4434x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final CheckedTextView f4435y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public FrameLayout f4436z;

    public NavigationMenuItemView(Context context) {
        this(context, null);
    }

    private void setActionView(View view) {
        if (view != null) {
            if (this.f4436z == null) {
                this.f4436z = (FrameLayout) ((ViewStub) findViewById(com.yscoco.kanha.R.id.design_menu_item_action_area_stub)).inflate();
            }
            this.f4436z.removeAllViews();
            this.f4436z.addView(view);
        }
    }

    @Override // j.y
    public final void b(j.m mVar) {
        StateListDrawable stateListDrawable;
        this.A = mVar;
        int i3 = mVar.f8786a;
        if (i3 > 0) {
            setId(i3);
        }
        setVisibility(mVar.isVisible() ? 0 : 8);
        if (getBackground() == null) {
            TypedValue typedValue = new TypedValue();
            if (getContext().getTheme().resolveAttribute(com.yscoco.kanha.R.attr.colorControlHighlight, typedValue, true)) {
                stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(F, new ColorDrawable(typedValue.data));
                stateListDrawable.addState(ViewGroup.EMPTY_STATE_SET, new ColorDrawable(0));
            } else {
                stateListDrawable = null;
            }
            WeakHashMap weakHashMap = a1.f9068a;
            i0.q(this, stateListDrawable);
        }
        setCheckable(mVar.isCheckable());
        setChecked(mVar.isChecked());
        setEnabled(mVar.isEnabled());
        setTitle(mVar.f8790e);
        setIcon(mVar.getIcon());
        setActionView(mVar.getActionView());
        setContentDescription(mVar.f8800q);
        no.nordicsemi.android.support.v18.scanner.b.m0(this, mVar.f8801r);
        j.m mVar2 = this.A;
        CharSequence charSequence = mVar2.f8790e;
        CheckedTextView checkedTextView = this.f4435y;
        if (charSequence == null && mVar2.getIcon() == null && this.A.getActionView() != null) {
            checkedTextView.setVisibility(8);
            FrameLayout frameLayout = this.f4436z;
            if (frameLayout != null) {
                y1 y1Var = (y1) frameLayout.getLayoutParams();
                ((LinearLayout.LayoutParams) y1Var).width = -1;
                this.f4436z.setLayoutParams(y1Var);
                return;
            }
            return;
        }
        checkedTextView.setVisibility(0);
        FrameLayout frameLayout2 = this.f4436z;
        if (frameLayout2 != null) {
            y1 y1Var2 = (y1) frameLayout2.getLayoutParams();
            ((LinearLayout.LayoutParams) y1Var2).width = -2;
            this.f4436z.setLayoutParams(y1Var2);
        }
    }

    @Override // j.y
    public j.m getItemData() {
        return this.A;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final int[] onCreateDrawableState(int i3) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i3 + 1);
        j.m mVar = this.A;
        if (mVar != null && mVar.isCheckable() && this.A.isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, F);
        }
        return iArrOnCreateDrawableState;
    }

    public void setCheckable(boolean z4) {
        refreshDrawableState();
        if (this.f4434x != z4) {
            this.f4434x = z4;
            this.E.h(this.f4435y, 2048);
        }
    }

    public void setChecked(boolean z4) {
        refreshDrawableState();
        CheckedTextView checkedTextView = this.f4435y;
        checkedTextView.setChecked(z4);
        checkedTextView.setTypeface(checkedTextView.getTypeface(), z4 ? 1 : 0);
    }

    public void setHorizontalPadding(int i3) {
        setPadding(i3, getPaddingTop(), i3, getPaddingBottom());
    }

    public void setIcon(Drawable drawable) {
        if (drawable != null) {
            if (this.C) {
                Drawable.ConstantState constantState = drawable.getConstantState();
                if (constantState != null) {
                    drawable = constantState.newDrawable();
                }
                drawable = drawable.mutate();
                f0.b.h(drawable, this.B);
            }
            int i3 = this.f4432v;
            drawable.setBounds(0, 0, i3, i3);
        } else if (this.f4433w) {
            if (this.D == null) {
                Resources resources = getResources();
                Resources.Theme theme = getContext().getTheme();
                ThreadLocal threadLocal = d0.n.f8277a;
                Drawable drawableA = d0.i.a(resources, com.yscoco.kanha.R.drawable.navigation_empty_icon, theme);
                this.D = drawableA;
                if (drawableA != null) {
                    int i6 = this.f4432v;
                    drawableA.setBounds(0, 0, i6, i6);
                }
            }
            drawable = this.D;
        }
        androidx.core.widget.q.e(this.f4435y, drawable, null, null, null);
    }

    public void setIconPadding(int i3) {
        this.f4435y.setCompoundDrawablePadding(i3);
    }

    public void setIconSize(int i3) {
        this.f4432v = i3;
    }

    public void setIconTintList(ColorStateList colorStateList) {
        this.B = colorStateList;
        this.C = colorStateList != null;
        j.m mVar = this.A;
        if (mVar != null) {
            setIcon(mVar.getIcon());
        }
    }

    public void setMaxLines(int i3) {
        this.f4435y.setMaxLines(i3);
    }

    public void setNeedsEmptyIcon(boolean z4) {
        this.f4433w = z4;
    }

    public void setTextAppearance(int i3) {
        this.f4435y.setTextAppearance(i3);
    }

    public void setTextColor(ColorStateList colorStateList) {
        this.f4435y.setTextColor(colorStateList);
    }

    public void setTitle(CharSequence charSequence) {
        this.f4435y.setText(charSequence);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public NavigationMenuItemView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        com.google.android.material.button.e eVar = new com.google.android.material.button.e(4, this);
        this.E = eVar;
        setOrientation(0);
        LayoutInflater.from(context).inflate(com.yscoco.kanha.R.layout.design_navigation_menu_item, (ViewGroup) this, true);
        setIconSize(context.getResources().getDimensionPixelSize(com.yscoco.kanha.R.dimen.design_navigation_icon_size));
        CheckedTextView checkedTextView = (CheckedTextView) findViewById(com.yscoco.kanha.R.id.design_menu_item_text);
        this.f4435y = checkedTextView;
        checkedTextView.setDuplicateParentStateEnabled(true);
        a1.p(checkedTextView, eVar);
    }
}
