package o2;

import a0.f;
import a3.n;
import android.app.Activity;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.util.Log;
import c0.e;
import com.umeng.analytics.pro.bg;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final File f9393a = new File("/sdcard/codeLocator");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f9394b = {"android.permission.READ_EXTERNAL_STORAGE", "android.permission.WRITE_EXTERNAL_STORAGE"};

    public static boolean a(File file) {
        if (Build.VERSION.SDK_INT < 29) {
            return false;
        }
        try {
            Cursor cursorQuery = i2.c.e().getContentResolver().query(MediaStore.Downloads.EXTERNAL_CONTENT_URI, null, null, null, null);
            byte[] bArr = null;
            if (cursorQuery != null && cursorQuery.moveToFirst()) {
                do {
                    String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                    if (string != null && string.contains(file.getName())) {
                        i2.c.e().getContentResolver().delete(ContentUris.withAppendedId(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(bg.f7146d))), null, null);
                    }
                } while (cursorQuery.moveToNext());
                cursorQuery.close();
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("_display_name", file.getName());
            Uri uriInsert = i2.c.e().getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
            if (uriInsert == null) {
                return false;
            }
            OutputStream outputStreamOpenOutputStream = i2.c.e().getContentResolver().openOutputStream(uriInsert);
            if (outputStreamOpenOutputStream == null) {
                return true;
            }
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                byte[] bArr2 = new byte[(int) file.length()];
                fileInputStream.read(bArr2);
                fileInputStream.close();
                bArr = bArr2;
            } catch (IOException unused) {
            }
            outputStreamOpenOutputStream.write(bArr);
            outputStreamOpenOutputStream.flush();
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th) {
            Log.d("CodeLocator", "写文件异常, 错误信息: " + th);
            return false;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0092 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.io.File b(java.io.File r10, java.io.File r11) throws java.lang.Throwable {
        /*
            java.lang.String r1 = "Copy file failed, "
            java.lang.String r2 = "/sdcard/Download/"
            r3 = 0
            boolean r0 = r11.exists()     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L14
            if (r0 == 0) goto L18
            r11.delete()     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L14
            goto L18
        Lf:
            r0 = move-exception
            r10 = r0
            r4 = r3
            goto L94
        L14:
            r0 = move-exception
            r11 = r0
            r4 = r3
            goto L4d
        L18:
            r11.createNewFile()     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L14
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L14
            r0.<init>(r10)     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L14
            java.nio.channels.FileChannel r5 = r0.getChannel()     // Catch: java.lang.Throwable -> Lf java.lang.Exception -> L14
            java.io.FileOutputStream r0 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            r0.<init>(r11)     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            java.nio.channels.FileChannel r4 = r0.getChannel()     // Catch: java.lang.Throwable -> L45 java.lang.Exception -> L49
            long r8 = r5.size()     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L41
            r6 = 0
            r4.transferFrom(r5, r6, r8)     // Catch: java.lang.Throwable -> L3d java.lang.Exception -> L41
            r5.close()     // Catch: java.io.IOException -> L3c
            r4.close()     // Catch: java.io.IOException -> L3c
        L3c:
            return r11
        L3d:
            r0 = move-exception
            r10 = r0
        L3f:
            r3 = r5
            goto L94
        L41:
            r0 = move-exception
            r11 = r0
        L43:
            r3 = r5
            goto L4d
        L45:
            r0 = move-exception
            r10 = r0
            r4 = r3
            goto L3f
        L49:
            r0 = move-exception
            r11 = r0
            r4 = r3
            goto L43
        L4d:
            boolean r0 = a(r10)     // Catch: java.lang.Throwable -> L75
            if (r0 == 0) goto L8c
            java.io.File r0 = new java.io.File     // Catch: java.lang.Throwable -> L75
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L75
            r5.<init>(r2)     // Catch: java.lang.Throwable -> L75
            java.lang.String r10 = r10.getName()     // Catch: java.lang.Throwable -> L75
            r5.append(r10)     // Catch: java.lang.Throwable -> L75
            java.lang.String r10 = r5.toString()     // Catch: java.lang.Throwable -> L75
            r0.<init>(r10)     // Catch: java.lang.Throwable -> L75
            boolean r10 = r0.exists()     // Catch: java.lang.Throwable -> L75
            if (r10 == 0) goto L8c
            r3.close()     // Catch: java.io.IOException -> L74
            r4.close()     // Catch: java.io.IOException -> L74
        L74:
            return r0
        L75:
            r0 = move-exception
            r10 = r0
            java.lang.String r0 = "CodeLocator"
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L92
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L92
            java.lang.String r10 = android.util.Log.getStackTraceString(r10)     // Catch: java.lang.Throwable -> L92
            r2.append(r10)     // Catch: java.lang.Throwable -> L92
            java.lang.String r10 = r2.toString()     // Catch: java.lang.Throwable -> L92
            android.util.Log.d(r0, r10)     // Catch: java.lang.Throwable -> L92
        L8c:
            java.lang.RuntimeException r10 = new java.lang.RuntimeException     // Catch: java.lang.Throwable -> L92
            r10.<init>(r11)     // Catch: java.lang.Throwable -> L92
            throw r10     // Catch: java.lang.Throwable -> L92
        L92:
            r0 = move-exception
            r10 = r0
        L94:
            r3.close()     // Catch: java.io.IOException -> L9a
            r4.close()     // Catch: java.io.IOException -> L9a
        L9a:
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: o2.b.b(java.io.File, java.io.File):java.io.File");
    }

    public static boolean c(File file) {
        if (file != null && file.exists()) {
            if (file.isDirectory()) {
                boolean z4 = true;
                for (File file2 : file.listFiles()) {
                    z4 = c(file2) && z4;
                }
                return file.delete() && z4;
            }
            if (file.delete()) {
                return true;
            }
        }
        return false;
    }

    public static File d(Context context, String str) {
        File file = new File(context.getExternalCacheDir(), n.m(new StringBuilder("codeLocator"), File.separator, str));
        if (Build.VERSION.SDK_INT < 30) {
            return file;
        }
        Activity activityE = i2.c.e();
        File file2 = f9393a;
        if (activityE != null) {
            try {
                if (e.a(activityE, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                    f.d(activityE, f9394b, 1);
                } else if (!file2.exists()) {
                    file2.mkdirs();
                }
            } catch (Exception e7) {
                n.t("文件权限异常 ", e7, "CodeLocator");
            }
        }
        return new File(file2, str);
    }

    public static String e(File file, String str) {
        try {
            if (file.exists()) {
                file.delete();
            }
            file.createNewFile();
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            fileOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
            fileOutputStream.flush();
            fileOutputStream.close();
            if (!file.exists() || file.length() <= 0) {
                return null;
            }
            return file.getAbsolutePath();
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT >= 29) {
                try {
                    Cursor cursorQuery = i2.c.e().getContentResolver().query(MediaStore.Downloads.EXTERNAL_CONTENT_URI, null, null, null, null);
                    if (cursorQuery != null && cursorQuery.moveToFirst()) {
                        do {
                            String string = cursorQuery.getString(cursorQuery.getColumnIndexOrThrow("_display_name"));
                            if (string != null && string.contains("codeLocator")) {
                                i2.c.e().getContentResolver().delete(ContentUris.withAppendedId(MediaStore.Downloads.EXTERNAL_CONTENT_URI, cursorQuery.getLong(cursorQuery.getColumnIndexOrThrow(bg.f7146d))), null, null);
                            }
                        } while (cursorQuery.moveToNext());
                        cursorQuery.close();
                    }
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_display_name", file.getName());
                    Uri uriInsert = i2.c.e().getContentResolver().insert(MediaStore.Downloads.EXTERNAL_CONTENT_URI, contentValues);
                    if (uriInsert != null) {
                        OutputStream outputStreamOpenOutputStream = i2.c.e().getContentResolver().openOutputStream(uriInsert);
                        if (outputStreamOpenOutputStream != null) {
                            outputStreamOpenOutputStream.write(str.getBytes(StandardCharsets.UTF_8));
                            outputStreamOpenOutputStream.flush();
                            outputStreamOpenOutputStream.close();
                        }
                        return "/sdcard/Download/" + file.getName();
                    }
                } catch (Throwable th2) {
                    Log.d("CodeLocator", "写文件异常, 错误信息: " + th2);
                }
            }
            Log.d("CodeLocator", "save content to " + file.getAbsolutePath() + " failed " + th);
            return null;
        }
    }
}
