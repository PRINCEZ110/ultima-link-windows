package androidx.room;

import android.os.Looper;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public final class v extends h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ w f2427b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String[] strArr, w wVar) {
        super(strArr);
        this.f2427b = wVar;
    }

    @Override // androidx.room.h
    public final void a(Set set) {
        s5.d.e(set, "tables");
        k.a aVarX0 = k.a.x0();
        u uVar = this.f2427b.f2435t;
        aVarX0.f8855g.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            uVar.run();
        } else {
            aVarX0.y0(uVar);
        }
    }
}
