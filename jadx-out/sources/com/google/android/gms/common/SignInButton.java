package com.google.android.gms.common;

import a3.n;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import c3.e;
import c3.m;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.zaaa;
import com.google.android.gms.dynamic.RemoteCreator$RemoteCreatorException;
import com.yscoco.kanha.R;
import f0.b;
import m2.a;

/* JADX INFO: loaded from: classes.dex */
public final class SignInButton extends FrameLayout implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3393b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public View f3394c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public View.OnClickListener f3395d;

    public SignInButton(Context context) {
        this(context, null);
    }

    public final void a(int i3, int i6) {
        this.f3392a = i3;
        this.f3393b = i6;
        Context context = getContext();
        View view = this.f3394c;
        if (view != null) {
            removeView(view);
        }
        try {
            this.f3394c = e.e(context, this.f3392a, this.f3393b);
        } catch (RemoteCreator$RemoteCreatorException unused) {
            Log.w("SignInButton", "Sign in button not found, using placeholder instead");
            int i7 = this.f3392a;
            int i8 = this.f3393b;
            zaaa zaaaVar = new zaaa(context, null);
            Resources resources = context.getResources();
            zaaaVar.setTypeface(Typeface.DEFAULT_BOLD);
            zaaaVar.setTextSize(14.0f);
            int i9 = (int) ((resources.getDisplayMetrics().density * 48.0f) + 0.5f);
            zaaaVar.setMinHeight(i9);
            zaaaVar.setMinWidth(i9);
            int iA = zaaa.a(i8, R.drawable.common_google_signin_btn_icon_dark, R.drawable.common_google_signin_btn_icon_light, R.drawable.common_google_signin_btn_icon_light);
            int iA2 = zaaa.a(i8, R.drawable.common_google_signin_btn_text_dark, R.drawable.common_google_signin_btn_text_light, R.drawable.common_google_signin_btn_text_light);
            if (i7 == 0 || i7 == 1) {
                iA = iA2;
            } else if (i7 != 2) {
                throw new IllegalStateException(n.e(i7, "Unknown button size: "));
            }
            Drawable drawable = resources.getDrawable(iA);
            b.h(drawable, resources.getColorStateList(R.color.common_google_signin_btn_tint));
            b.i(drawable, PorterDuff.Mode.SRC_ATOP);
            zaaaVar.setBackgroundDrawable(drawable);
            ColorStateList colorStateList = resources.getColorStateList(zaaa.a(i8, R.color.common_google_signin_btn_text_dark, R.color.common_google_signin_btn_text_light, R.color.common_google_signin_btn_text_light));
            m.d(colorStateList);
            zaaaVar.setTextColor(colorStateList);
            if (i7 == 0) {
                zaaaVar.setText(resources.getString(R.string.common_signin_button_text));
            } else if (i7 == 1) {
                zaaaVar.setText(resources.getString(R.string.common_signin_button_text_long));
            } else {
                if (i7 != 2) {
                    throw new IllegalStateException(n.e(i7, "Unknown button size: "));
                }
                zaaaVar.setText((CharSequence) null);
            }
            zaaaVar.setTransformationMethod(null);
            if (a.B(zaaaVar.getContext())) {
                zaaaVar.setGravity(19);
            }
            this.f3394c = zaaaVar;
        }
        addView(this.f3394c);
        this.f3394c.setEnabled(isEnabled());
        this.f3394c.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        View.OnClickListener onClickListener = this.f3395d;
        if (onClickListener == null || view != this.f3394c) {
            return;
        }
        onClickListener.onClick(this);
    }

    public void setColorScheme(int i3) {
        a(this.f3392a, i3);
    }

    @Override // android.view.View
    public void setEnabled(boolean z4) {
        super.setEnabled(z4);
        this.f3394c.setEnabled(z4);
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f3395d = onClickListener;
        View view = this.f3394c;
        if (view != null) {
            view.setOnClickListener(this);
        }
    }

    @Deprecated
    public void setScopes(Scope[] scopeArr) {
        a(this.f3392a, this.f3393b);
    }

    public void setSize(int i3) {
        a(i3, this.f3393b);
    }

    public SignInButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public SignInButton(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f3395d = null;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, y2.a.f10893a, 0, 0);
        try {
            this.f3392a = typedArrayObtainStyledAttributes.getInt(0, 0);
            this.f3393b = typedArrayObtainStyledAttributes.getInt(1, 2);
            typedArrayObtainStyledAttributes.recycle();
            a(this.f3392a, this.f3393b);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
