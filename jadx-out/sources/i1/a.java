package i1;

import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.Closeable;

/* JADX INFO: loaded from: classes.dex */
public interface a extends Closeable {
    boolean B();

    void E();

    void F();

    Cursor M(String str);

    void g();

    void h();

    boolean isOpen();

    Cursor k(d dVar);

    void l(String str);

    e r(String str);

    Cursor v(d dVar, CancellationSignal cancellationSignal);

    boolean w();
}
