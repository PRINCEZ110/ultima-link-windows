package okio;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Charset f9674a = Charset.forName("UTF-8");

    public static void a(long j2, long j5, long j6) {
        if ((j5 | j6) < 0 || j5 > j2 || j2 - j5 < j6) {
            throw new ArrayIndexOutOfBoundsException("size=" + j2 + " offset=" + j5 + " byteCount=" + j6);
        }
    }
}
