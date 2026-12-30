package androidx.room;

import android.os.IInterface;
import android.os.RemoteCallbackList;

/* JADX INFO: loaded from: classes.dex */
public final class m extends RemoteCallbackList {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiInstanceInvalidationService f2397a;

    public m(MultiInstanceInvalidationService multiInstanceInvalidationService) {
        this.f2397a = multiInstanceInvalidationService;
    }

    @Override // android.os.RemoteCallbackList
    public final void onCallbackDied(IInterface iInterface, Object obj) {
        s5.d.e((f) iInterface, "callback");
        s5.d.e(obj, "cookie");
        this.f2397a.f2351b.remove((Integer) obj);
    }
}
