package okhttp3;

import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLPeerUnverifiedException;
import okio.ByteString;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f9466c = new f(new LinkedHashSet(new ArrayList()), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f9467a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o3.e f9468b;

    public f(LinkedHashSet linkedHashSet, o3.e eVar) {
        this.f9467a = linkedHashSet;
        this.f9468b = eVar;
    }

    public static String b(X509Certificate x509Certificate) {
        if (x509Certificate == null) {
            throw new IllegalArgumentException("Certificate pinning requires X509 certificates");
        }
        return "sha256/" + ByteString.i(x509Certificate.getPublicKey().getEncoded()).d("SHA-256").a();
    }

    public final void a(String str, List list) throws SSLPeerUnverifiedException {
        List list2 = Collections.EMPTY_LIST;
        Iterator it = this.f9467a.iterator();
        if (it.hasNext()) {
            throw a3.n.d(it);
        }
        if (list2.isEmpty()) {
            return;
        }
        o3.e eVar = this.f9468b;
        if (eVar != null) {
            list = eVar.b(str, list);
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (list2.size() > 0) {
                list2.get(0).getClass();
                throw new ClassCastException();
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        int size2 = list.size();
        for (int i6 = 0; i6 < size2; i6++) {
            X509Certificate x509Certificate = (X509Certificate) list.get(i6);
            sb.append("\n    ");
            sb.append(b(x509Certificate));
            sb.append(": ");
            sb.append(x509Certificate.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        int size3 = list2.size();
        for (int i7 = 0; i7 < size3; i7++) {
            if (list2.get(i7) != null) {
                throw new ClassCastException();
            }
            sb.append("\n    null");
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return Objects.equals(this.f9468b, fVar.f9468b) && this.f9467a.equals(fVar.f9467a);
    }

    public final int hashCode() {
        return this.f9467a.hashCode() + (Objects.hashCode(this.f9468b) * 31);
    }
}
