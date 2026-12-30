package com.yscoco.lib.util;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.media.MediaMetadataRetriever;

/* JADX INFO: loaded from: classes.dex */
public class MusicUtil {
    private static final String TAG = "MusicUtil";

    public static String formatTime(long j2) {
        long j5 = j2 / 1000;
        long j6 = j5 % 60;
        if (j6 < 10) {
            return (j5 / 60) + ":0" + j6;
        }
        return (j5 / 60) + ":" + j6;
    }

    public static Bitmap getAlbumPicture(Context context, String str) {
        if (str == null) {
            return null;
        }
        try {
            MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
            mediaMetadataRetriever.setDataSource(str);
            byte[] embeddedPicture = mediaMetadataRetriever.getEmbeddedPicture();
            if (embeddedPicture == null) {
                return null;
            }
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(embeddedPicture, 0, embeddedPicture.length);
            int width = bitmapDecodeByteArray.getWidth();
            int height = bitmapDecodeByteArray.getHeight();
            Matrix matrix = new Matrix();
            matrix.postScale(120.0f / width, 120.0f / height);
            return Bitmap.createBitmap(bitmapDecodeByteArray, 0, 0, width, height, matrix, false);
        } catch (IllegalArgumentException e7) {
            LogUtil.error(TAG, e7.toString());
            return null;
        }
    }
}
