package com.bytedance.tools.codelocator.receiver;

import a3.n;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.IBinder;
import android.os.Looper;
import android.util.Log;
import android.view.View;
import android.view.WindowManager;
import com.bytedance.tools.codelocator.model.WActivity;
import com.bytedance.tools.codelocator.model.WApplication;
import com.bytedance.tools.codelocator.model.WFile;
import com.bytedance.tools.codelocator.model.WView;
import com.bytedance.tools.codelocator.processer.ICodeLocatorProcessor;
import com.bytedance.tools.codelocator.receiver.CodeLocatorReceiver;
import com.bytedance.tools.codelocator.response.b;
import com.google.gson.Gson;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import m2.c;
import m3.a;
import u3.f;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public class CodeLocatorReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f3264c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f3265a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f3266b;

    public final void a(Context context, c cVar) {
        Activity activityE = i2.c.e();
        if (activityE != null) {
            File file = new File(context.getExternalCacheDir(), "codeLocator");
            if (file.exists() && !file.isDirectory()) {
                file.delete();
            } else if (!file.exists()) {
                file.mkdirs();
            }
            WFile wFile = new WFile();
            wFile.k("/");
            wFile.d("/");
            wFile.e(new ArrayList());
            a.n(wFile, activityE.getApplication().getCacheDir().getParentFile(), false);
            File externalCacheDir = activityE.getApplication().getExternalCacheDir();
            if (externalCacheDir != null) {
                a.n(wFile, externalCacheDir, true);
            }
            File file2 = new File(activityE.getApplication().getExternalCacheDir(), "codeLocator");
            if (!file2.exists()) {
                file2.mkdirs();
            }
            e(context, cVar, new com.bytedance.tools.codelocator.response.a(wFile));
        }
    }

    public final void b(Context context, c cVar) {
        long jLongValue;
        int dimensionPixelSize;
        int i3;
        Activity activityE = i2.c.e();
        if (activityE == null) {
            e(context, cVar, new com.bytedance.tools.codelocator.response.c("no_current_activity"));
            return;
        }
        HashMap map = cVar.f9049a;
        if (map == null || !map.containsKey("codeLocator_stop_all_anim")) {
            jLongValue = 0;
        } else {
            try {
                jLongValue = Long.valueOf((String) map.get("codeLocator_stop_all_anim")).longValue();
            } catch (Throwable unused) {
                jLongValue = 0;
            }
        }
        boolean zA = cVar.a("codeLocator_need_color");
        boolean zA2 = cVar.a("codeLocator_save_async");
        boolean z4 = this.f3265a;
        WApplication wApplication = new WApplication();
        wApplication.m(System.currentTimeMillis());
        wApplication.g(activityE.getApplication().getClass().getName());
        wApplication.o(a.l(activityE));
        wApplication.e(Build.VERSION.SDK_INT);
        wApplication.k(Build.MANUFACTURER + "," + Build.PRODUCT + "," + Build.BRAND + "," + Build.MODEL + "," + Build.DEVICE);
        wApplication.i(activityE.getResources().getDisplayMetrics().density);
        wApplication.j(activityE.getResources().getDisplayMetrics().densityDpi);
        wApplication.t(activityE.getPackageName());
        int identifier = activityE.getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            dimensionPixelSize = activityE.getResources().getDimensionPixelSize(identifier);
        } else {
            try {
                Class<?> cls = Class.forName("com.android.internal.R$dimen");
                dimensionPixelSize = activityE.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
            } catch (Exception e7) {
                Log.e("CodeLocator", "获取状态栏高度错误 " + Log.getStackTraceString(e7));
                dimensionPixelSize = 0;
            }
        }
        wApplication.y(dimensionPixelSize);
        Resources resources = activityE.getResources();
        int identifier2 = resources.getIdentifier("navigation_bar_height", "dimen", "android");
        wApplication.r(identifier2 > 0 ? resources.getDimensionPixelSize(identifier2) : 0);
        wApplication.w();
        wApplication.q();
        wApplication.s(activityE.getResources().getConfiguration().orientation);
        if (m2.a.f9043a == null) {
            m2.a.f9043a = activityE.getSharedPreferences("CodeLocatorConfigFetcher", 0).getString("key_fetch_url", "http://c76297c446.goho.co//appConfig.php");
        }
        wApplication.l(m2.a.f9043a);
        WindowManager windowManager = (WindowManager) activityE.getSystemService("window");
        if (windowManager != null) {
            Point point = new Point();
            windowManager.getDefaultDisplay().getRealSize(point);
            wApplication.v(point.x);
            wApplication.u(point.y);
        }
        Set set = i2.c.f8641e.f3257t;
        if (set != null) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                try {
                    ((ICodeLocatorProcessor) it.next()).processApplication(wApplication, activityE);
                } catch (Throwable th) {
                    n.w(th, new StringBuilder("Process Error "), "CodeLocator");
                }
            }
        }
        e eVar = i2.c.f8641e.f3250l;
        wApplication.x(i2.c.f8642g);
        i2.c.f8641e.f3250l.getClass();
        HashMap map2 = new HashMap();
        map2.put("Dpi", String.valueOf(activityE.getResources().getDisplayMetrics().densityDpi));
        map2.put("Density", String.valueOf(activityE.getResources().getDisplayMetrics().density));
        map2.put("PkgName", String.valueOf(activityE.getPackageName()));
        map2.put("Debuggable", String.valueOf(a.l(activityE)));
        String strI = e.i(activityE);
        long j2 = jLongValue;
        if (strI != null) {
            map2.put("VersionName", strI);
        }
        int iH = e.h(activityE);
        String name = "";
        if (iH != 0) {
            map2.put("VersionCode", "" + iH);
        }
        wApplication.f(map2);
        if (zA) {
            i2.c.f8641e.f3250l.getClass();
            wApplication.h(null);
        }
        if (wApplication.b() == null) {
            wApplication.f(new HashMap());
        }
        wApplication.b().put("Debuggable", "" + wApplication.c());
        WActivity wActivity = new WActivity();
        wActivity.d(o3.e.o(activityE));
        wActivity.e(activityE.getIntent().getStringExtra("codeLocator_activity_start_stack_info"));
        wActivity.a(activityE.getClass().getName());
        wApplication.d(wActivity);
        Set set2 = i2.c.f8641e.f3257t;
        if (set2 != null) {
            Iterator it2 = set2.iterator();
            while (it2.hasNext()) {
                try {
                    ((ICodeLocatorProcessor) it2.next()).processActivity(wActivity, activityE);
                } catch (Throwable th2) {
                    Log.e("CodeLocator", "Process Error " + Log.getStackTraceString(th2));
                }
            }
        }
        try {
            a.a(wApplication, activityE, z4);
        } catch (Throwable th3) {
            n.w(th3, new StringBuilder("buildFragmentInfo error, stackTrace: "), "CodeLocator");
        }
        WView wViewH = a.h(activityE.getWindow().getDecorView());
        ArrayList arrayList = new ArrayList();
        arrayList.add(wViewH);
        wApplication.a().b(arrayList);
        ArrayList arrayList2 = new ArrayList();
        try {
            WindowManager windowManager2 = (WindowManager) activityE.getSystemService("window");
            IBinder iBinder = activityE.getWindow().getAttributes().token;
            Object obj = com.bytedance.tools.codelocator.utils.a.a(windowManager2.getClass(), "mGlobal").get(windowManager2);
            List list = (List) com.bytedance.tools.codelocator.utils.a.a(obj.getClass(), "mRoots").get(obj);
            View decorView = activityE.getWindow().getDecorView();
            if (list != null && !list.isEmpty()) {
                for (Object obj2 : list) {
                    WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) com.bytedance.tools.codelocator.utils.a.a(obj2.getClass(), "mWindowAttributes").get(obj2);
                    if (layoutParams == null || layoutParams.token == iBinder || (i3 = layoutParams.type) == 1000 || i3 == 2038 || i3 == 2005) {
                        View view = (View) com.bytedance.tools.codelocator.utils.a.a(obj2.getClass(), "mView").get(obj2);
                        if (decorView != view) {
                            arrayList2.add(a.g(view, (Rect) com.bytedance.tools.codelocator.utils.a.a(obj2.getClass(), "mWinFrame").get(obj2)));
                        }
                    }
                }
            }
        } catch (Throwable th4) {
            Log.d("CodeLocator", "getDialogWindow Fail " + th4);
        }
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(arrayList2);
        }
        wApplication.p(this.f3265a);
        if (zA2) {
            try {
                if (this.f3266b == null) {
                    this.f3266b = Class.forName("android.app.ActivityThread");
                }
                name = com.bytedance.tools.codelocator.utils.a.a(this.f3266b, "mH").get(com.bytedance.tools.codelocator.utils.a.a(this.f3266b, "sCurrentActivityThread").get(null)).getClass().getName();
            } catch (Throwable unused2) {
            }
            wApplication.n(name);
        }
        if (j2 != 0) {
            try {
                Thread.sleep(j2);
            } catch (Throwable th5) {
                n.w(th5, new StringBuilder("CodeLocator stop anim 出现错误 "), "CodeLocator");
            }
        }
        e(context, cVar, new com.bytedance.tools.codelocator.response.a(wApplication));
    }

    public final void c(Context context, c cVar) {
        try {
            if (i2.c.f8641e.h()) {
                Log.d("CodeLocator", "CodeLocator接收到修改View信息广播");
            }
            Activity activityE = i2.c.e();
            String strB = cVar.b("codeLocator_change_view");
            Object objFromJson = null;
            if (strB != null) {
                try {
                    objFromJson = o2.c.f9395a.fromJson(strB, (Class<Object>) m2.a.class);
                } catch (Throwable unused) {
                }
            }
            if (objFromJson != null) {
                throw new ClassCastException();
            }
            if (activityE == null) {
                e(context, cVar, new com.bytedance.tools.codelocator.response.c("no_current_activity"));
            } else {
                e(context, cVar, new com.bytedance.tools.codelocator.response.c("args_empty"));
            }
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString, "error_with_stack_trace"));
            Log.d("CodeLocator", "处理编辑命令异常, StackTrace: " + stackTraceString);
        }
    }

    public final void d(Context context, c cVar) {
        try {
            if (i2.c.f8641e.h()) {
                Log.d("CodeLocator", "CodeLocator接收到输出界面信息广播");
            }
            b(context, cVar);
        } catch (Throwable th) {
            String stackTraceString = Log.getStackTraceString(th);
            e(context, cVar, new com.bytedance.tools.codelocator.response.c(Log.getStackTraceString(th), "error_with_stack_trace"));
            Log.d("CodeLocator", "CodeLocator获取数据异常, StackTrace: " + stackTraceString);
        }
    }

    public final void e(Context context, c cVar, b bVar) {
        int length;
        int i3 = 0;
        String strE = null;
        try {
            Gson gson = o2.c.f9395a;
            String strB = no.nordicsemi.android.support.v18.scanner.b.B(o3.e.c(gson.toJson(bVar)));
            length = strB.length();
            try {
                boolean zA = cVar.a("codeLocator_save_async");
                i3 = (zA || cVar.a("codeLocator_save_to_file") || strB.length() > i2.c.f8641e.g()) ? 1 : 0;
                if (i3 != 0) {
                    File fileD = o2.b.d(context, "codeLocator_data.txt");
                    strE = o2.b.e(fileD, strB);
                    if (strE != null) {
                        setResultData("FP:".concat(strE));
                        if (zA) {
                            Activity activityE = i2.c.e();
                            String strConcat = "FP:".concat(strE);
                            o3.e.f9413d = strConcat;
                            if (o3.e.q(activityE) && activityE != null) {
                                try {
                                    View decorView = activityE.getWindow().getDecorView();
                                    if (decorView != null) {
                                        decorView.setContentDescription(strConcat);
                                    }
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } else {
                        setResultData(no.nordicsemi.android.support.v18.scanner.b.B(o3.e.c(gson.toJson(new com.bytedance.tools.codelocator.response.c(fileD.getAbsolutePath(), "file_not_exist")))));
                    }
                } else {
                    setResultData(strB);
                }
            } catch (Throwable th) {
                th = th;
                i3 = length;
                String stackTraceString = Log.getStackTraceString(th);
                try {
                    setResultData(no.nordicsemi.android.support.v18.scanner.b.B(o3.e.c(o2.c.f9395a.toJson(new com.bytedance.tools.codelocator.response.c(stackTraceString, "error_with_stack_trace")))));
                } catch (Throwable unused2) {
                }
                Log.d("CodeLocator", "sendResult Error " + stackTraceString);
                length = i3;
                i3 = 0;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (bVar instanceof com.bytedance.tools.codelocator.response.c) {
            Log.d("CodeLocator", "操作失败, 错误内容: " + bVar.a());
        } else if (i2.c.f8641e.h()) {
            if (i3 == 0) {
                Log.d("CodeLocator", "CodeLocator调用成功, 输出内容大小 " + length);
            } else {
                Log.d("CodeLocator", "CodeLocator调用成功, 返回数据文件 " + strE + ", 输出内容大小 " + length);
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:102:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(final Context context, Intent intent) {
        int iIntValue;
        int iIntValue2;
        boolean zD;
        Activity activityE = i2.c.e();
        o3.e.f9413d = null;
        if (o3.e.q(activityE) && activityE != null) {
            try {
                View decorView = activityE.getWindow().getDecorView();
                if (decorView != null) {
                    decorView.setContentDescription(null);
                }
            } catch (Throwable unused) {
            }
        }
        if (intent == null || intent.getAction() == null) {
            return;
        }
        final int i3 = 0;
        this.f3265a = Thread.currentThread() == Looper.getMainLooper().getThread();
        final c cVar = new c(intent);
        boolean zA = cVar.a("codeLocator_save_async");
        o3.e.F(context, zA);
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "com.bytedance.tools.codelocator.action_process_schema":
                try {
                    boolean zJ = i2.c.f8641e.f3250l.j(cVar.b("codeLocator_schema"));
                    e(context, cVar, new com.bytedance.tools.codelocator.response.a(zJ));
                    if (i2.c.f8641e.h()) {
                        Log.d("CodeLocator", "CodeLocator已调用AppInfo process schema, 处理结果: " + zJ);
                    }
                    break;
                } catch (Throwable th) {
                    String stackTraceString = Log.getStackTraceString(th);
                    Log.d("CodeLocator", "CodeLocator process schema error, stackTrace: " + stackTraceString);
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString, "error_with_stack_trace"));
                    return;
                }
                break;
            case "com.bytedance.tools.codelocator.action_debug_file_info":
                try {
                    if (i2.c.f8641e.h()) {
                        Log.d("CodeLocator", "CodeLocator接收到输出文件信息广播");
                    }
                    a(context, cVar);
                    break;
                } catch (Throwable th2) {
                    String stackTraceString2 = Log.getStackTraceString(th2);
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString2, "error_with_stack_trace"));
                    Log.d("CodeLocator", "CodeLocator获取文件信息异常, StackTrace: " + stackTraceString2);
                    return;
                }
                break;
            case "com.bytedance.tools.codelocator.action_mock_touch_view":
                try {
                    Activity activityE2 = i2.c.e();
                    if (activityE2 != null) {
                        HashMap map = cVar.f9049a;
                        if (map == null || !map.containsKey("codeLocator_mock_click_x")) {
                            iIntValue = -1;
                        } else {
                            try {
                                iIntValue = Integer.valueOf((String) map.get("codeLocator_mock_click_x")).intValue();
                            } catch (Throwable unused2) {
                                iIntValue = -1;
                            }
                        }
                        HashMap map2 = cVar.f9049a;
                        if (map2 == null || !map2.containsKey("codeLocator_mock_click_y")) {
                            iIntValue2 = -1;
                        } else {
                            try {
                                iIntValue2 = Integer.valueOf((String) map2.get("codeLocator_mock_click_y")).intValue();
                            } catch (Throwable unused3) {
                                iIntValue2 = -1;
                            }
                        }
                        e(context, cVar, new com.bytedance.tools.codelocator.response.a(a.k(activityE2, iIntValue, iIntValue2)));
                    } else {
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("no_current_activity"));
                    }
                    break;
                } catch (Throwable th3) {
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(Log.getStackTraceString(th3), "error_with_stack_trace"));
                    return;
                }
                break;
            case "com.bytedance.tools.codelocator.action_get_touch_view":
                try {
                    Activity activityE3 = i2.c.e();
                    if (activityE3 != null) {
                        e(context, cVar, new com.bytedance.tools.codelocator.response.a(a.k(activityE3, -1, -1)));
                    } else {
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("no_current_activity"));
                    }
                    break;
                } catch (Throwable th4) {
                    String stackTraceString3 = Log.getStackTraceString(th4);
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString3, "error_with_stack_trace"));
                    Log.d("CodeLocator", "获取TouchView链失败, StackTrace: " + stackTraceString3);
                    return;
                }
                break;
            case "com.bytedance.tools.codelocator.action_debug_layout_info":
                if (!this.f3265a) {
                    if (zA) {
                        i2.c.f8645j.post(new Runnable(this) { // from class: n2.a

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ CodeLocatorReceiver f9243b;

                            {
                                this.f9243b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i6 = i3;
                                c cVar2 = cVar;
                                Context context2 = context;
                                CodeLocatorReceiver codeLocatorReceiver = this.f9243b;
                                switch (i6) {
                                    case 0:
                                        int i7 = CodeLocatorReceiver.f3264c;
                                        codeLocatorReceiver.d(context2, cVar2);
                                        break;
                                    default:
                                        int i8 = CodeLocatorReceiver.f3264c;
                                        codeLocatorReceiver.c(context2, cVar2);
                                        break;
                                }
                            }
                        });
                    } else {
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("not_ui_thread"));
                    }
                    break;
                } else {
                    d(context, cVar);
                    break;
                }
                break;
            case "com.bytedance.tools.codelocator.action_config_sdk":
                try {
                    String strB = cVar.b("config_type");
                    if (strB != null && !strB.isEmpty()) {
                        String strB2 = cVar.b("codeLocator_action");
                        if (strB == "FU") {
                            if ("set".equals(strB2)) {
                                String strB3 = cVar.b("codeLocator_data");
                                if (context != null) {
                                    m2.a.f9043a = strB3;
                                    if (strB3 == null) {
                                        m2.a.f9043a = "";
                                    }
                                    context.getSharedPreferences("CodeLocatorConfigFetcher", 0).edit().putString("key_fetch_url", m2.a.f9043a).commit();
                                }
                                e(context, cVar, new com.bytedance.tools.codelocator.response.a(true));
                            }
                            break;
                        } else if (strB == "AB" && "set".equals(strB2)) {
                            o3.e.F(context, cVar.a("codeLocator_data"));
                            e(context, cVar, new com.bytedance.tools.codelocator.response.a(true));
                            break;
                        }
                    }
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c("args_empty"));
                    break;
                } catch (Throwable th5) {
                    String stackTraceString4 = Log.getStackTraceString(th5);
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString4, "error_with_stack_trace"));
                    Log.d("CodeLocator", "Config SDK错误, StackTrace: " + stackTraceString4);
                    return;
                }
                break;
            case "com.bytedance.tools.codelocator.action_change_view_info":
                if (!this.f3265a) {
                    if (zA) {
                        final int i6 = 1;
                        i2.c.f8645j.post(new Runnable(this) { // from class: n2.a

                            /* JADX INFO: renamed from: b, reason: collision with root package name */
                            public final /* synthetic */ CodeLocatorReceiver f9243b;

                            {
                                this.f9243b = this;
                            }

                            @Override // java.lang.Runnable
                            public final void run() {
                                int i7 = i6;
                                c cVar2 = cVar;
                                Context context2 = context;
                                CodeLocatorReceiver codeLocatorReceiver = this.f9243b;
                                switch (i7) {
                                    case 0:
                                        int i8 = CodeLocatorReceiver.f3264c;
                                        codeLocatorReceiver.d(context2, cVar2);
                                        break;
                                    default:
                                        int i9 = CodeLocatorReceiver.f3264c;
                                        codeLocatorReceiver.c(context2, cVar2);
                                        break;
                                }
                            }
                        });
                    } else {
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("not_ui_thread"));
                    }
                    break;
                } else {
                    c(context, cVar);
                    break;
                }
                break;
            case "com.bytedance.tools.codelocator.action_debug_file_operate":
                try {
                    if (i2.c.f8641e.h()) {
                        Log.d("CodeLocator", "CodeLocator接收到操作文件信息广播");
                    }
                    String strB4 = cVar.b("codeLocator_process_source_file_path");
                    String strB5 = cVar.b("codeLocator_process_target_file_path");
                    String strB6 = cVar.b("codeLocator_process_file_operate");
                    if ("pull".equals(strB6)) {
                        if (strB4 != null && !strB4.isEmpty()) {
                            File file = new File(strB4);
                            if (!file.exists()) {
                                e(context, cVar, new com.bytedance.tools.codelocator.response.c(file.getAbsoluteFile(), "file_not_exist"));
                            } else {
                                if (Build.VERSION.SDK_INT < 30 && !file.getAbsolutePath().startsWith(context.getCacheDir().getParentFile().getAbsolutePath())) {
                                    e(context, cVar, new com.bytedance.tools.codelocator.response.a(file.getAbsolutePath()));
                                }
                                try {
                                    e(context, cVar, new com.bytedance.tools.codelocator.response.a(o2.b.b(file, o2.b.d(context, file.getName())).getAbsolutePath()));
                                } catch (Throwable th6) {
                                    String stackTraceString5 = Log.getStackTraceString(th6);
                                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString5, "error_with_stack_trace"));
                                    Log.d("CodeLocator", "CodeLocator拷贝文件失败, 错误信息: " + stackTraceString5);
                                    return;
                                }
                            }
                        }
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("file_not_exist"));
                    } else if ("move".equals(strB6)) {
                        if (strB4 != null && !strB4.isEmpty() && strB5 != null && !strB5.isEmpty()) {
                            File file2 = new File(strB5);
                            File file3 = new File(strB4);
                            if (!file3.exists()) {
                                e(context, cVar, new com.bytedance.tools.codelocator.response.c(strB4, "file_not_exist"));
                            } else {
                                try {
                                    if (file2.exists() && file2.isDirectory()) {
                                        file2 = new File(file2, file3.getName());
                                    }
                                    if (!file2.exists()) {
                                        file2.createNewFile();
                                    }
                                    o2.b.b(file3, file2);
                                    if (file2.getName().endsWith(".xml")) {
                                        if (file2.getAbsolutePath().endsWith("/shared_prefs/" + file2.getName())) {
                                            try {
                                                SharedPreferences sharedPreferences = context.getSharedPreferences(file2.getName().substring(0, file2.getName().length() - 4), 0);
                                                if (sharedPreferences != null) {
                                                    com.bytedance.tools.codelocator.utils.a.b(sharedPreferences.getClass(), "startLoadFromDisk", null).invoke(sharedPreferences, null);
                                                }
                                            } catch (Throwable th7) {
                                                Log.d("CodeLocator", "反射修改失败 " + th7);
                                            }
                                        }
                                    }
                                    e(context, cVar, new com.bytedance.tools.codelocator.response.a(file2.getAbsolutePath()));
                                } catch (Throwable th8) {
                                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(Log.getStackTraceString(th8), "error_with_stack_trace"));
                                    return;
                                }
                            }
                        }
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("args_empty"));
                    } else if ("delete".equals(strB6)) {
                        if (strB4 != null && !strB4.isEmpty()) {
                            File file4 = new File(strB4);
                            if (!file4.exists()) {
                                e(context, cVar, new com.bytedance.tools.codelocator.response.c(strB4, "file_not_exist"));
                            } else if (o2.b.c(file4)) {
                                e(context, cVar, new com.bytedance.tools.codelocator.response.a(strB4));
                            } else {
                                e(context, cVar, new com.bytedance.tools.codelocator.response.c(strB4, "delete_file_failed"));
                            }
                        }
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("args_empty"));
                    }
                    break;
                } catch (Throwable th9) {
                    String stackTraceString6 = Log.getStackTraceString(th9);
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString6, "error_with_stack_trace"));
                    Log.d("CodeLocator", "错误文件异常, StackTrace: " + stackTraceString6);
                    return;
                }
                String stackTraceString7 = Log.getStackTraceString(th9);
                e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString7, "error_with_stack_trace"));
                Log.d("CodeLocator", "错误文件异常, StackTrace: " + stackTraceString7);
                break;
            case "com.bytedance.tools.codelocator.action_use_tools_info":
                try {
                    String strB7 = cVar.b("codeLocator_tools_command");
                    if (i2.c.f8641e.h()) {
                        Log.d("CodeLocator", "CodeLocator接收到Tools命令广播, 命令: " + strB7);
                    }
                    f.M(strB7);
                    e(context, cVar, new b());
                    break;
                } catch (Throwable th10) {
                    String stackTraceString8 = Log.getStackTraceString(th10);
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString8, "error_with_stack_trace"));
                    Log.d("CodeLocator", "执行Tool命令失败, StackTrace: " + stackTraceString8);
                    return;
                }
                break;
            case "com.bytedance.tools.codelocator.action_process_config_list":
                try {
                    String strB8 = cVar.b("codeLocator_action");
                    String strB9 = cVar.b("config_type");
                    String strB10 = cVar.b("codeLocator_data");
                    if (strB8 == null) {
                        Log.d("CodeLocator", "调用Config参数错误type: " + strB9 + ", data: " + strB10 + ", action: null");
                        e(context, cVar, new com.bytedance.tools.codelocator.response.c("type: " + strB9 + ", data: " + strB10 + ", action: null", "args_empty"));
                    } else {
                        int iHashCode = strB8.hashCode();
                        if (iHashCode != 96417) {
                            if (iHashCode != 113762) {
                                if (iHashCode == 94746189 && strB8.equals("clear")) {
                                    i2.c.f8637a.getSharedPreferences("codeLocator_config_ignore_list_sp", 0).edit().clear().apply();
                                    zD = true;
                                } else {
                                    zD = false;
                                }
                            } else if (strB8.equals("set")) {
                                i2.c.b(strB10);
                                zD = true;
                            } else {
                                zD = false;
                            }
                        } else if (strB8.equals("add")) {
                            zD = i2.c.d(strB9, strB10);
                        } else {
                            zD = false;
                        }
                        e(context, cVar, new com.bytedance.tools.codelocator.response.a(zD));
                        if (i2.c.f8641e.h()) {
                            Log.d("CodeLocator", "CodeLocator已调用Config, 处理结果: " + zD);
                        }
                    }
                    break;
                } catch (Throwable th11) {
                    String stackTraceString9 = Log.getStackTraceString(th11);
                    e(context, cVar, new com.bytedance.tools.codelocator.response.c(stackTraceString9, "error_with_stack_trace"));
                    Log.d("CodeLocator", "Config SDK 失败, StackTrace: " + stackTraceString9);
                    return;
                }
                break;
            default:
                Set<ICodeLocatorProcessor> set = i2.c.f8641e.f3257t;
                if (set != null && !set.isEmpty()) {
                    for (ICodeLocatorProcessor iCodeLocatorProcessor : set) {
                        if (iCodeLocatorProcessor != null) {
                            try {
                                b bVarProcessIntentAction = iCodeLocatorProcessor.processIntentAction(context, cVar, intent.getAction());
                                if (bVarProcessIntentAction != null) {
                                    e(context, cVar, bVarProcessIntentAction);
                                } else {
                                    continue;
                                }
                            } catch (Throwable th12) {
                                e(context, cVar, new com.bytedance.tools.codelocator.response.c(Log.getStackTraceString(th12), "error_with_stack_trace"));
                                n.w(th12, new StringBuilder("process error "), "CodeLocator");
                            }
                            break;
                        }
                    }
                    break;
                }
                break;
        }
    }
}
