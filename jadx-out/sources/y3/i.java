package y3;

import com.google.android.gms.common.api.internal.LifecycleCallback;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class i extends LifecycleCallback {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f10903b;

    public i(a3.e eVar) {
        super(eVar);
        this.f10903b = new ArrayList();
        eVar.a("TaskOnStopCallback", this);
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void h() {
        synchronized (this.f10903b) {
            try {
                ArrayList arrayList = this.f10903b;
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj = arrayList.get(i3);
                    i3++;
                    g gVar = (g) ((WeakReference) obj).get();
                    if (gVar != null) {
                        gVar.d();
                    }
                }
                this.f10903b.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
