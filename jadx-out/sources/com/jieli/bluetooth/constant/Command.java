package com.jieli.bluetooth.constant;

import com.jieli.bluetooth.bean.cmdHandler.AlarmExpandCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.AuracastAssistantCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.BatchHandler;
import com.jieli.bluetooth.bean.cmdHandler.CustomCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.DataCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.DataTransferCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.DeviceExtendParamCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.DisconnectClassicBluetoothCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.EmitterCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.ExternalFlashCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.FileBrowseCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.FileTransferCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.FunctionCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.GetDevConfigureCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.GetDevMD5CmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.GetLowLatencySettingsCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.GetTargetFeatureMapCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.GetTargetInfoCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.HealthCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.LargeFileTransferCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.LrcCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.NotifyAppInfoCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.NotifyCommunicationWayCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.NotifyPhoneNumberPlayModeCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.OtaCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.PhoneCallRequestCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.PublicSettingsCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.QueryPhoneBtInfoCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.RcspCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.ReadErrorMsgCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.ReadFileFromDeviceCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.SearchDevCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.SetDevStorageCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.SettingsMtuCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.SmallFileTransferCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.SpeechCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.SysInfoCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.TranslationModeCmdHandler;
import com.jieli.bluetooth.bean.cmdHandler.TwsCmdHandler;
import com.jieli.bluetooth.interfaces.command.ICmdHandler;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class Command {
    public static final int CMD_ADV_DEVICE_NOTIFY = 194;
    public static final int CMD_ADV_DEV_REQUEST_OPERATION = 196;
    public static final int CMD_ADV_GET_INFO = 193;
    public static final int CMD_ADV_NOTIFY_SETTINGS = 195;
    public static final int CMD_ADV_SETTINGS = 192;
    public static final int CMD_AURACAST_ASSISTANT = 53;
    public static final int CMD_BATCH = 38;
    public static final int CMD_CANCEL_LARGE_FILE_TRANSFER = 30;
    public static final int CMD_CUSTOM = 240;
    public static final int CMD_DATA = 1;
    public static final int CMD_DATA_TRANSFER = 48;
    public static final int CMD_DELETE_FILE_BY_NAME = 35;
    public static final int CMD_DEV_PARAM_EXTEND = 39;
    public static final int CMD_DISCONNECT_CLASSIC_BLUETOOTH = 6;
    public static final int CMD_EXTERNAL_FLASH_IO_CTRL = 26;
    public static final int CMD_EXTRA_CUSTOM = 255;
    public static final int CMD_FILE_BROWSE_DELETE = 31;
    public static final int CMD_FORMAT_DEVICE = 34;
    public static final int CMD_FUNCTION = 14;
    public static final int CMD_GET_DEVICE_CONFIG_INFO = 217;
    public static final int CMD_GET_DEV_MD5 = 212;
    public static final int CMD_GET_EXTERNAL_FLASH_MSG = 214;
    public static final int CMD_GET_LOW_LATENCY_SETTINGS = 213;
    public static final int CMD_GET_SYS_INFO = 7;
    public static final int CMD_GET_TARGET_FEATURE_MAP = 2;
    public static final int CMD_GET_TARGET_INFO = 3;
    public static final int CMD_LARGE_FILE_TRANSFER_GET_NAME = 32;
    public static final int CMD_LARGE_FILE_TRANSFER_OP = 29;
    public static final int CMD_LRC_GET_START = 15;
    public static final int CMD_LRC_GET_STOP = 16;
    public static final int CMD_LRC_PUSH_START_TTS = 17;

    @Deprecated
    public static final int CMD_NOTIFY_DEVICE_APP_INFO = 208;

    @Deprecated
    public static final int CMD_NOTIFY_FILE_TRANSFER_OP = 24;
    public static final int CMD_NOTIFY_PREPARE_ENV = 33;
    public static final int CMD_OTA_ENTER_UPDATE_MODE = 227;
    public static final int CMD_OTA_EXIT_UPDATE_MODE = 228;
    public static final int CMD_OTA_GET_DEVICE_REFRESH_FIRMWARE_STATUS = 230;
    public static final int CMD_OTA_GET_DEVICE_UPDATE_FILE_INFO_OFFSET = 225;
    public static final int CMD_OTA_INQUIRE_DEVICE_IF_CAN_UPDATE = 226;
    public static final int CMD_OTA_NOTIFY_UPDATE_CONTENT_SIZE = 232;
    public static final int CMD_OTA_SEND_FIRMWARE_UPDATE_BLOCK = 229;
    public static final int CMD_PHONE_CALL_REQUEST = 10;
    public static final int CMD_PHONE_NUMBER_PLAY_MODE = 241;
    public static final int CMD_PUBLIC_SETTINGS = 51;
    public static final int CMD_PUSH_MESSAGE_TO_DEVICE = 161;
    public static final int CMD_QUERY_CONNECTED_PHONE_BT_INFO = 49;
    public static final int CMD_READ_ERROR_MSG = 41;
    public static final int CMD_READ_FILE_FROM_DEVICE = 36;
    public static final int CMD_REBOOT_DEVICE = 231;
    public static final int CMD_RECEIVE_SPEECH_CANCEL = 210;
    public static final int CMD_RECEIVE_SPEECH_START = 4;
    public static final int CMD_RECEIVE_SPEECH_STOP = 5;
    public static final int CMD_RTC_EXPAND = 37;
    public static final int CMD_SEARCH_DEVICE = 25;
    public static final int CMD_SETTINGS_COMMUNICATION_MTU = 209;
    public static final int CMD_SET_DEVICE_STORAGE = 216;
    public static final int CMD_SET_SYS_INFO = 8;
    public static final int CMD_SMALL_FILE_TRANSFER = 40;
    public static final int CMD_START_FILE_BROWSE = 12;

    @Deprecated
    public static final int CMD_START_FILE_TRANSFER = 22;
    public static final int CMD_START_LARGE_FILE_TRANSFER = 27;
    public static final int CMD_START_PERIPHERALS_SCAN = 18;
    public static final int CMD_STOP_FILE_BROWSE = 13;

    @Deprecated
    public static final int CMD_STOP_FILE_TRANSFER = 23;
    public static final int CMD_STOP_LARGE_FILE_TRANSFER = 28;
    public static final int CMD_STOP_PERIPHERALS_SCAN = 20;
    public static final int CMD_SWITCH_DEVICE_REQUEST = 11;
    public static final int CMD_SYS_INFO_AUTO_UPDATE = 9;
    public static final int CMD_TRANSLATION_MODE = 52;
    public static final int CMD_UPDATE_PERIPHERALS_RESULT = 19;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<Integer, ICmdHandler> f5088a;

    public static Map<Integer, ICmdHandler> getValidCommandList() {
        if (f5088a == null) {
            f5088a = new HashMap();
        }
        if (f5088a.isEmpty()) {
            f5088a.put(1, new DataCmdHandler());
            f5088a.put(2, new GetTargetFeatureMapCmdHandler());
            f5088a.put(3, new GetTargetInfoCmdHandler());
            f5088a.put(4, new SpeechCmdHandler());
            f5088a.put(5, new SpeechCmdHandler());
            f5088a.put(6, new DisconnectClassicBluetoothCmdHandler());
            f5088a.put(7, new SysInfoCmdHandler());
            f5088a.put(8, new SysInfoCmdHandler());
            f5088a.put(9, new SysInfoCmdHandler());
            f5088a.put(10, new PhoneCallRequestCmdHandler());
            f5088a.put(11, new NotifyCommunicationWayCmdHandler());
            f5088a.put(12, new FileBrowseCmdHandler());
            f5088a.put(35, new FileBrowseCmdHandler());
            f5088a.put(13, new FileBrowseCmdHandler());
            f5088a.put(31, new FileBrowseCmdHandler());
            f5088a.put(34, new FileBrowseCmdHandler());
            f5088a.put(15, new LrcCmdHandler());
            f5088a.put(16, new LrcCmdHandler());
            f5088a.put(17, new LrcCmdHandler());
            f5088a.put(14, new FunctionCmdHandler());
            f5088a.put(225, new OtaCmdHandler());
            f5088a.put(226, new OtaCmdHandler());
            f5088a.put(227, new OtaCmdHandler());
            f5088a.put(228, new OtaCmdHandler());
            f5088a.put(229, new OtaCmdHandler());
            f5088a.put(230, new OtaCmdHandler());
            f5088a.put(231, new OtaCmdHandler());
            f5088a.put(232, new OtaCmdHandler());
            f5088a.put(Integer.valueOf(CMD_NOTIFY_DEVICE_APP_INFO), new NotifyAppInfoCmdHandler());
            f5088a.put(209, new SettingsMtuCmdHandler());
            f5088a.put(Integer.valueOf(CMD_RECEIVE_SPEECH_CANCEL), new SpeechCmdHandler());
            f5088a.put(Integer.valueOf(CMD_PHONE_NUMBER_PLAY_MODE), new NotifyPhoneNumberPlayModeCmdHandler());
            f5088a.put(212, new GetDevMD5CmdHandler());
            f5088a.put(Integer.valueOf(CMD_GET_LOW_LATENCY_SETTINGS), new GetLowLatencySettingsCmdHandler());
            f5088a.put(Integer.valueOf(CMD_SET_DEVICE_STORAGE), new SetDevStorageCmdHandler());
            f5088a.put(Integer.valueOf(CMD_GET_DEVICE_CONFIG_INFO), new GetDevConfigureCmdHandler());
            f5088a.put(240, new RcspCmdHandler());
            f5088a.put(255, new CustomCmdHandler());
            f5088a.put(Integer.valueOf(CMD_ADV_SETTINGS), new TwsCmdHandler());
            f5088a.put(Integer.valueOf(CMD_ADV_GET_INFO), new TwsCmdHandler());
            f5088a.put(194, new TwsCmdHandler());
            f5088a.put(195, new TwsCmdHandler());
            f5088a.put(196, new TwsCmdHandler());
            f5088a.put(18, new EmitterCmdHandler());
            f5088a.put(20, new EmitterCmdHandler());
            f5088a.put(19, new EmitterCmdHandler());
            f5088a.put(22, new FileTransferCmdHandler());
            f5088a.put(23, new FileTransferCmdHandler());
            f5088a.put(24, new FileTransferCmdHandler());
            f5088a.put(25, new SearchDevCmdHandler());
            f5088a.put(Integer.valueOf(CMD_GET_EXTERNAL_FLASH_MSG), new ExternalFlashCmdHandler());
            f5088a.put(26, new ExternalFlashCmdHandler());
            f5088a.put(27, new LargeFileTransferCmdHandler());
            f5088a.put(28, new LargeFileTransferCmdHandler());
            f5088a.put(29, new LargeFileTransferCmdHandler());
            f5088a.put(32, new LargeFileTransferCmdHandler());
            f5088a.put(30, new LargeFileTransferCmdHandler());
            f5088a.put(33, new LargeFileTransferCmdHandler());
            f5088a.put(36, new ReadFileFromDeviceCmdHandler());
            f5088a.put(37, new AlarmExpandCmdHandler());
            f5088a.put(38, new BatchHandler());
            f5088a.put(39, new DeviceExtendParamCmdHandler());
            f5088a.put(41, new ReadErrorMsgCmdHandler());
            f5088a.put(48, new DataTransferCmdHandler());
            f5088a.put(49, new QueryPhoneBtInfoCmdHandler());
            f5088a.put(51, new PublicSettingsCmdHandler());
            f5088a.put(Integer.valueOf(CMD_PUSH_MESSAGE_TO_DEVICE), new HealthCmdHandler());
            f5088a.put(40, new SmallFileTransferCmdHandler());
            f5088a.put(52, new TranslationModeCmdHandler());
            f5088a.put(53, new AuracastAssistantCmdHandler());
        }
        return f5088a;
    }

    public static boolean isValidCmd(int i3) {
        return getValidCommandList().containsKey(Integer.valueOf(i3));
    }
}
