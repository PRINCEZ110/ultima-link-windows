package i5;

import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.filebrowse.interfaces.FileObserver;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8681a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ boolean f8682b;

    public /* synthetic */ b(int i3, boolean z4) {
        this.f8681a = i3;
        this.f8682b = z4;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f8681a) {
            case 0:
                ((FileObserver) obj).onFileReadStop(this.f8682b);
                break;
            default:
                ((FileObserver) obj).OnFlayCallback(this.f8682b);
                break;
        }
    }
}
