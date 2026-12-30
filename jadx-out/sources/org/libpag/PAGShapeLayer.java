package org.libpag;

import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGShapeLayer extends PAGLayer {
    static {
        e.a("pag");
        nativeInit();
    }

    public PAGShapeLayer(long j2) {
        super(j2);
    }

    private static native void nativeInit();
}
