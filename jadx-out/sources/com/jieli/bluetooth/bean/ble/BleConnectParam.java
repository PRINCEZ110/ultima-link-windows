package com.jieli.bluetooth.bean.ble;

import a3.n;
import com.jieli.bluetooth.bean.base.ConnectParam;
import com.jieli.bluetooth.constant.BluetoothConstant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BleConnectParam extends ConnectParam {
    private final List<BleCharacteristic> bleCharacteristics;

    @Deprecated
    private boolean isAutoConnectBle;
    private boolean isMandatoryUseBLE;
    private boolean isUseBleBondWay;
    private int mtu;
    private int preferredPhy;
    private boolean reconnect;
    private long reconnectDelay;
    private int retryCount;
    private int retryLimit;
    private int transport;

    public BleConnectParam() {
        this(30000L);
    }

    public void addBleCharacteristic(BleCharacteristic bleCharacteristic) {
        if (this.bleCharacteristics.contains(bleCharacteristic)) {
            return;
        }
        this.bleCharacteristics.add(bleCharacteristic);
    }

    public boolean canRetry() {
        int i3 = this.retryCount + 1;
        this.retryCount = i3;
        return i3 <= this.retryLimit;
    }

    public List<BleCharacteristic> getBleCharacteristicList(int i3) {
        ArrayList arrayList = new ArrayList();
        for (BleCharacteristic bleCharacteristic : getBleCharacteristics()) {
            if (bleCharacteristic.hasProperty(i3)) {
                arrayList.add(bleCharacteristic);
            }
        }
        return arrayList;
    }

    public List<BleCharacteristic> getBleCharacteristics() {
        return this.bleCharacteristics;
    }

    public List<BleCharacteristic> getBleNotifictionCharacteristicList() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(getBleCharacteristicList(16));
        arrayList.addAll(getBleCharacteristicList(32));
        return arrayList;
    }

    public int getMtu() {
        return this.mtu;
    }

    public int getPreferredPhy() {
        return this.preferredPhy;
    }

    public long getReconnectDelay() {
        return this.reconnectDelay;
    }

    public int getRetryLimit() {
        return this.retryLimit;
    }

    public int getTransport() {
        return this.transport;
    }

    @Deprecated
    public boolean isAutoConnectBle() {
        return this.isAutoConnectBle;
    }

    public boolean isMandatoryUseBLE() {
        return this.isMandatoryUseBLE;
    }

    public boolean isReconnect() {
        return this.reconnect;
    }

    public boolean isUseBleBondWay() {
        return this.isUseBleBondWay;
    }

    public void resetRetryCount() {
        this.retryCount = 0;
    }

    @Deprecated
    public BleConnectParam setAutoConnectBle(boolean z4) {
        this.isAutoConnectBle = z4;
        return this;
    }

    public BleConnectParam setCommunicationUUID(UUID uuid, UUID uuid2, UUID uuid3) {
        addBleCharacteristic(new BleCharacteristic(uuid, uuid3, 16, true));
        addBleCharacteristic(new BleCharacteristic(uuid, uuid2, 12, true));
        return this;
    }

    public BleConnectParam setMandatoryUseBLE(boolean z4) {
        this.isMandatoryUseBLE = z4;
        return this;
    }

    public BleConnectParam setMtu(int i3) {
        this.mtu = i3;
        return this;
    }

    public BleConnectParam setPreferredPhy(int i3) {
        this.preferredPhy = i3;
        return this;
    }

    public BleConnectParam setReconnect(boolean z4) {
        this.reconnect = z4;
        return this;
    }

    public BleConnectParam setReconnectDelay(long j2) {
        this.reconnectDelay = j2;
        return this;
    }

    public BleConnectParam setRetryLimit(int i3) {
        this.retryLimit = i3;
        return this;
    }

    public BleConnectParam setTransport(int i3) {
        this.transport = i3;
        return this;
    }

    public BleConnectParam setUseBleBondWay(boolean z4) {
        this.isUseBleBondWay = z4;
        return this;
    }

    @Override // com.jieli.bluetooth.bean.base.ConnectParam
    public String toString() {
        StringBuilder sb = new StringBuilder("BleConnectParam{reconnect=");
        sb.append(this.reconnect);
        sb.append(", isMandatoryUseBLE=");
        sb.append(this.isMandatoryUseBLE);
        sb.append(", mtu=");
        sb.append(this.mtu);
        sb.append(",\n bleCharacteristics=");
        sb.append(this.bleCharacteristics);
        sb.append(",\n isUseBleBondWay=");
        sb.append(this.isUseBleBondWay);
        sb.append(", isAutoConnectBle=");
        sb.append(this.isAutoConnectBle);
        sb.append(", preferredPhy=");
        sb.append(BluetoothConstant.printPhyMask(this.preferredPhy));
        sb.append(", transport=");
        sb.append(BluetoothConstant.printBleTransport(this.transport));
        sb.append(", reconnectDelay=");
        sb.append(this.reconnectDelay);
        sb.append(", retryLimit=");
        sb.append(this.retryLimit);
        sb.append(", retryCount=");
        return n.k(sb, this.retryCount, '}');
    }

    public BleConnectParam(long j2) {
        super(0, j2);
        this.reconnect = true;
        this.isMandatoryUseBLE = false;
        this.mtu = 20;
        this.isUseBleBondWay = false;
        this.isAutoConnectBle = false;
        this.preferredPhy = 1;
        this.transport = 2;
        this.retryLimit = 1;
        this.bleCharacteristics = new ArrayList();
        setCommunicationUUID(BluetoothConstant.UUID_SERVICE, BluetoothConstant.UUID_WRITE, BluetoothConstant.UUID_NOTIFICATION);
    }
}
