package com.blankj.utilcode.util;

import android.app.ActivityManager;
import android.app.Application;
import android.content.ClipData;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.os.Process;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.yscoco.lib.util.SystemUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.StringReader;
import java.io.StringWriter;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.stream.StreamResult;
import javax.xml.transform.stream.StreamSource;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final char[] f3155a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String[] f3156b = {"huawei"};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String[] f3157c = {SystemUtil.BRAND_VIVO};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String[] f3158d = {"xiaomi"};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f3159e = {"oppo"};
    public static final String[] f = {"leeco", "letv"};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String[] f3160g = {"360", "qiku"};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String[] f3161h = {"zte"};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String[] f3162i = {"oneplus"};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String[] f3163j = {"nubia"};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String[] f3164k = {"coolpad", "yulong"};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String[] f3165l = {"lg", "lge"};
    public static final String[] m = {"google"};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String[] f3166n = {"samsung"};

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String[] f3167o = {"meizu"};

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String[] f3168p = {"lenovo"};

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String[] f3169q = {"smartisan", "deltainno"};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String[] f3170r = {"htc"};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String[] f3171s = {"sony"};

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String[] f3172t = {"gionee", "amigo"};

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String[] f3173u = {"motorola"};

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static k f3174v = null;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static ArrayList f3175w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static Application f3176x;

    public static String a(Bundle bundle) {
        Iterator<String> it = bundle.keySet().iterator();
        if (!it.hasNext()) {
            return "Bundle {}";
        }
        StringBuilder sb = new StringBuilder(128);
        sb.append("Bundle { ");
        while (true) {
            String next = it.next();
            Object obj = bundle.get(next);
            sb.append(next);
            sb.append('=');
            if (obj instanceof Bundle) {
                sb.append(obj == bundle ? "(this Bundle)" : a((Bundle) obj));
            } else {
                sb.append(e.c(obj));
            }
            if (!it.hasNext()) {
                sb.append(" }");
                return sb.toString();
            }
            sb.append(", ");
        }
    }

    public static String b(byte[] bArr) {
        int length;
        if (bArr == null || (length = bArr.length) <= 0) {
            return "";
        }
        char[] cArr = new char[length << 1];
        int i3 = 0;
        for (byte b3 : bArr) {
            int i6 = i3 + 1;
            char[] cArr2 = f3155a;
            cArr[i3] = cArr2[(b3 >> 4) & 15];
            i3 += 2;
            cArr[i6] = cArr2[b3 & 15];
        }
        return new String(cArr);
    }

    public static Application c() {
        Object objInvoke;
        Application application = f3176x;
        if (application != null) {
            return application;
        }
        t.f3201g.getClass();
        Application application2 = null;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Object objC = t.c();
            if (objC != null && (objInvoke = cls.getMethod("getApplication", null).invoke(objC, null)) != null) {
                application2 = (Application) objInvoke;
            }
        } catch (Exception e7) {
            e7.printStackTrace();
        }
        g(application2);
        if (f3176x == null) {
            throw new NullPointerException("reflect failed.");
        }
        Log.i("Utils", e() + " reflect app success.");
        return f3176x;
    }

    public static String d() {
        String packageName = c().getPackageName();
        if (!j(packageName)) {
            try {
                PackageInfo packageInfo = c().getPackageManager().getPackageInfo(packageName, 0);
                if (packageInfo != null) {
                    return packageInfo.versionName;
                }
            } catch (PackageManager.NameNotFoundException e7) {
                e7.printStackTrace();
                return "";
            }
        }
        return "";
    }

    public static String e() {
        String strTrim;
        String str;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        String str2;
        String str3 = "";
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(new File("/proc/" + Process.myPid() + "/cmdline")));
            strTrim = bufferedReader.readLine().trim();
            bufferedReader.close();
        } catch (Exception e7) {
            e7.printStackTrace();
            strTrim = "";
        }
        if (!TextUtils.isEmpty(strTrim)) {
            return strTrim;
        }
        try {
            ActivityManager activityManager = (ActivityManager) c().getSystemService("activity");
            if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && runningAppProcesses.size() != 0) {
                int iMyPid = Process.myPid();
                Iterator<ActivityManager.RunningAppProcessInfo> it = runningAppProcesses.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        str = "";
                        break;
                    }
                    ActivityManager.RunningAppProcessInfo next = it.next();
                    if (next.pid == iMyPid && (str2 = next.processName) != null) {
                        str = str2;
                        break;
                    }
                }
            } else {
                str = "";
                break;
            }
        } catch (Exception unused) {
        }
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            Application applicationC = c();
            Field field = applicationC.getClass().getField("mLoadedApk");
            field.setAccessible(true);
            Object obj = field.get(applicationC);
            Field declaredField = obj.getClass().getDeclaredField("mActivityThread");
            declaredField.setAccessible(true);
            Object obj2 = declaredField.get(obj);
            str3 = (String) obj2.getClass().getDeclaredMethod("getProcessName", null).invoke(obj2, null);
        } catch (Exception e8) {
            e8.printStackTrace();
        }
        return str3;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x004d A[PHI: r0
  0x004d: PHI (r0v10 java.lang.String) = (r0v2 java.lang.String), (r0v4 java.lang.String), (r0v4 java.lang.String) binds: [B:23:0x004b, B:29:0x0071, B:32:0x0078] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00ad A[Catch: all -> 0x00b1, TRY_LEAVE, TryCatch #0 {all -> 0x00b1, blocks: (B:40:0x00a5, B:42:0x00ad), top: B:53:0x00a5 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:46:0x00b8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x004f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String f(String str) {
        String str2;
        String property;
        String lowerCase = "";
        if (!TextUtils.isEmpty(str)) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(str)).getInputStream()), 1024);
                    try {
                        property = bufferedReader2.readLine();
                        if (property != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException unused) {
                            }
                        } else {
                            bufferedReader2.close();
                            property = "";
                        }
                    } catch (IOException unused2) {
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        property = "";
                        if (TextUtils.isEmpty(property)) {
                            try {
                                Properties properties = new Properties();
                                properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
                                property = properties.getProperty(str, "");
                            } catch (Exception unused3) {
                                property = "";
                            }
                            if (TextUtils.isEmpty(property)) {
                                try {
                                    Class<?> cls = Class.forName("android.os.SystemProperties");
                                    lowerCase = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
                                } catch (Exception unused4) {
                                }
                            } else {
                                lowerCase = property;
                            }
                        } else {
                            lowerCase = property;
                        }
                        if (TextUtils.isEmpty(lowerCase)) {
                            str2 = Build.DISPLAY;
                            if (!TextUtils.isEmpty(str2)) {
                                lowerCase = str2.toLowerCase();
                            }
                        } else {
                            try {
                                str2 = Build.DISPLAY;
                                if (!TextUtils.isEmpty(str2)) {
                                    lowerCase = str2.toLowerCase();
                                }
                            } catch (Throwable unused5) {
                            }
                        }
                        if (TextUtils.isEmpty(lowerCase)) {
                            return "unknown";
                        }
                        return lowerCase;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused6) {
                            }
                        }
                        throw th;
                    }
                } catch (IOException unused7) {
                }
            } catch (IOException unused8) {
            } catch (Throwable th2) {
                th = th2;
            }
            if (TextUtils.isEmpty(property)) {
                lowerCase = property;
            } else {
                Properties properties2 = new Properties();
                properties2.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
                property = properties2.getProperty(str, "");
                if (TextUtils.isEmpty(property) && Build.VERSION.SDK_INT < 28) {
                    Class<?> cls2 = Class.forName("android.os.SystemProperties");
                    lowerCase = (String) cls2.getMethod("get", String.class, String.class).invoke(cls2, str, "");
                } else {
                    lowerCase = property;
                }
            }
        }
        if (TextUtils.isEmpty(lowerCase) || lowerCase.equals("unknown")) {
            str2 = Build.DISPLAY;
            if (!TextUtils.isEmpty(str2)) {
                lowerCase = str2.toLowerCase();
            }
        }
        if (TextUtils.isEmpty(lowerCase)) {
            return "unknown";
        }
        return lowerCase;
    }

    public static void g(Application application) {
        Executor executorA;
        if (application == null) {
            Log.e("Utils", "app is null.");
            return;
        }
        Application application2 = f3176x;
        if (application2 != null) {
            if (application2.equals(application)) {
                return;
            }
            Application application3 = f3176x;
            t tVar = t.f3201g;
            tVar.f3203a.clear();
            application3.unregisterActivityLifecycleCallbacks(tVar);
            f3176x = application;
            tVar.getClass();
            application.registerActivityLifecycleCallbacks(tVar);
            return;
        }
        f3176x = application;
        Application.ActivityLifecycleCallbacks activityLifecycleCallbacks = t.f3201g;
        activityLifecycleCallbacks.getClass();
        application.registerActivityLifecycleCallbacks(activityLifecycleCallbacks);
        Runnable runnable = new Runnable[]{new androidx.emoji2.text.o(1)}[0];
        HashMap map = p.f3197b;
        synchronized (map) {
            try {
                Map map2 = (Map) map.get(-2);
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorA = m.a();
                    concurrentHashMap.put(5, executorA);
                    map.put(-2, concurrentHashMap);
                } else {
                    executorA = (ExecutorService) map2.get(5);
                    if (executorA == null) {
                        executorA = m.a();
                        map2.put(5, executorA);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        executorA.execute(runnable);
    }

    public static String h(Intent intent) {
        boolean z4;
        StringBuilder sb = new StringBuilder(128);
        sb.append("Intent { ");
        String action = intent.getAction();
        boolean z6 = false;
        boolean z7 = true;
        if (action != null) {
            sb.append("act=");
            sb.append(action);
            z4 = false;
        } else {
            z4 = true;
        }
        Set<String> categories = intent.getCategories();
        if (categories != null) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("cat=[");
            for (String str : categories) {
                if (!z7) {
                    sb.append(',');
                }
                sb.append(str);
                z7 = false;
            }
            sb.append("]");
            z4 = false;
        }
        Uri data = intent.getData();
        if (data != null) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("dat=");
            sb.append(data);
            z4 = false;
        }
        String type = intent.getType();
        if (type != null) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("typ=");
            sb.append(type);
            z4 = false;
        }
        int flags = intent.getFlags();
        if (flags != 0) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("flg=0x");
            sb.append(Integer.toHexString(flags));
            z4 = false;
        }
        String str2 = intent.getPackage();
        if (str2 != null) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("pkg=");
            sb.append(str2);
            z4 = false;
        }
        ComponentName component = intent.getComponent();
        if (component != null) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("cmp=");
            sb.append(component.flattenToShortString());
            z4 = false;
        }
        Rect sourceBounds = intent.getSourceBounds();
        if (sourceBounds != null) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("bnds=");
            sb.append(sourceBounds.toShortString());
            z4 = false;
        }
        ClipData clipData = intent.getClipData();
        if (clipData != null) {
            if (!z4) {
                sb.append(' ');
            }
            ClipData.Item itemAt = clipData.getItemAt(0);
            if (itemAt == null) {
                sb.append("ClipData.Item {}");
            } else {
                sb.append("ClipData.Item { ");
                String htmlText = itemAt.getHtmlText();
                if (htmlText != null) {
                    sb.append("H:");
                    sb.append(htmlText);
                    sb.append("}");
                } else {
                    CharSequence text = itemAt.getText();
                    if (text != null) {
                        sb.append("T:");
                        sb.append(text);
                        sb.append("}");
                    } else {
                        Uri uri = itemAt.getUri();
                        if (uri != null) {
                            sb.append("U:");
                            sb.append(uri);
                            sb.append("}");
                        } else {
                            Intent intent2 = itemAt.getIntent();
                            if (intent2 != null) {
                                sb.append("I:");
                                sb.append(h(intent2));
                                sb.append("}");
                            } else {
                                sb.append("NULL}");
                            }
                        }
                    }
                }
            }
            z4 = false;
        }
        Bundle extras = intent.getExtras();
        if (extras != null) {
            if (!z4) {
                sb.append(' ');
            }
            sb.append("extras={");
            sb.append(a(extras));
            sb.append('}');
        } else {
            z6 = z4;
        }
        Intent selector = intent.getSelector();
        if (selector != null) {
            if (!z6) {
                sb.append(' ');
            }
            sb.append("sel={");
            sb.append(selector == intent ? "(this Intent)" : h(selector));
            sb.append("}");
        }
        sb.append(" }");
        return sb.toString();
    }

    public static boolean i(String str, String str2, String... strArr) {
        for (String str3 : strArr) {
            if (str.contains(str3) || str2.contains(str3)) {
                return true;
            }
        }
        return false;
    }

    public static boolean j(String str) {
        if (str == null) {
            return true;
        }
        int length = str.length();
        for (int i3 = 0; i3 < length; i3++) {
            if (!Character.isWhitespace(str.charAt(i3))) {
                return false;
            }
        }
        return true;
    }

    public static String k(int i3, Object obj) {
        ArrayList arrayListA;
        if (obj.getClass().isArray()) {
            if (obj instanceof Object[]) {
                return Arrays.deepToString((Object[]) obj);
            }
            if (obj instanceof boolean[]) {
                return Arrays.toString((boolean[]) obj);
            }
            if (obj instanceof byte[]) {
                return Arrays.toString((byte[]) obj);
            }
            if (obj instanceof char[]) {
                return Arrays.toString((char[]) obj);
            }
            if (obj instanceof double[]) {
                return Arrays.toString((double[]) obj);
            }
            if (obj instanceof float[]) {
                return Arrays.toString((float[]) obj);
            }
            if (obj instanceof int[]) {
                return Arrays.toString((int[]) obj);
            }
            if (obj instanceof long[]) {
                return Arrays.toString((long[]) obj);
            }
            if (obj instanceof short[]) {
                return Arrays.toString((short[]) obj);
            }
            throw new IllegalArgumentException("Array has incompatible type: " + obj.getClass());
        }
        int i6 = 0;
        if (obj instanceof Throwable) {
            String str = q.f3198a;
            ArrayList arrayList = new ArrayList();
            for (Throwable cause = (Throwable) obj; cause != null && !arrayList.contains(cause); cause = cause.getCause()) {
                arrayList.add(cause);
            }
            int size = arrayList.size();
            ArrayList arrayList2 = new ArrayList();
            int i7 = size - 1;
            ArrayList arrayListA2 = q.a((Throwable) arrayList.get(i7));
            while (true) {
                int i8 = size - 1;
                if (i8 < 0) {
                    break;
                }
                if (i8 != 0) {
                    arrayListA = q.a((Throwable) arrayList.get(size - 2));
                    int size2 = arrayListA2.size() - 1;
                    for (int size3 = arrayListA.size() - 1; size2 >= 0 && size3 >= 0; size3--) {
                        if (((String) arrayListA2.get(size2)).equals((String) arrayListA.get(size3))) {
                            arrayListA2.remove(size2);
                        }
                        size2--;
                    }
                } else {
                    arrayListA = arrayListA2;
                }
                if (i8 == i7) {
                    arrayList2.add(((Throwable) arrayList.get(i8)).toString());
                } else {
                    arrayList2.add(" Caused by: " + ((Throwable) arrayList.get(i8)).toString());
                }
                arrayList2.addAll(arrayListA2);
                arrayListA2 = arrayListA;
                size = i8;
            }
            StringBuilder sb = new StringBuilder();
            int size4 = arrayList2.size();
            while (i6 < size4) {
                Object obj2 = arrayList2.get(i6);
                i6++;
                sb.append((String) obj2);
                sb.append(q.f3198a);
            }
            return sb.toString();
        }
        if (obj instanceof Bundle) {
            return a((Bundle) obj);
        }
        if (obj instanceof Intent) {
            return h((Intent) obj);
        }
        if (i3 != 32) {
            if (i3 != 48) {
                return obj.toString();
            }
            String string = obj.toString();
            try {
                StreamSource streamSource = new StreamSource(new StringReader(string));
                StreamResult streamResult = new StreamResult(new StringWriter());
                Transformer transformerNewTransformer = TransformerFactory.newInstance().newTransformer();
                transformerNewTransformer.setOutputProperty("indent", "yes");
                transformerNewTransformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", ExifInterface.GPS_MEASUREMENT_2D);
                transformerNewTransformer.transform(streamSource, streamResult);
                return streamResult.getWriter().toString().replaceFirst(">", ">" + e.f3180b);
            } catch (Exception e7) {
                e7.printStackTrace();
                return string;
            }
        }
        if (!(obj instanceof CharSequence)) {
            try {
                ConcurrentHashMap concurrentHashMap = d.f3178a;
                Gson gsonCreate = (Gson) concurrentHashMap.get("logUtilsGson");
                if (gsonCreate == null) {
                    gsonCreate = new GsonBuilder().setPrettyPrinting().serializeNulls().create();
                    concurrentHashMap.put("logUtilsGson", gsonCreate);
                }
                return gsonCreate.toJson(obj);
            } catch (Throwable unused) {
                return obj.toString();
            }
        }
        String string2 = obj.toString();
        try {
            int length = string2.length();
            while (i6 < length) {
                char cCharAt = string2.charAt(i6);
                if (cCharAt == '{') {
                    return new JSONObject(string2).toString(4);
                }
                if (cCharAt == '[') {
                    return new JSONArray(string2).toString(4);
                }
                if (!Character.isWhitespace(cCharAt)) {
                    break;
                }
                i6++;
            }
            return string2;
        } catch (JSONException e8) {
            e8.printStackTrace();
            return string2;
        }
    }
}
