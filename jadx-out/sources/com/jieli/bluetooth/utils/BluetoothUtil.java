package com.jieli.bluetooth.utils;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothA2dp;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattDescriptor;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothHeadset;
import android.content.Context;
import android.os.ParcelUuid;
import android.text.TextUtils;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.constant.BluetoothConstant;
import com.jieli.bluetooth.tool.DeviceAddrManager;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f6006a = "BluetoothUtil";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final char[] f6007b = "0123456789ABCDEF".toCharArray();

    public static boolean a(int i3, int i6) {
        return (i3 & i6) == i6;
    }

    public static byte[] addressCovertToByteArray(String str) {
        if (str != null && str.contains(":")) {
            String strReplace = str.replace(":", "");
            int length = strReplace.length() / 2;
            byte[] bArr = new byte[length];
            if (length == 6) {
                for (int i3 = 0; i3 < length; i3++) {
                    int i6 = i3 * 2;
                    int i7 = i6 + 2;
                    if (i7 <= strReplace.length()) {
                        try {
                            bArr[i3] = (byte) Integer.valueOf(strReplace.substring(i6, i7), 16).intValue();
                        } catch (Exception unused) {
                            return null;
                        }
                    }
                }
                return bArr;
            }
        }
        return null;
    }

    public static int changeConnectionStatus(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? 0 : 1;
        }
        return 3;
    }

    @Deprecated
    public static boolean connectDeviceA2dp(BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        return connectDeviceA2dp(CommonUtil.getMainContext(), bluetoothA2dp, bluetoothDevice);
    }

    @Deprecated
    public static boolean connectDeviceHfp(BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        return connectDeviceHfp(CommonUtil.getMainContext(), bluetoothHeadset, bluetoothDevice);
    }

    @Deprecated
    public static boolean createBond(BluetoothDevice bluetoothDevice, int i3) {
        return createBond(CommonUtil.getMainContext(), bluetoothDevice, i3);
    }

    public static boolean deviceEquals(BluetoothDevice bluetoothDevice, BluetoothDevice bluetoothDevice2) {
        return (bluetoothDevice == null || bluetoothDevice2 == null || !bluetoothDevice.getAddress().equals(bluetoothDevice2.getAddress())) ? false : true;
    }

    @Deprecated
    public static boolean deviceHasA2dp(BluetoothDevice bluetoothDevice) {
        return deviceHasA2dp(CommonUtil.getMainContext(), bluetoothDevice);
    }

    @Deprecated
    public static boolean deviceHasHfp(BluetoothDevice bluetoothDevice) {
        return deviceHasHfp(CommonUtil.getMainContext(), bluetoothDevice);
    }

    @Deprecated
    public static boolean deviceHasProfile(BluetoothDevice bluetoothDevice, UUID uuid) {
        return deviceHasProfile(CommonUtil.getMainContext(), bluetoothDevice, uuid);
    }

    @Deprecated
    public static boolean disableBluetooth() {
        return disableBluetooth(CommonUtil.getMainContext());
    }

    @Deprecated
    public static boolean disconnectDeviceA2dp(BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        return disconnectDeviceA2dp(CommonUtil.getMainContext(), bluetoothA2dp, bluetoothDevice);
    }

    @Deprecated
    public static boolean disconnectDeviceHfp(BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        return disconnectDeviceHfp(CommonUtil.getMainContext(), bluetoothHeadset, bluetoothDevice);
    }

    @Deprecated
    public static boolean enableBluetooth() {
        return enableBluetooth(CommonUtil.getMainContext());
    }

    public static int formatBleMtu(int i3) {
        if (i3 < 20) {
            i3 = 20;
        }
        if (i3 > 509) {
            return 509;
        }
        return i3;
    }

    @Deprecated
    public static BluetoothDevice getActivityDevice(BluetoothA2dp bluetoothA2dp) {
        return getActivityDevice(CommonUtil.getMainContext(), bluetoothA2dp);
    }

    public static int getBtAdapterConnectionState(BluetoothAdapter bluetoothAdapter) {
        if (bluetoothAdapter == null) {
            return 0;
        }
        try {
            Method method = BluetoothAdapter.class.getMethod("getConnectionState", null);
            method.setAccessible(true);
            Object objInvoke = method.invoke(bluetoothAdapter, null);
            if (objInvoke instanceof Integer) {
                return ((Integer) objInvoke).intValue();
            }
            return 0;
        } catch (Exception e7) {
            JL_Log.e(f6006a, "getBtAdapterConnectionState", "Exception: " + e7);
            return 0;
        }
    }

    @Deprecated
    public static List<BluetoothDevice> getConnectedBleDeviceList(Context context) {
        return (CommonUtil.checkHasConnectPermission(context) && isBluetoothEnable()) ? new ArrayList() : new ArrayList();
    }

    public static String getDeviceName(Context context, BluetoothDevice bluetoothDevice) {
        String name;
        return (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(context) || (name = bluetoothDevice.getName()) == null || name.isEmpty()) ? "N/A" : name;
    }

    public static int getDeviceProtocol(BluetoothOption bluetoothOption, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return 0;
        }
        return getDeviceProtocol(bluetoothOption, bluetoothDevice.getAddress());
    }

    @Deprecated
    public static List<BluetoothDevice> getPairedBLEDevices() {
        return getPairedBLEDevices(CommonUtil.getMainContext());
    }

    @Deprecated
    public static List<BluetoothDevice> getPairedDevices() {
        return getPairedDevices(CommonUtil.getMainContext());
    }

    public static BluetoothDevice getRemoteDevice(String str) {
        BluetoothAdapter defaultAdapter;
        if (!BluetoothAdapter.checkBluetoothAddress(str) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return null;
        }
        try {
            return defaultAdapter.getRemoteDevice(str);
        } catch (Exception e7) {
            JL_Log.e(f6006a, "getRemoteDevice", "Exception : " + e7);
            return null;
        }
    }

    public static List<BluetoothDevice> getSystemConnectedBtDeviceList() {
        return getSystemConnectedBtDeviceList(CommonUtil.getMainContext());
    }

    public static boolean hasBle(Context context) {
        return context != null && context.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le");
    }

    public static String hexDataCovetToAddress(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        if (bArr != null && bArr.length == 6) {
            for (int i3 = 0; i3 < bArr.length; i3++) {
                char[] cArr = f6007b;
                sb.append(cArr[(bArr[i3] & 255) >> 4]);
                sb.append(cArr[bArr[i3] & 15]);
                if (i3 != bArr.length - 1) {
                    sb.append(":");
                }
            }
        }
        return sb.toString();
    }

    public static byte[] hexStringCovertToByteArray(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i6 = i3 * 2;
            int i7 = i6 + 2;
            if (i7 <= str.length()) {
                try {
                    bArr[i3] = (byte) Integer.valueOf(str.substring(i6, i7), 16).intValue();
                } catch (Exception unused) {
                    return null;
                }
            }
        }
        return bArr;
    }

    @Deprecated
    public static boolean isBTConnected(BluetoothDevice bluetoothDevice) {
        return isBTConnected(CommonUtil.getMainContext(), bluetoothDevice);
    }

    @Deprecated
    public static boolean isBleConnected(Context context, BluetoothDevice bluetoothDevice) {
        List<BluetoothDevice> connectedBleDeviceList;
        if (bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context) && (connectedBleDeviceList = getConnectedBleDeviceList(context)) != null && !connectedBleDeviceList.isEmpty()) {
            Iterator<BluetoothDevice> it = connectedBleDeviceList.iterator();
            while (it.hasNext()) {
                if (deviceEquals(bluetoothDevice, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isBluetoothEnable() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter != null && defaultAdapter.isEnabled();
    }

    public static boolean isUseBle(BluetoothOption bluetoothOption) {
        return isUseBle(bluetoothOption, "");
    }

    public static void printBleGattServices(BluetoothDevice bluetoothDevice, BluetoothGatt bluetoothGatt, int i3) {
        if (bluetoothDevice == null || bluetoothGatt == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        sb.append(CommonUtil.formatString("\n[[\tBluetooth[%s], status:(%d)\t]]\n", printBtDeviceInfo(bluetoothDevice), Integer.valueOf(i3)));
        List<BluetoothGattService> services = bluetoothGatt.getServices();
        if (services != null) {
            sb.append(CommonUtil.formatString("[[\tService Size: (%d)\t]]\n", Integer.valueOf(services.size())));
            for (BluetoothGattService bluetoothGattService : services) {
                if (bluetoothGattService != null) {
                    sb.append(CommonUtil.formatString("[[\tService: [%s]\t]]\n", UuidUtil.read16BitUUID(bluetoothGattService.getUuid())));
                    List<BluetoothGattCharacteristic> characteristics = bluetoothGattService.getCharacteristics();
                    if (characteristics != null) {
                        sb.append(CommonUtil.formatString("[[\t\tcharacteristics Size: (%d)\t\t]]\n", Integer.valueOf(characteristics.size())));
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : characteristics) {
                            if (bluetoothGattCharacteristic != null) {
                                sb.append(CommonUtil.formatString("[[\t\tcharacteristic: [%s], %s\t\t]]\n", UuidUtil.read16BitUUID(bluetoothGattCharacteristic.getUuid()), a(bluetoothGattCharacteristic.getProperties())));
                                List<BluetoothGattDescriptor> descriptors = bluetoothGattCharacteristic.getDescriptors();
                                if (descriptors != null) {
                                    sb.append(CommonUtil.formatString("[[\t\t\tdescriptors Size: (%d)\t\t\t]]\n", Integer.valueOf(descriptors.size())));
                                    for (BluetoothGattDescriptor bluetoothGattDescriptor : descriptors) {
                                        if (bluetoothGattDescriptor != null) {
                                            sb.append(CommonUtil.formatString("[[\t\t\tdescriptor: [%s], value : [%s]\t\t\t]]\n", UuidUtil.read16BitUUID(bluetoothGattDescriptor.getUuid()), Integer.valueOf(bluetoothGattDescriptor.getPermissions()), CHexConver.byte2HexStr(bluetoothGattDescriptor.getValue())));
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        sb.append(CommonUtil.formatString("[[\tBluetooth[%s] Services show End\t]]\n", printBtDeviceInfo(bluetoothDevice)));
        JL_Log.d(f6006a, "printBleGattServices", sb.toString());
    }

    public static String printBoundState(int i3) {
        switch (i3) {
            case 10:
                return "BOND_NONE(10)";
            case 11:
                return "BOND_BONDING(11)";
            case 12:
                return "BOND_BONDED(12)";
            default:
                return CommonUtil.formatString("UNKNOWN_BOUND_STATE(%d)", Integer.valueOf(i3));
        }
    }

    public static String printBtConnection(int i3) {
        if (i3 == 0) {
            return "STATE_DISCONNECTED(0)";
        }
        if (i3 == 1) {
            return "STATE_CONNECTING(1)";
        }
        if (i3 != 2) {
            return i3 != 3 ? CommonUtil.formatString("UNKNOWN_STATE(%d)", Integer.valueOf(i3)) : "STATE_DISCONNECTING(3)";
        }
        return "STATE_CONNECTED(2)";
    }

    public static String printBtDeviceInfo(BluetoothDevice bluetoothDevice) {
        return printBtDeviceInfo(CommonUtil.getMainContext(), bluetoothDevice);
    }

    public static String printConnectionState(int i3) {
        if (i3 == 0) {
            return "CONNECTION_DISCONNECT(0)";
        }
        if (i3 == 1) {
            return "CONNECTION_OK(1)";
        }
        if (i3 == 2) {
            return "CONNECTION_FAILED(2)";
        }
        if (i3 != 3) {
            return i3 != 4 ? CommonUtil.formatString("UNKNOWN_CONNECTION(%d)", Integer.valueOf(i3)) : "CONNECTION_CONNECTED(4)";
        }
        return "CONNECTION_CONNECTING(3)";
    }

    public static String printResponseStatus(int i3) {
        switch (i3) {
            case 0:
                return "OPERATION_SUCCESS(0)";
            case 1:
                return "OPERATION_FAILED(1)";
            case 2:
                return "UNKNOWN_COMMAND(2)";
            case 3:
                return "DEVICE_BUSY(3)";
            case 4:
                return "NO_RESOURCE(4)";
            case 5:
                return "CRC_VERIFICATION_ERROR(5)";
            case 6:
                return "ALL_DATA_CRC_ERROR(6)";
            case 7:
                return "INVALID_PARAMETER(7)";
            case 8:
                return "REPLY_DATA_OUT_OF_BOUNDS(8)";
            default:
                return CommonUtil.formatString("UNKNOWN_STATUS(%d)", Integer.valueOf(i3));
        }
    }

    @Deprecated
    public static boolean refreshBleDeviceCache(BluetoothGatt bluetoothGatt) {
        return refreshBleDeviceCache(CommonUtil.getMainContext(), bluetoothGatt);
    }

    @Deprecated
    public static boolean removeBond(BluetoothDevice bluetoothDevice) {
        return removeBond(CommonUtil.getMainContext(), bluetoothDevice);
    }

    public static boolean requestLeConnectionUpdate(Context context, BluetoothGatt bluetoothGatt, int i3, int i6, int i7, int i8, int i9, int i10) {
        if (bluetoothGatt != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Class<?> cls = bluetoothGatt.getClass();
                Class cls2 = Integer.TYPE;
                Method method = cls.getMethod("requestLeConnectionUpdate", cls2, cls2, cls2, cls2, cls2, cls2);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothGatt, Integer.valueOf(i3), Integer.valueOf(i6), Integer.valueOf(i7), Integer.valueOf(i8), Integer.valueOf(i9), Integer.valueOf(i10));
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "requestLeConnectionUpdate", "Exception : " + e7);
            }
        }
        return false;
    }

    public static String reverseAddressString(String str) {
        if (!BluetoothAdapter.checkBluetoothAddress(str)) {
            return str;
        }
        if (str.contains(":")) {
            str = str.replaceAll(":", "");
        }
        byte[] bArrHexStringCovertToByteArray = hexStringCovertToByteArray(str);
        if (bArrHexStringCovertToByteArray == null) {
            return str;
        }
        byte[] bArr = new byte[6];
        int length = bArrHexStringCovertToByteArray.length - 1;
        int i3 = 0;
        while (true) {
            if (!(i3 < bArrHexStringCovertToByteArray.length) || !(length >= 0)) {
                return hexDataCovetToAddress(bArr);
            }
            bArr[i3] = bArrHexStringCovertToByteArray[length];
            i3++;
            length--;
        }
    }

    @Deprecated
    public static boolean setActivityDevice(BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        return setActivityDevice(CommonUtil.getMainContext(), bluetoothA2dp, bluetoothDevice);
    }

    public static String a(int i3) {
        StringBuilder sb = new StringBuilder();
        if (a(i3, 1)) {
            sb.append("BROADCAST");
        }
        if (a(i3, 2)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("READ");
        }
        if (a(i3, 4)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("WRITE NO RESPONSE");
        }
        if (a(i3, 8)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("WRITE");
        }
        if (a(i3, 16)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("NOTIFY");
        }
        if (a(i3, 32)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("INDICATE");
        }
        if (a(i3, 64)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("SIGNED WRITE");
        }
        if (a(i3, 128)) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append("EXTENDED PROPS");
        }
        return sb.toString();
    }

    public static boolean connectDeviceA2dp(Context context, BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        if (bluetoothA2dp != null && bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("connect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "connectDeviceA2dp", "Exception: " + e7);
            }
        }
        return false;
    }

    public static boolean connectDeviceHfp(Context context, BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        if (bluetoothHeadset != null && bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = bluetoothHeadset.getClass().getMethod("connect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothHeadset, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "connectDeviceHfp", "Exception : " + e7.getMessage());
            }
        }
        return false;
    }

    public static boolean createBond(Context context, BluetoothDevice bluetoothDevice, int i3) {
        if (bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = BluetoothDevice.class.getMethod("createBond", Integer.TYPE);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothDevice, Integer.valueOf(i3));
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "createBond", "transport : " + i3 + ", Exception : " + e7);
            }
        }
        return false;
    }

    public static boolean deviceHasA2dp(Context context, BluetoothDevice bluetoothDevice) {
        return deviceHasProfile(context, bluetoothDevice, BluetoothConstant.UUID_A2DP);
    }

    public static boolean deviceHasHfp(Context context, BluetoothDevice bluetoothDevice) {
        return deviceHasProfile(context, bluetoothDevice, BluetoothConstant.UUID_HFP);
    }

    public static boolean deviceHasProfile(Context context, BluetoothDevice bluetoothDevice, UUID uuid) {
        ParcelUuid[] uuids;
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(context) || !isBluetoothEnable() || uuid == null || TextUtils.isEmpty(uuid.toString()) || (uuids = bluetoothDevice.getUuids()) == null) {
            return false;
        }
        for (ParcelUuid parcelUuid : uuids) {
            if (parcelUuid != null && uuid.toString().equalsIgnoreCase(parcelUuid.toString())) {
                return true;
            }
        }
        return false;
    }

    public static boolean disableBluetooth(Context context) {
        BluetoothAdapter defaultAdapter;
        if (!CommonUtil.checkHasConnectPermission(context) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return false;
        }
        if (defaultAdapter.isEnabled()) {
            return defaultAdapter.disable();
        }
        return true;
    }

    public static boolean disconnectDeviceA2dp(Context context, BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        if (bluetoothA2dp != null && bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("disconnect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "disconnectDeviceA2dp", "Exception : " + e7);
            }
        }
        return false;
    }

    public static boolean disconnectDeviceHfp(Context context, BluetoothHeadset bluetoothHeadset, BluetoothDevice bluetoothDevice) {
        if (bluetoothHeadset != null && bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = bluetoothHeadset.getClass().getMethod("disconnect", BluetoothDevice.class);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothHeadset, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "disconnectDeviceHfp", "Exception : " + e7);
            }
        }
        return false;
    }

    public static boolean enableBluetooth(Context context) {
        BluetoothAdapter defaultAdapter;
        if (!CommonUtil.checkHasConnectPermission(context) || (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) == null) {
            return false;
        }
        if (defaultAdapter.isEnabled()) {
            return true;
        }
        return defaultAdapter.enable();
    }

    public static BluetoothDevice getActivityDevice(Context context, BluetoothA2dp bluetoothA2dp) {
        if (bluetoothA2dp != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("getActiveDevice", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, null);
                if (objInvoke instanceof BluetoothDevice) {
                    return (BluetoothDevice) objInvoke;
                }
                return null;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "getActivityDevice", "Exception: " + e7);
            }
        }
        return null;
    }

    public static int getDeviceProtocol(BluetoothOption bluetoothOption, String str) {
        if (bluetoothOption == null || bluetoothOption.isMandatoryUseBLE()) {
            return 0;
        }
        if (!DeviceAddrManager.isInit()) {
            return bluetoothOption.getPriority();
        }
        int priority = bluetoothOption.getPriority();
        int deviceConnectWay = DeviceAddrManager.getInstance().getDeviceConnectWay(str);
        return (deviceConnectWay == -1 || deviceConnectWay == priority) ? priority : deviceConnectWay;
    }

    public static List<BluetoothDevice> getPairedBLEDevices(Context context) {
        if (!CommonUtil.checkHasConnectPermission(context)) {
            return new ArrayList();
        }
        List<BluetoothDevice> pairedDevices = getPairedDevices(context);
        ArrayList arrayList = new ArrayList();
        for (BluetoothDevice bluetoothDevice : pairedDevices) {
            int type = bluetoothDevice.getType();
            if (type == 2 || type == 3) {
                arrayList.add(bluetoothDevice);
            }
        }
        return arrayList;
    }

    public static List<BluetoothDevice> getPairedDevices(Context context) {
        if (!CommonUtil.checkHasConnectPermission(context)) {
            return new ArrayList();
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            return new ArrayList();
        }
        if (!defaultAdapter.isEnabled()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        Set<BluetoothDevice> bondedDevices = defaultAdapter.getBondedDevices();
        if (bondedDevices != null) {
            arrayList.addAll(bondedDevices);
        }
        return arrayList;
    }

    public static List<BluetoothDevice> getSystemConnectedBtDeviceList(Context context) {
        if (!CommonUtil.checkHasConnectPermission(context)) {
            return new ArrayList();
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null || !defaultAdapter.isEnabled()) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList();
        try {
            int btAdapterConnectionState = getBtAdapterConnectionState(defaultAdapter);
            if (btAdapterConnectionState == 2 || btAdapterConnectionState == 0) {
                for (BluetoothDevice bluetoothDevice : defaultAdapter.getBondedDevices()) {
                    if (isBTConnected(context, bluetoothDevice)) {
                        arrayList.add(bluetoothDevice);
                    }
                }
            }
            return arrayList;
        } catch (Exception e7) {
            JL_Log.e(f6006a, "getSystemConnectedBtDeviceList", "Exception: " + e7);
            return arrayList;
        }
    }

    public static boolean isBTConnected(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = BluetoothDevice.class.getMethod("isConnected", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothDevice, null);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "isBTConnected", "Exception: " + e7);
            }
        }
        return false;
    }

    public static boolean isUseBle(BluetoothOption bluetoothOption, BluetoothDevice bluetoothDevice) {
        return bluetoothDevice != null ? isUseBle(bluetoothOption, bluetoothDevice.getAddress()) : isUseBle(bluetoothOption);
    }

    public static String printBtDeviceInfo(Context context, BluetoothDevice bluetoothDevice) {
        return printBtDeviceInfo(context, bluetoothDevice, true);
    }

    public static boolean refreshBleDeviceCache(Context context, BluetoothGatt bluetoothGatt) {
        if (bluetoothGatt != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = bluetoothGatt.getClass().getMethod("refresh", null);
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothGatt, null);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "refreshBleDeviceCache", "Exception : " + e7);
            }
        }
        return false;
    }

    public static boolean removeBond(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Object objInvoke = bluetoothDevice.getClass().getMethod("removeBond", null).invoke(bluetoothDevice, null);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "removeBond", "Exception: " + e7);
            }
        }
        return false;
    }

    public static boolean setActivityDevice(Context context, BluetoothA2dp bluetoothA2dp, BluetoothDevice bluetoothDevice) {
        if (bluetoothA2dp != null && bluetoothDevice != null && CommonUtil.checkHasConnectPermission(context)) {
            try {
                Method method = bluetoothA2dp.getClass().getMethod("setActiveDevice", bluetoothDevice.getClass());
                method.setAccessible(true);
                Object objInvoke = method.invoke(bluetoothA2dp, bluetoothDevice);
                if (objInvoke instanceof Boolean) {
                    return ((Boolean) objInvoke).booleanValue();
                }
                return false;
            } catch (Exception e7) {
                JL_Log.e(f6006a, "setActivityDevice", "Exception: " + e7);
            }
        }
        return false;
    }

    @SuppressLint({"MissingPermission"})
    public static String printBtDeviceInfo(Context context, BluetoothDevice bluetoothDevice, boolean z4) {
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(context)) {
            return "null";
        }
        if (z4) {
            return "name : " + bluetoothDevice.getName() + ", type : " + bluetoothDevice.getType() + ", address : " + bluetoothDevice.getAddress();
        }
        return bluetoothDevice.getAddress();
    }

    public static boolean isUseBle(BluetoothOption bluetoothOption, String str) {
        return getDeviceProtocol(bluetoothOption, str) == 0;
    }

    @Deprecated
    public static boolean createBond(BluetoothDevice bluetoothDevice) {
        return createBond(CommonUtil.getMainContext(), bluetoothDevice);
    }

    public static boolean createBond(Context context, BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null || !CommonUtil.checkHasConnectPermission(context)) {
            return false;
        }
        return bluetoothDevice.createBond();
    }
}
