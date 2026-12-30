package org.libpag;

import java.nio.ByteBuffer;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGImageLayer extends PAGLayer {
    static {
        e.a("pag");
        nativeInit();
    }

    public PAGImageLayer(long j2) {
        super(j2);
    }

    public static PAGImageLayer Make(int i3, int i6, long j2) {
        long jNativeMake = nativeMake(i3, i6, j2);
        if (jNativeMake == 0) {
            return null;
        }
        return new PAGImageLayer(jNativeMake);
    }

    private static native void nativeInit();

    private static native long nativeMake(int i3, int i6, long j2);

    private native void replaceImage(long j2);

    private native void setImage(long j2);

    public native long contentDuration();

    public native PAGVideoRange[] getVideoRanges();

    public native ByteBuffer imageBytes();

    public void replaceImage(PAGImage pAGImage) {
        replaceImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }

    public void setImage(PAGImage pAGImage) {
        setImage(pAGImage == null ? 0L : pAGImage.nativeContext);
    }
}
