package com.tencent.bugly.crashreport.common.info;

import a3.n;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.Log;
import com.tencent.bugly.proguard.w;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String f6426a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f6427b;

    public static String a() {
        try {
            return Build.MODEL;
        } catch (Throwable th) {
            if (w.a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    public static String b() {
        try {
            return Build.VERSION.RELEASE;
        } catch (Throwable th) {
            if (w.a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    public static int c() {
        try {
            return Build.VERSION.SDK_INT;
        } catch (Throwable th) {
            if (w.a(th)) {
                return -1;
            }
            th.printStackTrace();
            return -1;
        }
    }

    public static String d(Context context) {
        String macAddress = "fail";
        if (context == null) {
            return "fail";
        }
        try {
            macAddress = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo().getMacAddress();
            return macAddress == null ? "null" : macAddress.toLowerCase();
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
            }
            return macAddress;
        }
    }

    public static long e() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            if (w.a(th)) {
                return -1L;
            }
            th.printStackTrace();
            return -1L;
        }
    }

    public static long f() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            if (w.a(th)) {
                return -1L;
            }
            th.printStackTrace();
            return -1L;
        }
    }

    public static long g() {
        FileReader fileReader;
        Throwable th;
        BufferedReader bufferedReader;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                bufferedReader = new BufferedReader(fileReader, 2048);
                try {
                    long j2 = Long.parseLong(bufferedReader.readLine().split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim()) << 10;
                    try {
                        bufferedReader.close();
                    } catch (IOException e7) {
                        if (!w.a(e7)) {
                            e7.printStackTrace();
                        }
                    }
                    try {
                        fileReader.close();
                    } catch (IOException e8) {
                        if (!w.a(e8)) {
                            e8.printStackTrace();
                        }
                    }
                    return j2;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                        if (fileReader == null) {
                            return -2L;
                        }
                        try {
                            return -2L;
                        } catch (IOException e9) {
                        }
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e10) {
                                if (!w.a(e10)) {
                                    e10.printStackTrace();
                                }
                            }
                        }
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (IOException e11) {
                                if (!w.a(e11)) {
                                    e11.printStackTrace();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Throwable th4) {
            fileReader = null;
            th = th4;
            bufferedReader = null;
        }
    }

    public static long h() {
        FileReader fileReader;
        BufferedReader bufferedReader = null;
        try {
            fileReader = new FileReader("/proc/meminfo");
            try {
                BufferedReader bufferedReader2 = new BufferedReader(fileReader, 2048);
                try {
                    bufferedReader2.readLine();
                    long j2 = (Long.parseLong(bufferedReader2.readLine().split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim()) << 10) + (Long.parseLong(bufferedReader2.readLine().split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim()) << 10) + (Long.parseLong(bufferedReader2.readLine().split(":\\s+", 2)[1].toLowerCase().replace("kb", "").trim()) << 10);
                    try {
                        bufferedReader2.close();
                    } catch (IOException e7) {
                        if (!w.a(e7)) {
                            e7.printStackTrace();
                        }
                    }
                    try {
                        fileReader.close();
                    } catch (IOException e8) {
                        if (!w.a(e8)) {
                            e8.printStackTrace();
                        }
                    }
                    return j2;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    try {
                        if (!w.a(th)) {
                            th.printStackTrace();
                        }
                        if (fileReader == null) {
                            return -2L;
                        }
                        try {
                            return -2L;
                        } catch (IOException e9) {
                        }
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e10) {
                                if (!w.a(e10)) {
                                    e10.printStackTrace();
                                }
                            }
                        }
                        if (fileReader != null) {
                            try {
                                fileReader.close();
                            } catch (IOException e11) {
                                if (!w.a(e11)) {
                                    e11.printStackTrace();
                                }
                            }
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            fileReader = null;
        }
    }

    public static long i() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            if (w.a(th)) {
                return -2L;
            }
            th.printStackTrace();
            return -2L;
        }
    }

    public static long j() {
        if (!Environment.getExternalStorageState().equals("mounted")) {
            return 0L;
        }
        try {
            StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
            return ((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize());
        } catch (Throwable th) {
            if (w.a(th)) {
                return -2L;
            }
            th.printStackTrace();
            return -2L;
        }
    }

    public static String k() {
        try {
            return Locale.getDefault().getCountry();
        } catch (Throwable th) {
            if (w.a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    public static String l() {
        try {
            return Build.BRAND;
        } catch (Throwable th) {
            if (w.a(th)) {
                return "fail";
            }
            th.printStackTrace();
            return "fail";
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f A[Catch: all -> 0x002d, TRY_LEAVE, TryCatch #6 {all -> 0x002d, blocks: (B:6:0x0023, B:8:0x0029, B:11:0x0030, B:15:0x0038, B:17:0x0046, B:25:0x0061, B:27:0x006f, B:35:0x0087), top: B:68:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x0083, TRY_LEAVE, TryCatch #0 {all -> 0x0083, blocks: (B:28:0x0079, B:30:0x007f), top: B:56:0x0079 }] */
    /* JADX WARN: Code duplicated, block: B:62:0x008d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String m() {
        BufferedReader bufferedReader;
        String string;
        BufferedReader bufferedReader2;
        String line;
        try {
            StringBuilder sb = new StringBuilder();
            if (new File("/sys/block/mmcblk0/device/type").exists()) {
                bufferedReader = new BufferedReader(new FileReader("/sys/block/mmcblk0/device/type"));
                try {
                    String line2 = bufferedReader.readLine();
                    if (line2 != null) {
                        sb.append(line2);
                    }
                    bufferedReader.close();
                } catch (Throwable th) {
                    th = th;
                }
            } else {
                bufferedReader = null;
            }
            sb.append(",");
            if (!new File("/sys/block/mmcblk0/device/name").exists()) {
                sb.append(",");
                if (new File("/sys/block/mmcblk0/device/cid").exists()) {
                    bufferedReader2 = new BufferedReader(new FileReader("/sys/block/mmcblk0/device/cid"));
                    line = bufferedReader2.readLine();
                    if (line != null) {
                        sb.append(line);
                    }
                    bufferedReader = bufferedReader2;
                }
                string = sb.toString();
                if (bufferedReader != null) {
                    bufferedReader.close();
                    return string;
                }
                return string;
            }
            BufferedReader bufferedReader3 = new BufferedReader(new FileReader("/sys/block/mmcblk0/device/name"));
            try {
                String line3 = bufferedReader3.readLine();
                if (line3 != null) {
                    sb.append(line3);
                }
                bufferedReader3.close();
                bufferedReader = bufferedReader3;
                sb.append(",");
                if (new File("/sys/block/mmcblk0/device/cid").exists()) {
                    bufferedReader2 = new BufferedReader(new FileReader("/sys/block/mmcblk0/device/cid"));
                    try {
                        line = bufferedReader2.readLine();
                        if (line != null) {
                            sb.append(line);
                        }
                        bufferedReader = bufferedReader2;
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader = bufferedReader2;
                    }
                }
                string = sb.toString();
                if (bufferedReader != null) {
                    try {
                        bufferedReader.close();
                        return string;
                    } catch (IOException e7) {
                        w.a(e7);
                    }
                }
                return string;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = bufferedReader3;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedReader = null;
        }
        try {
            w.a(th);
            return null;
        } finally {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e8) {
                    w.a(e8);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0051 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x000e, B:6:0x001b, B:16:0x0043, B:18:0x0051, B:26:0x0074, B:28:0x0082), top: B:53:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:21:0x0061 A[Catch: all -> 0x006d, TryCatch #4 {all -> 0x006d, blocks: (B:19:0x005b, B:21:0x0061, B:24:0x0070), top: B:61:0x005b }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x0040, PHI: r5
  0x0074: PHI (r5v5 java.io.BufferedReader) = (r5v4 java.io.BufferedReader), (r5v10 java.io.BufferedReader) binds: [B:17:0x004f, B:25:0x0073] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x000e, B:6:0x001b, B:16:0x0043, B:18:0x0051, B:26:0x0074, B:28:0x0082), top: B:53:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[Catch: all -> 0x0040, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x000e, B:6:0x001b, B:16:0x0043, B:18:0x0051, B:26:0x0074, B:28:0x0082), top: B:53:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0092 A[Catch: all -> 0x009e, TryCatch #5 {all -> 0x009e, blocks: (B:29:0x008c, B:31:0x0092, B:34:0x00a1), top: B:63:0x008c }] */
    /* JADX WARN: Code duplicated, block: B:65:0x00a7 A[DONT_GENERATE, EXC_TOP_SPLITTER, PHI: r5
  0x00a7: PHI (r5v2 java.io.BufferedReader) = (r5v3 java.io.BufferedReader), (r5v6 java.io.BufferedReader) binds: [B:42:0x00b3, B:36:0x00a5] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    public static String n() {
        BufferedReader bufferedReader;
        String line;
        BufferedReader bufferedReader2;
        String line2;
        StringBuilder sb = new StringBuilder();
        BufferedReader bufferedReader3 = null;
        if (new File("/sys/class/power_supply/ac/online").exists()) {
            BufferedReader bufferedReader4 = new BufferedReader(new FileReader("/sys/class/power_supply/ac/online"));
            try {
                String line3 = bufferedReader4.readLine();
                if (line3 != null) {
                    sb.append("ac_online");
                    sb.append("|");
                    sb.append(line3);
                }
                bufferedReader4.close();
                bufferedReader3 = bufferedReader4;
                sb.append("\n");
                if (new File("/sys/class/power_supply/usb/online").exists()) {
                    bufferedReader2 = new BufferedReader(new FileReader("/sys/class/power_supply/usb/online"));
                    try {
                        line2 = bufferedReader2.readLine();
                        if (line2 != null) {
                            sb.append("usb_online");
                            sb.append("|");
                            sb.append(line2);
                        }
                        bufferedReader2.close();
                        bufferedReader3 = bufferedReader2;
                        sb.append("\n");
                        if (new File("/sys/class/power_supply/battery/capacity").exists()) {
                            bufferedReader = new BufferedReader(new FileReader("/sys/class/power_supply/battery/capacity"));
                            try {
                                line = bufferedReader.readLine();
                                if (line != null) {
                                    sb.append("battery_capacity");
                                    sb.append("|");
                                    sb.append(line);
                                }
                                bufferedReader.close();
                                bufferedReader3 = bufferedReader;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader3 = bufferedReader;
                                try {
                                    w.a(th);
                                } finally {
                                    if (bufferedReader3 != null) {
                                        try {
                                            bufferedReader3.close();
                                        } catch (IOException e7) {
                                            w.a(e7);
                                        }
                                    }
                                }
                            }
                        }
                        if (bufferedReader3 != null) {
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        bufferedReader3 = bufferedReader2;
                        w.a(th);
                        return sb.toString();
                    }
                } else {
                    sb.append("\n");
                    if (new File("/sys/class/power_supply/battery/capacity").exists()) {
                        bufferedReader = new BufferedReader(new FileReader("/sys/class/power_supply/battery/capacity"));
                        line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append("battery_capacity");
                            sb.append("|");
                            sb.append(line);
                        }
                        bufferedReader.close();
                        bufferedReader3 = bufferedReader;
                    }
                    if (bufferedReader3 != null) {
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedReader3 = bufferedReader4;
                w.a(th);
                return sb.toString();
            }
        } else {
            sb.append("\n");
            if (new File("/sys/class/power_supply/usb/online").exists()) {
                bufferedReader2 = new BufferedReader(new FileReader("/sys/class/power_supply/usb/online"));
                line2 = bufferedReader2.readLine();
                if (line2 != null) {
                    sb.append("usb_online");
                    sb.append("|");
                    sb.append(line2);
                }
                bufferedReader2.close();
                bufferedReader3 = bufferedReader2;
                sb.append("\n");
                if (new File("/sys/class/power_supply/battery/capacity").exists()) {
                    bufferedReader = new BufferedReader(new FileReader("/sys/class/power_supply/battery/capacity"));
                    line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append("battery_capacity");
                        sb.append("|");
                        sb.append(line);
                    }
                    bufferedReader.close();
                    bufferedReader3 = bufferedReader;
                }
                if (bufferedReader3 != null) {
                }
            } else {
                sb.append("\n");
                if (new File("/sys/class/power_supply/battery/capacity").exists()) {
                    bufferedReader = new BufferedReader(new FileReader("/sys/class/power_supply/battery/capacity"));
                    line = bufferedReader.readLine();
                    if (line != null) {
                        sb.append("battery_capacity");
                        sb.append("|");
                        sb.append(line);
                    }
                    bufferedReader.close();
                    bufferedReader3 = bufferedReader;
                }
                if (bufferedReader3 != null) {
                }
            }
        }
        return sb.toString();
    }

    public static long o() {
        BufferedReader bufferedReader;
        Throwable th;
        float fCurrentTimeMillis = 0.0f;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/uptime"));
                try {
                    String line = bufferedReader.readLine();
                    if (line != null) {
                        fCurrentTimeMillis = (System.currentTimeMillis() / 1000) - Float.parseFloat(line.split(" ")[0]);
                    }
                    bufferedReader.close();
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        w.a(th);
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return (long) fCurrentTimeMillis;
                    } catch (Throwable th3) {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e7) {
                                w.a(e7);
                            }
                        }
                        throw th3;
                    }
                }
            } catch (Throwable th4) {
                bufferedReader = null;
                th = th4;
            }
        } catch (IOException e8) {
            w.a(e8);
        }
        return (long) fCurrentTimeMillis;
    }

    private static String p() {
        BufferedReader bufferedReader;
        FileReader fileReader;
        String str;
        try {
            fileReader = new FileReader("/system/build.prop");
            try {
                bufferedReader = new BufferedReader(fileReader, 2048);
                while (true) {
                    try {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            str = null;
                            break;
                        }
                        String[] strArrSplit = line.split("=", 2);
                        if (strArrSplit.length == 2) {
                            if (strArrSplit[0].equals("ro.product.cpu.abilist")) {
                                str = strArrSplit[1];
                                break;
                            }
                            if (strArrSplit[0].equals("ro.product.cpu.abi")) {
                                str = strArrSplit[1];
                                break;
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        try {
                            if (!w.a(th)) {
                                th.printStackTrace();
                            }
                            return null;
                        } finally {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e7) {
                                    if (!w.a(e7)) {
                                        e7.printStackTrace();
                                    }
                                }
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException e8) {
                                    if (!w.a(e8)) {
                                        e8.printStackTrace();
                                    }
                                }
                            }
                        }
                    }
                }
                if (str != null) {
                    str = str.split(",")[0];
                }
                try {
                    bufferedReader.close();
                } catch (IOException e9) {
                    if (!w.a(e9)) {
                        e9.printStackTrace();
                    }
                }
                try {
                    fileReader.close();
                } catch (IOException e10) {
                    if (!w.a(e10)) {
                        e10.printStackTrace();
                    }
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
            fileReader = null;
        }
    }

    public static String c(Context context) {
        String string = "fail";
        if (context == null) {
            return "fail";
        }
        try {
            string = Settings.Secure.getString(context.getContentResolver(), "android_id");
            if (string == null) {
                return "null";
            }
            return string.toLowerCase();
        } catch (Throwable th) {
            if (!w.a(th)) {
                Log.i(w.f6843a, "failed to get Android ID");
            }
            return string;
        }
    }

    public static String a(Context context) {
        if (!AppInfo.a(context, "android.permission.READ_PHONE_STATE")) {
            w.d("no READ_PHONE_STATE permission to get IMEI", new Object[0]);
            return "null";
        }
        String deviceId = null;
        if (context == null) {
            return null;
        }
        try {
            deviceId = ((TelephonyManager) context.getSystemService("phone")).getDeviceId();
            return deviceId != null ? deviceId.toLowerCase() : deviceId;
        } catch (Throwable unused) {
            Log.i(w.f6843a, "failed to get IMEI");
            return deviceId;
        }
    }

    public static String b(Context context) {
        if (!AppInfo.a(context, "android.permission.READ_PHONE_STATE")) {
            w.d("no READ_PHONE_STATE permission to get IMSI", new Object[0]);
            return "null";
        }
        String subscriberId = null;
        if (context == null) {
            return null;
        }
        try {
            subscriberId = ((TelephonyManager) context.getSystemService("phone")).getSubscriberId();
            return subscriberId != null ? subscriberId.toLowerCase() : subscriberId;
        } catch (Throwable unused) {
            Log.i(w.f6843a, "failed to get IMSI");
            return subscriberId;
        }
    }

    public static String k(Context context) {
        StringBuilder sb = new StringBuilder();
        String strA = com.tencent.bugly.proguard.a.a(context, "gsm.sim.state");
        if (strA != null) {
            sb.append("gsm.sim.state|");
            sb.append(strA);
        }
        sb.append("\n");
        String strA2 = com.tencent.bugly.proguard.a.a(context, "gsm.sim.state2");
        if (strA2 != null) {
            sb.append("gsm.sim.state2|");
            sb.append(strA2);
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x0079  */
    /* JADX WARN: Code duplicated, block: B:58:? A[RETURN, SYNTHETIC] */
    public static String e(Context context) {
        TelephonyManager telephonyManager;
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null) {
                return null;
            }
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI";
            }
            if (activeNetworkInfo.getType() == 0 && (telephonyManager = (TelephonyManager) context.getSystemService("phone")) != null) {
                int networkType = telephonyManager.getNetworkType();
                switch (networkType) {
                    case 1:
                        return "GPRS";
                    case 2:
                        return "EDGE";
                    case 3:
                        return "UMTS";
                    case 4:
                        return "CDMA";
                    case 5:
                        return "EVDO_0";
                    case 6:
                        return "EVDO_A";
                    case 7:
                        return "1xRTT";
                    case 8:
                        return "HSDPA";
                    case 9:
                        return "HSUPA";
                    case 10:
                        return "HSPA";
                    case 11:
                        return "iDen";
                    case 12:
                        return "EVDO_B";
                    case 13:
                        return "LTE";
                    case 14:
                        return "eHRPD";
                    case 15:
                        return "HSPA+";
                    default:
                        return "MOBILE(" + networkType + ")";
                }
                if (!w.a(e)) {
                    e.printStackTrace();
                    return "unknown";
                }
                return "unknown";
            }
            return "unknown";
        } catch (Exception e7) {
            if (!w.a(e7)) {
                e7.printStackTrace();
                return "unknown";
            }
            return "unknown";
        }
    }

    public static String f(Context context) {
        String strA = com.tencent.bugly.proguard.a.a(context, "ro.miui.ui.version.name");
        if (strA != null && strA.trim().length() > 0 && !strA.equals("fail")) {
            return "XiaoMi/MIUI/".concat(strA);
        }
        String strA2 = com.tencent.bugly.proguard.a.a(context, "ro.build.version.emui");
        if (strA2 != null && strA2.trim().length() > 0 && !strA2.equals("fail")) {
            return "HuaWei/EMOTION/".concat(strA2);
        }
        String strA3 = com.tencent.bugly.proguard.a.a(context, "ro.lenovo.series");
        if (strA3 != null && strA3.trim().length() > 0 && !strA3.equals("fail")) {
            return n.h("Lenovo/VIBE/", com.tencent.bugly.proguard.a.a(context, "ro.build.version.incremental"));
        }
        String strA4 = com.tencent.bugly.proguard.a.a(context, "ro.build.nubia.rom.name");
        if (strA4 != null && strA4.trim().length() > 0 && !strA4.equals("fail")) {
            StringBuilder sbR = n.r("Zte/NUBIA/", strA4, "_");
            sbR.append(com.tencent.bugly.proguard.a.a(context, "ro.build.nubia.rom.code"));
            return sbR.toString();
        }
        String strA5 = com.tencent.bugly.proguard.a.a(context, "ro.meizu.product.model");
        if (strA5 != null && strA5.trim().length() > 0 && !strA5.equals("fail")) {
            return "Meizu/FLYME/" + com.tencent.bugly.proguard.a.a(context, "ro.build.display.id");
        }
        String strA6 = com.tencent.bugly.proguard.a.a(context, "ro.build.version.opporom");
        if (strA6 != null && strA6.trim().length() > 0 && !strA6.equals("fail")) {
            return "Oppo/COLOROS/".concat(strA6);
        }
        String strA7 = com.tencent.bugly.proguard.a.a(context, "ro.vivo.os.build.display.id");
        if (strA7 != null && strA7.trim().length() > 0 && !strA7.equals("fail")) {
            return "vivo/FUNTOUCH/".concat(strA7);
        }
        String strA8 = com.tencent.bugly.proguard.a.a(context, "ro.aa.romver");
        if (strA8 != null && strA8.trim().length() > 0 && !strA8.equals("fail")) {
            StringBuilder sbR2 = n.r("htc/", strA8, "/");
            sbR2.append(com.tencent.bugly.proguard.a.a(context, "ro.build.description"));
            return sbR2.toString();
        }
        String strA9 = com.tencent.bugly.proguard.a.a(context, "ro.lewa.version");
        if (strA9 != null && strA9.trim().length() > 0 && !strA9.equals("fail")) {
            StringBuilder sbR3 = n.r("tcl/", strA9, "/");
            sbR3.append(com.tencent.bugly.proguard.a.a(context, "ro.build.display.id"));
            return sbR3.toString();
        }
        String strA10 = com.tencent.bugly.proguard.a.a(context, "ro.gn.gnromvernumber");
        if (strA10 != null && strA10.trim().length() > 0 && !strA10.equals("fail")) {
            StringBuilder sbR4 = n.r("amigo/", strA10, "/");
            sbR4.append(com.tencent.bugly.proguard.a.a(context, "ro.build.display.id"));
            return sbR4.toString();
        }
        String strA11 = com.tencent.bugly.proguard.a.a(context, "ro.build.tyd.kbstyle_version");
        if (strA11 != null && strA11.trim().length() > 0 && !strA11.equals("fail")) {
            return "dido/".concat(strA11);
        }
        return com.tencent.bugly.proguard.a.a(context, "ro.build.fingerprint") + "/" + com.tencent.bugly.proguard.a.a(context, "ro.build.rom.id");
    }

    public static String i(Context context) {
        StringBuilder sb = new StringBuilder();
        String strA = com.tencent.bugly.proguard.a.a(context, "ro.genymotion.version");
        if (strA != null) {
            sb.append("ro.genymotion.version|");
            sb.append(strA);
            sb.append("\n");
        }
        String strA2 = com.tencent.bugly.proguard.a.a(context, "androVM.vbox_dpi");
        if (strA2 != null) {
            sb.append("androVM.vbox_dpi|");
            sb.append(strA2);
            sb.append("\n");
        }
        String strA3 = com.tencent.bugly.proguard.a.a(context, "qemu.sf.fake_camera");
        if (strA3 != null) {
            sb.append("qemu.sf.fake_camera|");
            sb.append(strA3);
        }
        return sb.toString();
    }

    public static String j(Context context) {
        BufferedReader bufferedReader;
        Throwable th;
        String line;
        StringBuilder sb = new StringBuilder();
        if (f6426a == null) {
            f6426a = com.tencent.bugly.proguard.a.a(context, "ro.secure");
        }
        if (f6426a != null) {
            sb.append("ro.secure|");
            sb.append(f6426a);
            sb.append("\n");
        }
        if (f6427b == null) {
            f6427b = com.tencent.bugly.proguard.a.a(context, "ro.debuggable");
        }
        if (f6427b != null) {
            sb.append("ro.debuggable|");
            sb.append(f6427b);
            sb.append("\n");
        }
        try {
            bufferedReader = new BufferedReader(new FileReader("/proc/self/status"));
            do {
                try {
                    line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        w.a(th);
                        return sb.toString();
                    } finally {
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e7) {
                                w.a(e7);
                            }
                        }
                    }
                }
            } while (!line.startsWith("TracerPid:"));
            if (line != null) {
                String strTrim = line.substring(10).trim();
                sb.append("tracer_pid");
                sb.append("|");
                sb.append(strTrim);
            }
            String string = sb.toString();
            try {
                bufferedReader.close();
                return string;
            } catch (IOException e8) {
                w.a(e8);
                return string;
            }
        } catch (Throwable th3) {
            bufferedReader = null;
            th = th3;
        }
    }

    public static String d() {
        try {
            String strP = p();
            if (strP == null) {
                strP = System.getProperty("os.arch");
            }
            return strP;
        } catch (Throwable th) {
            if (!w.a(th)) {
                th.printStackTrace();
                return "fail";
            }
            return "fail";
        }
    }

    public static String g(Context context) {
        return com.tencent.bugly.proguard.a.a(context, "ro.board.platform");
    }

    public static boolean h(Context context) {
        boolean zExists;
        String str = Build.TAGS;
        boolean z4 = str != null && str.contains("test-keys");
        try {
            zExists = new File("/system/app/Superuser.apk").exists();
        } catch (Throwable unused) {
            zExists = false;
        }
        ArrayList<String> arrayListA = com.tencent.bugly.proguard.a.a(context, new String[]{"/system/bin/sh", "-c", "type su"});
        Boolean bool = null;
        if (arrayListA != null && arrayListA.size() > 0) {
            int size = arrayListA.size();
            int i3 = 0;
            while (i3 < size) {
                String str2 = arrayListA.get(i3);
                i3++;
                String str3 = str2;
                w.c(str3, new Object[0]);
                if (str3.contains("not found")) {
                    bool = Boolean.FALSE;
                }
            }
            if (bool == null) {
                bool = Boolean.TRUE;
            }
        }
        return z4 || zExists || (bool == null ? false : bool.booleanValue());
    }
}
