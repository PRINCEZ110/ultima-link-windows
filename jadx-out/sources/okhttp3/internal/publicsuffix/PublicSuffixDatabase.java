package okhttp3.internal.publicsuffix;

import com.bluetrum.devicemanager.cmd.Command;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Logger;
import okio.b;
import okio.h;
import okio.j;
import okio.o;
import okio.u;

/* JADX INFO: loaded from: classes.dex */
public final class PublicSuffixDatabase {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final byte[] f9496e = {Command.COMMAND_FIND_DEVICE};
    public static final String[] f = new String[0];

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f9497g = {"*"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final PublicSuffixDatabase f9498h = new PublicSuffixDatabase();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f9499a = new AtomicBoolean(false);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CountDownLatch f9500b = new CountDownLatch(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public byte[] f9501c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public byte[] f9502d;

    public static String a(byte[] bArr, byte[][] bArr2, int i3) {
        int i6;
        boolean z4;
        int i7;
        int i8;
        int length = bArr.length;
        int i9 = 0;
        while (i9 < length) {
            int i10 = (i9 + length) / 2;
            while (i10 > -1 && bArr[i10] != 10) {
                i10--;
            }
            int i11 = i10 + 1;
            int i12 = 1;
            while (true) {
                i6 = i11 + i12;
                if (bArr[i6] == 10) {
                    break;
                }
                i12++;
            }
            int i13 = i6 - i11;
            int i14 = i3;
            boolean z6 = false;
            int i15 = 0;
            int i16 = 0;
            while (true) {
                if (z6) {
                    i7 = 46;
                    z4 = false;
                } else {
                    z4 = z6;
                    i7 = bArr2[i14][i15] & 255;
                }
                i8 = i7 - (bArr[i11 + i16] & 255);
                if (i8 == 0) {
                    i16++;
                    i15++;
                    if (i16 == i13) {
                        break;
                    }
                    if (bArr2[i14].length != i15) {
                        z6 = z4;
                    } else {
                        if (i14 == bArr2.length - 1) {
                            break;
                        }
                        i14++;
                        i15 = -1;
                        z6 = true;
                    }
                } else {
                    break;
                }
            }
            if (i8 >= 0) {
                if (i8 <= 0) {
                    int i17 = i13 - i16;
                    int length2 = bArr2[i14].length - i15;
                    while (true) {
                        i14++;
                        if (i14 >= bArr2.length) {
                            break;
                        }
                        length2 += bArr2[i14].length;
                    }
                    if (length2 >= i17) {
                        if (length2 <= i17) {
                            return new String(bArr, i11, i13, StandardCharsets.UTF_8);
                        }
                    }
                }
                i9 = i6 + 1;
            }
            length = i10;
        }
        return null;
    }

    public final void b() {
        InputStream resourceAsStream = PublicSuffixDatabase.class.getResourceAsStream("publicsuffixes.gz");
        if (resourceAsStream == null) {
            return;
        }
        Logger logger = j.f9646a;
        o oVar = new o(new h(new b(new u(), resourceAsStream)));
        try {
            byte[] bArr = new byte[oVar.readInt()];
            oVar.n(bArr);
            byte[] bArr2 = new byte[oVar.readInt()];
            oVar.n(bArr2);
            oVar.close();
            synchronized (this) {
                this.f9501c = bArr;
                this.f9502d = bArr2;
            }
            this.f9500b.countDown();
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                try {
                    oVar.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
                throw th2;
            }
        }
    }
}
