package okio;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public final class n extends InputStream {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f9657a;

    public n(o oVar) {
        this.f9657a = oVar;
    }

    @Override // java.io.InputStream
    public final int available() throws IOException {
        o oVar = this.f9657a;
        if (oVar.f9660c) {
            throw new IOException("closed");
        }
        return (int) Math.min(oVar.f9658a.f9635b, 2147483647L);
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f9657a.close();
    }

    @Override // java.io.InputStream
    public final int read() throws IOException {
        o oVar = this.f9657a;
        d dVar = oVar.f9658a;
        if (oVar.f9660c) {
            throw new IOException("closed");
        }
        if (dVar.f9635b == 0 && oVar.f9659b.y(8192L, dVar) == -1) {
            return -1;
        }
        return dVar.readByte() & 255;
    }

    public final String toString() {
        return this.f9657a + ".inputStream()";
    }

    @Override // java.io.InputStream
    public final int read(byte[] bArr, int i3, int i6) throws IOException {
        o oVar = this.f9657a;
        d dVar = oVar.f9658a;
        if (!oVar.f9660c) {
            v.a(bArr.length, i3, i6);
            if (dVar.f9635b == 0 && oVar.f9659b.y(8192L, dVar) == -1) {
                return -1;
            }
            return dVar.read(bArr, i3, i6);
        }
        throw new IOException("closed");
    }
}
