package androidx.databinding.library.baseAdapters;

import android.util.SparseIntArray;
import android.view.View;
import androidx.databinding.f;
import androidx.databinding.g;
import androidx.databinding.x;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class DataBinderMapperImpl extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final SparseIntArray f1539a = new SparseIntArray(0);

    @Override // androidx.databinding.f
    public final List collectDependencies() {
        return new ArrayList(0);
    }

    @Override // androidx.databinding.f
    public final x getDataBinder(g gVar, View view, int i3) {
        if (f1539a.get(i3) <= 0 || view.getTag() != null) {
            return null;
        }
        throw new RuntimeException("view must have a tag");
    }

    @Override // androidx.databinding.f
    public final x getDataBinder(g gVar, View[] viewArr, int i3) {
        if (viewArr.length != 0 && f1539a.get(i3) > 0 && viewArr[0].getTag() == null) {
            throw new RuntimeException("view must have a tag");
        }
        return null;
    }
}
