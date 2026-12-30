package i5;

import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.filebrowse.interfaces.FileObserver;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f8684b;

    public /* synthetic */ c(int i3, List list) {
        this.f8683a = i3;
        this.f8684b = list;
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public final void onCallback(Object obj) {
        switch (this.f8683a) {
            case 0:
                ((FileObserver) obj).onFileReceiver(this.f8684b);
                break;
            default:
                ((FileObserver) obj).onSdCardStatusChange(this.f8684b);
                break;
        }
    }
}
