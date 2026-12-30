package d1;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8314a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f8315b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8316c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f8317d;

    public j(int i3, int i6, long j2, long j5) {
        this.f8314a = i3;
        this.f8315b = i6;
        this.f8316c = j2;
        this.f8317d = j5;
    }

    public static j a(File file) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new FileInputStream(file));
        try {
            j jVar = new j(dataInputStream.readInt(), dataInputStream.readInt(), dataInputStream.readLong(), dataInputStream.readLong());
            dataInputStream.close();
            return jVar;
        } catch (Throwable th) {
            try {
                dataInputStream.close();
                throw th;
            } catch (Throwable th2) {
                th.addSuppressed(th2);
                throw th;
            }
        }
    }

    public final void b(File file) throws IOException {
        file.delete();
        DataOutputStream dataOutputStream = new DataOutputStream(new FileOutputStream(file));
        try {
            dataOutputStream.writeInt(this.f8314a);
            dataOutputStream.writeInt(this.f8315b);
            dataOutputStream.writeLong(this.f8316c);
            dataOutputStream.writeLong(this.f8317d);
            dataOutputStream.close();
        } catch (Throwable th) {
            try {
                dataOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof j)) {
            j jVar = (j) obj;
            if (this.f8315b == jVar.f8315b && this.f8316c == jVar.f8316c && this.f8314a == jVar.f8314a && this.f8317d == jVar.f8317d) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.f8315b), Long.valueOf(this.f8316c), Integer.valueOf(this.f8314a), Long.valueOf(this.f8317d));
    }
}
