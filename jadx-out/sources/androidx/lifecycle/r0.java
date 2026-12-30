package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class r0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1948a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.f1948a;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((n0) it.next()).clear();
        }
        linkedHashMap.clear();
    }
}
