package c1;

import androidx.lifecycle.n0;
import p.l;
import y4.f;

/* JADX INFO: loaded from: classes.dex */
public class b extends n0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f2806b = new f(9);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2807a = new l();

    @Override // androidx.lifecycle.n0
    public final void onCleared() {
        super.onCleared();
        l lVar = this.f2807a;
        int i3 = lVar.f9794c;
        if (i3 > 0) {
            lVar.f9793b[0].getClass();
            throw new ClassCastException();
        }
        Object[] objArr = lVar.f9793b;
        for (int i6 = 0; i6 < i3; i6++) {
            objArr[i6] = null;
        }
        lVar.f9794c = 0;
    }
}
