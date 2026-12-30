package com.jieli.bluetooth.bean.ble;

import a3.n;
import com.jieli.bluetooth.utils.UuidUtil;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BleCharacteristic {
    private final UUID characteristicUUID;
    private final boolean isPrimary;
    private final int requiredProperty;
    private final UUID serviceUUID;

    public BleCharacteristic(UUID uuid, UUID uuid2, int i3) {
        this(uuid, uuid2, i3, false);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BleCharacteristic)) {
            return false;
        }
        BleCharacteristic bleCharacteristic = (BleCharacteristic) obj;
        return this.serviceUUID.equals(bleCharacteristic.getServiceUUID()) && this.characteristicUUID.equals(bleCharacteristic.getCharacteristicUUID());
    }

    public UUID getCharacteristicUUID() {
        return this.characteristicUUID;
    }

    public int getRequiredProperty() {
        return this.requiredProperty;
    }

    public UUID getServiceUUID() {
        return this.serviceUUID;
    }

    public boolean hasProperty(int i3) {
        return (this.requiredProperty & i3) == i3;
    }

    public int hashCode() {
        return this.characteristicUUID.hashCode() + this.serviceUUID.hashCode();
    }

    public boolean isPrimary() {
        return this.isPrimary;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BleCharacteristic{serviceUUID=");
        sb.append(UuidUtil.read16BitUUID(this.serviceUUID));
        sb.append(", characteristicUUID=");
        sb.append(UuidUtil.read16BitUUID(this.characteristicUUID));
        sb.append(", requiredProperty=");
        sb.append(this.requiredProperty);
        sb.append(", isPrimary=");
        return n.n(sb, this.isPrimary, '}');
    }

    public BleCharacteristic(UUID uuid, UUID uuid2, int i3, boolean z4) {
        this.serviceUUID = uuid;
        this.characteristicUUID = uuid2;
        this.requiredProperty = i3;
        this.isPrimary = z4;
    }
}
