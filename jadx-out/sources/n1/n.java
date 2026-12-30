package n1;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: loaded from: classes.dex */
public final class n extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f9222a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f9223b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ColorStateList f9224c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f9225d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f9226e;
    public Bitmap f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f9227g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f9228h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f9229i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f9230j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f9231k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f9232l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f9222a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new p(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new p(this);
    }
}
