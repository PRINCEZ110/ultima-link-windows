package org.libpag;

import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
class DisplayLink implements ValueAnimator.AnimatorUpdateListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ValueAnimator f9680a;
    private long nativeContext = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Handler f9681b = new Handler(Looper.getMainLooper());

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayLink.this.f9680a.start();
        }
    }

    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            DisplayLink.this.f9680a.cancel();
        }
    }

    private DisplayLink() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f9680a = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(1000L);
        this.f9680a.addUpdateListener(this);
        this.f9680a.setRepeatCount(-1);
    }

    public static DisplayLink Create(long j2) {
        DisplayLink displayLink = new DisplayLink();
        displayLink.nativeContext = j2;
        return displayLink;
    }

    private native void onUpdate(long j2);

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        onUpdate(this.nativeContext);
    }

    public void start() {
        this.f9681b.post(new a());
    }

    public void stop() {
        this.f9681b.post(new b());
    }
}
