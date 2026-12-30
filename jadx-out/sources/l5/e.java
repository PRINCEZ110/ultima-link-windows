package l5;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.collections.EmptyList;

/* JADX INFO: loaded from: classes.dex */
public abstract class e extends k {
    public static List f0(Collection collection) {
        int size = collection.size();
        if (size == 0) {
            return EmptyList.f8888a;
        }
        if (size != 1) {
            return new ArrayList(collection);
        }
        List listSingletonList = Collections.singletonList(collection instanceof List ? ((List) collection).get(0) : collection.iterator().next());
        s5.d.d(listSingletonList, "singletonList(element)");
        return listSingletonList;
    }
}
