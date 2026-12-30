package androidx.appcompat.app;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.Typeface;
import android.os.SystemClock;
import com.google.android.material.textfield.TextInputLayout;
import com.jieli.bluetooth.bean.data.ReceivedDataInfo;
import com.jieli.bluetooth.bean.data.SendDataInfo;
import com.jieli.bluetooth.bean.history.HistoryBluetoothDevice;
import com.jieli.bluetooth.tool.DeviceReConnectManager;
import com.jieli.bluetooth.tool.handler.RcspDataHandler;
import com.jieli.jl_bt_ota.impl.BluetoothOTAManager;
import com.jieli.jl_bt_ota.impl.RcspAuth;
import com.jieli.jl_bt_ota.interfaces.IActionCallback;
import com.jieli.jl_bt_ota.model.base.BaseError;
import com.jieli.jl_bt_ota.thread.ReadFileThread;
import com.yscoco.kanha.R;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.sdk.SDKUtils;
import com.yscoco.lib.util.DownloadUtil;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import no.nordicsemi.android.support.v18.scanner.ScanResult;
import org.libpag.PAGFile;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class l0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f380a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f381b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f382c;

    public /* synthetic */ l0(int i3, Object obj, Object obj2) {
        this.f380a = i3;
        this.f382c = obj;
        this.f381b = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f380a) {
            case 0:
                m0 m0Var = (m0) this.f382c;
                Runnable runnable = (Runnable) this.f381b;
                m0Var.getClass();
                try {
                    runnable.run();
                    return;
                } finally {
                    m0Var.a();
                }
            case 1:
                Runnable runnable2 = (Runnable) this.f381b;
                m0 m0Var2 = (m0) this.f382c;
                s5.d.e(runnable2, "$command");
                s5.d.e(m0Var2, "this$0");
                try {
                    runnable2.run();
                    return;
                } finally {
                    m0Var2.a();
                }
            case 2:
                com.google.android.material.datepicker.i iVar = (com.google.android.material.datepicker.i) this.f382c;
                String str = (String) this.f381b;
                TextInputLayout textInputLayout = iVar.f4297a;
                SimpleDateFormat simpleDateFormat = iVar.f4298b;
                Context context = textInputLayout.getContext();
                textInputLayout.setError(context.getString(R.string.mtrl_picker_invalid_format) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_use), str.replace(' ', (char) 160)) + "\n" + String.format(context.getString(R.string.mtrl_picker_invalid_format_example), simpleDateFormat.format(new Date(com.google.android.material.datepicker.e0.f().getTimeInMillis())).replace(' ', (char) 160)));
                iVar.a();
                return;
            case 3:
                ((DeviceReConnectManager) this.f382c).b((HistoryBluetoothDevice) this.f381b);
                return;
            case 4:
                ((RcspDataHandler) this.f382c).a((ReceivedDataInfo) this.f381b);
                return;
            case 5:
                ((RcspDataHandler) this.f382c).b((SendDataInfo) this.f381b);
                return;
            case 6:
                BluetoothOTAManager.a((IActionCallback) this.f382c, (IOException) this.f381b);
                return;
            case 7:
                ((BluetoothOTAManager) this.f382c).j((BluetoothDevice) this.f381b);
                return;
            case 8:
                ((RcspAuth) this.f382c).lambda$onAuthSuccess$2((BluetoothDevice) this.f381b);
                return;
            case 9:
                ((SDKUtils) this.f382c).lambda$connect$1((DeviceInfo) this.f381b);
                return;
            case 10:
                DownloadUtil.lambda$saveNetworkFile$0((String) this.f382c, (DownloadUtil.DownloadListener) this.f381b, null);
                return;
            case 11:
                ((d0.b) this.f382c).h((Typeface) this.f381b);
                return;
            case 12:
                ((ReadFileThread) this.f382c).a((BaseError) this.f381b);
                return;
            case 13:
                ((ReadFileThread) this.f382c).a((byte[]) this.f381b);
                return;
            case 14:
                ((no.nordicsemi.android.support.v18.scanner.a) ((a3.l) this.f382c).f120b).f9311h.onScanResult(4, (ScanResult) this.f381b);
                return;
            case 15:
                no.nordicsemi.android.support.v18.scanner.c cVar = (no.nordicsemi.android.support.v18.scanner.c) this.f382c;
                List list = (List) this.f381b;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j2 = cVar.f9321a;
                no.nordicsemi.android.support.v18.scanner.d dVar = cVar.f9322b;
                if (j2 > (jElapsedRealtime - dVar.f9310g.f9294e) + 5) {
                    return;
                }
                cVar.f9321a = jElapsedRealtime;
                no.nordicsemi.android.support.v18.scanner.e eVar = (no.nordicsemi.android.support.v18.scanner.e) no.nordicsemi.android.support.v18.scanner.b.H();
                ArrayList arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(eVar.x0((android.bluetooth.le.ScanResult) it.next()));
                }
                dVar.b(arrayList);
                return;
            default:
                PAGFile.a((String) this.f382c, (PAGFile.LoadListener) this.f381b);
                return;
        }
    }

    public /* synthetic */ l0(Runnable runnable, m0 m0Var) {
        this.f380a = 1;
        this.f381b = runnable;
        this.f382c = m0Var;
    }
}
