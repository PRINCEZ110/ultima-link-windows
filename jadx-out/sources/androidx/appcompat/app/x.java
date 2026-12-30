package androidx.appcompat.app;

import android.bluetooth.BluetoothDevice;
import android.window.OnBackInvokedDispatcher;
import com.google.android.material.carousel.MaskableFrameLayout;
import com.jieli.bluetooth.impl.BluetoothOperationImpl;
import com.jieli.bluetooth.interfaces.JieLiLibLoader;
import com.jieli.bluetooth.interfaces.bluetooth.OnWriteDataCallback;
import com.jieli.bluetooth.tool.callback.CbBasicHelper;
import com.jieli.filebrowse.interfaces.FileObserver;
import com.jieli.filebrowse.interfaces.lrc.LrcReadObserver;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x implements com.google.android.material.textfield.x, OnWriteDataCallback, JieLiLibLoader, com.jieli.jl_bt_ota.interfaces.JieLiLibLoader, y4.o, CbBasicHelper.ICallbackHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f431a;

    public /* synthetic */ x(int i3) {
        this.f431a = i3;
    }

    public static /* bridge */ /* synthetic */ OnBackInvokedDispatcher d(Object obj) {
        return (OnBackInvokedDispatcher) obj;
    }

    @Override // y4.o
    public y4.d a(y4.d dVar) {
        int i3 = MaskableFrameLayout.f;
        return dVar instanceof y4.a ? new y4.c(((y4.a) dVar).f10909a) : dVar;
    }

    @Override // com.jieli.bluetooth.interfaces.JieLiLibLoader, com.jieli.jl_bt_ota.interfaces.JieLiLibLoader
    public void loadLibrary(String str) {
        int i3 = this.f431a;
        System.loadLibrary(str);
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.OnWriteDataCallback
    public void onBleResult(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4, byte[] bArr) {
        BluetoothOperationImpl.a(bluetoothDevice, uuid, uuid2, z4, bArr);
    }

    @Override // com.jieli.bluetooth.tool.callback.CbBasicHelper.ICallbackHandler
    public void onCallback(Object obj) {
        switch (this.f431a) {
            case 20:
                ((FileObserver) obj).onFileReadStart();
                break;
            default:
                ((LrcReadObserver) obj).onLrcReadStart();
                break;
        }
    }
}
