package y5;

import java.net.UnknownServiceException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
import okhttp3.j;
import okhttp3.l;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f11015a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f11016b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11017c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f11018d;

    public a(List list) {
        this.f11015a = list;
    }

    public final j a(SSLSocket sSLSocket) throws UnknownServiceException {
        boolean z4;
        j jVar;
        int i3 = this.f11016b;
        List list = this.f11015a;
        int size = list.size();
        while (true) {
            z4 = true;
            if (i3 >= size) {
                jVar = null;
                break;
            }
            jVar = (j) list.get(i3);
            if (jVar.a(sSLSocket)) {
                this.f11016b = i3 + 1;
                break;
            }
            i3++;
        }
        if (jVar == null) {
            throw new UnknownServiceException("Unable to find acceptable protocols. isFallback=" + this.f11018d + ", modes=" + list + ", supported protocols=" + Arrays.toString(sSLSocket.getEnabledProtocols()));
        }
        int i6 = this.f11016b;
        while (true) {
            if (i6 >= list.size()) {
                z4 = false;
                break;
            }
            if (((j) list.get(i6)).a(sSLSocket)) {
                break;
            }
            i6++;
        }
        this.f11017c = z4;
        l lVar = l.f9521c;
        boolean z6 = this.f11018d;
        lVar.getClass();
        String[] strArr = jVar.f9507d;
        String[] strArr2 = jVar.f9506c;
        String[] strArrL = strArr2 != null ? w5.c.l(okhttp3.h.f9469b, sSLSocket.getEnabledCipherSuites(), strArr2) : sSLSocket.getEnabledCipherSuites();
        String[] strArrL2 = strArr != null ? w5.c.l(w5.c.f10750i, sSLSocket.getEnabledProtocols(), strArr) : sSLSocket.getEnabledProtocols();
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        okhttp3.g gVar = okhttp3.h.f9469b;
        byte[] bArr = w5.c.f10743a;
        int length = supportedCipherSuites.length;
        int i7 = 0;
        while (true) {
            if (i7 >= length) {
                i7 = -1;
                break;
            }
            if (gVar.compare(supportedCipherSuites[i7], "TLS_FALLBACK_SCSV") == 0) {
                break;
            }
            i7++;
        }
        if (z6 && i7 != -1) {
            String str = supportedCipherSuites[i7];
            int length2 = strArrL.length;
            String[] strArr3 = new String[length2 + 1];
            System.arraycopy(strArrL, 0, strArr3, 0, strArrL.length);
            strArr3[length2] = str;
            strArrL = strArr3;
        }
        okhttp3.i iVar = new okhttp3.i();
        iVar.f9486a = jVar.f9504a;
        iVar.f9487b = strArr2;
        iVar.f9488c = strArr;
        iVar.f9489d = jVar.f9505b;
        iVar.a(strArrL);
        iVar.c(strArrL2);
        j jVar2 = new j(iVar);
        String[] strArr4 = jVar2.f9507d;
        if (strArr4 != null) {
            sSLSocket.setEnabledProtocols(strArr4);
        }
        String[] strArr5 = jVar2.f9506c;
        if (strArr5 != null) {
            sSLSocket.setEnabledCipherSuites(strArr5);
        }
        return jVar;
    }
}
