package u4;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ContentResolver;
import android.content.Context;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.provider.Settings;
import androidx.appcompat.widget.k3;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class l extends Drawable implements Animatable {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final k3 f10569k = new k3(Float.class, "growFraction", 14);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f10570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f10571b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ObjectAnimator f10573d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ObjectAnimator f10574e;
    public ArrayList f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f10575g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f10576h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f10578j;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Paint f10577i = new Paint();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public a f10572c = new a();

    public l(Context context, d dVar) {
        this.f10570a = context;
        this.f10571b = dVar;
        setAlpha(255);
    }

    public final float b() {
        d dVar = this.f10571b;
        if (dVar.f10542e == 0 && dVar.f == 0) {
            return 1.0f;
        }
        return this.f10576h;
    }

    public final boolean c() {
        ObjectAnimator objectAnimator = this.f10574e;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    public final boolean d() {
        ObjectAnimator objectAnimator = this.f10573d;
        return objectAnimator != null && objectAnimator.isRunning();
    }

    public final boolean e(boolean z4, boolean z6, boolean z7) {
        a aVar = this.f10572c;
        ContentResolver contentResolver = this.f10570a.getContentResolver();
        aVar.getClass();
        return f(z4, z6, z7 && Settings.Global.getFloat(contentResolver, "animator_duration_scale", 1.0f) > 0.0f);
    }

    public boolean f(boolean z4, boolean z6, boolean z7) {
        ObjectAnimator objectAnimator = this.f10573d;
        int i3 = 0;
        k3 k3Var = f10569k;
        if (objectAnimator == null) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this, k3Var, 0.0f, 1.0f);
            this.f10573d = objectAnimatorOfFloat;
            objectAnimatorOfFloat.setDuration(500L);
            this.f10573d.setInterpolator(a4.a.f173b);
            ObjectAnimator objectAnimator2 = this.f10573d;
            if (objectAnimator2 != null && objectAnimator2.isRunning()) {
                throw new IllegalArgumentException("Cannot set showAnimator while the current showAnimator is running.");
            }
            this.f10573d = objectAnimator2;
            objectAnimator2.addListener(new k(this, i3));
        }
        int i6 = 1;
        if (this.f10574e == null) {
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this, k3Var, 1.0f, 0.0f);
            this.f10574e = objectAnimatorOfFloat2;
            objectAnimatorOfFloat2.setDuration(500L);
            this.f10574e.setInterpolator(a4.a.f173b);
            ObjectAnimator objectAnimator3 = this.f10574e;
            if (objectAnimator3 != null && objectAnimator3.isRunning()) {
                throw new IllegalArgumentException("Cannot set hideAnimator while the current hideAnimator is running.");
            }
            this.f10574e = objectAnimator3;
            objectAnimator3.addListener(new k(this, i6));
        }
        if (isVisible() || z4) {
            ObjectAnimator objectAnimator4 = z4 ? this.f10573d : this.f10574e;
            ObjectAnimator objectAnimator5 = z4 ? this.f10574e : this.f10573d;
            if (!z7) {
                if (objectAnimator5.isRunning()) {
                    boolean z8 = this.f10575g;
                    this.f10575g = true;
                    new ValueAnimator[]{objectAnimator5}[0].cancel();
                    this.f10575g = z8;
                }
                if (objectAnimator4.isRunning()) {
                    objectAnimator4.end();
                } else {
                    boolean z9 = this.f10575g;
                    this.f10575g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f10575g = z9;
                }
                return super.setVisible(z4, false);
            }
            if (!z7 || !objectAnimator4.isRunning()) {
                boolean z10 = !z4 || super.setVisible(z4, false);
                d dVar = this.f10571b;
                if (!z4 ? dVar.f != 0 : dVar.f10542e != 0) {
                    boolean z11 = this.f10575g;
                    this.f10575g = true;
                    new ValueAnimator[]{objectAnimator4}[0].end();
                    this.f10575g = z11;
                    return z10;
                }
                if (z6 || !objectAnimator4.isPaused()) {
                    objectAnimator4.start();
                    return z10;
                }
                objectAnimator4.resume();
                return z10;
            }
        }
        return false;
    }

    public final void g(c cVar) {
        ArrayList arrayList = this.f;
        if (arrayList == null || !arrayList.contains(cVar)) {
            return;
        }
        this.f.remove(cVar);
        if (this.f.isEmpty()) {
            this.f = null;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        return this.f10578j;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        return d() || c();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        this.f10578j = i3;
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.f10577i.setColorFilter(colorFilter);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z4, boolean z6) {
        return e(z4, z6, true);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        f(true, true, false);
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        f(false, true, false);
    }
}
