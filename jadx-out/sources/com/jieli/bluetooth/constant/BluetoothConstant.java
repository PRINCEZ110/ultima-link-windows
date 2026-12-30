package com.jieli.bluetooth.constant;

import a3.n;
import com.yscoco.lib.util.LicenseUtil;
import java.util.Arrays;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public class BluetoothConstant {
    public static final int ALL_FILTER = 1;
    public static final int APPLE_VID = 76;
    public static final String BLE_FUNCTION = "ble";
    public static final int BLE_MTU_MAX = 509;
    public static final int BLE_MTU_MIN = 20;
    public static final String BLUETOOTH_MANAGER = "bluetooth";
    public static final String BOUND_FUNCTION = "bound";
    public static final String CLASSIC_FUNCTION = "classic";
    public static final int CONNECT_BLE_OR_SPP_TIMEOUT = 30000;
    public static final int CONNECT_TIMEOUT = 40000;
    public static final int DEFAULT_SCAN_TIMEOUT = 8000;
    public static final int DEFAULT_SEND_CMD_TIMEOUT = 2000;
    public static long DEVICE_MAX_DURATION = 1000;
    public static final String DISCOVERY_FUNCTION = "discovery";
    public static boolean ENABLE_AUTO_SEND_DATA = false;
    public static boolean ENABLE_BLE_IO_LOG = false;
    public static final int FAST_BOND_LIMIT_TIME = 5000;
    public static final int FLAG_FILTER = 2;
    public static int HANDLE_DATA_TIME = 30;
    public static final int HASH_FILTER = 3;
    public static final String HISTORY_FUNCTION = "history";
    public static final boolean IS_MANUALLY_RELEASE_RCSP = false;
    public static final String JL_BLUETOOTH = "jl_bluetooth";
    public static final int JL_VID = 1494;
    public static final String KEY_BLE_NOTIFICATION_CHARACTERISTIC_UUID = "ble_notification_characteristic_uuid";
    public static final String KEY_BLE_SERVICE_UUID = "ble_service_uuid";
    public static final String KEY_BLE_WRITE_CHARACTERISTIC_UUID = "ble_write_characteristic_uuid";
    public static final int NONE_FILTER = 0;
    public static final String OTA_FILTER_FLAG = "JLOTA";
    public static final int PAIR_OR_UNPAIR_TIMEOUT = 30000;
    public static final int PHY_LE_1M_MASK = 1;
    public static final int PHY_LE_2M_MASK = 2;
    public static final int PHY_LE_CODED_MASK = 4;
    public static final int PROTOCOL_TYPE_BLE = 0;
    public static final int PROTOCOL_TYPE_GATT_OVER_BR_EDR = 2;
    public static final int PROTOCOL_TYPE_SPP = 1;
    public static int RETRY_TIMES = 2;
    public static final int SCAN_TYPE_BLE = 0;
    public static final int SCAN_TYPE_CLASSIC = 1;
    public static final int SEND_DATA_MAX_TIMEOUT = 8000;
    public static final String SPP_FUNCTION = "spp";
    public static final int TRANSPORT_AUTO = 0;
    public static final int TRANSPORT_BREDR = 1;
    public static final int TRANSPORT_LE = 2;
    public static byte[] AUTH_VID = {5, -42};
    public static boolean IS_CHANGE_ACTIVITY_DEVICE = false;
    public static final UUID UUID_SERVICE = UUID.fromString("0000ae00-0000-1000-8000-00805f9b34fb");
    public static final UUID UUID_WRITE = UUID.fromString("0000ae01-0000-1000-8000-00805f9b34fb");
    public static final UUID UUID_NOTIFICATION = UUID.fromString("0000ae02-0000-1000-8000-00805f9b34fb");
    public static final UUID UUID_CLIENT_CHARACTERISTIC_CONFIG = UUID.fromString("00002902-0000-1000-8000-00805f9b34fb");
    public static final UUID UUID_HFP = UUID.fromString("0000111e-0000-1000-8000-00805f9b34fb");
    public static final UUID UUID_A2DP = UUID.fromString("0000110b-0000-1000-8000-00805f9b34fb");
    public static final UUID UUID_SPP = UUID.fromString("00001101-0000-1000-8000-00805f9b34fb");
    public static final UUID UUID_JIE_LI_SPP = UUID.fromString("0000ae00-0000-1000-8000-00805f9b34fc");
    public static int[] DEFAULT_EQ_FREQS = {31, 63, 125, 250, 500, LicenseUtil.VALIDATE_LINE, 2000, 4000, 8000, 16000};

    public static String printBleTransport(int i3) {
        if (i3 == 0) {
            return "TRANSPORT_AUTO(0)";
        }
        if (i3 != 1) {
            return i3 != 2 ? n.e(i3, "UNKNOWN_TRANSPORT : ") : "TRANSPORT_LE(2)";
        }
        return "TRANSPORT_BREDR(1)";
    }

    public static String printPhyMask(int i3) {
        if (i3 == 1) {
            return "PHY_LE_1M_MASK(1)";
        }
        if (i3 != 2) {
            return i3 != 4 ? n.e(i3, "UNKNOWN_PHY_MASK : ") : "PHY_LE_CODED_MASK(4)";
        }
        return "PHY_LE_2M_MASK(2)";
    }

    public static String printProtocolType(int i3) {
        if (i3 == 0) {
            return "PROTOCOL_TYPE_BLE(0)";
        }
        if (i3 != 1) {
            return i3 != 2 ? n.e(i3, "UNKNOWN_PROTOCOL_TYPE : ") : "PROTOCOL_TYPE_GATT_OVER_BR_EDR(2)";
        }
        return "PROTOCOL_TYPE_SPP(1)";
    }

    public static void setAuthVid(byte[] bArr) {
        if (bArr == null || bArr.length != 2 || Arrays.equals(AUTH_VID, bArr)) {
            return;
        }
        AUTH_VID = bArr;
    }
}
