package androidx.lifecycle;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import android.util.SparseArray;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {
    public static final Class[] f = {Boolean.TYPE, boolean[].class, Double.TYPE, double[].class, Integer.TYPE, int[].class, Long.TYPE, long[].class, String.class, String[].class, Binder.class, Bundle.class, Byte.TYPE, byte[].class, Character.TYPE, char[].class, CharSequence.class, CharSequence[].class, ArrayList.class, Float.TYPE, float[].class, Parcelable.class, Parcelable[].class, Serializable.class, Short.TYPE, short[].class, SparseArray.class, Size.class, SizeF.class};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashMap f1921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f1922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashMap f1923c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f1924d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h1.c f1925e;

    public h0(HashMap map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.f1921a = linkedHashMap;
        this.f1922b = new LinkedHashMap();
        this.f1923c = new LinkedHashMap();
        this.f1924d = new LinkedHashMap();
        this.f1925e = new androidx.activity.b(1, this);
        linkedHashMap.putAll(map);
    }

    public static Bundle a(h0 h0Var) {
        Map mapY;
        String str;
        LinkedHashMap linkedHashMap = h0Var.f1921a;
        LinkedHashMap linkedHashMap2 = h0Var.f1922b;
        s5.d.e(linkedHashMap2, "<this>");
        int size = linkedHashMap2.size();
        if (size == 0) {
            mapY = kotlin.collections.a.Y();
        } else if (size != 1) {
            mapY = new LinkedHashMap(linkedHashMap2);
        } else {
            s5.d.e(linkedHashMap2, "<this>");
            Map.Entry entry = (Map.Entry) linkedHashMap2.entrySet().iterator().next();
            mapY = Collections.singletonMap(entry.getKey(), entry.getValue());
            s5.d.d(mapY, "with(entries.iterator().…ingletonMap(key, value) }");
        }
        Iterator it = mapY.entrySet().iterator();
        do {
            int i3 = 0;
            if (!it.hasNext()) {
                Set<String> setKeySet = linkedHashMap.keySet();
                ArrayList arrayList = new ArrayList(setKeySet.size());
                ArrayList arrayList2 = new ArrayList(arrayList.size());
                for (String str2 : setKeySet) {
                    arrayList.add(str2);
                    arrayList2.add(linkedHashMap.get(str2));
                }
                Pair[] pairArr = {new Pair("keys", arrayList), new Pair("values", arrayList2)};
                Bundle bundle = new Bundle(2);
                while (i3 < 2) {
                    Pair pair = pairArr[i3];
                    String str3 = (String) pair.a();
                    Object objB = pair.b();
                    if (objB == null) {
                        bundle.putString(str3, null);
                    } else if (objB instanceof Boolean) {
                        bundle.putBoolean(str3, ((Boolean) objB).booleanValue());
                    } else if (objB instanceof Byte) {
                        bundle.putByte(str3, ((Number) objB).byteValue());
                    } else if (objB instanceof Character) {
                        bundle.putChar(str3, ((Character) objB).charValue());
                    } else if (objB instanceof Double) {
                        bundle.putDouble(str3, ((Number) objB).doubleValue());
                    } else if (objB instanceof Float) {
                        bundle.putFloat(str3, ((Number) objB).floatValue());
                    } else if (objB instanceof Integer) {
                        bundle.putInt(str3, ((Number) objB).intValue());
                    } else if (objB instanceof Long) {
                        bundle.putLong(str3, ((Number) objB).longValue());
                    } else if (objB instanceof Short) {
                        bundle.putShort(str3, ((Number) objB).shortValue());
                    } else if (objB instanceof Bundle) {
                        bundle.putBundle(str3, (Bundle) objB);
                    } else if (objB instanceof CharSequence) {
                        bundle.putCharSequence(str3, (CharSequence) objB);
                    } else if (objB instanceof Parcelable) {
                        bundle.putParcelable(str3, (Parcelable) objB);
                    } else if (objB instanceof boolean[]) {
                        bundle.putBooleanArray(str3, (boolean[]) objB);
                    } else if (objB instanceof byte[]) {
                        bundle.putByteArray(str3, (byte[]) objB);
                    } else if (objB instanceof char[]) {
                        bundle.putCharArray(str3, (char[]) objB);
                    } else if (objB instanceof double[]) {
                        bundle.putDoubleArray(str3, (double[]) objB);
                    } else if (objB instanceof float[]) {
                        bundle.putFloatArray(str3, (float[]) objB);
                    } else if (objB instanceof int[]) {
                        bundle.putIntArray(str3, (int[]) objB);
                    } else if (objB instanceof long[]) {
                        bundle.putLongArray(str3, (long[]) objB);
                    } else if (objB instanceof short[]) {
                        bundle.putShortArray(str3, (short[]) objB);
                    } else if (objB instanceof Object[]) {
                        Class<?> componentType = objB.getClass().getComponentType();
                        s5.d.b(componentType);
                        if (Parcelable.class.isAssignableFrom(componentType)) {
                            bundle.putParcelableArray(str3, (Parcelable[]) objB);
                        } else if (String.class.isAssignableFrom(componentType)) {
                            bundle.putStringArray(str3, (String[]) objB);
                        } else if (CharSequence.class.isAssignableFrom(componentType)) {
                            bundle.putCharSequenceArray(str3, (CharSequence[]) objB);
                        } else {
                            if (!Serializable.class.isAssignableFrom(componentType)) {
                                throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str3 + '\"');
                            }
                            bundle.putSerializable(str3, (Serializable) objB);
                        }
                    } else if (objB instanceof Serializable) {
                        bundle.putSerializable(str3, (Serializable) objB);
                    } else if (objB instanceof IBinder) {
                        j0.a.a(bundle, str3, (IBinder) objB);
                    } else if (objB instanceof Size) {
                        j0.b.a(bundle, str3, (Size) objB);
                    } else {
                        if (!(objB instanceof SizeF)) {
                            throw new IllegalArgumentException("Illegal value type " + objB.getClass().getCanonicalName() + " for key \"" + str3 + '\"');
                        }
                        j0.b.b(bundle, str3, (SizeF) objB);
                    }
                    i3++;
                }
                return bundle;
            }
            Map.Entry entry2 = (Map.Entry) it.next();
            str = (String) entry2.getKey();
            Bundle bundleSaveState = ((h1.c) entry2.getValue()).saveState();
            s5.d.e(str, "key");
            if (bundleSaveState != null) {
                while (true) {
                    if (i3 >= 29) {
                        throw new IllegalArgumentException("Can't put value with type " + bundleSaveState.getClass() + " into saved state");
                    }
                    Class cls = f[i3];
                    s5.d.b(cls);
                    if (cls.isInstance(bundleSaveState)) {
                        break;
                    }
                    i3++;
                }
            }
            Object obj = h0Var.f1923c.get(str);
            y yVar = obj instanceof y ? (y) obj : null;
            if (yVar != null) {
                yVar.k(bundleSaveState);
            } else {
                linkedHashMap.put(str, bundleSaveState);
            }
        } while (h0Var.f1924d.get(str) == null);
        throw new ClassCastException();
    }

    public h0() {
        this.f1921a = new LinkedHashMap();
        this.f1922b = new LinkedHashMap();
        this.f1923c = new LinkedHashMap();
        this.f1924d = new LinkedHashMap();
        this.f1925e = new androidx.activity.b(1, this);
    }
}
