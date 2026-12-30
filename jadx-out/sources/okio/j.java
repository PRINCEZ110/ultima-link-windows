package okio;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Logger f9646a = Logger.getLogger(j.class.getName());

    public static a a(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getOutputStream() == null) {
            throw new IOException("socket's output stream == null");
        }
        b6.u uVar = new b6.u(1, socket);
        OutputStream outputStream = socket.getOutputStream();
        if (outputStream != null) {
            return new a(uVar, new a(uVar, outputStream, 1), 0);
        }
        throw new IllegalArgumentException("out == null");
    }

    public static b b(Socket socket) throws IOException {
        if (socket == null) {
            throw new IllegalArgumentException("socket == null");
        }
        if (socket.getInputStream() == null) {
            throw new IOException("socket's input stream == null");
        }
        b6.u uVar = new b6.u(1, socket);
        InputStream inputStream = socket.getInputStream();
        if (inputStream != null) {
            return new b(uVar, new b(uVar, inputStream));
        }
        throw new IllegalArgumentException("in == null");
    }
}
