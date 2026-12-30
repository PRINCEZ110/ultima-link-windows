package com.yscoco.kanha.security;

import a3.n;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import com.yscoco.lib.util.LogUtil;

/* JADX INFO: loaded from: classes.dex */
public class SecurityConfig {
    private static final String TAG = "SecurityConfig";

    public static class SecurityStatus {
        public boolean isAppTampered;
        public boolean isDebuggingEnabled;
        public boolean isDeveloperOptionsEnabled;
        public boolean isUnknownSourcesEnabled;
        public boolean isUsbDebuggingEnabled;
        public boolean isValidSignature;

        public boolean hasSecurityRisks() {
            return this.isDebuggingEnabled || this.isUnknownSourcesEnabled || this.isDeveloperOptionsEnabled || this.isUsbDebuggingEnabled || !this.isValidSignature || this.isAppTampered;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SecurityStatus{isDebuggingEnabled=");
            sb.append(this.isDebuggingEnabled);
            sb.append(", isUnknownSourcesEnabled=");
            sb.append(this.isUnknownSourcesEnabled);
            sb.append(", isDeveloperOptionsEnabled=");
            sb.append(this.isDeveloperOptionsEnabled);
            sb.append(", isUsbDebuggingEnabled=");
            sb.append(this.isUsbDebuggingEnabled);
            sb.append(", isValidSignature=");
            sb.append(this.isValidSignature);
            sb.append(", isAppTampered=");
            return n.n(sb, this.isAppTampered, '}');
        }
    }

    public static SecurityStatus getSecurityStatus(Context context) {
        SecurityStatus securityStatus = new SecurityStatus();
        securityStatus.isDebuggingEnabled = isDebuggingEnabled(context);
        securityStatus.isUnknownSourcesEnabled = isUnknownSourcesEnabled(context);
        securityStatus.isDeveloperOptionsEnabled = isDeveloperOptionsEnabled(context);
        securityStatus.isUsbDebuggingEnabled = isUsbDebuggingEnabled(context);
        securityStatus.isValidSignature = isValidSignature(context);
        securityStatus.isAppTampered = isAppTampered(context);
        return securityStatus;
    }

    public static boolean isAppTampered(Context context) {
        try {
            String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
            return (installerPackageName == null || installerPackageName.isEmpty()) ? false : true;
        } catch (Exception e7) {
            LogUtil.error(TAG, "Error checking app tampering" + e7);
            return false;
        }
    }

    public static boolean isDebuggingEnabled(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    public static boolean isDeveloperOptionsEnabled(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "development_settings_enabled", 0) == 1;
    }

    public static boolean isUnknownSourcesEnabled(Context context) {
        if (Build.VERSION.SDK_INT >= 26) {
            return context.getPackageManager().canRequestPackageInstalls();
        }
        return Settings.Secure.getInt(context.getContentResolver(), "install_non_market_apps", 0) == 1;
    }

    public static boolean isUsbDebuggingEnabled(Context context) {
        return Settings.Global.getInt(context.getContentResolver(), "adb_enabled", 0) == 1;
    }

    public static boolean isValidSignature(Context context) {
        try {
            context.getPackageManager().getPackageInfo(context.getPackageName(), 64);
            return true;
        } catch (PackageManager.NameNotFoundException e7) {
            LogUtil.error(TAG, "Package not found" + e7);
            return false;
        }
    }
}
