package okhttp3;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TlsVersion f9525a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f9526b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List f9527c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f9528d;

    public n(TlsVersion tlsVersion, h hVar, List list, List list2) {
        this.f9525a = tlsVersion;
        this.f9526b = hVar;
        this.f9527c = list;
        this.f9528d = list2;
    }

    public static n a(SSLSession sSLSession) throws IOException {
        Certificate[] peerCertificates;
        String cipherSuite = sSLSession.getCipherSuite();
        if (cipherSuite == null) {
            throw new IllegalStateException("cipherSuite == null");
        }
        if ("SSL_NULL_WITH_NULL_NULL".equals(cipherSuite)) {
            throw new IOException("cipherSuite == SSL_NULL_WITH_NULL_NULL");
        }
        h hVarA = h.a(cipherSuite);
        String protocol = sSLSession.getProtocol();
        if (protocol == null) {
            throw new IllegalStateException("tlsVersion == null");
        }
        if ("NONE".equals(protocol)) {
            throw new IOException("tlsVersion == NONE");
        }
        TlsVersion tlsVersionA = TlsVersion.a(protocol);
        try {
            peerCertificates = sSLSession.getPeerCertificates();
        } catch (SSLPeerUnverifiedException unused) {
            peerCertificates = null;
        }
        List listK = peerCertificates != null ? w5.c.k(peerCertificates) : Collections.EMPTY_LIST;
        Certificate[] localCertificates = sSLSession.getLocalCertificates();
        return new n(tlsVersionA, hVarA, listK, localCertificates != null ? w5.c.k(localCertificates) : Collections.EMPTY_LIST);
    }

    public static ArrayList b(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Certificate certificate = (Certificate) it.next();
            if (certificate instanceof X509Certificate) {
                arrayList.add(String.valueOf(((X509Certificate) certificate).getSubjectDN()));
            } else {
                arrayList.add(certificate.getType());
            }
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f9525a.equals(nVar.f9525a) && this.f9526b.equals(nVar.f9526b) && this.f9527c.equals(nVar.f9527c) && this.f9528d.equals(nVar.f9528d);
    }

    public final int hashCode() {
        return this.f9528d.hashCode() + ((this.f9527c.hashCode() + ((this.f9526b.hashCode() + ((this.f9525a.hashCode() + 527) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Handshake{tlsVersion=" + this.f9525a + " cipherSuite=" + this.f9526b + " peerCertificates=" + b(this.f9527c) + " localCertificates=" + b(this.f9528d) + '}';
    }
}
