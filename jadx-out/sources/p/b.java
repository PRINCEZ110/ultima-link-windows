package p;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class b extends k implements Map {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f9748h;

    public b(k kVar) {
        int i3 = kVar.f9790c;
        b(i3);
        if (this.f9790c != 0) {
            for (int i6 = 0; i6 < i3; i6++) {
                put(kVar.h(i6), kVar.j(i6));
            }
        } else if (i3 > 0) {
            System.arraycopy(kVar.f9788a, 0, this.f9788a, 0, i3);
            System.arraycopy(kVar.f9789b, 0, this.f9789b, 0, i3 << 1);
            this.f9790c = i3;
        }
    }

    @Override // java.util.Map
    public final Set entrySet() {
        if (this.f9748h == null) {
            this.f9748h = new a(0, this);
        }
        a aVar = this.f9748h;
        if (((h) aVar.f9782a) == null) {
            aVar.f9782a = new h(aVar, 0);
        }
        return (h) aVar.f9782a;
    }

    @Override // java.util.Map
    public final Set keySet() {
        if (this.f9748h == null) {
            this.f9748h = new a(0, this);
        }
        a aVar = this.f9748h;
        if (((h) aVar.f9783b) == null) {
            aVar.f9783b = new h(aVar, 1);
        }
        return (h) aVar.f9783b;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        b(map.size() + this.f9790c);
        for (Map.Entry entry : map.entrySet()) {
            put(entry.getKey(), entry.getValue());
        }
    }

    @Override // java.util.Map
    public final Collection values() {
        if (this.f9748h == null) {
            this.f9748h = new a(0, this);
        }
        a aVar = this.f9748h;
        if (((l5.c) aVar.f9784c) == null) {
            aVar.f9784c = new l5.c(1, aVar);
        }
        return (l5.c) aVar.f9784c;
    }
}
