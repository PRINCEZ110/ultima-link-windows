package com.jieli.bluetooth.impl.rcsp.auracast;

import android.bluetooth.BluetoothDevice;
import android.content.Context;
import com.jieli.bluetooth.bean.auracast.AuracastBroadcast;
import com.jieli.bluetooth.bean.auracast.AuracastRecord;
import com.jieli.bluetooth.bean.auracast.ScanOption;
import com.jieli.bluetooth.bean.auracast.state.DeviceStateData;
import com.jieli.bluetooth.bean.auracast.transmitter.TransmitterSettings;
import com.jieli.bluetooth.bean.command.auracast.response.SetResult;
import com.jieli.bluetooth.impl.rcsp.BaseFunction;
import com.jieli.bluetooth.impl.rcsp.RcspOpImpl;
import com.jieli.bluetooth.interfaces.rcsp.auracast.IAuracastAssistant;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice;
import com.jieli.bluetooth.interfaces.rcsp.auracast.basic.OnAuracastDeviceListener;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.AuracastReceiverCallback;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver;
import com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.OnAuracastRecordListener;
import com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter;
import com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.OnAuracastTransmitterCallback;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class AuracastAssistant extends BaseFunction implements IAuracastAssistant {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final IAuracastDevice f5345a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final IAuracastReceiver f5346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final IAuracastTransmitter f5347c;

    public AuracastAssistant(Context context, RcspOpImpl rcspOpImpl) {
        this(context, rcspOpImpl, null);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void addAuracastReceiverCallback(AuracastReceiverCallback auracastReceiverCallback) {
        this.f5346b.addAuracastReceiverCallback(auracastReceiverCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void addAuracstRecord(AuracastRecord auracastRecord) {
        this.f5346b.addAuracstRecord(auracastRecord);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public void addOnAuracastDeviceListener(OnAuracastDeviceListener onAuracastDeviceListener) {
        this.f5345a.addOnAuracastDeviceListener(onAuracastDeviceListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void addOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener) {
        this.f5346b.addOnAuracastRecordListener(onAuracastRecordListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void addOnAuracastTransmitterCallback(OnAuracastTransmitterCallback onAuracastTransmitterCallback) {
        this.f5347c.addOnAuracastTransmitterCallback(onAuracastTransmitterCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void addSource(AuracastBroadcast auracastBroadcast, OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5346b.addSource(auracastBroadcast, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void checkScanStatus(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5346b.checkScanStatus(onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void clearRecords() {
        this.f5346b.clearRecords();
    }

    @Override // com.jieli.bluetooth.impl.rcsp.BaseFunction, com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void destroy() {
        this.f5346b.destroy();
        this.f5347c.destroy();
        this.f5345a.destroy();
        super.destroy();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public AuracastRecord findAuracastRecord(String str, AuracastBroadcast auracastBroadcast) {
        return this.f5346b.findAuracastRecord(str, auracastBroadcast);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public List<AuracastRecord> getAuracastRecords(String str) {
        return this.f5346b.getAuracastRecords(str);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice, com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver, com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public BluetoothDevice getDevice() {
        return this.f5345a.getDevice();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public DeviceStateData getDeviceState() {
        return this.f5345a.getDeviceState();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public List<AuracastBroadcast> getDiscoveredBroadcast() {
        return this.f5346b.getDiscoveredBroadcast();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public AuracastBroadcast getListeningBroadcast() {
        return this.f5346b.getListeningBroadcast();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public AuracastBroadcast getOperationBroadcast() {
        return this.f5346b.getOperationBroadcast();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public RcspOpImpl getRcspOp() {
        return this.rcspOp;
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public TransmitterSettings getTransmitterSettings() {
        return this.f5347c.getTransmitterSettings();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public boolean isLogin() {
        return this.f5347c.isLogin();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public boolean isScanning() {
        return this.f5346b.isScanning();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public boolean isSupportAuracast() {
        return this.f5345a.isSupportAuracast();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public boolean isSupportAuracastReceiver() {
        return this.f5346b.isSupportAuracastReceiver();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public boolean isSupportAuracastTransmitter() {
        return this.f5347c.isSupportAuracastTransmitter();
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void login(String str, OnRcspActionCallback<Integer> onRcspActionCallback) {
        this.f5347c.login(str, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void modifyLoginPassword(String str, String str2, OnRcspActionCallback<Integer> onRcspActionCallback) {
        this.f5347c.modifyLoginPassword(str, str2, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void readConfiguration(int[] iArr, OnRcspActionCallback<TransmitterSettings> onRcspActionCallback) {
        this.f5347c.readConfiguration(iArr, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public void readDeviceStatus(int[] iArr, OnRcspActionCallback<DeviceStateData> onRcspActionCallback) {
        this.f5345a.readDeviceStatus(iArr, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void reboot(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5347c.reboot(onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void removeAuracastReceiverCallback(AuracastReceiverCallback auracastReceiverCallback) {
        this.f5346b.removeAuracastReceiverCallback(auracastReceiverCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void removeAuracastRecord(AuracastRecord auracastRecord) {
        this.f5346b.removeAuracastRecord(auracastRecord);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public boolean removeAuracastRecords(String str) {
        return this.f5346b.removeAuracastRecords(str);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.basic.IAuracastDevice
    public void removeOnAuracastDeviceListener(OnAuracastDeviceListener onAuracastDeviceListener) {
        this.f5345a.removeOnAuracastDeviceListener(onAuracastDeviceListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastRecorder
    public void removeOnAuracastRecordListener(OnAuracastRecordListener onAuracastRecordListener) {
        this.f5346b.removeOnAuracastRecordListener(onAuracastRecordListener);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void removeOnAuracastTransmitterCallback(OnAuracastTransmitterCallback onAuracastTransmitterCallback) {
        this.f5347c.removeOnAuracastTransmitterCallback(onAuracastTransmitterCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void removeSource(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5346b.removeSource(onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void requestListeningSource(OnRcspActionCallback<AuracastBroadcast> onRcspActionCallback) {
        this.f5346b.requestListeningSource(onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void reset(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5347c.reset(onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void setConfiguration(TransmitterSettings transmitterSettings, OnRcspActionCallback<List<SetResult>> onRcspActionCallback) {
        this.f5347c.setConfiguration(transmitterSettings, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.transmitter.IAuracastTransmitter
    public void shutdown(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5347c.shutdown(onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void startScan(ScanOption scanOption, OnRcspActionCallback<Integer> onRcspActionCallback) {
        this.f5346b.startScan(scanOption, onRcspActionCallback);
    }

    @Override // com.jieli.bluetooth.interfaces.rcsp.auracast.receiver.IAuracastReceiver
    public void stopScan(OnRcspActionCallback<Boolean> onRcspActionCallback) {
        this.f5346b.stopScan(onRcspActionCallback);
    }

    public AuracastAssistant(Context context, RcspOpImpl rcspOpImpl, BluetoothDevice bluetoothDevice) {
        super(rcspOpImpl);
        AuracastDevice auracastDevice = new AuracastDevice(rcspOpImpl, bluetoothDevice);
        this.f5345a = auracastDevice;
        this.f5346b = new AuracastReceiver(context, auracastDevice);
        this.f5347c = new AuracastTransmitter(auracastDevice);
    }
}
