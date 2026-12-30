package org.libpag;

import o3.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class VideoDecoder {
    static {
        e.a("pag");
    }

    public static native void RegisterSoftwareDecoderFactory(long j2);

    public static native void SetMaxHardwareDecoderCount(int i3);
}
