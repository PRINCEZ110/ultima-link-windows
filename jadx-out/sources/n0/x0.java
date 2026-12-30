package n0;

import android.view.ContentInfo;
import android.view.OnReceiveContentListener;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final class x0 implements OnReceiveContentListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f9152a;

    public x0(z zVar) {
        this.f9152a = zVar;
    }

    public final ContentInfo onReceiveContent(View view, ContentInfo contentInfo) {
        j jVar = new j(new f(contentInfo));
        j jVarA = ((androidx.core.widget.v) this.f9152a).a(view, jVar);
        if (jVarA == null) {
            return null;
        }
        return jVarA == jVar ? contentInfo : jVarA.a();
    }
}
