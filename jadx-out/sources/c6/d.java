package c6;

import android.os.Build;
import android.util.Log;
import androidx.appcompat.widget.e3;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.security.cert.X509Certificate;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes.dex */
public class d extends i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f2917c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Method f2918d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Method f2919e;
    public final Method f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Method f2920g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final e3 f2921h;

    public d(Class cls, Method method, Method method2, Method method3, Method method4) throws NoSuchMethodException {
        Method method5;
        Method method6;
        Method method7 = null;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method8 = cls2.getMethod("get", null);
            method6 = cls2.getMethod("open", String.class);
            method5 = cls2.getMethod("warnIfOpen", null);
            method7 = method8;
        } catch (Exception unused) {
            method5 = null;
            method6 = null;
        }
        e3 e3Var = new e3();
        e3Var.f766a = method7;
        e3Var.f767b = method6;
        e3Var.f768c = method5;
        this.f2921h = e3Var;
        this.f2917c = cls;
        this.f2918d = method;
        this.f2919e = method2;
        this.f = method3;
        this.f2920g = method4;
    }

    public static boolean o(Object obj, Class cls, String str) {
        try {
            return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", String.class).invoke(obj, str)).booleanValue();
        } catch (NoSuchMethodException unused) {
            try {
                return ((Boolean) cls.getMethod("isCleartextTrafficPermitted", null).invoke(obj, null)).booleanValue();
            } catch (NoSuchMethodException unused2) {
                return true;
            }
        }
    }

    @Override // c6.i
    public final o3.e c(X509TrustManager x509TrustManager) {
        try {
            Class<?> cls = Class.forName("android.net.http.X509TrustManagerExtensions");
            return new b(cls.getMethod("checkServerTrusted", X509Certificate[].class, String.class, String.class), cls.getConstructor(X509TrustManager.class).newInstance(x509TrustManager));
        } catch (Exception unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // c6.i
    public final e6.d d(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new c(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return new e6.b(x509TrustManager.getAcceptedIssuers());
        }
    }

    @Override // c6.i
    public void g(SSLSocket sSLSocket, String str, List list) {
        if (this.f2917c.isInstance(sSLSocket)) {
            if (str != null) {
                try {
                    this.f2918d.invoke(sSLSocket, Boolean.TRUE);
                    this.f2919e.invoke(sSLSocket, str);
                } catch (IllegalAccessException e7) {
                    e = e7;
                    throw new AssertionError(e);
                } catch (InvocationTargetException e8) {
                    e = e8;
                    throw new AssertionError(e);
                }
            }
            this.f2920g.invoke(sSLSocket, i.e(list));
        }
    }

    @Override // c6.i
    public final void h(Socket socket, InetSocketAddress inetSocketAddress, int i3) throws IOException {
        try {
            socket.connect(inetSocketAddress, i3);
        } catch (AssertionError e7) {
            if (!w5.c.m(e7)) {
                throw e7;
            }
            throw new IOException(e7);
        } catch (ClassCastException e8) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e8;
            }
            throw new IOException("Exception in connect", e8);
        }
    }

    @Override // c6.i
    public final SSLContext i() {
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e7) {
            throw new IllegalStateException("No TLS provider", e7);
        }
    }

    @Override // c6.i
    public String j(SSLSocket sSLSocket) {
        if (this.f2917c.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.f.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, StandardCharsets.UTF_8);
                }
            } catch (IllegalAccessException | InvocationTargetException e7) {
                throw new AssertionError(e7);
            }
        }
        return null;
    }

    @Override // c6.i
    public final Object k() {
        e3 e3Var = this.f2921h;
        Method method = e3Var.f766a;
        if (method != null) {
            try {
                Object objInvoke = method.invoke(null, null);
                e3Var.f767b.invoke(objInvoke, "response.body().close()");
                return objInvoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // c6.i
    public final boolean l(String str) {
        try {
            Class<?> cls = Class.forName("android.security.NetworkSecurityPolicy");
            return o(cls.getMethod("getInstance", null).invoke(null, null), cls, str);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return true;
        } catch (IllegalAccessException e7) {
            e = e7;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (IllegalArgumentException e8) {
            e = e8;
            throw new AssertionError("unable to determine cleartext support", e);
        } catch (InvocationTargetException e9) {
            e = e9;
            throw new AssertionError("unable to determine cleartext support", e);
        }
    }

    @Override // c6.i
    public final void m(int i3, String str, Throwable th) {
        int iMin;
        int i6 = i3 != 5 ? 3 : 5;
        if (th != null) {
            str = str + '\n' + Log.getStackTraceString(th);
        }
        int length = str.length();
        int i7 = 0;
        while (i7 < length) {
            int iIndexOf = str.indexOf(10, i7);
            if (iIndexOf == -1) {
                iIndexOf = length;
            }
            while (true) {
                iMin = Math.min(iIndexOf, i7 + 4000);
                Log.println(i6, "OkHttp", str.substring(i7, iMin));
                if (iMin >= iIndexOf) {
                    break;
                } else {
                    i7 = iMin;
                }
            }
            i7 = iMin + 1;
        }
    }

    @Override // c6.i
    public final void n(Object obj, String str) {
        e3 e3Var = this.f2921h;
        e3Var.getClass();
        if (obj != null) {
            try {
                e3Var.f768c.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        m(5, str, null);
    }
}
