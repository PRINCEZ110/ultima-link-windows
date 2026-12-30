package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.net.Uri;
import android.util.AttributeSet;
import android.widget.ImageView;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatImageView extends ImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final x f582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d0 f583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f584c;

    public AppCompatImageView(Context context) {
        this(context, null);
    }

    @Override // android.widget.ImageView, android.view.View
    public final void drawableStateChanged() {
        super.drawableStateChanged();
        x xVar = this.f582a;
        if (xVar != null) {
            xVar.a();
        }
        d0 d0Var = this.f583b;
        if (d0Var != null) {
            d0Var.a();
        }
    }

    public ColorStateList getSupportBackgroundTintList() {
        x xVar = this.f582a;
        if (xVar != null) {
            return xVar.b();
        }
        return null;
    }

    public PorterDuff.Mode getSupportBackgroundTintMode() {
        x xVar = this.f582a;
        if (xVar != null) {
            return xVar.c();
        }
        return null;
    }

    public ColorStateList getSupportImageTintList() {
        p3 p3Var;
        d0 d0Var = this.f583b;
        if (d0Var == null || (p3Var = (p3) d0Var.f756d) == null) {
            return null;
        }
        return p3Var.f924a;
    }

    public PorterDuff.Mode getSupportImageTintMode() {
        p3 p3Var;
        d0 d0Var = this.f583b;
        if (d0Var == null || (p3Var = (p3) d0Var.f756d) == null) {
            return null;
        }
        return p3Var.f925b;
    }

    @Override // android.widget.ImageView, android.view.View
    public final boolean hasOverlappingRendering() {
        return !(((ImageView) this.f583b.f755c).getBackground() instanceof RippleDrawable) && super.hasOverlappingRendering();
    }

    @Override // android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
        x xVar = this.f582a;
        if (xVar != null) {
            xVar.e();
        }
    }

    @Override // android.view.View
    public void setBackgroundResource(int i3) {
        super.setBackgroundResource(i3);
        x xVar = this.f582a;
        if (xVar != null) {
            xVar.f(i3);
        }
    }

    @Override // android.widget.ImageView
    public void setImageBitmap(Bitmap bitmap) {
        super.setImageBitmap(bitmap);
        d0 d0Var = this.f583b;
        if (d0Var != null) {
            d0Var.a();
        }
    }

    @Override // android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        d0 d0Var = this.f583b;
        if (d0Var != null && drawable != null && !this.f584c) {
            d0Var.f754b = drawable.getLevel();
        }
        super.setImageDrawable(drawable);
        if (d0Var != null) {
            d0Var.a();
            if (this.f584c) {
                return;
            }
            ImageView imageView = (ImageView) d0Var.f755c;
            if (imageView.getDrawable() != null) {
                imageView.getDrawable().setLevel(d0Var.f754b);
            }
        }
    }

    @Override // android.widget.ImageView
    public void setImageLevel(int i3) {
        super.setImageLevel(i3);
        this.f584c = true;
    }

    @Override // android.widget.ImageView
    public void setImageResource(int i3) {
        d0 d0Var = this.f583b;
        if (d0Var != null) {
            d0Var.f(i3);
        }
    }

    @Override // android.widget.ImageView
    public void setImageURI(Uri uri) {
        super.setImageURI(uri);
        d0 d0Var = this.f583b;
        if (d0Var != null) {
            d0Var.a();
        }
    }

    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        x xVar = this.f582a;
        if (xVar != null) {
            xVar.h(colorStateList);
        }
    }

    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        x xVar = this.f582a;
        if (xVar != null) {
            xVar.i(mode);
        }
    }

    public void setSupportImageTintList(ColorStateList colorStateList) {
        d0 d0Var = this.f583b;
        if (d0Var != null) {
            if (((p3) d0Var.f756d) == null) {
                d0Var.f756d = new p3();
            }
            p3 p3Var = (p3) d0Var.f756d;
            p3Var.f924a = colorStateList;
            p3Var.f927d = true;
            d0Var.a();
        }
    }

    public void setSupportImageTintMode(PorterDuff.Mode mode) {
        d0 d0Var = this.f583b;
        if (d0Var != null) {
            if (((p3) d0Var.f756d) == null) {
                d0Var.f756d = new p3();
            }
            p3 p3Var = (p3) d0Var.f756d;
            p3Var.f925b = mode;
            p3Var.f926c = true;
            d0Var.a();
        }
    }

    public AppCompatImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCompatImageView(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        o3.a(context);
        this.f584c = false;
        n3.a(this, getContext());
        x xVar = new x(this);
        this.f582a = xVar;
        xVar.d(attributeSet, i3);
        d0 d0Var = new d0(this);
        this.f583b = d0Var;
        d0Var.d(attributeSet, i3);
    }
}
