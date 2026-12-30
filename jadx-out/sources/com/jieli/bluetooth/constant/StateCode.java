package com.jieli.bluetooth.constant;

import a3.n;
import com.jieli.bluetooth.annotation.SyncState;
import com.jieli.bluetooth.utils.CommonUtil;

/* JADX INFO: loaded from: classes.dex */
public class StateCode {
    public static final int ADV_SETTINGS_ERROR_DEVICE_NAME_LENGTH_OVER_LIMIT = 2;
    public static final int ADV_SETTINGS_ERROR_IN_GAME_MODE = 1;
    public static final int ADV_SETTINGS_ERROR_LED_SETTINGS_FAILED = 3;

    @Deprecated
    public static final int CONNECTION_CONNECTED = 4;
    public static final int CONNECTION_CONNECTING = 3;
    public static final int CONNECTION_DISCONNECT = 0;
    public static final int CONNECTION_FAILED = 2;
    public static final int CONNECTION_OK = 1;
    public static final int RESULT_CAN_UPDATE = 0;
    public static final int RESULT_DEVICE_IN_AUDIO_PLAYING = 4;
    public static final int RESULT_DEVICE_IN_CALL = 3;
    public static final int RESULT_DEVICE_IS_BUSY = 5;
    public static final int RESULT_DEVICE_LOW_VOLTAGE_EQUIPMENT = 1;
    public static final int RESULT_FAIL = 1;
    public static final int RESULT_FAILED = 6;
    public static final int RESULT_FIRMWARE_INFO_ERROR = 2;
    public static final int RESULT_FIRMWARE_VERSION_NO_CHANGE = 3;
    public static final int RESULT_HEADSET_NOT_IN_CHARGING_BIN = 5;
    public static final int RESULT_INVALID_PARAM = 2;
    public static final int RESULT_IN_PROGRESS = 1;
    public static final int RESULT_OK = 0;
    public static final int RESULT_SUCCESS = 0;
    public static final int RESULT_TWS_NOT_CONNECT = 4;
    public static final int SCAN_TYPE_FLAG_CONTENT = 0;

    @Deprecated
    public static final int SCAN_TYPE_FLAG_EDR_MESSAGE = 4;

    @Deprecated
    public static final int SCAN_TYPE_FLAG_PAIRED = 1;

    @Deprecated
    public static final int SCAN_TYPE_FLAG_PHONE_VIRTUAL_ADDRESS = 2;

    @Deprecated
    public static final int SCAN_TYPE_FLAG_PID = 3;
    public static final int STATE_IDLE = 0;
    public static final int STATE_SYNCING = 1;
    public static final int STATE_SYNC_OK = 2;
    public static final int STATE_UNKNOWN = -1;
    public static final int STATUS_ALL_DATA_CRC_ERROR = 6;
    public static final int STATUS_BUSY = 3;
    public static final int STATUS_CRC_ERROR = 5;
    public static final int STATUS_FAIL = 1;
    public static final int STATUS_NO_RESOURCE = 4;
    public static final int STATUS_PARAMETER_ERROR = 7;
    public static final int STATUS_RESPONSE_DATA_OVER_LIMIT = 8;
    public static final int STATUS_SUCCESS = 0;
    public static final int STATUS_UNKOWN_CMD = 2;
    public static final int SYNC_ERR_BROADCAST_ADDRESS = 2;
    public static final int SYNC_ERR_BROADCAST_CODE = 4;
    public static final int SYNC_ERR_BROADCAST_ID = 3;
    public static final int SYNC_ERR_BROADCAST_NAME = 1;
    public static final int SYNC_ERR_FAILED = 5;
    public static final int SYNC_ERR_LOST = 7;
    public static final int SYNC_ERR_NONE = 0;
    public static final int SYNC_ERR_TIMEOUT = 6;
    public static final int TWS_HEADSET_STATUS_CONNECTED = 2;
    public static final int TWS_HEADSET_STATUS_CONNECTING = 3;
    public static final int TWS_HEADSET_STATUS_DIMISS = 0;
    public static final int TWS_HEADSET_STATUS_DISCONNECTED = 1;
    public static final int TWS_HEADSET_STATUS_NOT_SUPPORTED_BR_EDR = 15;
    public static final int TWS_HEADSET_STATUS_NO_ALLOWED_CONNECTION = 4;
    public static final int UPGRADE_RESULT_CMD_TIMEOUT = 8;
    public static final int UPGRADE_RESULT_COMPLETE = 0;
    public static final int UPGRADE_RESULT_DATA_CHECK_ERROR = 1;
    public static final int UPGRADE_RESULT_DOWNLOAD_BOOT_LOADER_SUCCESS = 128;
    public static final int UPGRADE_RESULT_ENCRYPTED_KEY_NOT_MATCH = 3;
    public static final int UPGRADE_RESULT_ERROR_LENGTH = 6;
    public static final int UPGRADE_RESULT_FAIL = 2;
    public static final int UPGRADE_RESULT_FLASH_READ = 7;
    public static final int UPGRADE_RESULT_UPGRADE_FILE_ERROR = 4;
    public static final int UPGRADE_RESULT_UPGRADE_TYPE_ERROR = 5;

    public static String printSyncError(int i3) {
        switch (i3) {
            case 0:
                return "Success";
            case 1:
                return "Wrong Broadcast Name.";
            case 2:
                return "Wrong Broadcast Address.";
            case 3:
                return "Wrong Broadcast ID.";
            case 4:
                return "Wrong Broadcast Code.";
            case 5:
                return "Broadcast synchronization failed.";
            case 6:
                return "Broadcast synchronization timeout.";
            case 7:
                return "Broadcast synchronization lost.";
            default:
                return n.e(i3, "UNKNOWN SYNC ERROR : ");
        }
    }

    public static String printSyncState(@SyncState int i3) {
        if (i3 == -1) {
            return "STATE_UNKNOWN(-1)";
        }
        if (i3 == 0) {
            return "STATE_IDLE(0)";
        }
        if (i3 != 1) {
            return i3 != 2 ? CommonUtil.formatString("UNKNOWN_SYNC_STATE(%d)", Integer.valueOf(i3)) : "STATE_SYNC_OK(2)";
        }
        return "STATE_SYNCING(1)";
    }
}
