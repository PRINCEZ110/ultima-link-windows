package com.yscoco.lib.util;

import android.content.Context;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class AssetUtil {
    /* JADX WARN: Code duplicated, block: B:50:0x005d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0067 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:63:? A[SYNTHETIC] */
    public static File getFile(Context context, String str) throws Throwable {
        InputStream inputStreamOpen;
        File file = new File(ContextUtil.getAppContext().getFilesDir(), str);
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            inputStreamOpen = context.getAssets().open(str);
            try {
                try {
                    fileOutputStreamOpenFileOutput = context.openFileOutput(file.getName(), 0);
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i3 = inputStreamOpen.read(bArr);
                        if (i3 == -1) {
                            break;
                        }
                        fileOutputStreamOpenFileOutput.write(bArr, 0, i3);
                    }
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e7) {
                            e7.printStackTrace();
                        }
                    }
                } catch (IOException e8) {
                    e = e8;
                    e.printStackTrace();
                    if (fileOutputStreamOpenFileOutput != null) {
                        try {
                            fileOutputStreamOpenFileOutput.close();
                        } catch (IOException e9) {
                            e9.printStackTrace();
                        }
                    }
                    if (inputStreamOpen != null) {
                    }
                    return file;
                }
            } catch (Throwable th) {
                th = th;
                if (fileOutputStreamOpenFileOutput != null) {
                    try {
                        fileOutputStreamOpenFileOutput.close();
                    } catch (IOException e10) {
                        e10.printStackTrace();
                    }
                }
                if (inputStreamOpen != null) {
                    throw th;
                }
                try {
                    inputStreamOpen.close();
                    throw th;
                } catch (IOException e11) {
                    e11.printStackTrace();
                    throw th;
                }
            }
        } catch (IOException e12) {
            e = e12;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            th = th2;
            inputStreamOpen = null;
            if (fileOutputStreamOpenFileOutput != null) {
                fileOutputStreamOpenFileOutput.close();
            }
            if (inputStreamOpen != null) {
                throw th;
            }
            inputStreamOpen.close();
            throw th;
        }
        try {
            inputStreamOpen.close();
        } catch (IOException e13) {
            e13.printStackTrace();
        }
        return file;
    }

    public static String getJson(String str, Context context) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(context.getAssets().open(str)));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
        } catch (IOException e7) {
            e7.printStackTrace();
        }
        return sb.toString();
    }
}
