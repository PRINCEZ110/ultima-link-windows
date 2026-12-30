package i5;

import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.filebrowse.interfaces.FileObserver;
import com.jieli.filebrowse.interfaces.lrc.LrcReadObserver;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8679a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8680b;

    public /* synthetic */ a(int i3, int i6) {
        this.f8679a = i6;
        this.f8680b = i3;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f8679a) {
            case 0:
                ((FileObserver) obj).onFileReadFailed(this.f8680b);
                break;
            default:
                ((LrcReadObserver) obj).onLrcReadFailed(this.f8680b);
                break;
        }
    }
}
