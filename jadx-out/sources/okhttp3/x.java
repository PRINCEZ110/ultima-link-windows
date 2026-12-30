package okhttp3;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final q f9598a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f9599b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final o f9600c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final no.nordicsemi.android.support.v18.scanner.b f9601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f9602e;
    public volatile c f;

    public x(b2.i iVar) {
        this.f9598a = (q) iVar.f2608b;
        this.f9599b = (String) iVar.f2609c;
        a2.c cVar = (a2.c) iVar.f2610d;
        cVar.getClass();
        this.f9600c = new o(cVar);
        this.f9601d = (no.nordicsemi.android.support.v18.scanner.b) iVar.f2611e;
        Map map = (Map) iVar.f;
        byte[] bArr = w5.c.f10743a;
        this.f9602e = map.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(new LinkedHashMap(map));
    }

    public final b2.i a() {
        b2.i iVar = new b2.i(false);
        Object linkedHashMap = Collections.EMPTY_MAP;
        iVar.f = linkedHashMap;
        iVar.f2608b = this.f9598a;
        iVar.f2609c = this.f9599b;
        iVar.f2611e = this.f9601d;
        Map map = this.f9602e;
        if (!map.isEmpty()) {
            linkedHashMap = new LinkedHashMap(map);
        }
        iVar.f = linkedHashMap;
        iVar.f2610d = this.f9600c.e();
        return iVar;
    }

    public final String toString() {
        return "Request{method=" + this.f9599b + ", url=" + this.f9598a + ", tags=" + this.f9602e + '}';
    }
}
