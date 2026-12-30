package com.yscoco.kanha.sdk.abmate;

import androidx.lifecycle.x;
import androidx.lifecycle.y;
import com.bluetrum.devicemanager.DeviceCommManager;
import com.bluetrum.devicemanager.cmd.Command;
import com.bluetrum.devicemanager.cmd.Request;
import com.bluetrum.devicemanager.cmd.payloadhandler.BooleanPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.BytePayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.ByteToIntegerPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.FirmwareChecksumPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.IntegerPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.KeyCasePayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.KeyPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.PowerPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.RemoteEqSettingPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.RemoteEqSettingsPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.ResponsePayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.StringPayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.TlvResponsePayloadHandler;
import com.bluetrum.devicemanager.cmd.payloadhandler.UInt16ToIntegerPayloadHandler;
import com.bluetrum.devicemanager.cmd.request.KeyRequest;
import com.bluetrum.devicemanager.cmd.request.MusicControlRequest;
import com.bluetrum.devicemanager.models.DevicePower;
import com.bluetrum.devicemanager.models.RemoteEqSetting;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class DefaultDeviceCommManager extends DeviceCommManager {
    private final y devicePower = new y(0);
    private final y deviceFirmwareVersion = new y(0);
    private final y deviceName = new y(0);
    private final y deviceEqSetting = new y(0);
    private final y deviceKeySettings = new y(0);
    private final y deviceCaseKeySettings = new y(0);
    private final y deviceVolume = new y(0);
    private final y devicePlayState = new y(0);
    private final y deviceWorkMode = new y(0);
    private final y deviceInEarStatus = new y(0);
    private final y deviceLanguageSetting = new y(0);
    private final y deviceAutoAnswer = new y(0);
    private final y deviceAncMode = new y(0);
    private final y deviceIsTws = new y(0);
    private final y deviceTwsConnected = new y(0);
    private final y deviceLedSwitch = new y(0);
    private final y deviceFwChecksum = new y(0);
    private final y deviceAncGain = new y(0);
    private final y deviceTransparencyGain = new y(0);
    private final y deviceAncGainNum = new y(0);
    private final y deviceTransparencyGainNum = new y(0);
    private final y deviceRemoteEqSettings = new y(0);
    private final y deviceLeftIsMainSide = new y(0);
    private final y deviceProductColor = new y(0);
    private final y deviceSoundEffect3d = new y(0);
    private final y deviceCapacities = new y(0);
    private final y deviceLDAC = new y(0);
    private final y deviceSpace = new y(0);
    private final y doubleConnect = new y(0);
    private boolean enableRequestToDevInfo = true;
    private final Map<Byte, Byte> requestToDeviceInfoMap = new HashMap();

    public DefaultDeviceCommManager() {
        registerDefaultResponseCallables();
        registerDefaultNotificationCallables();
        registerDefaultDeviceInfoCallables();
        registerRequestToDeviceInfoMaps();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deviceCaseKeySettingsChanged(Map<Integer, Object> map) {
        Map<Integer, Object> map2 = (Map) this.deviceCaseKeySettings.d();
        if (map2 != null) {
            map2.putAll(map);
            map = map2;
        }
        this.deviceCaseKeySettings.k(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void deviceKeySettingsChanged(Map<Integer, Integer> map) {
        Map<Integer, Integer> map2 = (Map) this.deviceKeySettings.d();
        if (map2 != null) {
            map2.putAll(map);
            map = map2;
        }
        this.deviceKeySettings.k(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void processRequestToDevInfo(Request request, Object obj) {
        MusicControlRequest musicControlRequest;
        byte controlType;
        Boolean bool;
        Byte b3 = this.requestToDeviceInfoMap.get(Byte.valueOf(request.getCommand()));
        if (b3 != null) {
            if ((obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
                processDeviceInfo(b3.byteValue(), request.getPayload());
                return;
            }
            if (obj instanceof Map) {
                if (!(request instanceof KeyRequest)) {
                    if ((request instanceof MusicControlRequest) && (controlType = (musicControlRequest = (MusicControlRequest) request).getControlType()) == 1 && (bool = (Boolean) ((Map) obj).get(Byte.valueOf(controlType))) != null && bool.booleanValue()) {
                        processDeviceInfo(b3.byteValue(), new byte[]{musicControlRequest.getVolume()});
                        return;
                    }
                    return;
                }
                KeyRequest keyRequest = (KeyRequest) request;
                byte keyType = keyRequest.getKeyType();
                Boolean bool2 = (Boolean) ((Map) obj).get(Byte.valueOf(keyType));
                if (bool2 == null || !bool2.booleanValue()) {
                    return;
                }
                HashMap map = new HashMap();
                map.put(Integer.valueOf(keyType), Integer.valueOf(keyRequest.getKeyFunction()));
                deviceKeySettingsChanged(map);
            }
        }
    }

    private void registerDefaultDeviceInfoCallables() {
        final y yVar = this.devicePower;
        Objects.requireNonNull(yVar);
        final int i3 = 0;
        registerDeviceInfoCallback((byte) 1, PowerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar2;
                Object obj2;
                switch (i3) {
                    case 0:
                        yVar2 = yVar;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar2 = yVar;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar2 = yVar;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar2 = yVar;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar2 = yVar;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar2 = yVar;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar2 = yVar;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar2 = yVar;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar2.k(obj2);
            }
        });
        final y yVar2 = this.deviceFirmwareVersion;
        Objects.requireNonNull(yVar2);
        final int i6 = 4;
        registerDeviceInfoCallback((byte) 2, IntegerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar3;
                Object obj2;
                switch (i6) {
                    case 0:
                        yVar3 = yVar2;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar3 = yVar2;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar3 = yVar2;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar3 = yVar2;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar3 = yVar2;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar3 = yVar2;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar3 = yVar2;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar3 = yVar2;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar3.k(obj2);
            }
        });
        final y yVar3 = this.deviceName;
        Objects.requireNonNull(yVar3);
        final int i7 = 6;
        registerDeviceInfoCallback((byte) 3, StringPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar4;
                Object obj2;
                switch (i7) {
                    case 0:
                        yVar4 = yVar3;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar4 = yVar3;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar4 = yVar3;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar4 = yVar3;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar4 = yVar3;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar4 = yVar3;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar4 = yVar3;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar4 = yVar3;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar4.k(obj2);
            }
        });
        final y yVar4 = this.deviceEqSetting;
        Objects.requireNonNull(yVar4);
        final int i8 = 7;
        registerDeviceInfoCallback((byte) 4, RemoteEqSettingPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar5;
                Object obj2;
                switch (i8) {
                    case 0:
                        yVar5 = yVar4;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar5 = yVar4;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar5 = yVar4;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar5 = yVar4;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar5 = yVar4;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar5 = yVar4;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar5 = yVar4;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar5 = yVar4;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar5.k(obj2);
            }
        });
        final int i9 = 1;
        registerDeviceInfoCallback((byte) 5, KeyPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback(this) { // from class: com.yscoco.kanha.sdk.abmate.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DefaultDeviceCommManager f8187b;

            {
                this.f8187b = this;
            }

            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                switch (i9) {
                    case 0:
                        this.f8187b.deviceCaseKeySettingsChanged((Map) obj);
                        break;
                    default:
                        this.f8187b.deviceKeySettingsChanged((Map) obj);
                        break;
                }
            }
        });
        final y yVar5 = this.deviceVolume;
        Objects.requireNonNull(yVar5);
        final int i10 = 2;
        registerDeviceInfoCallback((byte) 6, BytePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar6;
                Object obj2;
                switch (i10) {
                    case 0:
                        yVar6 = yVar5;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar6 = yVar5;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar6 = yVar5;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar6 = yVar5;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar6 = yVar5;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar6 = yVar5;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar6 = yVar5;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar6 = yVar5;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar6.k(obj2);
            }
        });
        final y yVar6 = this.devicePlayState;
        Objects.requireNonNull(yVar6);
        final int i11 = 1;
        registerDeviceInfoCallback((byte) 7, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar7;
                Object obj2;
                switch (i11) {
                    case 0:
                        yVar7 = yVar6;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar7 = yVar6;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar7 = yVar6;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar7 = yVar6;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar7 = yVar6;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar7 = yVar6;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar7 = yVar6;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar7 = yVar6;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar7.k(obj2);
            }
        });
        final y yVar7 = this.deviceWorkMode;
        Objects.requireNonNull(yVar7);
        final int i12 = 2;
        registerDeviceInfoCallback((byte) 8, BytePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar8;
                Object obj2;
                switch (i12) {
                    case 0:
                        yVar8 = yVar7;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar8 = yVar7;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar8 = yVar7;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar8 = yVar7;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar8 = yVar7;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar8 = yVar7;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar8 = yVar7;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar8 = yVar7;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar8.k(obj2);
            }
        });
        final y yVar8 = this.deviceInEarStatus;
        Objects.requireNonNull(yVar8);
        final int i13 = 1;
        registerDeviceInfoCallback((byte) 9, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar9;
                Object obj2;
                switch (i13) {
                    case 0:
                        yVar9 = yVar8;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar9 = yVar8;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar9 = yVar8;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar9 = yVar8;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar9 = yVar8;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar9 = yVar8;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar9 = yVar8;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar9 = yVar8;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar9.k(obj2);
            }
        });
        final y yVar9 = this.deviceLanguageSetting;
        Objects.requireNonNull(yVar9);
        final int i14 = 2;
        registerDeviceInfoCallback((byte) 10, BytePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar10;
                Object obj2;
                switch (i14) {
                    case 0:
                        yVar10 = yVar9;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar10 = yVar9;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar10 = yVar9;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar10 = yVar9;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar10 = yVar9;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar10 = yVar9;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar10 = yVar9;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar10 = yVar9;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar10.k(obj2);
            }
        });
        final y yVar10 = this.deviceAutoAnswer;
        Objects.requireNonNull(yVar10);
        final int i15 = 1;
        registerDeviceInfoCallback((byte) 11, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar11;
                Object obj2;
                switch (i15) {
                    case 0:
                        yVar11 = yVar10;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar11 = yVar10;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar11 = yVar10;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar11 = yVar10;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar11 = yVar10;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar11 = yVar10;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar11 = yVar10;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar11 = yVar10;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar11.k(obj2);
            }
        });
        final y yVar11 = this.deviceAncMode;
        Objects.requireNonNull(yVar11);
        final int i16 = 2;
        registerDeviceInfoCallback((byte) 12, BytePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar12;
                Object obj2;
                switch (i16) {
                    case 0:
                        yVar12 = yVar11;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar12 = yVar11;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar12 = yVar11;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar12 = yVar11;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar12 = yVar11;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar12 = yVar11;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar12 = yVar11;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar12 = yVar11;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar12.k(obj2);
            }
        });
        final y yVar12 = this.deviceIsTws;
        Objects.requireNonNull(yVar12);
        final int i17 = 1;
        registerDeviceInfoCallback((byte) 13, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar13;
                Object obj2;
                switch (i17) {
                    case 0:
                        yVar13 = yVar12;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar13 = yVar12;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar13 = yVar12;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar13 = yVar12;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar13 = yVar12;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar13 = yVar12;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar13 = yVar12;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar13 = yVar12;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar13.k(obj2);
            }
        });
        final y yVar13 = this.deviceTwsConnected;
        Objects.requireNonNull(yVar13);
        registerDeviceInfoCallback((byte) 14, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar14;
                Object obj2;
                switch (i17) {
                    case 0:
                        yVar14 = yVar13;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar14 = yVar13;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar14 = yVar13;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar14 = yVar13;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar14 = yVar13;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar14 = yVar13;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar14 = yVar13;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar14 = yVar13;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar14.k(obj2);
            }
        });
        final y yVar14 = this.deviceLedSwitch;
        Objects.requireNonNull(yVar14);
        registerDeviceInfoCallback((byte) 15, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar15;
                Object obj2;
                switch (i17) {
                    case 0:
                        yVar15 = yVar14;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar15 = yVar14;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar15 = yVar14;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar15 = yVar14;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar15 = yVar14;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar15 = yVar14;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar15 = yVar14;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar15 = yVar14;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar15.k(obj2);
            }
        });
        final y yVar15 = this.deviceFwChecksum;
        Objects.requireNonNull(yVar15);
        final int i18 = 3;
        registerDeviceInfoCallback((byte) 16, FirmwareChecksumPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar16;
                Object obj2;
                switch (i18) {
                    case 0:
                        yVar16 = yVar15;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar16 = yVar15;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar16 = yVar15;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar16 = yVar15;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar16 = yVar15;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar16 = yVar15;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar16 = yVar15;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar16 = yVar15;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar16.k(obj2);
            }
        });
        final y yVar16 = this.deviceAncGain;
        Objects.requireNonNull(yVar16);
        final int i19 = 4;
        registerDeviceInfoCallback((byte) 17, ByteToIntegerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar17;
                Object obj2;
                switch (i19) {
                    case 0:
                        yVar17 = yVar16;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar17 = yVar16;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar17 = yVar16;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar17 = yVar16;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar17 = yVar16;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar17 = yVar16;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar17 = yVar16;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar17 = yVar16;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar17.k(obj2);
            }
        });
        final y yVar17 = this.deviceTransparencyGain;
        Objects.requireNonNull(yVar17);
        final int i20 = 4;
        registerDeviceInfoCallback((byte) 18, ByteToIntegerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar18;
                Object obj2;
                switch (i20) {
                    case 0:
                        yVar18 = yVar17;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar18 = yVar17;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar18 = yVar17;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar18 = yVar17;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar18 = yVar17;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar18 = yVar17;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar18 = yVar17;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar18 = yVar17;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar18.k(obj2);
            }
        });
        final y yVar18 = this.deviceAncGainNum;
        Objects.requireNonNull(yVar18);
        registerDeviceInfoCallback((byte) 19, ByteToIntegerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar19;
                Object obj2;
                switch (i20) {
                    case 0:
                        yVar19 = yVar18;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar19 = yVar18;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar19 = yVar18;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar19 = yVar18;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar19 = yVar18;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar19 = yVar18;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar19 = yVar18;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar19 = yVar18;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar19.k(obj2);
            }
        });
        final y yVar19 = this.deviceTransparencyGainNum;
        Objects.requireNonNull(yVar19);
        registerDeviceInfoCallback((byte) 20, ByteToIntegerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i20) {
                    case 0:
                        yVar110 = yVar19;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar19;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar19;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar19;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar19;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar19;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar19;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar19;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final y yVar20 = this.deviceRemoteEqSettings;
        Objects.requireNonNull(yVar20);
        final int i21 = 5;
        registerDeviceInfoCallback((byte) 21, RemoteEqSettingsPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i21) {
                    case 0:
                        yVar110 = yVar20;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar20;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar20;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar20;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar20;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar20;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar20;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar20;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final y yVar21 = this.deviceLeftIsMainSide;
        Objects.requireNonNull(yVar21);
        final int i22 = 1;
        registerDeviceInfoCallback((byte) 22, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i22) {
                    case 0:
                        yVar110 = yVar21;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar21;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar21;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar21;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar21;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar21;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar21;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar21;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final y yVar22 = this.deviceProductColor;
        Objects.requireNonNull(yVar22);
        final int i23 = 4;
        registerDeviceInfoCallback((byte) 23, IntegerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i23) {
                    case 0:
                        yVar110 = yVar22;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar22;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar22;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar22;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar22;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar22;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar22;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar22;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final y yVar23 = this.deviceSoundEffect3d;
        Objects.requireNonNull(yVar23);
        final int i24 = 1;
        registerDeviceInfoCallback((byte) 24, BooleanPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i24) {
                    case 0:
                        yVar110 = yVar23;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar23;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar23;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar23;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar23;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar23;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar23;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar23;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final y yVar24 = this.deviceCapacities;
        Objects.requireNonNull(yVar24);
        final int i25 = 4;
        registerDeviceInfoCallback((byte) -2, UInt16ToIntegerPayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i25) {
                    case 0:
                        yVar110 = yVar24;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar24;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar24;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar24;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar24;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar24;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar24;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar24;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final int i26 = 0;
        registerDeviceInfoCallback((byte) 48, KeyCasePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback(this) { // from class: com.yscoco.kanha.sdk.abmate.d

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DefaultDeviceCommManager f8187b;

            {
                this.f8187b = this;
            }

            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                switch (i26) {
                    case 0:
                        this.f8187b.deviceCaseKeySettingsChanged((Map) obj);
                        break;
                    default:
                        this.f8187b.deviceKeySettingsChanged((Map) obj);
                        break;
                }
            }
        });
        final y yVar25 = this.doubleConnect;
        Objects.requireNonNull(yVar25);
        final int i27 = 2;
        registerDeviceInfoCallback((byte) 25, BytePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i27) {
                    case 0:
                        yVar110 = yVar25;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar25;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar25;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar25;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar25;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar25;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar25;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar25;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final y yVar26 = this.deviceLDAC;
        Objects.requireNonNull(yVar26);
        registerDeviceInfoCallback((byte) 50, BytePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i27) {
                    case 0:
                        yVar110 = yVar26;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar26;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar26;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar26;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar26;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar26;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar26;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar26;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
        final y yVar27 = this.deviceSpace;
        Objects.requireNonNull(yVar27);
        registerDeviceInfoCallback((byte) 49, BytePayloadHandler.class, new DeviceCommManager.DeviceInfoCallback() { // from class: com.yscoco.kanha.sdk.abmate.a
            @Override // com.bluetrum.devicemanager.DeviceCommManager.DeviceInfoCallback
            public final void onReceiveInfo(Object obj) {
                y yVar110;
                Object obj2;
                switch (i27) {
                    case 0:
                        yVar110 = yVar27;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar110 = yVar27;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar110 = yVar27;
                        obj2 = (Byte) obj;
                        break;
                    case 3:
                        yVar110 = yVar27;
                        obj2 = (byte[]) obj;
                        break;
                    case 4:
                        yVar110 = yVar27;
                        obj2 = (Integer) obj;
                        break;
                    case 5:
                        yVar110 = yVar27;
                        obj2 = (List) obj;
                        break;
                    case 6:
                        yVar110 = yVar27;
                        obj2 = (String) obj;
                        break;
                    default:
                        yVar110 = yVar27;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar110.k(obj2);
            }
        });
    }

    private void registerDefaultNotificationCallables() {
        final y yVar = this.devicePower;
        Objects.requireNonNull(yVar);
        final int i3 = 0;
        registerNotificationCallback((byte) 1, PowerPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar2;
                Object obj2;
                switch (i3) {
                    case 0:
                        yVar2 = yVar;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar2 = yVar;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar2 = yVar;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar2 = yVar;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar2 = yVar;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar2.k(obj2);
            }
        });
        final y yVar2 = this.deviceEqSetting;
        Objects.requireNonNull(yVar2);
        final int i6 = 4;
        registerNotificationCallback((byte) 4, RemoteEqSettingPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar3;
                Object obj2;
                switch (i6) {
                    case 0:
                        yVar3 = yVar2;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar3 = yVar2;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar3 = yVar2;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar3 = yVar2;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar3 = yVar2;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar3.k(obj2);
            }
        });
        final int i7 = 1;
        registerNotificationCallback((byte) 5, KeyPayloadHandler.class, new DeviceCommManager.NotificationCallback(this) { // from class: com.yscoco.kanha.sdk.abmate.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DefaultDeviceCommManager f8185b;

            {
                this.f8185b = this;
            }

            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                switch (i7) {
                    case 0:
                        this.f8185b.deviceCaseKeySettingsChanged((Map) obj);
                        break;
                    default:
                        this.f8185b.deviceKeySettingsChanged((Map) obj);
                        break;
                }
            }
        });
        final y yVar3 = this.deviceVolume;
        Objects.requireNonNull(yVar3);
        final int i8 = 3;
        registerNotificationCallback((byte) 6, BytePayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar4;
                Object obj2;
                switch (i8) {
                    case 0:
                        yVar4 = yVar3;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar4 = yVar3;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar4 = yVar3;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar4 = yVar3;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar4 = yVar3;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar4.k(obj2);
            }
        });
        final y yVar4 = this.devicePlayState;
        Objects.requireNonNull(yVar4);
        final int i9 = 1;
        registerNotificationCallback((byte) 7, BooleanPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar5;
                Object obj2;
                switch (i9) {
                    case 0:
                        yVar5 = yVar4;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar5 = yVar4;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar5 = yVar4;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar5 = yVar4;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar5 = yVar4;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar5.k(obj2);
            }
        });
        final y yVar5 = this.deviceWorkMode;
        Objects.requireNonNull(yVar5);
        final int i10 = 3;
        registerNotificationCallback((byte) 8, BytePayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar6;
                Object obj2;
                switch (i10) {
                    case 0:
                        yVar6 = yVar5;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar6 = yVar5;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar6 = yVar5;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar6 = yVar5;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar6 = yVar5;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar6.k(obj2);
            }
        });
        final y yVar6 = this.deviceInEarStatus;
        Objects.requireNonNull(yVar6);
        final int i11 = 1;
        registerNotificationCallback((byte) 9, BooleanPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar7;
                Object obj2;
                switch (i11) {
                    case 0:
                        yVar7 = yVar6;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar7 = yVar6;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar7 = yVar6;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar7 = yVar6;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar7 = yVar6;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar7.k(obj2);
            }
        });
        final y yVar7 = this.deviceLanguageSetting;
        Objects.requireNonNull(yVar7);
        final int i12 = 3;
        registerNotificationCallback((byte) 10, BytePayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar8;
                Object obj2;
                switch (i12) {
                    case 0:
                        yVar8 = yVar7;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar8 = yVar7;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar8 = yVar7;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar8 = yVar7;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar8 = yVar7;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar8.k(obj2);
            }
        });
        final y yVar8 = this.deviceAncMode;
        Objects.requireNonNull(yVar8);
        registerNotificationCallback((byte) 12, BytePayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar9;
                Object obj2;
                switch (i12) {
                    case 0:
                        yVar9 = yVar8;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar9 = yVar8;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar9 = yVar8;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar9 = yVar8;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar9 = yVar8;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar9.k(obj2);
            }
        });
        final y yVar9 = this.deviceTwsConnected;
        Objects.requireNonNull(yVar9);
        final int i13 = 1;
        registerNotificationCallback((byte) 14, BooleanPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar10;
                Object obj2;
                switch (i13) {
                    case 0:
                        yVar10 = yVar9;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar10 = yVar9;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar10 = yVar9;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar10 = yVar9;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar10 = yVar9;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar10.k(obj2);
            }
        });
        final y yVar10 = this.deviceLedSwitch;
        Objects.requireNonNull(yVar10);
        registerNotificationCallback((byte) 15, BooleanPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar11;
                Object obj2;
                switch (i13) {
                    case 0:
                        yVar11 = yVar10;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar11 = yVar10;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar11 = yVar10;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar11 = yVar10;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar11 = yVar10;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar11.k(obj2);
            }
        });
        final y yVar11 = this.deviceAncGain;
        Objects.requireNonNull(yVar11);
        final int i14 = 2;
        registerNotificationCallback((byte) 17, ByteToIntegerPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar12;
                Object obj2;
                switch (i14) {
                    case 0:
                        yVar12 = yVar11;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar12 = yVar11;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar12 = yVar11;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar12 = yVar11;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar12 = yVar11;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar12.k(obj2);
            }
        });
        final y yVar12 = this.deviceTransparencyGain;
        Objects.requireNonNull(yVar12);
        final int i15 = 2;
        registerNotificationCallback((byte) 18, ByteToIntegerPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar13;
                Object obj2;
                switch (i15) {
                    case 0:
                        yVar13 = yVar12;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar13 = yVar12;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar13 = yVar12;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar13 = yVar12;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar13 = yVar12;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar13.k(obj2);
            }
        });
        final y yVar13 = this.deviceLeftIsMainSide;
        Objects.requireNonNull(yVar13);
        final int i16 = 1;
        registerNotificationCallback((byte) 22, BooleanPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar14;
                Object obj2;
                switch (i16) {
                    case 0:
                        yVar14 = yVar13;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar14 = yVar13;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar14 = yVar13;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar14 = yVar13;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar14 = yVar13;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar14.k(obj2);
            }
        });
        final y yVar14 = this.deviceSoundEffect3d;
        Objects.requireNonNull(yVar14);
        registerNotificationCallback((byte) 24, BooleanPayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar15;
                Object obj2;
                switch (i16) {
                    case 0:
                        yVar15 = yVar14;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar15 = yVar14;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar15 = yVar14;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar15 = yVar14;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar15 = yVar14;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar15.k(obj2);
            }
        });
        final int i17 = 0;
        registerNotificationCallback((byte) 48, KeyCasePayloadHandler.class, new DeviceCommManager.NotificationCallback(this) { // from class: com.yscoco.kanha.sdk.abmate.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DefaultDeviceCommManager f8185b;

            {
                this.f8185b = this;
            }

            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                switch (i17) {
                    case 0:
                        this.f8185b.deviceCaseKeySettingsChanged((Map) obj);
                        break;
                    default:
                        this.f8185b.deviceKeySettingsChanged((Map) obj);
                        break;
                }
            }
        });
        final y yVar15 = this.doubleConnect;
        Objects.requireNonNull(yVar15);
        final int i18 = 3;
        registerNotificationCallback((byte) 25, BytePayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar16;
                Object obj2;
                switch (i18) {
                    case 0:
                        yVar16 = yVar15;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar16 = yVar15;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar16 = yVar15;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar16 = yVar15;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar16 = yVar15;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar16.k(obj2);
            }
        });
        final y yVar16 = this.deviceSpace;
        Objects.requireNonNull(yVar16);
        registerNotificationCallback((byte) 49, BytePayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar17;
                Object obj2;
                switch (i18) {
                    case 0:
                        yVar17 = yVar16;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar17 = yVar16;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar17 = yVar16;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar17 = yVar16;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar17 = yVar16;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar17.k(obj2);
            }
        });
        final y yVar17 = this.deviceLDAC;
        Objects.requireNonNull(yVar17);
        registerNotificationCallback((byte) 50, BytePayloadHandler.class, new DeviceCommManager.NotificationCallback() { // from class: com.yscoco.kanha.sdk.abmate.b
            @Override // com.bluetrum.devicemanager.DeviceCommManager.NotificationCallback
            public final void onReceiveNotification(Object obj) {
                y yVar18;
                Object obj2;
                switch (i18) {
                    case 0:
                        yVar18 = yVar17;
                        obj2 = (DevicePower) obj;
                        break;
                    case 1:
                        yVar18 = yVar17;
                        obj2 = (Boolean) obj;
                        break;
                    case 2:
                        yVar18 = yVar17;
                        obj2 = (Integer) obj;
                        break;
                    case 3:
                        yVar18 = yVar17;
                        obj2 = (Byte) obj;
                        break;
                    default:
                        yVar18 = yVar17;
                        obj2 = (RemoteEqSetting) obj;
                        break;
                }
                yVar18.k(obj2);
            }
        });
    }

    private void registerDefaultResponseCallables() {
        registerResponseCallable(Command.COMMAND_DEVICE_INFO, ResponsePayloadHandler.class);
        registerResponseCallable((byte) 32, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_AUTO_SHUTDOWN, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_FACTORY_RESET, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_WORK_MODE, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_IN_EAR_DETECT, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_LANGUAGE, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_FIND_DEVICE, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_AUTO_ANSWER, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_ANC_MODE, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_BLUETOOTH_NAME, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_LED_MODE, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_CLEAR_PAIR_RECORD, ResponsePayloadHandler.class);
        registerResponseCallable((byte) 48, ResponsePayloadHandler.class);
        registerResponseCallable((byte) 49, ResponsePayloadHandler.class);
        registerResponseCallable((byte) 50, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_MUSIC_CONTROL, TlvResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_KEY, TlvResponsePayloadHandler.class);
        registerResponseCallable((byte) 64, TlvResponsePayloadHandler.class);
        registerResponseCallable((byte) 65, ResponsePayloadHandler.class);
        registerResponseCallable(Command.COMMAND_LDAC_MODE, ResponsePayloadHandler.class);
    }

    private void registerRequestToDeviceInfoMaps() {
        registerRequestToDeviceInfoMap((byte) 32, (byte) 4);
        registerRequestToDeviceInfoMap(Command.COMMAND_WORK_MODE, (byte) 8);
        registerRequestToDeviceInfoMap(Command.COMMAND_IN_EAR_DETECT, (byte) 9);
        registerRequestToDeviceInfoMap(Command.COMMAND_LANGUAGE, (byte) 10);
        registerRequestToDeviceInfoMap(Command.COMMAND_AUTO_ANSWER, (byte) 11);
        registerRequestToDeviceInfoMap(Command.COMMAND_ANC_MODE, (byte) 12);
        registerRequestToDeviceInfoMap(Command.COMMAND_BLUETOOTH_NAME, (byte) 3);
        registerRequestToDeviceInfoMap(Command.COMMAND_LED_MODE, (byte) 15);
        registerRequestToDeviceInfoMap((byte) 48, (byte) 17);
        registerRequestToDeviceInfoMap((byte) 49, (byte) 18);
        registerRequestToDeviceInfoMap((byte) 50, (byte) 24);
        registerRequestToDeviceInfoMap(Command.COMMAND_ONE_DRAG_TWO, (byte) 25);
        registerRequestToDeviceInfoMap((byte) 65, (byte) 49);
        registerRequestToDeviceInfoMap(Command.COMMAND_LDAC_MODE, (byte) 50);
        registerRequestToDeviceInfoMap(Command.COMMAND_MUSIC_CONTROL, (byte) 6);
        registerRequestToDeviceInfoMap(Command.COMMAND_KEY, (byte) 5);
        registerRequestToDeviceInfoMap((byte) 64, (byte) 48);
    }

    public void enableRequestToDevInfo(boolean z4) {
        this.enableRequestToDevInfo = z4;
    }

    public x getDeviceAncGain() {
        return this.deviceAncGain;
    }

    public x getDeviceAncGainNum() {
        return this.deviceAncGainNum;
    }

    public x getDeviceAncMode() {
        return this.deviceAncMode;
    }

    public x getDeviceAutoAnswer() {
        return this.deviceAutoAnswer;
    }

    public x getDeviceCapacities() {
        return this.deviceCapacities;
    }

    public x getDeviceCaseKeySettings() {
        return this.deviceCaseKeySettings;
    }

    public x getDeviceEqSetting() {
        return this.deviceEqSetting;
    }

    public x getDeviceFirmwareVersion() {
        return this.deviceFirmwareVersion;
    }

    public x getDeviceFwChecksum() {
        return this.deviceFwChecksum;
    }

    public x getDeviceInEarStatus() {
        return this.deviceInEarStatus;
    }

    public x getDeviceIsTws() {
        return this.deviceIsTws;
    }

    public x getDeviceKeySettings() {
        return this.deviceKeySettings;
    }

    public x getDeviceLDAC() {
        return this.deviceLDAC;
    }

    public x getDeviceLanguageSetting() {
        return this.deviceLanguageSetting;
    }

    public x getDeviceLedSwitch() {
        return this.deviceLedSwitch;
    }

    public x getDeviceLeftIsMainSide() {
        return this.deviceLeftIsMainSide;
    }

    public x getDeviceName() {
        return this.deviceName;
    }

    public x getDevicePlayState() {
        return this.devicePlayState;
    }

    public x getDevicePower() {
        return this.devicePower;
    }

    public x getDeviceProductColor() {
        return this.deviceProductColor;
    }

    public x getDeviceRemoteEqSettings() {
        return this.deviceRemoteEqSettings;
    }

    public x getDeviceSoundEffect3d() {
        return this.deviceSoundEffect3d;
    }

    public x getDeviceSpace() {
        return this.deviceSpace;
    }

    public x getDeviceTransparencyGain() {
        return this.deviceTransparencyGain;
    }

    public x getDeviceTransparencyGainNum() {
        return this.deviceTransparencyGainNum;
    }

    public x getDeviceTwsConnected() {
        return this.deviceTwsConnected;
    }

    public x getDeviceVolume() {
        return this.deviceVolume;
    }

    public x getDeviceWorkMode() {
        return this.deviceWorkMode;
    }

    public x getDoubleConnect() {
        return this.doubleConnect;
    }

    public void registerRequestToDeviceInfoMap(byte b3, byte b5) {
        this.requestToDeviceInfoMap.put(Byte.valueOf(b3), Byte.valueOf(b5));
    }

    public void resetDeviceStatus() {
        this.devicePower.i(null);
        this.deviceFirmwareVersion.i(null);
        this.deviceName.i(null);
        this.deviceEqSetting.i(null);
        this.deviceKeySettings.i(null);
        this.deviceCaseKeySettings.i(null);
        this.deviceVolume.i(null);
        this.devicePlayState.i(null);
        this.deviceWorkMode.i(null);
        this.deviceInEarStatus.i(null);
        this.deviceLanguageSetting.i(null);
        this.deviceAutoAnswer.i(null);
        this.deviceAncMode.i(null);
        this.deviceIsTws.i(null);
        this.deviceTwsConnected.i(null);
        this.deviceLedSwitch.i(null);
        this.deviceAncGain.i(null);
        this.deviceTransparencyGain.i(null);
        this.deviceAncGainNum.i(null);
        this.deviceTransparencyGainNum.i(null);
        this.deviceRemoteEqSettings.i(null);
        this.deviceLeftIsMainSide.i(null);
        this.deviceProductColor.i(null);
        this.deviceSoundEffect3d.i(null);
        this.deviceCapacities.i(null);
        this.doubleConnect.i(null);
        this.deviceSpace.i(null);
        this.deviceLDAC.i(null);
    }

    @Override // com.bluetrum.devicemanager.DeviceCommManager
    public void sendRequest(Request request, final DeviceCommManager.RequestCallback requestCallback) {
        super.sendRequest(request, new DeviceCommManager.RequestCallback() { // from class: com.yscoco.kanha.sdk.abmate.DefaultDeviceCommManager.1
            @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
            public void onComplete(Request request2, Object obj) {
                DeviceCommManager.RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onComplete(request2, obj);
                }
                if (DefaultDeviceCommManager.this.enableRequestToDevInfo) {
                    DefaultDeviceCommManager.this.processRequestToDevInfo(request2, obj);
                }
            }

            @Override // com.bluetrum.devicemanager.DeviceCommManager.RequestCallback
            public void onTimeout(Request request2) {
                DeviceCommManager.RequestCallback requestCallback2 = requestCallback;
                if (requestCallback2 != null) {
                    requestCallback2.onTimeout(request2);
                }
            }
        });
    }

    public void unregisterRequestToDeviceInfoMap(byte b3) {
        this.requestToDeviceInfoMap.remove(Byte.valueOf(b3));
    }
}
