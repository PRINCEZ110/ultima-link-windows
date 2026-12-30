package org.libpag;

import android.content.Context;
import android.os.Environment;
import java.io.File;
import o3.e;

/* JADX INFO: loaded from: classes.dex */
public class PAGDiskCache {
    static {
        e.a("pag");
    }

    private static String GetCacheDir() {
        Context context = e.f9412c;
        if (context == null) {
            return "";
        }
        File externalCacheDir = ("mounted".equals(Environment.getExternalStorageState()) || !Environment.isExternalStorageRemovable()) ? context.getExternalCacheDir() : null;
        if (externalCacheDir == null) {
            externalCacheDir = context.getCacheDir();
        }
        return externalCacheDir == null ? "" : externalCacheDir.getPath();
    }

    public static native long MaxDiskSize();

    public static native byte[] ReadFile(String str);

    public static native void RemoveAll();

    public static native void SetMaxDiskSize(long j2);

    public static native boolean WriteFile(String str, byte[] bArr);
}
