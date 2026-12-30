package com.yscoco.kanha;

import android.app.Application;
import com.blankj.utilcode.util.e;
import com.jieli.bluetooth.bean.BluetoothOption;
import com.jieli.bluetooth.impl.rcsp.RCSPController;
import com.tencent.bugly.crashreport.CrashReport;
import com.yscoco.kanha.constant.Constant;
import com.yscoco.kanha.manager.ActivityManager;
import com.yscoco.kanha.manager.BluetoothManager;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.util.AnrDebugLog;
import com.yscoco.lib.util.ContextUtil;
import com.yscoco.lib.util.LogUtil;
import com.yscoco.lib.util.MultiLanguageUtils;
import com.yscoco.ysappsystemlib.app.YSAppSDK;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class App extends Application {
    private void configureLogging() {
        e.f3181c.f2371b = true;
    }

    private void initializeApp() {
        long jStart = AnrDebugLog.start();
        AnrDebugLog.log("App", "initializeApp start");
        long jStart2 = AnrDebugLog.start();
        ContextUtil.setAppContext(this);
        AnrDebugLog.logWithDuration("App", "ContextUtil.setAppContext", jStart2);
        long jStart3 = AnrDebugLog.start();
        registerActivityLifecycleCallbacks(ActivityManager.getInstance());
        AnrDebugLog.logWithDuration("App", "registerActivityLifecycleCallbacks", jStart3);
        long jStart4 = AnrDebugLog.start();
        initializeLanguage();
        AnrDebugLog.logWithDuration("App", "initializeLanguage", jStart4);
        long jStart5 = AnrDebugLog.start();
        initializeBluetooth();
        AnrDebugLog.logWithDuration("App", "initializeBluetooth", jStart5);
        long jStart6 = AnrDebugLog.start();
        DeviceManager.getInstance().init();
        AnrDebugLog.logWithDuration("App", "DeviceManager.init", jStart6);
        long jStart7 = AnrDebugLog.start();
        initializeThirdPartySDKs();
        AnrDebugLog.logWithDuration("App", "initializeThirdPartySDKs", jStart7);
        long jStart8 = AnrDebugLog.start();
        configureLogging();
        AnrDebugLog.logWithDuration("App", "configureLogging", jStart8);
        AnrDebugLog.logWithDuration("App", "initializeApp end (total)", jStart);
        LogUtil.info("App", "APP initialization completed");
    }

    private void initializeBluetooth() {
        BluetoothManager.getInstance().init(this);
        if (RCSPController.isInit()) {
            return;
        }
        RCSPController.init(this, BluetoothOption.createDefaultOption().setPriority(1).setUseDeviceAuth(true));
    }

    private void initializeLanguage() {
        Locale sysPreferredLocale = MultiLanguageUtils.getSysPreferredLocale();
        MultiLanguageUtils.changeLanguage(this, sysPreferredLocale.getLanguage(), sysPreferredLocale.getCountry());
    }

    private void initializeThirdPartySDKs() {
        YSAppSDK.getInstance().init(this, Constant.YS_APP_SDK_APP_KEY, Constant.YS_APP_SDK_SECRET_KEY);
        CrashReport.initCrashReport(getApplicationContext(), Constant.BUGLY_SDK_APIKEY, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setupUncaughtExceptionHandler$0(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Thread thread, Throwable th) {
        String message;
        if (!(th instanceof UnsatisfiedLinkError) || (message = th.getMessage()) == null || (!message.contains("libnrb.so") && !message.contains("chickenhook") && !message.contains("restrictionbypass"))) {
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        } else {
            LogUtil.error("App", "Chickenhook native library load failed, but continuing..." + th);
            if (uncaughtExceptionHandler != null) {
                uncaughtExceptionHandler.uncaughtException(thread, th);
            }
        }
    }

    private void setupUncaughtExceptionHandler() {
        final Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        Thread.setDefaultUncaughtExceptionHandler(new Thread.UncaughtExceptionHandler() { // from class: com.yscoco.kanha.a
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th) {
                App.lambda$setupUncaughtExceptionHandler$0(defaultUncaughtExceptionHandler, thread, th);
            }
        });
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        setupUncaughtExceptionHandler();
        initializeApp();
    }

    @Override // android.app.Application
    public void onTerminate() {
        super.onTerminate();
        DeviceManager.getInstance().onClean();
    }
}
