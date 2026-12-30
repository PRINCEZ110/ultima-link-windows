package j1;

import android.util.Log;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f8842d = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f8843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Lock f8844b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public FileChannel f8845c;

    public a(File file, String str) {
        Lock lock;
        this.f8843a = file != null ? new File(file, str.concat(".lck")) : null;
        HashMap map = f8842d;
        synchronized (map) {
            try {
                Object reentrantLock = map.get(str);
                if (reentrantLock == null) {
                    reentrantLock = new ReentrantLock();
                    map.put(str, reentrantLock);
                }
                lock = (Lock) reentrantLock;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f8844b = lock;
    }

    public final void a(boolean z4) {
        this.f8844b.lock();
        if (z4) {
            File file = this.f8843a;
            try {
                if (file == null) {
                    throw new IOException("No lock directory was provided.");
                }
                File parentFile = file.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                FileChannel channel = new FileOutputStream(file).getChannel();
                channel.lock();
                this.f8845c = channel;
            } catch (IOException e7) {
                this.f8845c = null;
                Log.w("SupportSQLiteLock", "Unable to grab file lock.", e7);
            }
        }
    }

    public final void b() {
        try {
            FileChannel fileChannel = this.f8845c;
            if (fileChannel != null) {
                fileChannel.close();
            }
        } catch (IOException unused) {
        }
        this.f8844b.unlock();
    }
}
