package d1;

import a3.n;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.AssetManager;
import android.os.Build;
import android.util.Log;
import com.jieli.bluetooth.bean.message.MessageInfo;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.concurrent.Executor;
import java.util.zip.DataFormatException;
import java.util.zip.Deflater;
import java.util.zip.DeflaterOutputStream;
import java.util.zip.Inflater;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z2.e f8306a = new z2.e(12);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final byte[] f8307b = {48, 49, 53, 0};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f8308c = {48, 49, 48, 0};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final byte[] f8309d = {48, 48, 57, 0};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f8310e = {48, 48, 53, 0};
    public static final byte[] f = {48, 48, 49, 0};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final byte[] f8311g = {48, 48, 49, 0};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final byte[] f8312h = {48, 48, 50, 0};

    public static byte[] a(byte[] bArr) {
        Deflater deflater = new Deflater(1);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            DeflaterOutputStream deflaterOutputStream = new DeflaterOutputStream(byteArrayOutputStream, deflater);
            try {
                deflaterOutputStream.write(bArr);
                deflaterOutputStream.close();
                deflater.end();
                return byteArrayOutputStream.toByteArray();
            } catch (Throwable th) {
                try {
                    deflaterOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (Throwable th3) {
            deflater.end();
            throw th3;
        }
    }

    public static boolean b(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z4 = true;
        for (File file2 : fileArrListFiles) {
            z4 = b(file2) && z4;
        }
        return z4;
    }

    public static void c(PackageInfo packageInfo, File file) {
        try {
            DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(new File(file, "profileinstaller_profileWrittenFor_lastUpdateTime.dat")));
            try {
                dataOutputStream.writeLong(packageInfo.lastUpdateTime);
                dataOutputStream.close();
            } catch (Throwable th) {
                try {
                    dataOutputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } catch (IOException unused) {
        }
    }

    public static byte[] d(InputStream inputStream, int i3) throws IOException {
        byte[] bArr = new byte[i3];
        int i6 = 0;
        while (i6 < i3) {
            int i7 = inputStream.read(bArr, i6, i3 - i6);
            if (i7 < 0) {
                throw new IllegalStateException(n.e(i3, "Not enough bytes to read: "));
            }
            i6 += i7;
        }
        return bArr;
    }

    public static byte[] e(FileInputStream fileInputStream, int i3, int i6) {
        Inflater inflater = new Inflater();
        try {
            byte[] bArr = new byte[i6];
            byte[] bArr2 = new byte[2048];
            int i7 = 0;
            int iInflate = 0;
            while (!inflater.finished() && !inflater.needsDictionary() && i7 < i3) {
                int i8 = fileInputStream.read(bArr2);
                if (i8 < 0) {
                    throw new IllegalStateException("Invalid zip data. Stream ended after $totalBytesRead bytes. Expected " + i3 + " bytes");
                }
                inflater.setInput(bArr2, 0, i8);
                try {
                    iInflate += inflater.inflate(bArr, iInflate, i6 - iInflate);
                    i7 += i8;
                } catch (DataFormatException e7) {
                    throw new IllegalStateException(e7.getMessage());
                }
            }
            if (i7 == i3) {
                if (!inflater.finished()) {
                    throw new IllegalStateException("Inflater did not finish");
                }
                inflater.end();
                return bArr;
            }
            throw new IllegalStateException("Didn't read enough bytes during decompression. expected=" + i3 + " actual=" + i7);
        } catch (Throwable th) {
            inflater.end();
            throw th;
        }
    }

    public static long f(InputStream inputStream, int i3) {
        byte[] bArrD = d(inputStream, i3);
        long j2 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            j2 += ((long) (bArrD[i6] & 255)) << (i6 * 8);
        }
        return j2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x017d A[Catch: all -> 0x017a, TRY_ENTER, TryCatch #12 {all -> 0x017a, blocks: (B:87:0x0159, B:89:0x0165, B:100:0x017d, B:101:0x0182), top: B:227:0x0159 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x018c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:108:0x018e A[Catch: IllegalStateException -> 0x0174, IOException -> 0x0176, FileNotFoundException -> 0x0178, TRY_LEAVE, TryCatch #26 {FileNotFoundException -> 0x0178, IOException -> 0x0176, IllegalStateException -> 0x0174, blocks: (B:85:0x0151, B:90:0x016f, B:108:0x018e, B:106:0x018b, B:105:0x0188), top: B:252:0x0151 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:125:0x01c7 A[Catch: all -> 0x01d5, TRY_LEAVE, TryCatch #29 {all -> 0x01d5, blocks: (B:123:0x01bb, B:125:0x01c7, B:134:0x01d8), top: B:243:0x01bb, outer: #28 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x01d8 A[Catch: all -> 0x01d5, TRY_ENTER, TRY_LEAVE, TryCatch #29 {all -> 0x01d5, blocks: (B:123:0x01bb, B:125:0x01c7, B:134:0x01d8), top: B:243:0x01bb, outer: #28 }] */
    /* JADX WARN: Code duplicated, block: B:145:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:149:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:150:0x0203  */
    /* JADX WARN: Code duplicated, block: B:158:0x021d A[Catch: all -> 0x023f, TRY_LEAVE, TryCatch #15 {all -> 0x023f, blocks: (B:155:0x0215, B:156:0x0217, B:158:0x021d), top: B:226:0x0215 }] */
    /* JADX WARN: Code duplicated, block: B:199:0x026c  */
    /* JADX WARN: Code duplicated, block: B:204:0x0276  */
    /* JADX WARN: Code duplicated, block: B:209:0x0280  */
    /* JADX WARN: Code duplicated, block: B:227:0x0159 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:248:0x0207 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x01b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x0151 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x0222 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0165 A[Catch: all -> 0x017a, TRY_LEAVE, TryCatch #12 {all -> 0x017a, blocks: (B:87:0x0159, B:89:0x0165, B:100:0x017d, B:101:0x0182), top: B:227:0x0159 }] */
    /* JADX WARN: Multi-variable type inference failed */
    public static void g(Context context, Executor executor, d dVar, boolean z4) {
        FileInputStream fileInputStreamA;
        char c2;
        b[] bVarArrG;
        d dVar2;
        b[] bVarArr;
        byte[] bArr;
        byte[] bArr2;
        boolean z6;
        ByteArrayInputStream byteArrayInputStream;
        FileOutputStream fileOutputStream;
        Throwable th;
        byte[] bArr3;
        int i3;
        boolean z7;
        ByteArrayOutputStream byteArrayOutputStream;
        int i6;
        a aVar;
        FileInputStream fileInputStreamA2;
        boolean z8;
        boolean z9;
        Context applicationContext = context.getApplicationContext();
        String packageName = applicationContext.getPackageName();
        ApplicationInfo applicationInfo = applicationContext.getApplicationInfo();
        AssetManager assets = applicationContext.getAssets();
        String name = new File(applicationInfo.sourceDir).getName();
        try {
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName, 0);
            File filesDir = context.getFilesDir();
            if (!z4) {
                File file = new File(filesDir, "profileinstaller_profileWrittenFor_lastUpdateTime.dat");
                if (file.exists()) {
                    try {
                        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
                        try {
                            long j2 = dataInputStream.readLong();
                            dataInputStream.close();
                            z9 = j2 == packageInfo.lastUpdateTime;
                            if (z9) {
                                dVar.q(2, null);
                            }
                        } catch (Throwable th2) {
                            try {
                                dataInputStream.close();
                                throw th2;
                            } catch (Throwable th3) {
                                th2.addSuppressed(th3);
                                throw th2;
                            }
                        }
                    } catch (IOException unused) {
                        z9 = false;
                    }
                } else {
                    z9 = false;
                }
                if (z9) {
                    Log.d("ProfileInstaller", "Skipping profile installation for " + context.getPackageName());
                    k.c(context, false);
                    return;
                }
            }
            Log.d("ProfileInstaller", "Installing profile for " + context.getPackageName());
            int i7 = Build.VERSION.SDK_INT;
            File file2 = new File(new File("/data/misc/profiles/cur/0", packageName), "primary.prof");
            a aVar2 = new a(assets, executor, dVar, name, file2);
            byte[] bArr4 = aVar2.f8292c;
            if (bArr4 != null) {
                if (file2.canWrite()) {
                    aVar2.f = true;
                    try {
                        fileInputStreamA = aVar2.a(assets, "dexopt/baseline.prof");
                    } catch (FileNotFoundException e7) {
                        dVar.q(6, e7);
                        fileInputStreamA = null;
                    } catch (IOException e8) {
                        dVar.q(7, e8);
                        fileInputStreamA = null;
                    }
                    byte[] bArr5 = androidx.profileinstaller.a.f1978a;
                    c2 = '\b';
                    try {
                        if (fileInputStreamA != null) {
                            try {
                                if (!Arrays.equals(bArr5, d(fileInputStreamA, 4))) {
                                    throw new IllegalStateException("Invalid magic");
                                }
                                bVarArrG = androidx.profileinstaller.a.g(fileInputStreamA, d(fileInputStreamA, 4), aVar2.f8294e);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e9) {
                                    dVar.q(7, e9);
                                }
                                aVar2.f8295g = bVarArrG;
                            } catch (IOException e10) {
                                dVar.q(7, e10);
                                try {
                                    fileInputStreamA.close();
                                } catch (IOException e11) {
                                    dVar.q(7, e11);
                                }
                                bVarArrG = null;
                            } catch (IllegalStateException e12) {
                                dVar.q(8, e12);
                                fileInputStreamA.close();
                                bVarArrG = null;
                            }
                        }
                        b[] bVarArr2 = aVar2.f8295g;
                        if (bVarArr2 != null && (i6 = Build.VERSION.SDK_INT) <= 33) {
                            if (i6 != 24 && i6 != 25) {
                                switch (i6) {
                                    case 31:
                                    case 32:
                                    case 33:
                                        fileInputStreamA2 = aVar2.a(assets, "dexopt/baseline.profm");
                                        if (fileInputStreamA2 == null) {
                                            if (fileInputStreamA2 != null) {
                                                fileInputStreamA2.close();
                                            }
                                            aVar = null;
                                        } else {
                                            if (Arrays.equals(androidx.profileinstaller.a.f1979b, d(fileInputStreamA2, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            aVar2.f8295g = androidx.profileinstaller.a.d(fileInputStreamA2, d(fileInputStreamA2, 4), bArr4, bVarArr2);
                                            fileInputStreamA2.close();
                                            aVar = aVar2;
                                        }
                                        if (aVar != null) {
                                            aVar2 = aVar;
                                            break;
                                        }
                                    default:
                                        dVar2 = aVar2.f8291b;
                                        bVarArr = aVar2.f8295g;
                                        bArr = aVar2.f8292c;
                                        if (bVarArr != null && bArr != null) {
                                            if (aVar2.f) {
                                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                            }
                                            try {
                                                byteArrayOutputStream = new ByteArrayOutputStream();
                                                try {
                                                    byteArrayOutputStream.write(bArr5);
                                                    byteArrayOutputStream.write(bArr);
                                                    if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr, bVarArr)) {
                                                        aVar2.f8296h = byteArrayOutputStream.toByteArray();
                                                        byteArrayOutputStream.close();
                                                        aVar2.f8295g = null;
                                                    } else {
                                                        dVar2.q(5, null);
                                                        aVar2.f8295g = null;
                                                        byteArrayOutputStream.close();
                                                    }
                                                } catch (Throwable th4) {
                                                    try {
                                                        byteArrayOutputStream.close();
                                                        throw th4;
                                                    } catch (Throwable th5) {
                                                        th4.addSuppressed(th5);
                                                        throw th4;
                                                    }
                                                }
                                            } catch (IOException e13) {
                                                dVar2.q(7, e13);
                                            } catch (IllegalStateException e14) {
                                                dVar2.q(8, e14);
                                            }
                                        }
                                        bArr2 = aVar2.f8296h;
                                        if (bArr2 != null) {
                                            z6 = false;
                                            c2 = 1;
                                        } else {
                                            try {
                                                if (aVar2.f) {
                                                    throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                                                }
                                                try {
                                                    try {
                                                        byteArrayInputStream = new ByteArrayInputStream(bArr2);
                                                        try {
                                                            fileOutputStream = new FileOutputStream(aVar2.f8293d);
                                                            try {
                                                                try {
                                                                    bArr3 = new byte[MessageInfo.LIMIT_TOTAL_LEN];
                                                                    while (true) {
                                                                        i3 = byteArrayInputStream.read(bArr3);
                                                                        if (i3 > 0) {
                                                                            fileOutputStream.write(bArr3, 0, i3);
                                                                        } else {
                                                                            c2 = 1;
                                                                            try {
                                                                                aVar2.b(1, null);
                                                                                fileOutputStream.close();
                                                                                byteArrayInputStream.close();
                                                                                aVar2.f8296h = null;
                                                                                aVar2.f8295g = null;
                                                                                z6 = true;
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                            }
                                                                        }
                                                                        th = th;
                                                                        try {
                                                                            fileOutputStream.close();
                                                                            throw th;
                                                                        } catch (Throwable th7) {
                                                                            th.addSuppressed(th7);
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    Throwable th9 = th;
                                                                    try {
                                                                        byteArrayInputStream.close();
                                                                        throw th9;
                                                                    } catch (Throwable th10) {
                                                                        th9.addSuppressed(th10);
                                                                        throw th9;
                                                                    }
                                                                }
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                            }
                                                        } catch (Throwable th12) {
                                                            th = th12;
                                                        }
                                                    } catch (FileNotFoundException e15) {
                                                        e = e15;
                                                        aVar2.b(6, e);
                                                        aVar2.f8296h = null;
                                                        aVar2.f8295g = null;
                                                        z6 = false;
                                                    } catch (IOException e16) {
                                                        e = e16;
                                                        aVar2.b(7, e);
                                                        aVar2.f8296h = null;
                                                        aVar2.f8295g = null;
                                                        z6 = false;
                                                    }
                                                } catch (FileNotFoundException e17) {
                                                    e = e17;
                                                    c2 = 1;
                                                    aVar2.b(6, e);
                                                    aVar2.f8296h = null;
                                                    aVar2.f8295g = null;
                                                    z6 = false;
                                                } catch (IOException e18) {
                                                    e = e18;
                                                    c2 = 1;
                                                    aVar2.b(7, e);
                                                    aVar2.f8296h = null;
                                                    aVar2.f8295g = null;
                                                    z6 = false;
                                                }
                                            } catch (Throwable th13) {
                                                aVar2.f8296h = null;
                                                aVar2.f8295g = null;
                                                throw th13;
                                            }
                                        }
                                        if (z6) {
                                            c(packageInfo, filesDir);
                                        }
                                        z7 = z6;
                                        break;
                                }
                            } else {
                                try {
                                    fileInputStreamA2 = aVar2.a(assets, "dexopt/baseline.profm");
                                    if (fileInputStreamA2 == null) {
                                        try {
                                            if (Arrays.equals(androidx.profileinstaller.a.f1979b, d(fileInputStreamA2, 4))) {
                                                throw new IllegalStateException("Invalid magic");
                                            }
                                            aVar2.f8295g = androidx.profileinstaller.a.d(fileInputStreamA2, d(fileInputStreamA2, 4), bArr4, bVarArr2);
                                            fileInputStreamA2.close();
                                            aVar = aVar2;
                                        } catch (Throwable th14) {
                                            try {
                                                fileInputStreamA2.close();
                                                throw th14;
                                            } catch (Throwable th15) {
                                                th14.addSuppressed(th15);
                                                throw th14;
                                            }
                                        }
                                    } else {
                                        if (fileInputStreamA2 != null) {
                                            fileInputStreamA2.close();
                                        }
                                        aVar = null;
                                    }
                                } catch (FileNotFoundException e19) {
                                    dVar.q(9, e19);
                                } catch (IOException e20) {
                                    dVar.q(7, e20);
                                } catch (IllegalStateException e21) {
                                    aVar2.f8295g = null;
                                    dVar.q(8, e21);
                                }
                                if (aVar != null) {
                                    aVar2 = aVar;
                                }
                            }
                        }
                        dVar2 = aVar2.f8291b;
                        bVarArr = aVar2.f8295g;
                        bArr = aVar2.f8292c;
                        if (bVarArr != null) {
                            if (aVar2.f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            byteArrayOutputStream.write(bArr5);
                            byteArrayOutputStream.write(bArr);
                            if (androidx.profileinstaller.a.i(byteArrayOutputStream, bArr, bVarArr)) {
                                dVar2.q(5, null);
                                aVar2.f8295g = null;
                                byteArrayOutputStream.close();
                            } else {
                                aVar2.f8296h = byteArrayOutputStream.toByteArray();
                                byteArrayOutputStream.close();
                                aVar2.f8295g = null;
                            }
                        }
                        bArr2 = aVar2.f8296h;
                        if (bArr2 != null) {
                            if (aVar2.f) {
                                throw new IllegalStateException("This device doesn't support aot. Did you call deviceSupportsAotProfile()?");
                            }
                            byteArrayInputStream = new ByteArrayInputStream(bArr2);
                            fileOutputStream = new FileOutputStream(aVar2.f8293d);
                            bArr3 = new byte[MessageInfo.LIMIT_TOTAL_LEN];
                            while (true) {
                                i3 = byteArrayInputStream.read(bArr3);
                                if (i3 > 0) {
                                    fileOutputStream.write(bArr3, 0, i3);
                                } else {
                                    c2 = 1;
                                    aVar2.b(1, null);
                                    fileOutputStream.close();
                                    byteArrayInputStream.close();
                                    aVar2.f8296h = null;
                                    aVar2.f8295g = null;
                                    z6 = true;
                                }
                                th = th;
                                fileOutputStream.close();
                                throw th;
                            }
                        }
                        z6 = false;
                        c2 = 1;
                        if (z6) {
                            c(packageInfo, filesDir);
                        }
                        z7 = z6;
                    } catch (Throwable th16) {
                        try {
                            fileInputStreamA.close();
                            throw th16;
                        } catch (IOException e22) {
                            dVar.q(7, e22);
                            throw th16;
                        }
                    }
                } else {
                    aVar2.b(4, null);
                }
                if (z7 || !z4) {
                    z8 = 0;
                } else {
                    z8 = c2;
                }
                k.c(context, z8);
            }
            aVar2.b(3, Integer.valueOf(i7));
            z7 = false;
            c2 = 1;
            if (z7) {
                z8 = 0;
            } else {
                z8 = 0;
            }
            k.c(context, z8);
        } catch (PackageManager.NameNotFoundException e23) {
            dVar.q(7, e23);
            k.c(context, false);
        }
    }

    public static void h(ByteArrayOutputStream byteArrayOutputStream, long j2, int i3) {
        byte[] bArr = new byte[i3];
        for (int i6 = 0; i6 < i3; i6++) {
            bArr[i6] = (byte) ((j2 >> (i6 * 8)) & 255);
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void i(ByteArrayOutputStream byteArrayOutputStream, int i3) {
        h(byteArrayOutputStream, i3, 2);
    }
}
