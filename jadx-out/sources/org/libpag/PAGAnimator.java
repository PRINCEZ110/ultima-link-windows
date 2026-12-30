package org.libpag;

import android.content.Context;
import android.provider.Settings;
import android.util.Log;
import java.lang.ref.WeakReference;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
class PAGAnimator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private WeakReference f9684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f9685b;
    private long nativeContext = 0;

    public interface Listener {
        void onAnimationCancel(PAGAnimator pAGAnimator);

        void onAnimationEnd(PAGAnimator pAGAnimator);

        void onAnimationRepeat(PAGAnimator pAGAnimator);

        void onAnimationStart(PAGAnimator pAGAnimator);

        void onAnimationUpdate(PAGAnimator pAGAnimator);
    }

    static {
        e.a("pag");
        nativeInit();
    }

    private PAGAnimator(Context context, Listener listener) {
        this.f9684a = null;
        this.f9685b = 1.0f;
        this.f9684a = new WeakReference(listener);
        if (context != null) {
            this.f9685b = Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
        }
        nativeSetup();
    }

    public static PAGAnimator a(Context context, Listener listener) {
        if (listener == null) {
            return null;
        }
        return new PAGAnimator(context, listener);
    }

    private native void doStart();

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    private native void nativeSetup();

    private void onAnimationCancel() {
        Listener listener = (Listener) this.f9684a.get();
        if (listener != null) {
            listener.onAnimationCancel(this);
        }
    }

    private void onAnimationEnd() {
        Listener listener = (Listener) this.f9684a.get();
        if (listener != null) {
            listener.onAnimationEnd(this);
        }
    }

    private void onAnimationRepeat() {
        Listener listener = (Listener) this.f9684a.get();
        if (listener != null) {
            listener.onAnimationRepeat(this);
        }
    }

    private void onAnimationStart() {
        Listener listener = (Listener) this.f9684a.get();
        if (listener != null) {
            listener.onAnimationStart(this);
        }
    }

    private void onAnimationUpdate() {
        Listener listener = (Listener) this.f9684a.get();
        if (listener != null) {
            listener.onAnimationUpdate(this);
        }
    }

    public native void cancel();

    public native long duration();

    public void finalize() {
        nativeFinalize();
    }

    public native boolean isRunning();

    public native boolean isSync();

    public native double progress();

    public native int repeatCount();

    public native void setDuration(long j2);

    public native void setProgress(double d3);

    public native void setRepeatCount(int i3);

    public native void setSync(boolean z4);

    public native void update();

    public void a() {
        if (this.f9685b != 0.0f) {
            doStart();
            return;
        }
        Log.e("libpag", "PAGAnimator.play() The scale of animator duration is turned off!");
        Listener listener = (Listener) this.f9684a.get();
        if (listener != null) {
            listener.onAnimationStart(this);
            listener.onAnimationUpdate(this);
            listener.onAnimationEnd(this);
        }
    }
}
