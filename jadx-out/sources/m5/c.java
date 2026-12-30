package m5;

import java.util.Map;
import kotlin.collections.builders.MapBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Map.Entry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MapBuilder f9061a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9062b;

    public c(MapBuilder mapBuilder, int i3) {
        s5.d.e(mapBuilder, "map");
        this.f9061a = mapBuilder;
        this.f9062b = i3;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return s5.d.a(entry.getKey(), getKey()) && s5.d.a(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.f9061a.keysArray[this.f9062b];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        Object[] objArr = this.f9061a.valuesArray;
        s5.d.b(objArr);
        return objArr[this.f9062b];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int iHashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return iHashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        MapBuilder mapBuilder = this.f9061a;
        mapBuilder.h();
        Object[] objArrF = mapBuilder.f();
        int i3 = this.f9062b;
        Object obj2 = objArrF[i3];
        objArrF[i3] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
