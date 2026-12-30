package androidx.databinding;

import android.util.Log;
import android.view.View;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: loaded from: classes.dex */
public class MergedDataBinderMapper extends f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashSet f1529a = new HashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final CopyOnWriteArrayList f1530b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CopyOnWriteArrayList f1531c = new CopyOnWriteArrayList();

    public final void a(f fVar) {
        if (this.f1529a.add(fVar.getClass())) {
            this.f1530b.add(fVar);
            Iterator it = fVar.collectDependencies().iterator();
            while (it.hasNext()) {
                a((f) it.next());
            }
        }
    }

    public final boolean b() {
        CopyOnWriteArrayList<String> copyOnWriteArrayList = this.f1531c;
        boolean z4 = false;
        for (String str : copyOnWriteArrayList) {
            try {
                Class<?> cls = Class.forName(str);
                if (f.class.isAssignableFrom(cls)) {
                    a((f) cls.newInstance());
                    copyOnWriteArrayList.remove(str);
                    z4 = true;
                }
            } catch (ClassNotFoundException unused) {
            } catch (IllegalAccessException e7) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e7);
            } catch (InstantiationException e8) {
                Log.e("MergedDataBinderMapper", "unable to add feature mapper for " + str, e8);
            }
        }
        return z4;
    }

    @Override // androidx.databinding.f
    public final x getDataBinder(g gVar, View view, int i3) {
        Iterator it = this.f1530b.iterator();
        while (it.hasNext()) {
            x dataBinder = ((f) it.next()).getDataBinder((g) null, view, i3);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (b()) {
            return getDataBinder((g) null, view, i3);
        }
        return null;
    }

    @Override // androidx.databinding.f
    public final x getDataBinder(g gVar, View[] viewArr, int i3) {
        Iterator it = this.f1530b.iterator();
        while (it.hasNext()) {
            x dataBinder = ((f) it.next()).getDataBinder((g) null, viewArr, i3);
            if (dataBinder != null) {
                return dataBinder;
            }
        }
        if (b()) {
            return getDataBinder((g) null, viewArr, i3);
        }
        return null;
    }
}
