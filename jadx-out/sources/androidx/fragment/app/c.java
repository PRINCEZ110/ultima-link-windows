package androidx.fragment.app;

import android.graphics.Rect;
import android.view.View;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1721b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1722c;

    public /* synthetic */ c(Object obj, Object obj2, Object obj3, int i3) {
        this.f1720a = i3;
        this.f1721b = obj2;
        this.f1722c = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1720a) {
            case 0:
                ArrayList arrayList = (ArrayList) this.f1721b;
                n1 n1Var = (n1) this.f1722c;
                if (arrayList.contains(n1Var)) {
                    arrayList.remove(n1Var);
                    n1Var.f1800a.a(n1Var.f1802c.mView);
                }
                break;
            default:
                j1.g((View) this.f1721b, (Rect) this.f1722c);
                break;
        }
    }
}
