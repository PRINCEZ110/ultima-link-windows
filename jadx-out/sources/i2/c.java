package i2;

import a3.n;
import android.app.Activity;
import android.app.Application;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.emoji2.text.o;
import com.bytedance.tools.codelocator.processer.ICodeLocatorProcessor;
import com.bytedance.tools.codelocator.receiver.CodeLocatorReceiver;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import y4.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Application f8637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static SoftReference f8638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CodeLocatorReceiver f8639c = new CodeLocatorReceiver();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f8640d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static com.bytedance.tools.codelocator.config.a f8641e = new com.bytedance.tools.codelocator.config.a(new f(10));
    public static boolean f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final LinkedList f8642g = new LinkedList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final HashMap f8643h = new HashMap();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap f8644i = new HashMap();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Handler f8645j = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static File f8646k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static HashSet f8647l = null;

    public static void a() {
        if (!f8641e.i()) {
            Log.e("CodeLocator", "CodeLocator被禁用, 无法使用全部功能");
            return;
        }
        try {
            boolean z4 = f8640d > 0;
            if (z4 && !f) {
                i();
            } else if (!z4 && f) {
                k();
            }
            f = z4;
        } catch (Throwable th) {
            Log.e("CodeLocator", "checkAppForegroundChange error: " + Log.getStackTraceString(th));
        }
    }

    public static void b(String str) {
        SharedPreferences sharedPreferences = f8637a.getSharedPreferences("codeLocator_config_ignore_list_sp", 0);
        if (str == null || str.isEmpty() || "_".equals(str)) {
            sharedPreferences.edit().putString("view_extra", "").commit();
        } else {
            sharedPreferences.edit().putString("view_extra", str).commit();
        }
        f8647l = null;
    }

    public static void c(String str, String str2) {
        SharedPreferences sharedPreferences = f8637a.getSharedPreferences("codeLocator_config_ignore_list_sp", 0);
        Set<String> stringSet = sharedPreferences.getStringSet(str, null);
        Set<String> set = stringSet;
        if (stringSet == null) {
            HashSet hashSet = new HashSet();
            hashSet.add(str2);
            set = hashSet;
        }
        sharedPreferences.edit().putStringSet(str, set).apply();
    }

    public static boolean d(String str, String str2) {
        if (f8637a == null) {
            throw new IllegalStateException("you need call CodeLocator init first");
        }
        str.getClass();
        switch (str) {
            case "toast_ignore":
                f8641e.d(str2);
                c(str, str2);
                return true;
            case "view_ignore":
                f8641e.e(str2);
                c(str, str2);
                return true;
            case "activity_ignore":
                f8641e.a(str2);
                c(str, str2);
                return true;
            case "dialog_ignore":
                f8641e.b(str2);
                c(str, str2);
                return true;
            case "popup_ignore":
                f8641e.c(str2);
                c(str, str2);
                return true;
            default:
                return false;
        }
    }

    public static Activity e() {
        SoftReference softReference = f8638b;
        if (softReference == null) {
            return null;
        }
        return (Activity) softReference.get();
    }

    public static Set f() {
        HashSet hashSet = f8647l;
        if (hashSet != null) {
            return hashSet;
        }
        String string = f8637a.getSharedPreferences("codeLocator_config_ignore_list_sp", 0).getString("view_extra", null);
        f8647l = new HashSet();
        if (string != null && !string.trim().isEmpty() && !string.equals("_")) {
            for (String str : string.split(";")) {
                String strTrim = str.trim();
                if (!strTrim.isEmpty() && (strTrim.toLowerCase().startsWith("f:") || strTrim.toLowerCase().startsWith("m:"))) {
                    f8647l.add(strTrim);
                }
            }
        }
        return f8647l;
    }

    public static void g(Application application, com.bytedance.tools.codelocator.config.a aVar) {
        if (application == null) {
            throw new IllegalArgumentException("Application can not be null!");
        }
        if (aVar == null) {
            aVar = new com.bytedance.tools.codelocator.config.a(new f(10));
        }
        f8641e = aVar;
        h(application, aVar);
        com.bytedance.tools.codelocator.config.a aVar2 = f8641e;
        try {
            SharedPreferences sharedPreferences = application.getSharedPreferences("codeLocator_config_ignore_list_sp", 0);
            aVar2.m(sharedPreferences.getBoolean("enable_codelocator", true), sharedPreferences.getBoolean("enable_codelocator_lancet", true));
        } catch (Throwable unused) {
        }
        if (f8637a != null) {
            if (f8641e.h()) {
                Log.d("CodeLocator", "CodeLocator已经初始化, 无需再初始化");
            }
            if (f8641e.i()) {
                com.bytedance.tools.codelocator.config.a aVar3 = f8641e;
                if (aVar3 != null && !aVar3.k()) {
                    Log.e("CodeLocator", "CodeLocator已启用, 但无法使用跳转功能");
                }
            } else {
                Log.e("CodeLocator", "CodeLocator被禁用, 无法使用全部功能");
                k();
            }
            j(application, f8641e);
            return;
        }
        f8637a = application;
        try {
            File file = new File(application.getExternalCacheDir(), "codeLocator");
            f8646k = file;
            if (!file.exists()) {
                f8646k.mkdirs();
            }
        } catch (Throwable unused2) {
        }
        boolean zL = f8641e.l();
        Handler handler = f8645j;
        if (zL) {
            handler.post(new o(3));
        } else {
            f8637a.registerActivityLifecycleCallbacks(new b());
            if (f8641e.h()) {
                Log.d("CodeLocator", "CodeLocator初始化成功");
            }
        }
        if (f8641e.f()) {
            handler.postDelayed(new a.a(1), 3000L);
        }
    }

    public static void h(Application application, com.bytedance.tools.codelocator.config.a aVar) {
        if (application == null) {
            return;
        }
        try {
            SharedPreferences sharedPreferences = application.getSharedPreferences("codeLocator_config_ignore_list_sp", 0);
            Set<String> stringSet = sharedPreferences.getStringSet("activity_ignore", null);
            if (stringSet != null) {
                for (String str : stringSet) {
                    Log.d("CodeLocator", "loadConfigListFromSp activityIgnoreClass: " + str);
                    aVar.a(str);
                }
            }
            Set<String> stringSet2 = sharedPreferences.getStringSet("view_ignore", null);
            if (stringSet2 != null) {
                for (String str2 : stringSet2) {
                    Log.d("CodeLocator", "loadConfigListFromSp viewIgnoreClass: " + str2);
                    aVar.e(str2);
                }
            }
            Set<String> stringSet3 = sharedPreferences.getStringSet("dialog_ignore", null);
            if (stringSet3 != null) {
                for (String str3 : stringSet3) {
                    Log.d("CodeLocator", "loadConfigListFromSp dialogIgnoreClass: " + str3);
                    aVar.b(str3);
                }
            }
            Set<String> stringSet4 = sharedPreferences.getStringSet("popup_ignore", null);
            if (stringSet4 != null) {
                for (String str4 : stringSet4) {
                    Log.d("CodeLocator", "loadConfigListFromSp popupIgnoreClass: " + str4);
                    aVar.c(str4);
                }
            }
            Set<String> stringSet5 = sharedPreferences.getStringSet("toast_ignore", null);
            if (stringSet5 != null) {
                for (String str5 : stringSet5) {
                    Log.d("CodeLocator", "loadConfigListFromSp toastIgnoreClass: " + str5);
                    aVar.a(str5);
                }
            }
            aVar.n(m2.a.D(application));
        } catch (Throwable unused) {
        }
    }

    public static void i() {
        try {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("com.bytedance.tools.codelocator.action_debug_layout_info");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_debug_file_info");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_debug_file_operate");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_change_view_info");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_use_tools_info");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_get_touch_view");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_process_config_list");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_process_schema");
            intentFilter.addAction("com.bytedance.tools.codelocator.action_config_sdk");
            Set<ICodeLocatorProcessor> set = f8641e.f3257t;
            if (set != null && !set.isEmpty()) {
                for (ICodeLocatorProcessor iCodeLocatorProcessor : set) {
                    if (iCodeLocatorProcessor != null) {
                        try {
                            List<String> listProviderRegisterAction = iCodeLocatorProcessor.providerRegisterAction();
                            if (listProviderRegisterAction != null && !listProviderRegisterAction.isEmpty()) {
                                for (String str : listProviderRegisterAction) {
                                    if (str != null && !str.isEmpty()) {
                                        intentFilter.addAction(str);
                                    }
                                }
                            }
                        } catch (Throwable th) {
                            Log.d("CodeLocator", "Process Error " + Log.getStackTraceString(th));
                        }
                    }
                }
            }
            new a(intentFilter).start();
        } catch (Throwable th2) {
            n.u("CodeLocator注册Receiver失败\n", "CodeLocator", th2);
        }
    }

    public static void j(Application application, com.bytedance.tools.codelocator.config.a aVar) {
        if (application == null) {
            return;
        }
        try {
            application.getSharedPreferences("codeLocator_config_ignore_list_sp", 0).edit().putBoolean("enable_codelocator", aVar.i()).putBoolean("enable_codelocator_lancet", aVar.k()).apply();
        } catch (Throwable unused) {
        }
    }

    public static void k() {
        File[] fileArrListFiles;
        try {
            f8637a.unregisterReceiver(f8639c);
            if (f8641e.h()) {
                Log.d("CodeLocator", "应用进入后台, CodeLocator取消注册Receiver, 当前状态不可抓取");
            }
            File file = f8646k;
            File file2 = o2.b.f9393a;
            if (file != null && file.exists() && file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
                boolean z4 = true;
                for (File file3 : fileArrListFiles) {
                    z4 = o2.b.c(file3) && z4;
                }
            }
        } catch (Throwable th) {
            n.u("CodeLocator取消注册Receiver失败\n", "CodeLocator", th);
        }
    }
}
