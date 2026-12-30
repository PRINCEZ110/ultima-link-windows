package okio;

import java.nio.channels.WritableByteChannel;

/* JADX INFO: loaded from: classes.dex */
public interface e extends r, WritableByteChannel {
    e J(String str);

    e a(long j2);

    @Override // okio.r, java.io.Flushable
    void flush();

    e write(byte[] bArr);

    e writeByte(int i3);

    e writeInt(int i3);

    e writeShort(int i3);
}
