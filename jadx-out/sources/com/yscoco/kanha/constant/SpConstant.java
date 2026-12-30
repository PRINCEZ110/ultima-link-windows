package com.yscoco.kanha.constant;

/* JADX INFO: loaded from: classes.dex */
public class SpConstant {
    public static final String APP_SHARED_PREFERENCES = "app_shared_preferences";
    public static final String AUTO_POPUP_STATE = "auto_popup_state";
    public static final String DEVICE_IMAGE_INDEX_KEY = "device_image_index";
    public static final String EQ_CHECKED_SP_KEY = "eq_checked";
    public static final String IS_AGREE_POLICY = "is_agree_policy";
    public static final String IS_RECORD_LOCATION = "is_record_location";
    public static final String LICENSE_SP_KEY = "license_validate";
    public static final String SET_POPUP_STATE_TIME = "set_popup_state_time";

    public static String getDeviceImageIndexSpKey(String str) {
        return DEVICE_IMAGE_INDEX_KEY + str.hashCode();
    }

    public static String getEqCheckedSpKey(String str) {
        return EQ_CHECKED_SP_KEY + str.hashCode();
    }

    public static String getLicenseSpKey(String str) {
        return LICENSE_SP_KEY + str.hashCode();
    }
}
