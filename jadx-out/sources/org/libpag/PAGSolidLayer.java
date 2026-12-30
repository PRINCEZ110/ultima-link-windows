package org.libpag;

import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGSolidLayer extends PAGLayer {
    static {
        e.a("pag");
        nativeInit();
    }

    public PAGSolidLayer(long j2) {
        super(j2);
    }

    private static native void nativeInit();

    public native void setSolidColor(int i3);

    public native int solidColor();
}
