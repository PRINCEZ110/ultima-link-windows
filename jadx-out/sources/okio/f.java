package okio;

import java.nio.channels.ReadableByteChannel;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes.dex */
public interface f extends s, ReadableByteChannel {
    String C(long j2);

    void I(long j2);

    long N();

    String O(Charset charset);

    int Q(k kVar);

    d i();

    ByteString j(long j2);

    byte readByte();

    int readInt();

    short readShort();

    boolean request(long j2);

    void skip(long j2);

    String u();
}
