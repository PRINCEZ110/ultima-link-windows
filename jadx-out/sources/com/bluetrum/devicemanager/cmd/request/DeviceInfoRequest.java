package com.bluetrum.devicemanager.cmd.request;

import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class DeviceInfoRequest extends Request {
    private byte[] payload;

    private DeviceInfoRequest() {
        super(Command.COMMAND_DEVICE_INFO);
        this.payload = new byte[0];
    }

    public static DeviceInfoRequest defaultInfoRequest() {
        return new DeviceInfoRequest().requireDevicePower().requireFirmwareVersion().requireBluetoothName().requireEqSettings().requireKeySettings().requireCaseKeySettings().requireDeviceVolume().requirePlayState().requireWorkMode().requireInEarStatus().requireLanguageSetting().requireAutoAnswer().requireAncMode().requireIsTws().requireTwsConnected().requireLedSwitch().requireFwChecksum().requireAncGain().requireTransparencyGain().requireAncGainNum().requireTransparencyGainNum().requireAllEqSettings().requireMainSide().requireProductColor().requireSoundEffect3d().requireDeviceCapabilities().requireDeviceSpace().requireDeviceLDAC().requireDoubleConnect();
    }

    @Override // com.bluetrum.devicemanager.cmd.Command
    public byte[] getPayload() {
        return this.payload;
    }

    public DeviceInfoRequest requireAllEqSettings() {
        return requireInfo((byte) 21);
    }

    public DeviceInfoRequest requireAncGain() {
        return requireInfo((byte) 17);
    }

    public DeviceInfoRequest requireAncGainNum() {
        return requireInfo((byte) 19);
    }

    public DeviceInfoRequest requireAncMode() {
        return requireInfo((byte) 12);
    }

    public DeviceInfoRequest requireAutoAnswer() {
        return requireInfo((byte) 11);
    }

    public DeviceInfoRequest requireBluetoothName() {
        return requireInfo((byte) 3);
    }

    public DeviceInfoRequest requireCaseKeySettings() {
        return requireInfo((byte) 48);
    }

    public DeviceInfoRequest requireDeviceCapabilities() {
        return requireInfo((byte) -2);
    }

    public DeviceInfoRequest requireDeviceLDAC() {
        return requireInfo((byte) 50);
    }

    public DeviceInfoRequest requireDevicePower() {
        return requireInfo((byte) 1);
    }

    public DeviceInfoRequest requireDeviceSpace() {
        return requireInfo((byte) 49);
    }

    public DeviceInfoRequest requireDeviceVolume() {
        return requireInfo((byte) 6);
    }

    public DeviceInfoRequest requireDoubleConnect() {
        return requireInfo((byte) 25);
    }

    public DeviceInfoRequest requireEqSettings() {
        return requireInfo((byte) 4);
    }

    public DeviceInfoRequest requireFirmwareVersion() {
        return requireInfo((byte) 2);
    }

    public DeviceInfoRequest requireFwChecksum() {
        return requireInfo((byte) 16);
    }

    public DeviceInfoRequest requireInEarStatus() {
        return requireInfo((byte) 9);
    }

    public DeviceInfoRequest requireInfo(byte b3) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = this.payload;
        byteArrayOutputStream.write(bArr, 0, bArr.length);
        byteArrayOutputStream.write(b3);
        byteArrayOutputStream.write(0);
        this.payload = byteArrayOutputStream.toByteArray();
        return this;
    }

    public DeviceInfoRequest requireIsTws() {
        return requireInfo((byte) 13);
    }

    public DeviceInfoRequest requireKeySettings() {
        return requireInfo((byte) 5);
    }

    public DeviceInfoRequest requireLanguageSetting() {
        return requireInfo((byte) 10);
    }

    public DeviceInfoRequest requireLedSwitch() {
        return requireInfo((byte) 15);
    }

    public DeviceInfoRequest requireMainSide() {
        return requireInfo((byte) 22);
    }

    public DeviceInfoRequest requireMaxPacketSize() {
        return requireInfo((byte) -1);
    }

    public DeviceInfoRequest requirePlayState() {
        return requireInfo((byte) 7);
    }

    public DeviceInfoRequest requireProductColor() {
        return requireInfo((byte) 23);
    }

    public DeviceInfoRequest requireSoundEffect3d() {
        return requireInfo((byte) 24);
    }

    public DeviceInfoRequest requireTransparencyGain() {
        return requireInfo((byte) 18);
    }

    public DeviceInfoRequest requireTransparencyGainNum() {
        return requireInfo((byte) 20);
    }

    public DeviceInfoRequest requireTwsConnected() {
        return requireInfo((byte) 14);
    }

    public DeviceInfoRequest requireWorkMode() {
        return requireInfo((byte) 8);
    }

    public DeviceInfoRequest(byte b3) {
        super(Command.COMMAND_DEVICE_INFO);
        this.payload = new byte[0];
        requireInfo(b3);
    }
}
