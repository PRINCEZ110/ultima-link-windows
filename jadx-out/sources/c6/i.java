package c6;

import a3.n;
import android.os.Build;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.AccessControlException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Protocol;
import okhttp3.u;

/* JADX INFO: loaded from: classes.dex */
public class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final i f2931a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Logger f2932b;

    /* JADX WARN: Code duplicated, block: B:6:0x001c  */
    static {
        String property;
        h hVar;
        i iVar;
        e eVarO;
        int i3 = 0;
        i gVar = null;
        if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
            if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
                try {
                    try {
                        i3 = Build.VERSION.SDK_INT;
                    } catch (NoClassDefFoundError unused) {
                    }
                    if (i3 >= 29) {
                        Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                        iVar = new a(null, null, null, null, null);
                    } else {
                        iVar = null;
                    }
                } catch (ReflectiveOperationException unused2) {
                }
            } else {
                iVar = null;
            }
            if (iVar == null) {
                if ("Dalvik".equals(System.getProperty("java.vm.name"))) {
                    try {
                        Class.forName("com.android.org.conscrypt.SSLParametersImpl");
                        Class<?> cls = Class.forName("com.android.org.conscrypt.OpenSSLSocketImpl");
                        try {
                            gVar = new d(cls, cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE), cls.getMethod("setHostname", String.class), cls.getMethod("getAlpnSelectedProtocol", null), cls.getMethod("setAlpnProtocols", byte[].class));
                        } catch (NoSuchMethodException unused3) {
                            throw new IllegalStateException("Expected Android API level 21+ but was " + Build.VERSION.SDK_INT);
                        }
                    } catch (ClassNotFoundException unused4) {
                    }
                }
                if (gVar == null) {
                    throw new NullPointerException("No platform found on Android");
                }
            }
        } else {
            byte[] bArr = w5.c.f10743a;
            try {
                property = System.getProperty("okhttp.platform");
                if (property == null) {
                    property = null;
                }
            } catch (AccessControlException unused5) {
            }
            if (!("conscrypt".equals(property) ? true : "Conscrypt".equals(Security.getProviders()[0].getName())) || (eVarO = e.o()) == null) {
                try {
                    hVar = new h(SSLParameters.class.getMethod("setApplicationProtocols", String[].class), SSLSocket.class.getMethod("getApplicationProtocol", null));
                } catch (NoSuchMethodException unused6) {
                    hVar = null;
                }
                if (hVar != null) {
                    iVar = hVar;
                } else {
                    try {
                        Class<?> cls2 = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                        gVar = new g(cls2.getMethod("put", SSLSocket.class, Class.forName("org.eclipse.jetty.alpn.ALPN$Provider", true, null)), cls2.getMethod("get", SSLSocket.class), cls2.getMethod("remove", SSLSocket.class), Class.forName("org.eclipse.jetty.alpn.ALPN$ClientProvider", true, null), Class.forName("org.eclipse.jetty.alpn.ALPN$ServerProvider", true, null));
                    } catch (ClassNotFoundException | NoSuchMethodException unused7) {
                    }
                    iVar = gVar != null ? gVar : new i();
                }
            } else {
                iVar = eVarO;
            }
        }
        f2931a = iVar;
        f2932b = Logger.getLogger(u.class.getName());
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Protocol protocol = (Protocol) list.get(i3);
            if (protocol != Protocol.HTTP_1_0) {
                arrayList.add(protocol.toString());
            }
        }
        return arrayList;
    }

    public static byte[] e(List list) {
        okio.d dVar = new okio.d();
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            Protocol protocol = (Protocol) list.get(i3);
            if (protocol != Protocol.HTTP_1_0) {
                dVar.R(protocol.toString().length());
                String string = protocol.toString();
                dVar.V(0, string.length(), string);
            }
        }
        try {
            return dVar.t(dVar.f9635b);
        } catch (EOFException e7) {
            throw new AssertionError(e7);
        }
    }

    public o3.e c(X509TrustManager x509TrustManager) {
        return new e6.a(d(x509TrustManager));
    }

    public e6.d d(X509TrustManager x509TrustManager) {
        return new e6.b(x509TrustManager.getAcceptedIssuers());
    }

    public void h(Socket socket, InetSocketAddress inetSocketAddress, int i3) throws IOException {
        socket.connect(inetSocketAddress, i3);
    }

    public SSLContext i() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e7) {
            throw new IllegalStateException("No TLS provider", e7);
        }
    }

    public String j(SSLSocket sSLSocket) {
        return null;
    }

    public Object k() {
        if (f2932b.isLoggable(Level.FINE)) {
            return new Throwable("response.body().close()");
        }
        return null;
    }

    public boolean l(String str) {
        return true;
    }

    public void m(int i3, String str, Throwable th) {
        f2932b.log(i3 == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void n(Object obj, String str) {
        if (obj == null) {
            str = n.y(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        m(5, str, (Throwable) obj);
    }

    public final String toString() {
        return getClass().getSimpleName();
    }

    public void a(SSLSocket sSLSocket) {
    }

    public void f(SSLSocketFactory sSLSocketFactory) {
    }

    public void g(SSLSocket sSLSocket, String str, List list) {
    }
}
