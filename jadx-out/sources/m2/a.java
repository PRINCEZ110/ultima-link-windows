package m2;

import a3.n;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ProviderInfo;
import android.content.pm.ResolveInfo;
import android.content.pm.Signature;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import android.view.View;
import android.view.ViewAnimationUtils;
import android.view.ViewParent;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.emoji2.text.r;
import androidx.emoji2.text.s;
import c3.m;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.maps.MapsInitializer$Renderer;
import com.google.android.gms.maps.model.RuntimeRemoteException;
import com.umeng.analytics.pro.bc;
import com.umeng.analytics.pro.f;
import f0.h;
import f0.i;
import java.io.Closeable;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import okhttp3.t;
import okhttp3.u;
import okhttp3.w;
import s5.d;
import u3.g;
import y4.z;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static String f9043a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Boolean f9044b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static Boolean f9045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static Boolean f9046d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static Boolean f9047e;
    public static Context f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static g f9048g;

    public a() {
        new ConcurrentHashMap();
    }

    public static int A(int i3) {
        if (i3 == 1) {
            return 0;
        }
        if (i3 == 2) {
            return 1;
        }
        if (i3 == 4) {
            return 2;
        }
        if (i3 == 8) {
            return 3;
        }
        if (i3 == 16) {
            return 4;
        }
        if (i3 == 32) {
            return 5;
        }
        if (i3 == 64) {
            return 6;
        }
        if (i3 == 128) {
            return 7;
        }
        if (i3 == 256) {
            return 8;
        }
        throw new IllegalArgumentException(n.e(i3, "type needs to be >= FIRST and <= LAST, type="));
    }

    public static boolean B(Context context) {
        PackageManager packageManager = context.getPackageManager();
        if (f9044b == null) {
            f9044b = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return f9044b.booleanValue();
    }

    public static boolean C(Context context) {
        B(context);
        if (f9045c == null) {
            f9045c = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        if (!f9045c.booleanValue()) {
            return false;
        }
        int i3 = Build.VERSION.SDK_INT;
        return i3 < 26 || i3 >= 30;
    }

    public static com.bytedance.tools.codelocator.config.a D(Application application) {
        try {
            String string = application.getSharedPreferences("CodeLocatorConfigFetcher", 0).getString(m3.a.l(application) ? "key_fetch_config_debug" : "key_fetch_config_release", null);
            if (string == null || string.trim().isEmpty()) {
                return null;
            }
            return (com.bytedance.tools.codelocator.config.a) o2.c.f9395a.fromJson(string, com.bytedance.tools.codelocator.config.a.class);
        } catch (Throwable th) {
            n.w(th, new StringBuilder("loadConfig error, "), "CodeLocator");
            return null;
        }
    }

    public static void E(EditorInfo editorInfo, InputConnection inputConnection, TextView textView) {
        if (inputConnection == null || editorInfo.hintText != null) {
            return;
        }
        for (ViewParent parent = textView.getParent(); parent instanceof View; parent = parent.getParent()) {
        }
    }

    public static int N(int i3) {
        return (int) ((i3 / i2.c.f8637a.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static final void O(Object[] objArr, int i3, int i6) {
        d.e(objArr, "<this>");
        while (i3 < i6) {
            objArr[i3] = null;
            i3++;
        }
    }

    public static void P(Drawable drawable, int i3) {
        f0.b.g(drawable, i3);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static Drawable R(Drawable drawable) {
        if (!(drawable instanceof h)) {
            return drawable;
        }
        ((i) ((h) drawable)).getClass();
        return null;
    }

    public static g S(Context context) throws GooglePlayServicesNotAvailableException {
        m.d(context);
        Log.d(bc.aB, "preferredRenderer: ".concat("null"));
        g gVar = f9048g;
        if (gVar != null) {
            return gVar;
        }
        int i3 = z2.d.f11141c;
        int iA = z2.d.a(context, 13400000);
        if (iA != 0) {
            throw new GooglePlayServicesNotAvailableException(iA);
        }
        g gVarX = X(context, null);
        f9048g = gVarX;
        try {
            Parcel parcelB = gVarX.b(gVarX.f(), 9);
            int i6 = parcelB.readInt();
            parcelB.recycle();
            if (i6 == 2) {
                try {
                    g gVar2 = f9048g;
                    n3.d dVar = new n3.d(U(context, null));
                    Parcel parcelF = gVar2.f();
                    com.google.android.gms.internal.maps.g.b(parcelF, dVar);
                    gVar2.g(parcelF, 11);
                } catch (RemoteException e7) {
                    throw new RuntimeRemoteException(e7);
                } catch (UnsatisfiedLinkError unused) {
                    Log.w(bc.aB, "Caught UnsatisfiedLinkError attempting to load the LATEST renderer's native library. Attempting to use the LEGACY renderer instead.");
                    f = null;
                    f9048g = X(context, MapsInitializer$Renderer.f3770a);
                }
            }
            try {
                g gVar3 = f9048g;
                Context contextU = U(context, null);
                Objects.requireNonNull(contextU);
                n3.d dVar2 = new n3.d(contextU.getResources());
                Parcel parcelF2 = gVar3.f();
                com.google.android.gms.internal.maps.g.b(parcelF2, dVar2);
                parcelF2.writeInt(19000000);
                gVar3.g(parcelF2, 6);
                return f9048g;
            } catch (RemoteException e8) {
                throw new RuntimeRemoteException(e8);
            }
        } catch (RemoteException e9) {
            throw new RuntimeRemoteException(e9);
        }
    }

    public static void T(int i3, int i6) {
        String strU0;
        if (i3 < 0 || i3 >= i6) {
            if (i3 < 0) {
                strU0 = no.nordicsemi.android.support.v18.scanner.b.u0("%s (%s) must not be negative", "index", Integer.valueOf(i3));
            } else {
                if (i6 < 0) {
                    throw new IllegalArgumentException(n.e(i6, "negative size: "));
                }
                strU0 = no.nordicsemi.android.support.v18.scanner.b.u0("%s (%s) must be less than size (%s)", "index", Integer.valueOf(i3), Integer.valueOf(i6));
            }
            throw new IndexOutOfBoundsException(strU0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:12:0x001d  */
    public static Context U(Context context, MapsInitializer$Renderer mapsInitializer$Renderer) {
        Context contextCreatePackageContext;
        String str = "com.google.android.gms.maps_legacy_dynamite";
        Context context2 = f;
        if (context2 != null) {
            return context2;
        }
        try {
            Class.forName("com.google.android.gms.maps.internal.UseLegacyRendererAsDefault");
            if (mapsInitializer$Renderer == null) {
                str = "com.google.android.gms.maps_dynamite";
            } else {
                int iOrdinal = mapsInitializer$Renderer.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        str = "com.google.android.gms.maps_dynamite";
                    } else {
                        str = "com.google.android.gms.maps_core_dynamite";
                    }
                }
            }
        } catch (ClassNotFoundException unused) {
            if (mapsInitializer$Renderer != MapsInitializer$Renderer.f3770a) {
            }
        }
        try {
            contextCreatePackageContext = o3.d.a(context, o3.d.f9399b, str).f9409a;
        } catch (Exception e7) {
            try {
                if (str.equals("com.google.android.gms.maps_dynamite")) {
                    Log.e(bc.aB, "Failed to load maps module, use pre-Chimera", e7);
                    int i3 = z2.d.f11141c;
                    contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                } else {
                    try {
                        Log.d(bc.aB, "Attempting to load maps_dynamite again.");
                        contextCreatePackageContext = o3.d.a(context, o3.d.f9399b, "com.google.android.gms.maps_dynamite").f9409a;
                    } catch (Exception e8) {
                        Log.e(bc.aB, "Failed to load maps module, use pre-Chimera", e8);
                        int i6 = z2.d.f11141c;
                        contextCreatePackageContext = context.createPackageContext("com.google.android.gms", 3);
                    }
                }
            } catch (PackageManager.NameNotFoundException unused2) {
                contextCreatePackageContext = null;
            }
        }
        f = contextCreatePackageContext;
        return contextCreatePackageContext;
    }

    public static void V(int i3, int i6, int i7) {
        String strW;
        if (i3 < 0 || i6 < i3 || i6 > i7) {
            if (i3 < 0 || i3 > i7) {
                strW = W(i3, i7, "start index");
            } else {
                strW = (i6 < 0 || i6 > i7) ? W(i6, i7, "end index") : no.nordicsemi.android.support.v18.scanner.b.u0("end index (%s) must not be less than start index (%s)", Integer.valueOf(i6), Integer.valueOf(i3));
            }
            throw new IndexOutOfBoundsException(strW);
        }
    }

    public static String W(int i3, int i6, String str) {
        if (i3 < 0) {
            return no.nordicsemi.android.support.v18.scanner.b.u0("%s (%s) must not be negative", str, Integer.valueOf(i3));
        }
        if (i6 >= 0) {
            return no.nordicsemi.android.support.v18.scanner.b.u0("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i3), Integer.valueOf(i6));
        }
        throw new IllegalArgumentException(n.e(i6, "negative size: "));
    }

    public static g X(Context context, MapsInitializer$Renderer mapsInitializer$Renderer) {
        Log.i(bc.aB, "Making Creator dynamically");
        ClassLoader classLoader = U(context, mapsInitializer$Renderer).getClassLoader();
        try {
            m.d(classLoader);
            Class<?> clsLoadClass = classLoader.loadClass("com.google.android.gms.maps.internal.CreatorImpl");
            try {
                IBinder iBinder = (IBinder) clsLoadClass.newInstance();
                if (iBinder == null) {
                    return null;
                }
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.maps.internal.ICreator");
                return iInterfaceQueryLocalInterface instanceof g ? (g) iInterfaceQueryLocalInterface : new g(iBinder, "com.google.android.gms.maps.internal.ICreator", 1);
            } catch (IllegalAccessException e7) {
                throw new IllegalStateException("Unable to call the default constructor of ".concat(clsLoadClass.getName()), e7);
            } catch (InstantiationException e8) {
                throw new IllegalStateException("Unable to instantiate the dynamic class ".concat(clsLoadClass.getName()), e8);
            }
        } catch (ClassNotFoundException e9) {
            throw new IllegalStateException("Unable to find dynamic class com.google.android.gms.maps.internal.CreatorImpl", e9);
        }
    }

    public static float a(float f3) {
        return f3 <= 0.04045f ? f3 / 12.92f : (float) Math.pow((f3 + 0.055f) / 1.055f, 2.4000000953674316d);
    }

    public static float b(float f3) {
        return f3 <= 0.0031308f ? f3 * 12.92f : (float) ((Math.pow(f3, 0.4166666567325592d) * 1.0549999475479126d) - 0.054999999701976776d);
    }

    public static float c(float f3, float f7, float f8) {
        if (f3 < f7) {
            return f7;
        }
        return f3 > f8 ? f8 : f3;
    }

    public static int d(int i3, int i6, int i7) {
        if (i3 < i6) {
            return i6;
        }
        return i3 > i7 ? i7 : i3;
    }

    public static final void g(Closeable closeable, Throwable th) {
        if (closeable != null) {
            if (th == null) {
                closeable.close();
                return;
            }
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th != th2) {
                    Integer num = o5.a.f9416a;
                    if (num == null || num.intValue() >= 19) {
                        th.addSuppressed(th2);
                        return;
                    }
                    Method method = n5.a.f9271a;
                    if (method != null) {
                        method.invoke(th, th2);
                    }
                }
            }
        }
    }

    public static s h(Context context) {
        ProviderInfo providerInfo;
        b2.i iVar;
        ApplicationInfo applicationInfo;
        e cVar = Build.VERSION.SDK_INT >= 28 ? new androidx.emoji2.text.c(6) : new e(6);
        PackageManager packageManager = context.getPackageManager();
        no.nordicsemi.android.support.v18.scanner.b.h(packageManager, "Package manager required to locate emoji font provider");
        Iterator<ResolveInfo> it = packageManager.queryIntentContentProviders(new Intent("androidx.content.action.LOAD_EMOJI_FONT"), 0).iterator();
        while (true) {
            if (!it.hasNext()) {
                providerInfo = null;
                break;
            }
            providerInfo = it.next().providerInfo;
            if (providerInfo != null && (applicationInfo = providerInfo.applicationInfo) != null && (applicationInfo.flags & 1) == 1) {
                break;
            }
        }
        if (providerInfo == null) {
            iVar = null;
        } else {
            try {
                String str = providerInfo.authority;
                String str2 = providerInfo.packageName;
                Signature[] signatureArrG = cVar.g(packageManager, str2);
                ArrayList arrayList = new ArrayList();
                for (Signature signature : signatureArrG) {
                    arrayList.add(signature.toByteArray());
                }
                iVar = new b2.i(str, str2, "emojicompat-emoji-font", Collections.singletonList(arrayList));
            } catch (PackageManager.NameNotFoundException e7) {
                Log.wtf("emoji2.text.DefaultEmojiConfig", e7);
                iVar = null;
            }
        }
        if (iVar == null) {
            return null;
        }
        return new s(new r(context, iVar));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static AnimatorSet i(j4.e eVar, float f3, float f7, float f8) {
        ObjectAnimator objectAnimatorOfObject = ObjectAnimator.ofObject(eVar, j4.b.f8848a, j4.a.f8846b, new j4.d(f3, f7, f8));
        j4.d revealInfo = eVar.getRevealInfo();
        if (revealInfo == null) {
            throw new IllegalStateException("Caller must set a non-null RevealInfo before calling this.");
        }
        Animator animatorCreateCircularReveal = ViewAnimationUtils.createCircularReveal((View) eVar, (int) f3, (int) f7, revealInfo.f8852c, f8);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfObject, animatorCreateCircularReveal);
        return animatorSet;
    }

    public static final androidx.room.n n(Context context, Class cls, String str) {
        d.e(context, f.X);
        if (str.length() != 0) {
            Iterable cVar = new t5.c(0, str.length() - 1, 1);
            if (!(cVar instanceof Collection) || !((Collection) cVar).isEmpty()) {
                Iterator it = cVar.iterator();
                while (true) {
                    t5.b bVar = (t5.b) it;
                    if (!bVar.f10361c) {
                        break;
                    }
                    char cCharAt = str.charAt(bVar.nextInt());
                    if (!Character.isWhitespace(cCharAt) && !Character.isSpaceChar(cCharAt)) {
                        return new androidx.room.n(context, cls, str);
                    }
                }
            }
        }
        throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder");
    }

    public static boolean o(String str, String str2) {
        d.e(str, "current");
        if (str.equals(str2)) {
            return true;
        }
        if (str.length() != 0) {
            int i3 = 0;
            int i6 = 0;
            int i7 = 0;
            while (i3 < str.length()) {
                char cCharAt = str.charAt(i3);
                int i8 = i7 + 1;
                if (i7 != 0 || cCharAt == '(') {
                    if (cCharAt == '(') {
                        i6++;
                    } else if (cCharAt != ')' || (i6 = i6 - 1) != 0 || i7 == str.length() - 1) {
                    }
                    i3++;
                    i7 = i8;
                }
            }
            if (i6 == 0) {
                String strSubstring = str.substring(1, str.length() - 1);
                d.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
                int length = strSubstring.length() - 1;
                int i9 = 0;
                boolean z4 = false;
                while (i9 <= length) {
                    char cCharAt2 = strSubstring.charAt(!z4 ? i9 : length);
                    boolean z6 = Character.isWhitespace(cCharAt2) || Character.isSpaceChar(cCharAt2);
                    if (z4) {
                        if (!z6) {
                            break;
                        }
                        length--;
                    } else if (z6) {
                        i9++;
                    } else {
                        z4 = true;
                    }
                }
                return d.a(strSubstring.subSequence(i9, length + 1).toString(), str2);
            }
        }
        return false;
    }

    public static float p(float f3, float f7, float f8, float f9) {
        return (float) Math.hypot(f8 - f3, f9 - f7);
    }

    public static float q(float f3, float f7, float f8, float f9) {
        float fP = p(f3, f7, 0.0f, 0.0f);
        float fP2 = p(f3, f7, f8, 0.0f);
        float fP3 = p(f3, f7, f8, f9);
        float fP4 = p(f3, f7, 0.0f, f9);
        if (fP > fP2 && fP > fP3 && fP > fP4) {
            return fP;
        }
        if (fP2 <= fP3 || fP2 <= fP4) {
            return fP3 > fP4 ? fP3 : fP4;
        }
        return fP2;
    }

    public static int r(int i3, float f3, int i6) {
        if (i3 == i6) {
            return i3;
        }
        float f7 = ((i3 >> 24) & 255) / 255.0f;
        float f8 = ((i6 >> 24) & 255) / 255.0f;
        float fA = a(((i3 >> 16) & 255) / 255.0f);
        float fA2 = a(((i3 >> 8) & 255) / 255.0f);
        float fA3 = a((i3 & 255) / 255.0f);
        float fA4 = a(((i6 >> 16) & 255) / 255.0f);
        float fA5 = a(((i6 >> 8) & 255) / 255.0f);
        float fA6 = a((i6 & 255) / 255.0f);
        float fA7 = n.a(f8, f7, f3, f7);
        float fA8 = n.a(fA4, fA, f3, fA);
        float fA9 = n.a(fA5, fA2, f3, fA2);
        float fA10 = n.a(fA6, fA3, f3, fA3);
        float fB = b(fA8) * 255.0f;
        float fB2 = b(fA9) * 255.0f;
        return Math.round(b(fA10) * 255.0f) | (Math.round(fB) << 16) | (Math.round(fA7 * 255.0f) << 24) | (Math.round(fB2) << 8);
    }

    public static void s(Application application) {
        if (application == null) {
            return;
        }
        String packageName = application.getPackageName();
        if (f9043a == null) {
            f9043a = application.getSharedPreferences("CodeLocatorConfigFetcher", 0).getString("key_fetch_url", "http://c76297c446.goho.co//appConfig.php");
        }
        String str = f9043a;
        if (str == null || str.isEmpty() || !str.startsWith("http")) {
            return;
        }
        String str2 = str + "?pkg=" + packageName + "&isDebug=" + m3.a.l(application) + "&appVersionName=" + e.i(application) + "&appVersionCode=" + e.h(application) + "&sdkVersion=2.0.4";
        t tVar = new t();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        tVar.f9565s = w5.c.b(10L);
        tVar.f9566t = w5.c.b(60L);
        tVar.f9567u = w5.c.b(10L);
        u uVar = new u(tVar);
        b2.i iVar = new b2.i(4);
        iVar.j(str2);
        w.c(uVar, iVar.a()).a(new androidx.emoji2.text.n(application, false));
    }

    public static Intent v(AppCompatActivity appCompatActivity) {
        Intent intentA = a0.s.a(appCompatActivity);
        if (intentA != null) {
            return intentA;
        }
        try {
            String strX = x(appCompatActivity, appCompatActivity.getComponentName());
            if (strX == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(appCompatActivity, strX);
            try {
                return x(appCompatActivity, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                Log.e("NavUtils", "getParentActivityIntent: bad parentActivityName '" + strX + "' in manifest");
                return null;
            }
        } catch (PackageManager.NameNotFoundException e7) {
            throw new IllegalArgumentException(e7);
        }
    }

    public static Intent w(AppCompatActivity appCompatActivity, ComponentName componentName) {
        String strX = x(appCompatActivity, componentName);
        if (strX == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strX);
        return x(appCompatActivity, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String x(Context context, ComponentName componentName) {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, Build.VERSION.SDK_INT >= 29 ? 269222528 : 787072);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public abstract void H(int i3);

    public abstract void I(Typeface typeface, boolean z4);

    public abstract void K(int i3);

    public abstract void L(View view, int i3, int i6);

    public abstract void M(View view, float f3, float f7);

    public abstract boolean Q(View view, int i3);

    public abstract int e(View view, int i3);

    public abstract int f(View view, int i3);

    public abstract Typeface j(Context context, d0.f fVar, Resources resources, int i3);

    public abstract Typeface k(Context context, k0.g[] gVarArr, int i3);

    public Typeface l(Context context, InputStream inputStream) {
        File fileI = no.nordicsemi.android.support.v18.scanner.b.I(context);
        if (fileI == null) {
            return null;
        }
        try {
            if (no.nordicsemi.android.support.v18.scanner.b.m(fileI, inputStream)) {
                return Typeface.createFromFile(fileI.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileI.delete();
        }
    }

    public Typeface m(Context context, Resources resources, int i3, String str, int i6) {
        File fileI = no.nordicsemi.android.support.v18.scanner.b.I(context);
        if (fileI == null) {
            return null;
        }
        try {
            if (no.nordicsemi.android.support.v18.scanner.b.l(fileI, resources, i3)) {
                return Typeface.createFromFile(fileI.getPath());
            }
            return null;
        } catch (RuntimeException unused) {
            return null;
        } finally {
            fileI.delete();
        }
    }

    public k0.g t(int i3, k0.g[] gVarArr) {
        new e(14);
        int i6 = (i3 & 1) == 0 ? 400 : 700;
        boolean z4 = (i3 & 2) != 0;
        k0.g gVar = null;
        int i7 = Integer.MAX_VALUE;
        for (k0.g gVar2 : gVarArr) {
            int iAbs = (Math.abs(gVar2.f8876c - i6) * 2) + (gVar2.f8877d == z4 ? 0 : 1);
            if (gVar == null || i7 > iAbs) {
                gVar = gVar2;
                i7 = iAbs;
            }
        }
        return gVar;
    }

    public abstract void u(z zVar, float f3, float f7);

    public int y(View view) {
        return 0;
    }

    public int z() {
        return 0;
    }

    public void G() {
    }

    public void F(int i3, int i6) {
    }

    public void J(View view, int i3) {
    }
}
