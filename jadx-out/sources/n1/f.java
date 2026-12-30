package n1;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public final class f extends g implements Animatable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Context f9182c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public androidx.appcompat.widget.c f9183d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ArrayList f9184e = null;
    public final c f = new c(this);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final d f9181b = new d();

    public f(Context context, int i3) {
        this.f9182c = context;
    }

    @Override // n1.g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.b.a(drawable, theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            return f0.b.b(drawable);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.f9181b;
        dVar.f9175a.draw(canvas);
        if (dVar.f9176b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = this.f9185a;
        return drawable != null ? f0.a.a(drawable) : this.f9181b.f9175a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.f9181b.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = this.f9185a;
        return drawable != null ? f0.b.c(drawable) : this.f9181b.f9175a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (this.f9185a != null) {
            return new e(this.f9185a.getConstantState());
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.getIntrinsicHeight() : this.f9181b.f9175a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.getIntrinsicWidth() : this.f9181b.f9175a.getIntrinsicWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.getOpacity() : this.f9181b.f9175a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        d dVar;
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.b.d(drawable, resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            dVar = this.f9181b;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayF = d0.b.f(resources, theme, attributeSet, a.f9172e);
                    int resourceId = typedArrayF.getResourceId(0, 0);
                    if (resourceId != 0) {
                        p pVar = new p();
                        ThreadLocal threadLocal = d0.n.f8277a;
                        pVar.f9185a = d0.i.a(resources, resourceId, theme);
                        new o(pVar.f9185a.getConstantState());
                        pVar.f = false;
                        pVar.setCallback(this.f);
                        p pVar2 = dVar.f9175a;
                        if (pVar2 != null) {
                            pVar2.setCallback(null);
                        }
                        dVar.f9175a = pVar;
                    }
                    typedArrayF.recycle();
                } else if (com.umeng.ccg.a.A.equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f9182c;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(dVar.f9175a.f9235b.f9223b.f9221o.getOrDefault(string, null));
                        if (dVar.f9177c == null) {
                            dVar.f9177c = new ArrayList();
                            dVar.f9178d = new p.b();
                        }
                        dVar.f9177c.add(animatorLoadAnimator);
                        dVar.f9178d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (dVar.f9176b == null) {
            dVar.f9176b = new AnimatorSet();
        }
        dVar.f9176b.playTogether(dVar.f9177c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = this.f9185a;
        return drawable != null ? f0.a.d(drawable) : this.f9181b.f9175a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = this.f9185a;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.f9181b.f9176b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.isStateful() : this.f9181b.f9175a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.f9181b.f9175a.setBounds(rect);
        }
    }

    @Override // n1.g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i3) {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.setLevel(i3) : this.f9181b.f9175a.setLevel(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = this.f9185a;
        return drawable != null ? drawable.setState(iArr) : this.f9181b.f9175a.setState(iArr);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else {
            this.f9181b.f9175a.setAlpha(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z4) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.a.e(drawable, z4);
        } else {
            this.f9181b.f9175a.setAutoMirrored(z4);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f9181b.f9175a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i3) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            m2.a.P(drawable, i3);
        } else {
            this.f9181b.f9175a.setTint(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.b.h(drawable, colorStateList);
        } else {
            this.f9181b.f9175a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            f0.b.i(drawable, mode);
        } else {
            this.f9181b.f9175a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z4, boolean z6) {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            return drawable.setVisible(z4, z6);
        }
        this.f9181b.f9175a.setVisible(z4, z6);
        return super.setVisible(z4, z6);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.f9181b;
        if (dVar.f9176b.isStarted()) {
            return;
        }
        dVar.f9176b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = this.f9185a;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.f9181b.f9176b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
