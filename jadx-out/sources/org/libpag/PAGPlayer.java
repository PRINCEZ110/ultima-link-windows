package org.libpag;

import android.graphics.Matrix;
import android.graphics.RectF;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGPlayer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private PAGSurface f9716a = null;
    private long nativeContext = 0;

    static {
        e.a("ffavc");
        e.a("pag");
        nativeInit();
    }

    public PAGPlayer() {
        nativeSetup();
        org.extra.tools.b.b();
    }

    private native void nativeFinalize();

    private native void nativeGetMatrix(float[] fArr);

    private static final native void nativeInit();

    private final native void nativeRelease();

    private native void nativeSetMatrix(float f, float f3, float f7, float f8, float f9, float f10);

    private native void nativeSetSurface(long j2);

    private final native void nativeSetup();

    public native boolean cacheEnabled();

    public native float cacheScale();

    public native long currentFrame();

    public native long duration();

    public void finalize() {
        nativeFinalize();
    }

    public boolean flush() {
        return flushAndFenceSync(null);
    }

    public native boolean flushAndFenceSync(long[] jArr);

    public native RectF getBounds(PAGLayer pAGLayer);

    public native PAGComposition getComposition();

    public native PAGLayer[] getLayersUnderPoint(float f, float f3);

    public native double getProgress();

    public PAGSurface getSurface() {
        return this.f9716a;
    }

    public native boolean hitTestPoint(PAGLayer pAGLayer, float f, float f3, boolean z4);

    public Matrix matrix() {
        float[] fArr = new float[9];
        nativeGetMatrix(fArr);
        Matrix matrix = new Matrix();
        matrix.setValues(fArr);
        return matrix;
    }

    public native float maxFrameRate();

    public native void prepare();

    public void release() {
        nativeRelease();
    }

    public native int scaleMode();

    public native void setCacheEnabled(boolean z4);

    public native void setCacheScale(float f);

    public native void setComposition(PAGComposition pAGComposition);

    public void setMatrix(Matrix matrix) {
        float[] fArr = new float[9];
        matrix.getValues(fArr);
        nativeSetMatrix(fArr[0], fArr[3], fArr[1], fArr[4], fArr[2], fArr[5]);
    }

    public native void setMaxFrameRate(float f);

    public native void setProgress(double d3);

    public native void setScaleMode(int i3);

    public void setSurface(PAGSurface pAGSurface) {
        this.f9716a = pAGSurface;
        if (pAGSurface == null) {
            nativeSetSurface(0L);
        } else {
            nativeSetSurface(pAGSurface.nativeSurface);
        }
    }

    public native void setUseDiskCache(boolean z4);

    public native void setVideoEnabled(boolean z4);

    public native boolean useDiskCache();

    public native boolean videoEnabled();

    public native boolean waitSync(long j2);
}
