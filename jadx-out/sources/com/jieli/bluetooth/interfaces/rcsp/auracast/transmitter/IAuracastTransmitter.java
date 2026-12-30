package com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.bean.command.auracast.response.SetResult;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface IAuracastTransmitter {
    void addOnAuracastTransmitterCallback(OnAuracastTransmitterCallback onAuracastTransmitterCallback);

    void destroy();

    BluetoothDevice getDevice();

    TransmitterSettings getTransmitterSettings();

    boolean isLogin();

    boolean isSupportAuracastTransmitter();

    void login(String str, OnRcspActionCallback<Integer> onRcspActionCallback);

    void modifyLoginPassword(String str, String str2, OnRcspActionCallback<Integer> onRcspActionCallback);

    void readConfiguration(int[] iArr, OnRcspActionCallback<TransmitterSettings> onRcspActionCallback);

    void reboot(OnRcspActionCallback<Boolean> onRcspActionCallback);

    void removeOnAuracastTransmitterCallback(OnAuracastTransmitterCallback onAuracastTransmitterCallback);

    void reset(OnRcspActionCallback<Boolean> onRcspActionCallback);

    void setConfiguration(TransmitterSettings transmitterSettings, OnRcspActionCallback<List<SetResult>> onRcspActionCallback);

    void shutdown(OnRcspActionCallback<Boolean> onRcspActionCallback);
}
