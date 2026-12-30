package okhttp3;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final j f9503e;
    public static final j f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f9504a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f9505b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f9506c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f9507d;

    static {
        h hVar = h.f9482q;
        h hVar2 = h.f9483r;
        h hVar3 = h.f9484s;
        h hVar4 = h.f9477k;
        h hVar5 = h.m;
        h hVar6 = h.f9478l;
        h hVar7 = h.f9479n;
        h hVar8 = h.f9481p;
        h hVar9 = h.f9480o;
        h[] hVarArr = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9};
        h[] hVarArr2 = {hVar, hVar2, hVar3, hVar4, hVar5, hVar6, hVar7, hVar8, hVar9, h.f9475i, h.f9476j, h.f9473g, h.f9474h, h.f9472e, h.f, h.f9471d};
        i iVar = new i(true);
        iVar.b(hVarArr);
        TlsVersion tlsVersion = TlsVersion.TLS_1_3;
        TlsVersion tlsVersion2 = TlsVersion.TLS_1_2;
        iVar.d(tlsVersion, tlsVersion2);
        iVar.f9489d = true;
        i iVar2 = new i(true);
        iVar2.b(hVarArr2);
        iVar2.d(tlsVersion, tlsVersion2);
        iVar2.f9489d = true;
        f9503e = new j(iVar2);
        i iVar3 = new i(true);
        iVar3.b(hVarArr2);
        iVar3.d(tlsVersion, tlsVersion2, TlsVersion.TLS_1_1, TlsVersion.TLS_1_0);
        iVar3.f9489d = true;
        f = new j(new i(false));
    }

    public j(i iVar) {
        this.f9504a = iVar.f9486a;
        this.f9506c = iVar.f9487b;
        this.f9507d = iVar.f9488c;
        this.f9505b = iVar.f9489d;
    }

    public final boolean a(SSLSocket sSLSocket) {
        if (!this.f9504a) {
            return false;
        }
        String[] strArr = this.f9507d;
        if (strArr != null && !w5.c.n(w5.c.f10750i, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.f9506c;
        return strArr2 == null || w5.c.n(h.f9469b, strArr2, sSLSocket.getEnabledCipherSuites());
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        j jVar = (j) obj;
        boolean z4 = jVar.f9504a;
        boolean z6 = this.f9504a;
        if (z6 != z4) {
            return false;
        }
        if (z6) {
            return Arrays.equals(this.f9506c, jVar.f9506c) && Arrays.equals(this.f9507d, jVar.f9507d) && this.f9505b == jVar.f9505b;
        }
        return true;
    }

    public final int hashCode() {
        if (this.f9504a) {
            return ((((527 + Arrays.hashCode(this.f9506c)) * 31) + Arrays.hashCode(this.f9507d)) * 31) + (!this.f9505b ? 1 : 0);
        }
        return 17;
    }

    public final String toString() {
        List listUnmodifiableList;
        if (!this.f9504a) {
            return "ConnectionSpec()";
        }
        StringBuilder sb = new StringBuilder("ConnectionSpec(cipherSuites=");
        List listUnmodifiableList2 = null;
        String[] strArr = this.f9506c;
        if (strArr != null) {
            ArrayList arrayList = new ArrayList(strArr.length);
            for (String str : strArr) {
                arrayList.add(h.a(str));
            }
            listUnmodifiableList = Collections.unmodifiableList(arrayList);
        } else {
            listUnmodifiableList = null;
        }
        sb.append(Objects.toString(listUnmodifiableList, "[all enabled]"));
        sb.append(", tlsVersions=");
        String[] strArr2 = this.f9507d;
        if (strArr2 != null) {
            ArrayList arrayList2 = new ArrayList(strArr2.length);
            for (String str2 : strArr2) {
                arrayList2.add(TlsVersion.a(str2));
            }
            listUnmodifiableList2 = Collections.unmodifiableList(arrayList2);
        }
        sb.append(Objects.toString(listUnmodifiableList2, "[all enabled]"));
        sb.append(", supportsTlsExtensions=");
        sb.append(this.f9505b);
        sb.append(")");
        return sb.toString();
    }
}
