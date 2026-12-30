package q0;

import android.content.ClipDescription;
import android.net.Uri;
import android.view.inputmethod.InputContentInfo;

/* JADX INFO: loaded from: classes.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InputContentInfo f9900a;

    public e(Object obj) {
        this.f9900a = (InputContentInfo) obj;
    }

    @Override // q0.f
    public final ClipDescription a() {
        return this.f9900a.getDescription();
    }

    @Override // q0.f
    public final Object b() {
        return this.f9900a;
    }

    @Override // q0.f
    public final Uri d() {
        return this.f9900a.getContentUri();
    }

    @Override // q0.f
    public final void e() {
        this.f9900a.requestPermission();
    }

    @Override // q0.f
    public final Uri g() {
        return this.f9900a.getLinkUri();
    }

    public e(Uri uri, ClipDescription clipDescription, Uri uri2) {
        this.f9900a = new InputContentInfo(uri, clipDescription, uri2);
    }
}
