package com.yscoco.lib.util;

import android.annotation.SuppressLint;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import java.lang.reflect.Method;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothUtil {
    private static final String TAG = "BluetoothUtil";

    public static BluetoothDevice getBluetoothDevice(String str) {
        BluetoothAdapter defaultAdapter;
        if (isBluetoothAddress(str) && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
            return defaultAdapter.getRemoteDevice(str);
        }
        return null;
    }

    @SuppressLint({"MissingPermission"})
    public static Set<BluetoothDevice> getBondedDeviceList() {
        HashSet hashSet = new HashSet();
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        return defaultAdapter == null ? hashSet : defaultAdapter.getBondedDevices();
    }

    public static String getDeviceAlias(String str) {
        BluetoothDevice bluetoothDevice = getBluetoothDevice(str);
        return bluetoothDevice == null ? "" : bluetoothDevice.getAlias();
    }

    public static boolean isBluetoothAddress(String str) {
        if (str == null || str.length() != 17) {
            return false;
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            char cCharAt = str.charAt(i3);
            if (i3 % 3 == 2) {
                if (cCharAt != ':') {
                    return false;
                }
            } else if ((cCharAt < '0' || cCharAt > '9') && ((cCharAt < 'a' || cCharAt > 'f') && (cCharAt < 'A' || cCharAt > 'F'))) {
                return false;
            }
        }
        return true;
    }

    public static boolean isBluetoothEnable() {
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        if (defaultAdapter == null) {
            return false;
        }
        return defaultAdapter.isEnabled();
    }

    public static boolean isConnectClassicBT(String str) {
        BluetoothDevice bluetoothDevice;
        if (!isBluetoothAddress(str)) {
            return false;
        }
        BluetoothAdapter defaultAdapter = BluetoothAdapter.getDefaultAdapter();
        try {
            Method declaredMethod = BluetoothAdapter.class.getDeclaredMethod("getConnectionState", null);
            declaredMethod.setAccessible(true);
            if (((Integer) declaredMethod.invoke(defaultAdapter, null)).intValue() != 2 || (bluetoothDevice = getBluetoothDevice(str)) == null) {
                return false;
            }
            Method declaredMethod2 = BluetoothDevice.class.getDeclaredMethod("isConnected", null);
            declaredMethod.setAccessible(true);
            return ((Boolean) declaredMethod2.invoke(bluetoothDevice, null)).booleanValue();
        } catch (Exception e7) {
            e7.printStackTrace();
            return false;
        }
    }

    public static String maskMacAddress(String str) {
        if (!isBluetoothAddress(str)) {
            return str;
        }
        String[] strArrSplit = str.split(":");
        strArrSplit[2] = "**";
        strArrSplit[3] = "**";
        StringBuilder sb = new StringBuilder();
        for (String str2 : strArrSplit) {
            if (sb.length() > 0) {
                sb.append(":");
            }
            sb.append(str2);
        }
        return sb.toString();
    }

    public static boolean removeBond(BluetoothDevice bluetoothDevice) {
        if (bluetoothDevice == null) {
            return false;
        }
        try {
            return ((Boolean) BluetoothDevice.class.getMethod("removeBond", null).invoke(bluetoothDevice, null)).booleanValue();
        } catch (Exception e7) {
            e7.printStackTrace();
            return true;
        }
    }
}
