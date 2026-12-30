package com.jieli.bluetooth.constant;

import a3.n;

/* JADX INFO: loaded from: classes.dex */
public class GattError {
    public static final int GATT_CONN_CANCEL = 256;
    public static final int GATT_CONN_FAIL_ESTABLISH = 62;
    public static final int GATT_CONN_L2C_FAILURE = 1;
    public static final int GATT_CONN_LMP_TIMEOUT = 34;
    public static final int GATT_CONN_TERMINATE_LOCAL_HOST = 22;
    public static final int GATT_CONN_TERMINATE_PEER_USER = 19;
    public static final int GATT_CONN_TIMEOUT = 8;
    public static final int GATT_ERROR = 133;
    public static final int GATT_SUCCESS = 0;

    public static String parseConnectionError(int i3) {
        if (i3 == 0) {
            return "SUCCESS";
        }
        if (i3 == 1) {
            return "GATT CONN L2C FAILURE";
        }
        if (i3 == 8) {
            return "GATT CONN TIMEOUT";
        }
        if (i3 == 19) {
            return "GATT CONN TERMINATE PEER USER";
        }
        if (i3 == 22) {
            return "GATT CONN TERMINATE LOCAL HOST";
        }
        if (i3 == 34) {
            return "GATT CONN LMP TIMEOUT";
        }
        if (i3 == 62) {
            return "GATT CONN FAIL ESTABLISH";
        }
        if (i3 != 133) {
            return i3 != 256 ? n.f(i3, "UNKNOWN (", ")") : "GATT CONN CANCEL ";
        }
        return "GATT ERROR";
    }
}
