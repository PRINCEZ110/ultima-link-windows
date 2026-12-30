package androidx.emoji2.text;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.ble.BleCharacteristic;
import com.jieli.bluetooth.bean.data.SendDataInfo;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.impl.BluetoothBle;
import com.jieli.bluetooth.interfaces.bluetooth.CommandCallback;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.tool.DataHandler;
import com.jieli.bluetooth.tool.DeviceReConnectManager;
import com.jieli.bluetooth.tool.handler.RcspDataHandler;
import com.jieli.filebrowse.FileBrowseManager;
import com.jieli.filebrowse.bean.PathData;
import com.jieli.filebrowse.bean.SDCardBean;
import com.yscoco.kanha.constant.protocol.EqPreset;
import com.yscoco.kanha.model.EqModel;
import com.yscoco.kanha.model.EqModelImpl;
import java.util.concurrent.ThreadPoolExecutor;
import org.libpag.PAGFile;
import org.libpag.PAGView;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1598b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f1599c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object f1600d;

    public /* synthetic */ l(Object obj, Object obj2, Object obj3, int i3) {
        this.f1597a = i3;
        this.f1598b = obj;
        this.f1599c = obj2;
        this.f1600d = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1597a) {
            case 0:
                n nVar = (n) this.f1598b;
                no.nordicsemi.android.support.v18.scanner.b bVar = (no.nordicsemi.android.support.v18.scanner.b) this.f1599c;
                ThreadPoolExecutor threadPoolExecutor = (ThreadPoolExecutor) this.f1600d;
                try {
                    s sVarH = m2.a.h(nVar.f1603a);
                    if (sVarH == null) {
                        throw new RuntimeException("EmojiCompat font provider not available on this device.");
                    }
                    r rVar = (r) ((j) sVarH.f1586b);
                    synchronized (rVar.f1617d) {
                        rVar.f = threadPoolExecutor;
                        break;
                    }
                    ((j) sVarH.f1586b).a(new m(bVar, threadPoolExecutor));
                    return;
                } catch (Throwable th) {
                    bVar.O(th);
                    threadPoolExecutor.shutdown();
                    return;
                }
            case 1:
                ((BluetoothBle) this.f1598b).a((BluetoothDevice) this.f1599c, (BleCharacteristic) this.f1600d);
                return;
            case 2:
                ((RcspCommandCallback) this.f1598b).onErrCode((BluetoothDevice) this.f1599c, (BaseError) this.f1600d);
                return;
            case 3:
                ((DataHandler) this.f1598b).b((SendDataInfo) this.f1599c, (BaseError) this.f1600d);
                return;
            case 4:
                ((DeviceReConnectManager) this.f1598b).a((HistoryBluetoothDevice) this.f1599c, (BaseError) this.f1600d);
                return;
            case 5:
                RcspDataHandler.a((CommandCallback) this.f1598b, (SendDataInfo) this.f1599c, (RcspCommandCallback) this.f1600d);
                return;
            case 6:
                ((FileBrowseManager) this.f1598b).a((PathData) this.f1599c, (SDCardBean) this.f1600d);
                return;
            case 7:
                EqModelImpl.lambda$getEqData$1((String) this.f1598b, (EqPreset) this.f1599c, (EqModel.IEqInfoEntityCallback) this.f1600d);
                return;
            default:
                ((PAGView) this.f1598b).a((String) this.f1599c, (PAGFile.LoadListener) this.f1600d);
                return;
        }
    }
}
