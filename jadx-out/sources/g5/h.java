package g5;

import android.content.Context;
import android.content.Intent;
import android.content.res.XmlResourceParser;
import android.net.VpnService;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import com.umeng.commonsdk.statistics.SdkVersion;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;

/* JADX INFO: loaded from: classes.dex */
public abstract class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f8514a = {"honor"};

    public static void a(List list, String str, int i3) {
        c cVar;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                cVar = null;
                break;
            }
            cVar = (c) it.next();
        } while (!TextUtils.equals(cVar.f8509a, str));
        if (cVar == null) {
            throw new IllegalStateException(a3.n.i("Please register permissions in the AndroidManifest.xml file <uses-permission android:name=\"", str, "\" />"));
        }
        int i6 = cVar.f8510b;
        if (i6 < i3) {
            StringBuilder sb = new StringBuilder("The AndroidManifest.xml file <uses-permission android:name=\"");
            sb.append(str);
            sb.append("\" android:maxSdkVersion=\"");
            sb.append(i6);
            sb.append("\" /> does not meet the requirements, ");
            sb.append(i3 != Integer.MAX_VALUE ? a3.n.e(i3, "the minimum requirement for maxSdkVersion is ") : a3.n.f(i6, "please delete the android:maxSdkVersion=\"", "\" attribute"));
            throw new IllegalArgumentException(sb.toString());
        }
    }

    public static Intent b(Context context) {
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(u.i(context));
        if (u.a(context, intent)) {
            return intent;
        }
        Intent intent2 = new Intent("android.settings.APPLICATION_SETTINGS");
        if (u.a(context, intent2)) {
            return intent2;
        }
        Intent intent3 = new Intent("android.settings.MANAGE_APPLICATIONS_SETTINGS");
        return u.a(context, intent3) ? intent3 : new Intent("android.settings.SETTINGS");
    }

    public static Intent c(Context context) {
        Intent intentPutExtra = new Intent().setAction("miui.intent.action.APP_PERM_EDITOR").putExtra("extra_pkgname", context.getPackageName());
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.miui.securitycenter");
        if (!u.a(context, launchIntentForPackage)) {
            launchIntentForPackage = null;
        }
        if (!u.a(context, intentPutExtra)) {
            intentPutExtra = null;
        }
        if (u.a(context, launchIntentForPackage)) {
            if (intentPutExtra == null && launchIntentForPackage != null) {
                return launchIntentForPackage;
            }
            if (launchIntentForPackage != null) {
                w.a(intentPutExtra).putExtra("sub_intent_key", launchIntentForPackage);
            }
        }
        return intentPutExtra;
    }

    public static Intent d(Context context) {
        Intent intent;
        if (j()) {
            intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        } else {
            intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", context.getPackageName());
            intent.putExtra("app_uid", context.getApplicationInfo().uid);
        }
        return !u.a(context, intent) ? b(context) : intent;
    }

    /* JADX WARN: Code duplicated, block: B:78:0x0063 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:? A[RETURN, SYNTHETIC] */
    public static String f(String str) throws Throwable {
        String line;
        String property;
        String str2 = "";
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        BufferedReader bufferedReader = null;
        try {
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop " + str).getInputStream()), 1024);
                    try {
                        line = bufferedReader2.readLine();
                        if (line != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        } else {
                            bufferedReader2.close();
                            line = "";
                        }
                    } catch (IOException e8) {
                        e = e8;
                        bufferedReader = bufferedReader2;
                        e.printStackTrace();
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        line = "";
                        if (!TextUtils.isEmpty(line)) {
                            return line;
                        }
                        try {
                            Properties properties = new Properties();
                            properties.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
                            property = properties.getProperty(str, "");
                        } catch (FileNotFoundException e9) {
                            e9.printStackTrace();
                            property = "";
                        } catch (IOException e10) {
                            e10.printStackTrace();
                            property = "";
                        }
                        if (TextUtils.isEmpty(property)) {
                            return property;
                        }
                        try {
                            Class<?> cls = Class.forName("android.os.SystemProperties");
                            str2 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
                        } catch (ClassNotFoundException e11) {
                            e11.printStackTrace();
                        } catch (IllegalAccessException e12) {
                            e12.printStackTrace();
                        } catch (NoSuchMethodException e13) {
                            e13.printStackTrace();
                        } catch (InvocationTargetException e14) {
                            e14.printStackTrace();
                        }
                        return str2;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e15) {
                                e15.printStackTrace();
                            }
                        }
                        throw th;
                    }
                } catch (IOException e16) {
                    e = e16;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e17) {
            e17.printStackTrace();
        }
        if (!TextUtils.isEmpty(line)) {
            return line;
        }
        Properties properties2 = new Properties();
        properties2.load(new FileInputStream(new File(Environment.getRootDirectory(), "build.prop")));
        property = properties2.getProperty(str, "");
        if (TextUtils.isEmpty(property) || Build.VERSION.SDK_INT >= 28) {
            return property;
        }
        Class<?> cls2 = Class.forName("android.os.SystemProperties");
        str2 = (String) cls2.getMethod("get", String.class, String.class).invoke(cls2, str, "");
        return str2;
    }

    public static boolean g() {
        return Build.VERSION.SDK_INT >= 29;
    }

    public static boolean h() {
        return Build.VERSION.SDK_INT >= 30;
    }

    public static boolean i() {
        return Build.VERSION.SDK_INT >= 33;
    }

    public static boolean j() {
        return Build.VERSION.SDK_INT >= 26;
    }

    public static boolean l() {
        if (!g()) {
            return false;
        }
        try {
            Class<?> cls = Class.forName("com.huawei.system.BuildEx");
            return "Harmony".equalsIgnoreCase(String.valueOf(cls.getMethod("getOsBrand", null).invoke(cls, null)));
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static boolean m() {
        return !TextUtils.isEmpty(f("ro.miui.ui.version.name"));
    }

    public static boolean n() {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            return Boolean.parseBoolean(String.valueOf(cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(cls, "persist.sys.miui_optimization", Boolean.valueOf(!SdkVersion.MINI_VERSION.equals(String.valueOf(cls.getMethod("get", String.class, String.class).invoke(cls, "ro.miui.cts", "")))))));
        } catch (ClassNotFoundException e7) {
            e7.printStackTrace();
            return true;
        } catch (IllegalAccessException e8) {
            e8.printStackTrace();
            return true;
        } catch (NoSuchMethodException e9) {
            e9.printStackTrace();
            return true;
        } catch (InvocationTargetException e10) {
            e10.printStackTrace();
            return true;
        }
    }

    public static b2.i o(Context context, int i3) throws IOException {
        b2.i iVar = new b2.i(1);
        XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser(i3, "AndroidManifest.xml");
        do {
            if (xmlResourceParserOpenXmlResourceParser.getEventType() == 2) {
                String name = xmlResourceParserOpenXmlResourceParser.getName();
                if (TextUtils.equals("manifest", name)) {
                    iVar.f2608b = xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, "package");
                }
                if (TextUtils.equals("uses-sdk", name)) {
                    xmlResourceParserOpenXmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minSdkVersion", 0);
                }
                if (TextUtils.equals("uses-permission", name) || TextUtils.equals("uses-permission-sdk-23", name) || TextUtils.equals("uses-permission-sdk-m", name)) {
                    c cVar = new c();
                    cVar.f8509a = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                    cVar.f8510b = xmlResourceParserOpenXmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxSdkVersion", Integer.MAX_VALUE);
                    cVar.f8511c = xmlResourceParserOpenXmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "usesPermissionFlags", 0);
                    ((ArrayList) iVar.f2609c).add(cVar);
                }
                if (TextUtils.equals("application", name)) {
                    b bVar = new b();
                    xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                    bVar.f8508a = xmlResourceParserOpenXmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "requestLegacyExternalStorage", false);
                    iVar.f2610d = bVar;
                }
                if (TextUtils.equals("activity", name) || TextUtils.equals("activity-alias", name)) {
                    a aVar = new a();
                    xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                    aVar.f8507a = xmlResourceParserOpenXmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "supportsPictureInPicture", false);
                    ((ArrayList) iVar.f2611e).add(aVar);
                }
                if (TextUtils.equals("service", name)) {
                    d dVar = new d();
                    dVar.f8512a = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
                    dVar.f8513b = xmlResourceParserOpenXmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "permission");
                    ((ArrayList) iVar.f).add(dVar);
                }
            }
        } while (xmlResourceParserOpenXmlResourceParser.next() != 1);
        xmlResourceParserOpenXmlResourceParser.close();
        return iVar;
    }

    public Intent e(Context context, String str) {
        if (!u.f(str, "android.permission.BIND_VPN_SERVICE")) {
            return b(context);
        }
        Intent intentPrepare = VpnService.prepare(context);
        return !u.a(context, intentPrepare) ? b(context) : intentPrepare;
    }

    public boolean k(Context context, String str) {
        return !u.f(str, "android.permission.BIND_VPN_SERVICE") || VpnService.prepare(context) == null;
    }
}
