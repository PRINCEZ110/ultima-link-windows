package org.libpag;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.util.Pair;

/* JADX INFO: loaded from: classes.dex */
abstract class a {
    public static Pair a(int i3, int i6, boolean z4) {
        Bitmap bitmapWrapHardwareBuffer;
        if (i3 == 0 || i6 == 0) {
            return Pair.create(null, null);
        }
        int i7 = Build.VERSION.SDK_INT;
        if (i7 >= 30 || (!z4 && i7 >= 29)) {
            HardwareBuffer hardwareBufferA = a(i3, i6);
            if (hardwareBufferA != null) {
                try {
                    bitmapWrapHardwareBuffer = Bitmap.wrapHardwareBuffer(hardwareBufferA, ColorSpace.get(ColorSpace.Named.SRGB));
                } catch (Exception e7) {
                    e7.printStackTrace();
                    bitmapWrapHardwareBuffer = null;
                }
            } else {
                bitmapWrapHardwareBuffer = null;
            }
            if (bitmapWrapHardwareBuffer != null) {
                return Pair.create(bitmapWrapHardwareBuffer, hardwareBufferA);
            }
        }
        return Pair.create(Bitmap.createBitmap(i3, i6, Bitmap.Config.ARGB_8888), null);
    }

    private static HardwareBuffer a(int i3, int i6) {
        if (i3 <= 0 || i6 <= 0 || Build.VERSION.SDK_INT < 26) {
            return null;
        }
        try {
            return HardwareBuffer.create(i3, i6, 1, 1, 819L);
        } catch (Exception e7) {
            e7.printStackTrace();
            return null;
        }
    }
}
