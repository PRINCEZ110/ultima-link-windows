package androidx.fragment.app;

import android.util.Log;
import java.io.Writer;

/* JADX INFO: loaded from: classes.dex */
public final class l1 extends Writer {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final StringBuilder f1790b = new StringBuilder(128);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1789a = "FragmentManager";

    public final void b() {
        StringBuilder sb = this.f1790b;
        if (sb.length() > 0) {
            Log.d(this.f1789a, sb.toString());
            sb.delete(0, sb.length());
        }
    }

    @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        b();
    }

    @Override // java.io.Writer, java.io.Flushable
    public final void flush() {
        b();
    }

    @Override // java.io.Writer
    public final void write(char[] cArr, int i3, int i6) {
        for (int i7 = 0; i7 < i6; i7++) {
            char c2 = cArr[i3 + i7];
            if (c2 == '\n') {
                b();
            } else {
                this.f1790b.append(c2);
            }
        }
    }
}
