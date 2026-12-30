package org.libpag;

import android.graphics.Bitmap;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.util.Pair;
import o0.f;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGDecoder {
    private long nativeContext;

    static {
        e.a("pag");
        nativeInit();
    }

    private PAGDecoder(long j2) {
        this.nativeContext = j2;
    }

    public static PAGDecoder Make(PAGComposition pAGComposition) {
        return Make(pAGComposition, pAGComposition.frameRate(), 1.0f);
    }

    private static native long MakeFrom(PAGComposition pAGComposition, float f, float f3);

    private native void nativeFinalize();

    private static native void nativeInit();

    private native void nativeRelease();

    public native boolean checkFrameChanged(int i3);

    public native boolean copyFrameTo(Bitmap bitmap, int i3);

    public void finalize() {
        nativeFinalize();
    }

    public Bitmap frameAtIndex(int i3) {
        boolean zCopyFrameTo;
        Pair pairA = a.a(width(), height(), false);
        Object obj = pairA.first;
        if (obj == null) {
            return null;
        }
        Object obj2 = pairA.second;
        if (obj2 == null || Build.VERSION.SDK_INT < 26) {
            zCopyFrameTo = copyFrameTo((Bitmap) obj, i3);
        } else {
            zCopyFrameTo = readFrame(i3, f.b(obj2));
            f.b(pairA.second).close();
        }
        if (zCopyFrameTo) {
            return (Bitmap) pairA.first;
        }
        return null;
    }

    public native float frameRate();

    public native int height();

    public native int numFrames();

    public native boolean readFrame(int i3, HardwareBuffer hardwareBuffer);

    public void release() {
        nativeRelease();
    }

    public native int width();

    public static PAGDecoder Make(PAGComposition pAGComposition, float f, float f3) {
        long jMakeFrom = MakeFrom(pAGComposition, f, f3);
        if (jMakeFrom == 0) {
            return null;
        }
        return new PAGDecoder(jMakeFrom);
    }
}
