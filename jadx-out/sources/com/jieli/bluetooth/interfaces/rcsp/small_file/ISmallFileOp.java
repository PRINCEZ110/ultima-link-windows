package com.jieli.bluetooth.interfaces.rcsp.small_file;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.file.small.SmallFileData;
import com.jieli.bluetooth.bean.file.small.SmallFileInfo;
import com.jieli.bluetooth.impl.rcsp.task.small_file.CreateSmallFileTask;
import com.jieli.bluetooth.impl.rcsp.task.small_file.ReadSmallFileTask;
import com.jieli.bluetooth.impl.rcsp.task.small_file.UpdateSmallFileTask;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnFlowStateCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface ISmallFileOp {
    void addOnSmallFileListener(OnSmallFileListener onSmallFileListener);

    void createSmallFile(BluetoothDevice bluetoothDevice, CreateSmallFileTask.Param param, OnFlowStateCallback<SmallFileInfo> onFlowStateCallback);

    void deleteSmallFile(BluetoothDevice bluetoothDevice, int i3, int i6, OnRcspActionCallback<Integer> onRcspActionCallback);

    boolean isOperating(BluetoothDevice bluetoothDevice);

    void querySmallFiles(BluetoothDevice bluetoothDevice, int i3, OnRcspActionCallback<List<SmallFileInfo>> onRcspActionCallback);

    void readSmallFile(BluetoothDevice bluetoothDevice, ReadSmallFileTask.Param param, OnFlowStateCallback<SmallFileData> onFlowStateCallback);

    void removeOnSmallFileListener(OnSmallFileListener onSmallFileListener);

    void updateSmallFile(BluetoothDevice bluetoothDevice, UpdateSmallFileTask.Param param, OnFlowStateCallback<SmallFileInfo> onFlowStateCallback);
}
