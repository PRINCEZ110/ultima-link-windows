package com.jieli.filebrowse.interfaces;

import android.bluetooth.BluetoothDevice;
import com.jieli.filebrowse.bean.SDCardBean;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface OnFileBrowseCallback {
    void onBluetoothConnectionChange(BluetoothDevice bluetoothDevice, int i3);

    void onFileDataReceive(byte[] bArr);

    void onFileReadFailed(int i3);

    void onFileReadStart();

    void onFileReadStop(boolean z4);

    void onPlayCallback(boolean z4);

    void onSdCardChange(List<SDCardBean> list);
}
