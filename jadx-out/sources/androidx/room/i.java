package androidx.room;

import java.util.Collections;
import java.util.Set;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final h f2376a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f2377b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String[] f2378c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Set f2379d;

    public i(h hVar, int[] iArr, String[] strArr) {
        Set setSingleton;
        this.f2376a = hVar;
        this.f2377b = iArr;
        this.f2378c = strArr;
        if (strArr.length == 0) {
            setSingleton = EmptySet.f8890a;
        } else {
            setSingleton = Collections.singleton(strArr[0]);
            s5.d.d(setSingleton, "singleton(element)");
        }
        this.f2379d = setSingleton;
        if (iArr.length != strArr.length) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final void a(Set set) {
        Set setB;
        s5.d.e(set, "invalidatedTablesIds");
        int[] iArr = this.f2377b;
        int length = iArr.length;
        if (length != 0) {
            int i3 = 0;
            if (length != 1) {
                SetBuilder setBuilder = new SetBuilder();
                int length2 = iArr.length;
                int i6 = 0;
                while (i3 < length2) {
                    int i7 = i6 + 1;
                    if (set.contains(Integer.valueOf(iArr[i3]))) {
                        setBuilder.add(this.f2378c[i6]);
                    }
                    i3++;
                    i6 = i7;
                }
                setB = setBuilder.b();
            } else {
                setB = set.contains(Integer.valueOf(iArr[0])) ? this.f2379d : EmptySet.f8890a;
            }
        } else {
            setB = EmptySet.f8890a;
        }
        if (setB.isEmpty()) {
            return;
        }
        this.f2376a.a(setB);
    }
}
