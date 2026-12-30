package org.libpag;

import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.os.Build;
import android.util.Pair;
import android.view.Surface;
import o0.f;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGSurface {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Surface f9717a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f9718b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f9719c = 0;
    long nativeSurface;

    static {
        e.a("pag");
        nativeInit();
    }

    private PAGSurface(long j2) {
        this.nativeSurface = j2;
    }

    public static PAGSurface FromSurface(Surface surface) {
        return FromSurface(surface, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture) {
        return FromSurfaceTexture(surfaceTexture, EGL14.EGL_NO_CONTEXT);
    }

    public static PAGSurface FromTexture(int i3, int i6, int i7) {
        return FromTexture(i3, i6, i7, false);
    }

    public static PAGSurface FromTextureForAsyncThread(int i3, int i6, int i7) {
        return FromTextureForAsyncThread(i3, i6, i7, false);
    }

    public static PAGSurface MakeOffscreen(int i3, int i6) {
        long jSetupOffscreen = SetupOffscreen(i3, i6);
        if (jSetupOffscreen == 0) {
            return null;
        }
        return new PAGSurface(jSetupOffscreen);
    }

    private static native long SetupFromSurfaceWithGLContext(Surface surface, long j2);

    public static native long SetupFromTexture(int i3, int i6, int i7, boolean z4, boolean z6);

    private static native long SetupOffscreen(int i3, int i6);

    private void a() {
        Surface surface;
        if (!this.f9718b || (surface = this.f9717a) == null) {
            return;
        }
        surface.release();
    }

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean clearAll();

    public native boolean copyPixelsTo(Bitmap bitmap);

    public void finalize() {
        a();
        nativeFinalize();
    }

    public native void freeCache();

    public native int height();

    public Bitmap makeSnapshot() {
        Pair pairA = a.a(width(), height(), true);
        if (pairA.first == null) {
            return null;
        }
        Object obj = pairA.second;
        if (obj != null && Build.VERSION.SDK_INT >= 26) {
            f.b(obj).close();
        }
        if (copyPixelsTo((Bitmap) pairA.first)) {
            return (Bitmap) pairA.first;
        }
        return null;
    }

    public void release() {
        freeCache();
        a();
        nativeRelease();
    }

    public native void updateSize();

    public native int width();

    public static PAGSurface FromSurface(Surface surface, EGLContext eGLContext) {
        if (surface == null) {
            return null;
        }
        long jSetupFromSurfaceWithGLContext = SetupFromSurfaceWithGLContext(surface, (eGLContext == null || eGLContext == EGL14.EGL_NO_CONTEXT) ? 0L : eGLContext.getNativeHandle());
        if (jSetupFromSurfaceWithGLContext == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromSurfaceWithGLContext);
        pAGSurface.f9717a = surface;
        return pAGSurface;
    }

    public static PAGSurface FromSurfaceTexture(SurfaceTexture surfaceTexture, EGLContext eGLContext) {
        if (surfaceTexture == null) {
            return null;
        }
        PAGSurface pAGSurfaceFromSurface = FromSurface(new Surface(surfaceTexture), eGLContext);
        if (pAGSurfaceFromSurface != null) {
            pAGSurfaceFromSurface.f9718b = true;
        }
        return pAGSurfaceFromSurface;
    }

    public static PAGSurface FromTexture(int i3, int i6, int i7, boolean z4) {
        long jSetupFromTexture = SetupFromTexture(i3, i6, i7, z4, false);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.f9719c = i3;
        return pAGSurface;
    }

    public static PAGSurface FromTextureForAsyncThread(int i3, int i6, int i7, boolean z4) {
        long jSetupFromTexture = SetupFromTexture(i3, i6, i7, z4, true);
        if (jSetupFromTexture == 0) {
            return null;
        }
        PAGSurface pAGSurface = new PAGSurface(jSetupFromTexture);
        pAGSurface.f9719c = i3;
        return pAGSurface;
    }
}
