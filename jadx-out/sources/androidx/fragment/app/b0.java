package androidx.fragment.app;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends AnimationSet implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ViewGroup f1702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f1703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f1704c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f1705d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f1706e;

    public b0(Animation animation, ViewGroup viewGroup, View view) {
        super(false);
        this.f1706e = true;
        this.f1702a = viewGroup;
        this.f1703b = view;
        addAnimation(animation);
        viewGroup.post(this);
    }

    @Override // android.view.animation.AnimationSet, android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation) {
        this.f1706e = true;
        if (this.f1704c) {
            return !this.f1705d;
        }
        if (!super.getTransformation(j2, transformation)) {
            this.f1704c = true;
            n0.b0.a(this.f1702a, this);
        }
        return true;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z4 = this.f1704c;
        ViewGroup viewGroup = this.f1702a;
        if (z4 || !this.f1706e) {
            viewGroup.endViewTransition(this.f1703b);
            this.f1705d = true;
        } else {
            this.f1706e = false;
            viewGroup.post(this);
        }
    }

    @Override // android.view.animation.Animation
    public final boolean getTransformation(long j2, Transformation transformation, float f) {
        this.f1706e = true;
        if (this.f1704c) {
            return !this.f1705d;
        }
        if (!super.getTransformation(j2, transformation, f)) {
            this.f1704c = true;
            n0.b0.a(this.f1702a, this);
        }
        return true;
    }
}
