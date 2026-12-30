package androidx.recyclerview.widget;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public abstract class l0 extends t0 {
    final g mDiffer;
    private final e mListener;

    public l0(s sVar) {
        k0 k0Var = new k0(this);
        this.mListener = k0Var;
        c cVar = new c(this);
        synchronized (d.f2109a) {
            try {
                if (d.f2110b == null) {
                    d.f2110b = Executors.newFixedThreadPool(2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        ExecutorService executorService = d.f2110b;
        z1 z1Var = new z1();
        z1Var.f2348a = executorService;
        z1Var.f2349b = sVar;
        g gVar = new g(cVar, z1Var);
        this.mDiffer = gVar;
        gVar.f2152d.add(k0Var);
    }

    public List<Object> getCurrentList() {
        return this.mDiffer.f;
    }

    public Object getItem(int i3) {
        return this.mDiffer.f.get(i3);
    }

    @Override // androidx.recyclerview.widget.t0
    public int getItemCount() {
        return this.mDiffer.f.size();
    }

    public void onCurrentListChanged(List<Object> list, List<Object> list2) {
    }

    public void submitList(List<Object> list) {
        this.mDiffer.b(list, null);
    }

    public void submitList(List<Object> list, Runnable runnable) {
        this.mDiffer.b(list, runnable);
    }
}
