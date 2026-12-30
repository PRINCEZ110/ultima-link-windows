package kotlin.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import s5.d;

/* JADX INFO: loaded from: classes.dex */
public abstract class a extends m2.a {
    public static Map Y() {
        EmptyMap emptyMap = EmptyMap.f8889a;
        d.c(emptyMap, "null cannot be cast to non-null type kotlin.collections.Map<K of kotlin.collections.MapsKt__MapsKt.emptyMap, V of kotlin.collections.MapsKt__MapsKt.emptyMap>");
        return emptyMap;
    }

    public static int Z(int i3) {
        if (i3 < 0) {
            return i3;
        }
        if (i3 < 3) {
            return i3 + 1;
        }
        if (i3 < 1073741824) {
            return (int) ((i3 / 0.75f) + 1.0f);
        }
        return Integer.MAX_VALUE;
    }

    public static Map a0(ArrayList arrayList) {
        int size = arrayList.size();
        if (size == 0) {
            return Y();
        }
        if (size == 1) {
            Pair pair = (Pair) arrayList.get(0);
            d.e(pair, "pair");
            Map mapSingletonMap = Collections.singletonMap(pair.c(), pair.d());
            d.d(mapSingletonMap, "singletonMap(pair.first, pair.second)");
            return mapSingletonMap;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(Z(arrayList.size()));
        int size2 = arrayList.size();
        int i3 = 0;
        while (i3 < size2) {
            Object obj = arrayList.get(i3);
            i3++;
            Pair pair2 = (Pair) obj;
            linkedHashMap.put(pair2.a(), pair2.b());
        }
        return linkedHashMap;
    }
}
