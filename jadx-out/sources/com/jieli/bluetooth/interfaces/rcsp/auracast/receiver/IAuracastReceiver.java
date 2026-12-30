package com.jieli.bluetooth.interfaces.rcsp.auracast.receiver;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.ScanOption;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IAuracastReceiver extends IAuracastRecorder {
    void addAuracastReceiverCallback(AuracastReceiverCallback auracastReceiverCallback);

    void addSource(AuracastBroadcast auracastBroadcast, OnRcspActionCallback<Boolean> onRcspActionCallback);

    void checkScanStatus(OnRcspActionCallback<Boolean> onRcspActionCallback);

    void destroy();

    BluetoothDevice getDevice();

    List<AuracastBroadcast> getDiscoveredBroadcast();

    AuracastBroadcast getListeningBroadcast();

    AuracastBroadcast getOperationBroadcast();

    boolean isScanning();

    boolean isSupportAuracastReceiver();

    void removeAuracastReceiverCallback(AuracastReceiverCallback auracastReceiverCallback);

    void removeSource(OnRcspActionCallback<Boolean> onRcspActionCallback);

    void requestListeningSource(OnRcspActionCallback<AuracastBroadcast> onRcspActionCallback);

    void startScan(ScanOption scanOption, OnRcspActionCallback<Integer> onRcspActionCallback);

    void stopScan(OnRcspActionCallback<Boolean> onRcspActionCallback);
}
