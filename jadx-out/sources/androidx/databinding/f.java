package androidx.databinding;

import android.view.View;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public List collectDependencies() {
        return Collections.EMPTY_LIST;
    }

    public abstract x getDataBinder(g gVar, View view, int i3);

    public abstract x getDataBinder(g gVar, View[] viewArr, int i3);
}
