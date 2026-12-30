package com.jieli.bluetooth.interfaces.rcsp.small_file;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.file.small.SmallFileInfo;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface OnSmallFileListener {
    void onSmallFileChange(BluetoothDevice bluetoothDevice, int i3, List<SmallFileInfo> list);
}
