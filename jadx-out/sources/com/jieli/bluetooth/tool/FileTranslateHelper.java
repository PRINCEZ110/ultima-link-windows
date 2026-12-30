package com.jieli.bluetooth.tool;

import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattService;
import android.os.ParcelUuid;
import com.jieli.bluetooth.bean.BleScanMessage;
import com.jieli.bluetooth.bean.VoiceData;
import com.jieli.bluetooth.bean.base.BaseError;
import com.jieli.bluetooth.bean.base.CommandBase;
import com.jieli.bluetooth.bean.command.data.DataCmd;
import com.jieli.bluetooth.bean.command.file_op.StopFileTransferCmd;
import com.jieli.bluetooth.bean.parameter.DataParam;
import com.jieli.bluetooth.bean.response.StopFileTransferResponse;
import com.jieli.bluetooth.constant.GattError;
import com.jieli.bluetooth.impl.JL_BluetoothManager;
import com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback;
import com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback;
import com.jieli.bluetooth.utils.CommandBuilder;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class FileTranslateHelper implements IBluetoothCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public byte[] f5873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f5874b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f5875c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f5876d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f5877e = GattError.GATT_CONN_CANCEL;
    public final JL_BluetoothManager f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public TranslateCallback f5878g;

    public interface TranslateCallback {
        void onFail(int i3, String str);

        void onFinish();

        void onProgress(float f);

        void onStarted();
    }

    public FileTranslateHelper(boolean z4, String str) {
        this.f5874b = z4;
        this.f5875c = str;
        JL_BluetoothManager jL_BluetoothManager = JL_BluetoothManager.getInstance(null);
        this.f = jL_BluetoothManager;
        jL_BluetoothManager.addEventListener(this);
    }

    public final void d() {
        int i3;
        byte[] bArr = this.f5873a;
        if (bArr == null || (i3 = this.f5876d) == bArr.length) {
            return;
        }
        int i6 = this.f5877e;
        byte[] bArr2 = i6 + i3 >= bArr.length ? new byte[bArr.length - i3] : new byte[i6];
        a(i3);
        this.f5876d += bArr2.length;
        DataCmd dataCmd = new DataCmd(new DataParam(bArr2));
        JL_BluetoothManager jL_BluetoothManager = this.f;
        jL_BluetoothManager.sendRcspCommand(jL_BluetoothManager.getConnectedDevice(), dataCmd, new RcspCommandCallback() { // from class: com.jieli.bluetooth.tool.FileTranslateHelper.3
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                FileTranslateHelper.this.d();
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
            }
        });
    }

    public boolean isSending() {
        return this.f5876d != -1;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onA2dpStatus(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onAdapterStatus(boolean z4, boolean z6) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleConnection(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleDataBlockChanged(BluetoothDevice bluetoothDevice, int i3, int i6) {
        this.f5877e = i3;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleDataNotification(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleNotificationStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, boolean z4) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleServiceDiscovery(BluetoothDevice bluetoothDevice, int i3, List<BluetoothGattService> list) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBleWriteStatus(BluetoothDevice bluetoothDevice, UUID uuid, UUID uuid2, byte[] bArr, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onBondStatus(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBrEdrConnection(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onBtDeviceConnectStatus(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onConnection(BluetoothDevice bluetoothDevice, int i3) {
        if (isSending()) {
            a(-1);
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onConnectionUpdated(BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceCommand(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
        if (commandBase.getId() == 22) {
            a(((StopFileTransferResponse) ((StopFileTransferCmd) commandBase).getResponse()).getReason());
        }
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onDeviceUuidsDiscovery(BluetoothDevice bluetoothDevice, ParcelUuid[] parcelUuidArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVadEnd(BluetoothDevice bluetoothDevice) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, VoiceData voiceData) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscoveryStatus(boolean z4, boolean z6) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onError(BaseError baseError) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onHfpStatus(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onShowDialog(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothCallback
    public void onSppDataNotification(BluetoothDevice bluetoothDevice, byte[] bArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSppStatus(BluetoothDevice bluetoothDevice, int i3) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onSwitchConnectedDevice(BluetoothDevice bluetoothDevice) {
    }

    public void setData(byte[] bArr) {
        this.f5873a = bArr;
    }

    public boolean setFilePath(String str) throws Throwable {
        FileInputStream fileInputStream;
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream(str);
                try {
                    byte[] bArr = new byte[fileInputStream.available()];
                    fileInputStream.read(bArr);
                    setData(bArr);
                    try {
                        fileInputStream.close();
                        return true;
                    } catch (IOException e7) {
                        e7.printStackTrace();
                        return true;
                    }
                } catch (Exception e8) {
                    e = e8;
                    fileInputStream2 = fileInputStream;
                    e.printStackTrace();
                    if (fileInputStream2 == null) {
                        return false;
                    }
                    try {
                        fileInputStream2.close();
                        return false;
                    } catch (IOException e9) {
                        e9.printStackTrace();
                        return false;
                    }
                } catch (Throwable th) {
                    th = th;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException e10) {
                            e10.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                fileInputStream = fileInputStream2;
            }
        } catch (Exception e11) {
            e = e11;
        }
    }

    public void setTranslateCallback(TranslateCallback translateCallback) {
        this.f5878g = translateCallback;
    }

    public void startFileTranslate() {
        CommandBase commandBaseBuildStartFileTransferCmd = CommandBuilder.buildStartFileTransferCmd(this.f5875c, this.f5873a.length, this.f5874b);
        JL_BluetoothManager jL_BluetoothManager = this.f;
        jL_BluetoothManager.sendRcspCommand(jL_BluetoothManager.getConnectedDevice(), commandBaseBuildStartFileTransferCmd, new RcspCommandCallback() { // from class: com.jieli.bluetooth.tool.FileTranslateHelper.1
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase.getStatus() == 0) {
                    FileTranslateHelper.this.b();
                } else if (commandBase.getStatus() == 3) {
                    FileTranslateHelper.this.startFileTranslate();
                } else {
                    FileTranslateHelper.this.a(commandBase.getStatus());
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                FileTranslateHelper.this.a(baseError.getCode());
            }
        });
    }

    public void stopFileTranslate(final int i3) {
        CommandBase commandBaseBuildStopFileTransferCmd = CommandBuilder.buildStopFileTransferCmd(i3);
        JL_BluetoothManager jL_BluetoothManager = this.f;
        jL_BluetoothManager.sendRcspCommand(jL_BluetoothManager.getConnectedDevice(), commandBaseBuildStopFileTransferCmd, new RcspCommandCallback() { // from class: com.jieli.bluetooth.tool.FileTranslateHelper.2
            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onCommandResponse(BluetoothDevice bluetoothDevice, CommandBase commandBase) {
                if (commandBase.getStatus() == 0) {
                    FileTranslateHelper.this.a();
                } else {
                    FileTranslateHelper.this.stopFileTranslate(i3);
                }
            }

            @Override // com.jieli.bluetooth.interfaces.bluetooth.RcspCommandCallback
            public void onErrCode(BluetoothDevice bluetoothDevice, BaseError baseError) {
                FileTranslateHelper.this.stopFileTranslate(i3);
            }
        });
    }

    public final void b() {
        this.f5876d = 0;
        TranslateCallback translateCallback = this.f5878g;
        if (translateCallback != null) {
            translateCallback.onStarted();
        }
        d();
    }

    public final void c() {
        this.f5876d = -1;
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDeviceVoiceData(BluetoothDevice bluetoothDevice, byte[] bArr) {
    }

    @Override // com.jieli.bluetooth.interfaces.bluetooth.IBluetoothEventListener
    public void onDiscovery(BluetoothDevice bluetoothDevice, BleScanMessage bleScanMessage) {
    }

    public final void a() {
        c();
        TranslateCallback translateCallback = this.f5878g;
        if (translateCallback != null) {
            translateCallback.onFinish();
        }
    }

    public final void a(int i3) {
        c();
        TranslateCallback translateCallback = this.f5878g;
        if (translateCallback != null) {
            translateCallback.onFail(i3, "文件传输失败");
        }
    }

    public final void a(float f) {
        byte[] bArr = this.f5873a;
        if (bArr == null || bArr.length < 1) {
            return;
        }
        float length = f / bArr.length;
        TranslateCallback translateCallback = this.f5878g;
        if (translateCallback != null) {
            translateCallback.onProgress(length);
        }
    }
}
