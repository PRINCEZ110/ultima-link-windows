package androidx.appcompat.app;

import android.R;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.e4;
import androidx.appcompat.widget.n2;
import androidx.fragment.app.FragmentActivity;
import com.jieli.bluetooth.constant.Command;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class AppCompatActivity extends FragmentActivity implements m, a0.z {
    private static final String DELEGATE_TAG = "androidx:appcompat";
    private q mDelegate;
    private Resources mResources;

    public AppCompatActivity() {
        getSavedStateRegistry().c(DELEGATE_TAG, new k(this));
        addOnContextAvailableListener(new l(this));
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        e();
        g0 g0Var = (g0) getDelegate();
        g0Var.y();
        ((ViewGroup) g0Var.A.findViewById(R.id.content)).addView(view, layoutParams);
        g0Var.m.a(g0Var.f325l.getCallback());
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0182  */
    /* JADX WARN: Code duplicated, block: B:104:0x0191  */
    /* JADX WARN: Code duplicated, block: B:107:0x019c  */
    /* JADX WARN: Code duplicated, block: B:110:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:113:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:116:0x01b4  */
    /* JADX WARN: Code duplicated, block: B:117:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:121:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:123:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:124:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:135:0x01fa A[Catch: all -> 0x01ee, TRY_LEAVE, TryCatch #6 {, blocks: (B:126:0x01dc, B:128:0x01e0, B:134:0x01f8, B:135:0x01fa, B:137:0x01fe, B:143:0x020e, B:142:0x0205, B:133:0x01f1), top: B:161:0x01dc, inners: #3 }] */
    /* JADX WARN: Code duplicated, block: B:155:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x01dc A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x01fe A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x009c  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d9  */
    /* JADX WARN: Code duplicated, block: B:57:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:59:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:62:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:65:0x0100  */
    /* JADX WARN: Code duplicated, block: B:68:0x010b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0113  */
    /* JADX WARN: Code duplicated, block: B:74:0x011b  */
    /* JADX WARN: Code duplicated, block: B:77:0x0123  */
    /* JADX WARN: Code duplicated, block: B:80:0x012b  */
    /* JADX WARN: Code duplicated, block: B:83:0x0133  */
    /* JADX WARN: Code duplicated, block: B:86:0x013f  */
    /* JADX WARN: Code duplicated, block: B:89:0x014e  */
    /* JADX WARN: Code duplicated, block: B:92:0x015d  */
    /* JADX WARN: Code duplicated, block: B:95:0x016c  */
    /* JADX WARN: Code duplicated, block: B:98:0x0175  */
    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        int i3;
        Configuration configuration;
        Configuration configuration2;
        Configuration configuration3;
        i.e eVar;
        Resources.Theme theme;
        Method method;
        float f;
        float f3;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        g0 g0Var = (g0) getDelegate();
        g0Var.O = true;
        int i42 = g0Var.S;
        if (i42 == -100) {
            i42 = q.f392b;
        }
        int iE = g0Var.E(context, i42);
        int i43 = 0;
        if (q.c(context) && q.c(context)) {
            if (!no.nordicsemi.android.support.v18.scanner.b.L()) {
                synchronized (q.f398i) {
                    try {
                        j0.i iVar = q.f393c;
                        if (iVar == null) {
                            if (q.f394d == null) {
                                q.f394d = j0.i.a(o3.e.B(context));
                            }
                            if (!q.f394d.f8839a.f8840a.isEmpty()) {
                                q.f393c = q.f394d;
                            }
                        } else if (!iVar.equals(q.f394d)) {
                            j0.i iVar2 = q.f393c;
                            q.f394d = iVar2;
                            o3.e.z(context, iVar2.f8839a.f8840a.toLanguageTags());
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } else if (!q.f) {
                q.f391a.execute(new n(context, i43));
            }
        }
        j0.i iVarR = g0.r(context);
        if (g0.f314l0 && (context instanceof ContextThemeWrapper)) {
            try {
                ((ContextThemeWrapper) context).applyOverrideConfiguration(g0.v(context, iE, iVarR, null, false));
            } catch (IllegalStateException unused) {
                if (context instanceof i.e) {
                    ((i.e) context).a(g0.v(context, iE, iVarR, null, false));
                } else if (g0.f313k0) {
                    i3 = Build.VERSION.SDK_INT;
                    Configuration configuration4 = new Configuration();
                    configuration4.uiMode = -1;
                    configuration4.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration4).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = null;
                    } else {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f3 = configuration2.fontScale;
                            if (f != f3) {
                                configuration3.fontScale = f3;
                            }
                            i6 = configuration.mcc;
                            i7 = configuration2.mcc;
                            if (i6 != i7) {
                                configuration3.mcc = i7;
                            }
                            i8 = configuration.mnc;
                            i9 = configuration2.mnc;
                            if (i8 != i9) {
                                configuration3.mnc = i9;
                            }
                            w.a(configuration, configuration2, configuration3);
                            i10 = configuration.touchscreen;
                            i11 = configuration2.touchscreen;
                            if (i10 != i11) {
                                configuration3.touchscreen = i11;
                            }
                            i12 = configuration.keyboard;
                            i13 = configuration2.keyboard;
                            if (i12 != i13) {
                                configuration3.keyboard = i13;
                            }
                            i14 = configuration.keyboardHidden;
                            i15 = configuration2.keyboardHidden;
                            if (i14 != i15) {
                                configuration3.keyboardHidden = i15;
                            }
                            i16 = configuration.navigation;
                            i17 = configuration2.navigation;
                            if (i16 != i17) {
                                configuration3.navigation = i17;
                            }
                            i18 = configuration.navigationHidden;
                            i19 = configuration2.navigationHidden;
                            if (i18 != i19) {
                                configuration3.navigationHidden = i19;
                            }
                            i20 = configuration.orientation;
                            i21 = configuration2.orientation;
                            if (i20 != i21) {
                                configuration3.orientation = i21;
                            }
                            i22 = configuration.screenLayout & 15;
                            i23 = configuration2.screenLayout & 15;
                            if (i22 != i23) {
                                configuration3.screenLayout |= i23;
                            }
                            i24 = configuration.screenLayout & Command.CMD_ADV_SETTINGS;
                            i25 = configuration2.screenLayout & Command.CMD_ADV_SETTINGS;
                            if (i24 != i25) {
                                configuration3.screenLayout |= i25;
                            }
                            i26 = configuration.screenLayout & 48;
                            i27 = configuration2.screenLayout & 48;
                            if (i26 != i27) {
                                configuration3.screenLayout |= i27;
                            }
                            i28 = configuration.screenLayout & 768;
                            i29 = configuration2.screenLayout & 768;
                            if (i28 != i29) {
                                configuration3.screenLayout |= i29;
                            }
                            if (i3 >= 26) {
                                m3.a.j(configuration, configuration2, configuration3);
                            }
                            i30 = configuration.uiMode & 15;
                            i31 = configuration2.uiMode & 15;
                            if (i30 != i31) {
                                configuration3.uiMode |= i31;
                            }
                            i32 = configuration.uiMode & 48;
                            i33 = configuration2.uiMode & 48;
                            if (i32 != i33) {
                                configuration3.uiMode |= i33;
                            }
                            i34 = configuration.screenWidthDp;
                            i35 = configuration2.screenWidthDp;
                            if (i34 != i35) {
                                configuration3.screenWidthDp = i35;
                            }
                            i36 = configuration.screenHeightDp;
                            i37 = configuration2.screenHeightDp;
                            if (i36 != i37) {
                                configuration3.screenHeightDp = i37;
                            }
                            i38 = configuration.smallestScreenWidthDp;
                            i39 = configuration2.smallestScreenWidthDp;
                            if (i38 != i39) {
                                configuration3.smallestScreenWidthDp = i39;
                            }
                            i40 = configuration.densityDpi;
                            i41 = configuration2.densityDpi;
                            if (i40 != i41) {
                                configuration3.densityDpi = i41;
                            }
                        }
                    }
                    Configuration configurationV = g0.v(context, iE, iVarR, configuration3, true);
                    eVar = new i.e(context, com.yscoco.kanha.R.style.Theme_AppCompat_Empty);
                    eVar.a(configurationV);
                    if (context.getTheme() != null) {
                        theme = eVar.getTheme();
                        if (i3 >= 29) {
                            d0.m.a(theme);
                        } else {
                            synchronized (d0.b.f8259e) {
                                if (d0.b.f8260g) {
                                    method = d0.b.f;
                                    if (method != null) {
                                        method.invoke(theme, null);
                                    }
                                } else {
                                    Method declaredMethod = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                    d0.b.f = declaredMethod;
                                    declaredMethod.setAccessible(true);
                                    d0.b.f8260g = true;
                                    method = d0.b.f;
                                    if (method != null) {
                                        method.invoke(theme, null);
                                    }
                                }
                            }
                        }
                    }
                    context = eVar;
                }
            }
        } else if (context instanceof i.e) {
            try {
                ((i.e) context).a(g0.v(context, iE, iVarR, null, false));
            } catch (IllegalStateException unused2) {
                if (g0.f313k0) {
                    i3 = Build.VERSION.SDK_INT;
                    Configuration configuration5 = new Configuration();
                    configuration5.uiMode = -1;
                    configuration5.fontScale = 0.0f;
                    configuration = context.createConfigurationContext(configuration5).getResources().getConfiguration();
                    configuration2 = context.getResources().getConfiguration();
                    configuration.uiMode = configuration2.uiMode;
                    if (configuration.equals(configuration2)) {
                        configuration3 = new Configuration();
                        configuration3.fontScale = 0.0f;
                        if (configuration.diff(configuration2) != 0) {
                            f = configuration.fontScale;
                            f3 = configuration2.fontScale;
                            if (f != f3) {
                                configuration3.fontScale = f3;
                            }
                            i6 = configuration.mcc;
                            i7 = configuration2.mcc;
                            if (i6 != i7) {
                                configuration3.mcc = i7;
                            }
                            i8 = configuration.mnc;
                            i9 = configuration2.mnc;
                            if (i8 != i9) {
                                configuration3.mnc = i9;
                            }
                            w.a(configuration, configuration2, configuration3);
                            i10 = configuration.touchscreen;
                            i11 = configuration2.touchscreen;
                            if (i10 != i11) {
                                configuration3.touchscreen = i11;
                            }
                            i12 = configuration.keyboard;
                            i13 = configuration2.keyboard;
                            if (i12 != i13) {
                                configuration3.keyboard = i13;
                            }
                            i14 = configuration.keyboardHidden;
                            i15 = configuration2.keyboardHidden;
                            if (i14 != i15) {
                                configuration3.keyboardHidden = i15;
                            }
                            i16 = configuration.navigation;
                            i17 = configuration2.navigation;
                            if (i16 != i17) {
                                configuration3.navigation = i17;
                            }
                            i18 = configuration.navigationHidden;
                            i19 = configuration2.navigationHidden;
                            if (i18 != i19) {
                                configuration3.navigationHidden = i19;
                            }
                            i20 = configuration.orientation;
                            i21 = configuration2.orientation;
                            if (i20 != i21) {
                                configuration3.orientation = i21;
                            }
                            i22 = configuration.screenLayout & 15;
                            i23 = configuration2.screenLayout & 15;
                            if (i22 != i23) {
                                configuration3.screenLayout |= i23;
                            }
                            i24 = configuration.screenLayout & Command.CMD_ADV_SETTINGS;
                            i25 = configuration2.screenLayout & Command.CMD_ADV_SETTINGS;
                            if (i24 != i25) {
                                configuration3.screenLayout |= i25;
                            }
                            i26 = configuration.screenLayout & 48;
                            i27 = configuration2.screenLayout & 48;
                            if (i26 != i27) {
                                configuration3.screenLayout |= i27;
                            }
                            i28 = configuration.screenLayout & 768;
                            i29 = configuration2.screenLayout & 768;
                            if (i28 != i29) {
                                configuration3.screenLayout |= i29;
                            }
                            if (i3 >= 26) {
                                m3.a.j(configuration, configuration2, configuration3);
                            }
                            i30 = configuration.uiMode & 15;
                            i31 = configuration2.uiMode & 15;
                            if (i30 != i31) {
                                configuration3.uiMode |= i31;
                            }
                            i32 = configuration.uiMode & 48;
                            i33 = configuration2.uiMode & 48;
                            if (i32 != i33) {
                                configuration3.uiMode |= i33;
                            }
                            i34 = configuration.screenWidthDp;
                            i35 = configuration2.screenWidthDp;
                            if (i34 != i35) {
                                configuration3.screenWidthDp = i35;
                            }
                            i36 = configuration.screenHeightDp;
                            i37 = configuration2.screenHeightDp;
                            if (i36 != i37) {
                                configuration3.screenHeightDp = i37;
                            }
                            i38 = configuration.smallestScreenWidthDp;
                            i39 = configuration2.smallestScreenWidthDp;
                            if (i38 != i39) {
                                configuration3.smallestScreenWidthDp = i39;
                            }
                            i40 = configuration.densityDpi;
                            i41 = configuration2.densityDpi;
                            if (i40 != i41) {
                                configuration3.densityDpi = i41;
                            }
                        }
                    } else {
                        configuration3 = null;
                    }
                    Configuration configurationV2 = g0.v(context, iE, iVarR, configuration3, true);
                    eVar = new i.e(context, com.yscoco.kanha.R.style.Theme_AppCompat_Empty);
                    eVar.a(configurationV2);
                    try {
                        if (context.getTheme() != null) {
                            theme = eVar.getTheme();
                            if (i3 >= 29) {
                                d0.m.a(theme);
                            } else {
                                synchronized (d0.b.f8259e) {
                                    if (d0.b.f8260g) {
                                        try {
                                            Method declaredMethod2 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                                            d0.b.f = declaredMethod2;
                                            declaredMethod2.setAccessible(true);
                                        } catch (NoSuchMethodException e7) {
                                            Log.i("ResourcesCompat", "Failed to retrieve rebase() method", e7);
                                        }
                                        d0.b.f8260g = true;
                                        method = d0.b.f;
                                        if (method != null) {
                                            try {
                                                method.invoke(theme, null);
                                            } catch (IllegalAccessException | InvocationTargetException e8) {
                                                Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", e8);
                                                d0.b.f = null;
                                            }
                                        }
                                    } else {
                                        method = d0.b.f;
                                        if (method != null) {
                                            method.invoke(theme, null);
                                        }
                                    }
                                }
                            }
                        }
                    } catch (NullPointerException unused3) {
                    }
                    context = eVar;
                }
            }
        } else if (g0.f313k0) {
            i3 = Build.VERSION.SDK_INT;
            Configuration configuration6 = new Configuration();
            configuration6.uiMode = -1;
            configuration6.fontScale = 0.0f;
            configuration = context.createConfigurationContext(configuration6).getResources().getConfiguration();
            configuration2 = context.getResources().getConfiguration();
            configuration.uiMode = configuration2.uiMode;
            if (configuration.equals(configuration2)) {
                configuration3 = new Configuration();
                configuration3.fontScale = 0.0f;
                if (configuration.diff(configuration2) != 0) {
                    f = configuration.fontScale;
                    f3 = configuration2.fontScale;
                    if (f != f3) {
                        configuration3.fontScale = f3;
                    }
                    i6 = configuration.mcc;
                    i7 = configuration2.mcc;
                    if (i6 != i7) {
                        configuration3.mcc = i7;
                    }
                    i8 = configuration.mnc;
                    i9 = configuration2.mnc;
                    if (i8 != i9) {
                        configuration3.mnc = i9;
                    }
                    w.a(configuration, configuration2, configuration3);
                    i10 = configuration.touchscreen;
                    i11 = configuration2.touchscreen;
                    if (i10 != i11) {
                        configuration3.touchscreen = i11;
                    }
                    i12 = configuration.keyboard;
                    i13 = configuration2.keyboard;
                    if (i12 != i13) {
                        configuration3.keyboard = i13;
                    }
                    i14 = configuration.keyboardHidden;
                    i15 = configuration2.keyboardHidden;
                    if (i14 != i15) {
                        configuration3.keyboardHidden = i15;
                    }
                    i16 = configuration.navigation;
                    i17 = configuration2.navigation;
                    if (i16 != i17) {
                        configuration3.navigation = i17;
                    }
                    i18 = configuration.navigationHidden;
                    i19 = configuration2.navigationHidden;
                    if (i18 != i19) {
                        configuration3.navigationHidden = i19;
                    }
                    i20 = configuration.orientation;
                    i21 = configuration2.orientation;
                    if (i20 != i21) {
                        configuration3.orientation = i21;
                    }
                    i22 = configuration.screenLayout & 15;
                    i23 = configuration2.screenLayout & 15;
                    if (i22 != i23) {
                        configuration3.screenLayout |= i23;
                    }
                    i24 = configuration.screenLayout & Command.CMD_ADV_SETTINGS;
                    i25 = configuration2.screenLayout & Command.CMD_ADV_SETTINGS;
                    if (i24 != i25) {
                        configuration3.screenLayout |= i25;
                    }
                    i26 = configuration.screenLayout & 48;
                    i27 = configuration2.screenLayout & 48;
                    if (i26 != i27) {
                        configuration3.screenLayout |= i27;
                    }
                    i28 = configuration.screenLayout & 768;
                    i29 = configuration2.screenLayout & 768;
                    if (i28 != i29) {
                        configuration3.screenLayout |= i29;
                    }
                    if (i3 >= 26) {
                        m3.a.j(configuration, configuration2, configuration3);
                    }
                    i30 = configuration.uiMode & 15;
                    i31 = configuration2.uiMode & 15;
                    if (i30 != i31) {
                        configuration3.uiMode |= i31;
                    }
                    i32 = configuration.uiMode & 48;
                    i33 = configuration2.uiMode & 48;
                    if (i32 != i33) {
                        configuration3.uiMode |= i33;
                    }
                    i34 = configuration.screenWidthDp;
                    i35 = configuration2.screenWidthDp;
                    if (i34 != i35) {
                        configuration3.screenWidthDp = i35;
                    }
                    i36 = configuration.screenHeightDp;
                    i37 = configuration2.screenHeightDp;
                    if (i36 != i37) {
                        configuration3.screenHeightDp = i37;
                    }
                    i38 = configuration.smallestScreenWidthDp;
                    i39 = configuration2.smallestScreenWidthDp;
                    if (i38 != i39) {
                        configuration3.smallestScreenWidthDp = i39;
                    }
                    i40 = configuration.densityDpi;
                    i41 = configuration2.densityDpi;
                    if (i40 != i41) {
                        configuration3.densityDpi = i41;
                    }
                }
            } else {
                configuration3 = null;
            }
            Configuration configurationV3 = g0.v(context, iE, iVarR, configuration3, true);
            eVar = new i.e(context, com.yscoco.kanha.R.style.Theme_AppCompat_Empty);
            eVar.a(configurationV3);
            if (context.getTheme() != null) {
                theme = eVar.getTheme();
                if (i3 >= 29) {
                    d0.m.a(theme);
                } else {
                    synchronized (d0.b.f8259e) {
                        if (d0.b.f8260g) {
                            Method declaredMethod3 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                            d0.b.f = declaredMethod3;
                            declaredMethod3.setAccessible(true);
                            d0.b.f8260g = true;
                            method = d0.b.f;
                            if (method != null) {
                                method.invoke(theme, null);
                            }
                        } else {
                            method = d0.b.f;
                            if (method != null) {
                                method.invoke(theme, null);
                            }
                        }
                    }
                }
            }
            context = eVar;
        }
        super.attachBaseContext(context);
    }

    @Override // android.app.Activity
    public void closeOptionsMenu() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.a()) {
                super.closeOptionsMenu();
            }
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        int keyCode = keyEvent.getKeyCode();
        a supportActionBar = getSupportActionBar();
        if (keyCode == 82 && supportActionBar != null && supportActionBar.j(keyEvent)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    public final void e() {
        View decorView = getWindow().getDecorView();
        s5.d.e(decorView, "<this>");
        decorView.setTag(com.yscoco.kanha.R.id.view_tree_lifecycle_owner, this);
        View decorView2 = getWindow().getDecorView();
        s5.d.e(decorView2, "<this>");
        decorView2.setTag(com.yscoco.kanha.R.id.view_tree_view_model_store_owner, this);
        View decorView3 = getWindow().getDecorView();
        s5.d.e(decorView3, "<this>");
        decorView3.setTag(com.yscoco.kanha.R.id.view_tree_saved_state_registry_owner, this);
        View decorView4 = getWindow().getDecorView();
        s5.d.e(decorView4, "<this>");
        decorView4.setTag(com.yscoco.kanha.R.id.view_tree_on_back_pressed_dispatcher_owner, this);
    }

    @Override // android.app.Activity
    public <T extends View> T findViewById(int i3) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        g0 g0Var = (g0) getDelegate();
        g0Var.y();
        return (T) g0Var.f325l.findViewById(i3);
    }

    public q getDelegate() {
        if (this.mDelegate == null) {
            m0 m0Var = q.f391a;
            this.mDelegate = new g0(this, null, this, this);
        }
        return this.mDelegate;
    }

    public b getDrawerToggleDelegate() {
        ((g0) getDelegate()).getClass();
        return new v();
    }

    @Override // android.app.Activity
    public MenuInflater getMenuInflater() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        g0 g0Var = (g0) getDelegate();
        if (g0Var.f328p == null) {
            g0Var.C();
            a aVar = g0Var.f327o;
            g0Var.f328p = new i.j(aVar != null ? aVar.e() : g0Var.f324k);
        }
        return g0Var.f328p;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        Resources resources = this.mResources;
        if (resources == null) {
            int i3 = e4.f769a;
        }
        return resources == null ? super.getResources() : resources;
    }

    public a getSupportActionBar() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        g0 g0Var = (g0) getDelegate();
        g0Var.C();
        return g0Var.f327o;
    }

    @Override // a0.z
    public Intent getSupportParentActivityIntent() {
        return m2.a.v(this);
    }

    @Override // android.app.Activity
    public void invalidateOptionsMenu() {
        getDelegate().b();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        super.onConfigurationChanged(configuration);
        g0 g0Var = (g0) getDelegate();
        if (g0Var.F && g0Var.f338z) {
            g0Var.C();
            a aVar = g0Var.f327o;
            if (aVar != null) {
                aVar.g();
            }
        }
        androidx.appcompat.widget.a0 a0VarA = androidx.appcompat.widget.a0.a();
        Context context = g0Var.f324k;
        synchronized (a0VarA) {
            n2 n2Var = a0VarA.f728a;
            synchronized (n2Var) {
                p.e eVar = (p.e) n2Var.f894b.get(context);
                if (eVar != null) {
                    eVar.a();
                }
            }
        }
        g0Var.R = new Configuration(g0Var.f324k.getResources().getConfiguration());
        g0Var.p(false, false);
        if (this.mResources != null) {
            this.mResources.updateConfiguration(super.getResources().getConfiguration(), super.getResources().getDisplayMetrics());
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onContentChanged() {
        onSupportContentChanged();
    }

    public void onCreateSupportNavigateUpTaskStack(a0.a0 a0Var) {
        ArrayList arrayList = a0Var.f3a;
        AppCompatActivity appCompatActivity = a0Var.f4b;
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            supportParentActivityIntent = m2.a.v(this);
        }
        if (supportParentActivityIntent != null) {
            ComponentName component = supportParentActivityIntent.getComponent();
            if (component == null) {
                component = supportParentActivityIntent.resolveActivity(appCompatActivity.getPackageManager());
            }
            int size = arrayList.size();
            try {
                for (Intent intentW = m2.a.w(appCompatActivity, component); intentW != null; intentW = m2.a.w(appCompatActivity, intentW.getComponent())) {
                    arrayList.add(size, intentW);
                }
                arrayList.add(supportParentActivityIntent);
            } catch (PackageManager.NameNotFoundException e7) {
                Log.e("TaskStackBuilder", "Bad ComponentName while traversing activity parent metadata");
                throw new IllegalArgumentException(e7);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getDelegate().e();
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i3, KeyEvent keyEvent) {
        Window window;
        if (Build.VERSION.SDK_INT >= 26 || keyEvent.isCtrlPressed() || KeyEvent.metaStateHasNoModifiers(keyEvent.getMetaState()) || keyEvent.getRepeatCount() != 0 || KeyEvent.isModifierKey(keyEvent.getKeyCode()) || (window = getWindow()) == null || window.getDecorView() == null || !window.getDecorView().dispatchKeyShortcutEvent(keyEvent)) {
            return super.onKeyDown(i3, keyEvent);
        }
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i3, MenuItem menuItem) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        if (super.onMenuItemSelected(i3, menuItem)) {
            return true;
        }
        a supportActionBar = getSupportActionBar();
        if (menuItem.getItemId() != 16908332 || supportActionBar == null || (supportActionBar.d() & 4) == 0) {
            return false;
        }
        return onSupportNavigateUp();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuOpened(int i3, Menu menu) {
        return super.onMenuOpened(i3, menu);
    }

    public void onNightModeChanged(int i3) {
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i3, Menu menu) {
        super.onPanelClosed(i3, menu);
    }

    @Override // android.app.Activity
    public void onPostCreate(Bundle bundle) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        super.onPostCreate(bundle);
        ((g0) getDelegate()).y();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onPostResume() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        super.onPostResume();
        g0 g0Var = (g0) getDelegate();
        g0Var.C();
        a aVar = g0Var.f327o;
        if (aVar != null) {
            aVar.m(true);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() throws IllegalAccessException {
        super.onStart();
        ((g0) getDelegate()).p(true, false);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStop() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        super.onStop();
        g0 g0Var = (g0) getDelegate();
        g0Var.C();
        a aVar = g0Var.f327o;
        if (aVar != null) {
            aVar.m(false);
        }
    }

    @Deprecated
    public void onSupportContentChanged() {
    }

    public boolean onSupportNavigateUp() {
        Intent supportParentActivityIntent = getSupportParentActivityIntent();
        if (supportParentActivityIntent == null) {
            return false;
        }
        if (!supportShouldUpRecreateTask(supportParentActivityIntent)) {
            supportNavigateUpTo(supportParentActivityIntent);
            return true;
        }
        a0.a0 a0Var = new a0.a0(this);
        onCreateSupportNavigateUpTaskStack(a0Var);
        onPrepareSupportNavigateUpTaskStack(a0Var);
        ArrayList arrayList = a0Var.f3a;
        if (arrayList.isEmpty()) {
            throw new IllegalStateException("No intents added to TaskStackBuilder; cannot startActivities");
        }
        Intent[] intentArr = (Intent[]) arrayList.toArray(new Intent[0]);
        intentArr[0] = new Intent(intentArr[0]).addFlags(268484608);
        c0.a.a(a0Var.f4b, intentArr, null);
        try {
            a0.b.a(this);
            return true;
        } catch (IllegalStateException unused) {
            finish();
            return true;
        }
    }

    @Override // android.app.Activity
    public void onTitleChanged(CharSequence charSequence, int i3) {
        super.onTitleChanged(charSequence, i3);
        getDelegate().n(charSequence);
    }

    @Override // androidx.appcompat.app.m
    public i.b onWindowStartingSupportActionMode(i.a aVar) {
        return null;
    }

    @Override // android.app.Activity
    public void openOptionsMenu() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        a supportActionBar = getSupportActionBar();
        if (getWindow().hasFeature(0)) {
            if (supportActionBar == null || !supportActionBar.k()) {
                super.openOptionsMenu();
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(int i3) {
        e();
        getDelegate().h(i3);
    }

    public void setSupportActionBar(Toolbar toolbar) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        g0 g0Var = (g0) getDelegate();
        if (g0Var.f323j instanceof Activity) {
            g0Var.C();
            a aVar = g0Var.f327o;
            if (aVar instanceof x0) {
                throw new IllegalStateException("This Activity already has an action bar supplied by the window decor. Do not request Window.FEATURE_SUPPORT_ACTION_BAR and set windowActionBar to false in your theme to use a Toolbar instead.");
            }
            g0Var.f328p = null;
            if (aVar != null) {
                aVar.h();
            }
            g0Var.f327o = null;
            if (toolbar != null) {
                Object obj = g0Var.f323j;
                r0 r0Var = new r0(toolbar, obj instanceof Activity ? ((Activity) obj).getTitle() : g0Var.f329q, g0Var.m);
                g0Var.f327o = r0Var;
                g0Var.m.f457b = r0Var.f405c;
                toolbar.setBackInvokedCallbackEnabled(true);
            } else {
                g0Var.m.f457b = null;
            }
            g0Var.b();
        }
    }

    @Deprecated
    public void setSupportProgress(int i3) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminate(boolean z4) {
    }

    @Deprecated
    public void setSupportProgressBarIndeterminateVisibility(boolean z4) {
    }

    @Deprecated
    public void setSupportProgressBarVisibility(boolean z4) {
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public void setTheme(int i3) {
        super.setTheme(i3);
        ((g0) getDelegate()).T = i3;
    }

    public i.b startSupportActionMode(i.a aVar) {
        return getDelegate().o(aVar);
    }

    @Override // androidx.core.app.ComponentActivity
    public void supportInvalidateOptionsMenu() {
        getDelegate().b();
    }

    public void supportNavigateUpTo(Intent intent) {
        a0.s.b(this, intent);
    }

    public boolean supportRequestWindowFeature(int i3) {
        return getDelegate().g(i3);
    }

    public boolean supportShouldUpRecreateTask(Intent intent) {
        return a0.s.c(this, intent);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view) {
        e();
        getDelegate().i(view);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        e();
        getDelegate().l(view, layoutParams);
    }

    public void onLocalesChanged(j0.i iVar) {
    }

    public void onPrepareSupportNavigateUpTaskStack(a0.a0 a0Var) {
    }

    @Override // androidx.appcompat.app.m
    public void onSupportActionModeFinished(i.b bVar) {
    }

    @Override // androidx.appcompat.app.m
    public void onSupportActionModeStarted(i.b bVar) {
    }
}
