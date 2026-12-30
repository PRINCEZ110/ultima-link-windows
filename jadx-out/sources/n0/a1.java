package n0;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import androidx.appcompat.widget.AppCompatEditText;
import com.yscoco.kanha.R;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public abstract class a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static WeakHashMap f9068a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static Field f9069b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f9070c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int[] f9071d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d0 f9072e;
    public static final f0 f;

    static {
        new AtomicInteger(1);
        f9068a = null;
        f9070c = false;
        f9071d = new int[]{R.id.accessibility_custom_action_0, R.id.accessibility_custom_action_1, R.id.accessibility_custom_action_2, R.id.accessibility_custom_action_3, R.id.accessibility_custom_action_4, R.id.accessibility_custom_action_5, R.id.accessibility_custom_action_6, R.id.accessibility_custom_action_7, R.id.accessibility_custom_action_8, R.id.accessibility_custom_action_9, R.id.accessibility_custom_action_10, R.id.accessibility_custom_action_11, R.id.accessibility_custom_action_12, R.id.accessibility_custom_action_13, R.id.accessibility_custom_action_14, R.id.accessibility_custom_action_15, R.id.accessibility_custom_action_16, R.id.accessibility_custom_action_17, R.id.accessibility_custom_action_18, R.id.accessibility_custom_action_19, R.id.accessibility_custom_action_20, R.id.accessibility_custom_action_21, R.id.accessibility_custom_action_22, R.id.accessibility_custom_action_23, R.id.accessibility_custom_action_24, R.id.accessibility_custom_action_25, R.id.accessibility_custom_action_26, R.id.accessibility_custom_action_27, R.id.accessibility_custom_action_28, R.id.accessibility_custom_action_29, R.id.accessibility_custom_action_30, R.id.accessibility_custom_action_31};
        f9072e = new d0();
        f = new f0();
    }

    public static h1 a(View view) {
        if (f9068a == null) {
            f9068a = new WeakHashMap();
        }
        h1 h1Var = (h1) f9068a.get(view);
        if (h1Var != null) {
            return h1Var;
        }
        h1 h1Var2 = new h1(view);
        f9068a.put(view, h1Var2);
        return h1Var2;
    }

    public static g2 b(View view, g2 g2Var) {
        WindowInsets windowInsetsG = g2Var.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsA = m0.a(view, windowInsetsG);
            if (!windowInsetsA.equals(windowInsetsG)) {
                return g2.h(view, windowInsetsA);
            }
        }
        return g2Var;
    }

    public static boolean c(View view, KeyEvent keyEvent) {
        if (Build.VERSION.SDK_INT >= 28) {
            return false;
        }
        ArrayList arrayList = z0.f9155d;
        z0 z0Var = (z0) view.getTag(R.id.tag_unhandled_key_event_manager);
        if (z0Var == null) {
            z0Var = new z0();
            z0Var.f9156a = null;
            z0Var.f9157b = null;
            z0Var.f9158c = null;
            view.setTag(R.id.tag_unhandled_key_event_manager, z0Var);
        }
        if (keyEvent.getAction() == 0) {
            WeakHashMap weakHashMap = z0Var.f9156a;
            if (weakHashMap != null) {
                weakHashMap.clear();
            }
            ArrayList arrayList2 = z0.f9155d;
            if (!arrayList2.isEmpty()) {
                synchronized (arrayList2) {
                    try {
                        if (z0Var.f9156a == null) {
                            z0Var.f9156a = new WeakHashMap();
                        }
                        for (int size = arrayList2.size() - 1; size >= 0; size--) {
                            ArrayList arrayList3 = z0.f9155d;
                            View view2 = (View) ((WeakReference) arrayList3.get(size)).get();
                            if (view2 == null) {
                                arrayList3.remove(size);
                            } else {
                                z0Var.f9156a.put(view2, Boolean.TRUE);
                                for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                    z0Var.f9156a.put((View) parent, Boolean.TRUE);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }
        View viewA = z0Var.a(view);
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (viewA != null && !KeyEvent.isModifierKey(keyCode)) {
                if (z0Var.f9157b == null) {
                    z0Var.f9157b = new SparseArray();
                }
                z0Var.f9157b.put(keyCode, new WeakReference(viewA));
            }
        }
        return viewA != null;
    }

    public static View.AccessibilityDelegate d(View view) {
        if (Build.VERSION.SDK_INT >= 29) {
            return u0.a(view);
        }
        if (f9070c) {
            return null;
        }
        if (f9069b == null) {
            try {
                Field declaredField = View.class.getDeclaredField("mAccessibilityDelegate");
                f9069b = declaredField;
                declaredField.setAccessible(true);
            } catch (Throwable unused) {
                f9070c = true;
                return null;
            }
        }
        try {
            Object obj = f9069b.get(view);
            if (obj instanceof View.AccessibilityDelegate) {
                return (View.AccessibilityDelegate) obj;
            }
            return null;
        } catch (Throwable unused2) {
            f9070c = true;
            return null;
        }
    }

    public static CharSequence e(View view) {
        Object tag;
        if (Build.VERSION.SDK_INT >= 28) {
            tag = t0.b(view);
        } else {
            tag = view.getTag(R.id.tag_accessibility_pane_title);
            if (!CharSequence.class.isInstance(tag)) {
                tag = null;
            }
        }
        return (CharSequence) tag;
    }

    public static ArrayList f(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(R.id.tag_accessibility_actions);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(R.id.tag_accessibility_actions, arrayList2);
        return arrayList2;
    }

    public static String[] g(AppCompatEditText appCompatEditText) {
        return Build.VERSION.SDK_INT >= 31 ? w0.a(appCompatEditText) : (String[]) appCompatEditText.getTag(R.id.tag_on_receive_content_mime_types);
    }

    public static k2 h(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return v0.b(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return new k2(window, view);
                }
                return null;
            }
        }
        return null;
    }

    public static void i(View view, int i3) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z4 = e(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (l0.a(view) != 0 || z4) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z4 ? 32 : 2048);
                l0.g(accessibilityEventObtain, i3);
                if (z4) {
                    accessibilityEventObtain.getText().add(e(view));
                    if (i0.c(view) == 0) {
                        i0.s(view, 1);
                    }
                    for (ViewParent parent = view.getParent(); parent instanceof View; parent = parent.getParent()) {
                        if (i0.c((View) parent) == 4) {
                            i0.s(view, 2);
                            break;
                        }
                    }
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i3 != 32) {
                if (view.getParent() != null) {
                    try {
                        l0.e(view.getParent(), view, view, i3);
                        return;
                    } catch (AbstractMethodError e7) {
                        Log.e("ViewCompat", view.getParent().getClass().getSimpleName().concat(" does not fully implement ViewParent"), e7);
                        return;
                    }
                }
                return;
            }
            AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
            view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.setEventType(32);
            l0.g(accessibilityEventObtain2, i3);
            accessibilityEventObtain2.setSource(view);
            view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
            accessibilityEventObtain2.getText().add(e(view));
            accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
        }
    }

    public static g2 j(View view, g2 g2Var) {
        WindowInsets windowInsetsG = g2Var.g();
        if (windowInsetsG != null) {
            WindowInsets windowInsetsB = m0.b(view, windowInsetsG);
            if (!windowInsetsB.equals(windowInsetsG)) {
                return g2.h(view, windowInsetsB);
            }
        }
        return g2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static j k(View view, j jVar) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + jVar + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return w0.b(view, jVar);
        }
        z zVar = (z) view.getTag(R.id.tag_on_receive_content_listener);
        a0 a0Var = f9072e;
        if (zVar == null) {
            if (view instanceof a0) {
                a0Var = (a0) view;
            }
            return a0Var.a(jVar);
        }
        j jVarA = ((androidx.core.widget.v) zVar).a(view, jVar);
        if (jVarA == null) {
            return null;
        }
        if (view instanceof a0) {
            a0Var = (a0) view;
        }
        return a0Var.a(jVarA);
    }

    public static void l(View view, int i3) {
        m(view, i3);
        i(view, 0);
    }

    public static void m(View view, int i3) {
        ArrayList arrayListF = f(view);
        for (int i6 = 0; i6 < arrayListF.size(); i6++) {
            if (((o0.g) arrayListF.get(i6)).a() == i3) {
                arrayListF.remove(i6);
                return;
            }
        }
    }

    public static void n(View view, o0.g gVar, String str, o0.t tVar) {
        c cVar;
        if (tVar == null && str == null) {
            l(view, gVar.a());
            return;
        }
        o0.g gVar2 = new o0.g(null, gVar.f9374b, str, tVar, gVar.f9375c);
        View.AccessibilityDelegate accessibilityDelegateD = d(view);
        if (accessibilityDelegateD == null) {
            cVar = null;
        } else {
            cVar = accessibilityDelegateD instanceof a ? ((a) accessibilityDelegateD).f9067a : new c(accessibilityDelegateD);
        }
        if (cVar == null) {
            cVar = new c();
        }
        p(view, cVar);
        m(view, gVar2.a());
        f(view).add(gVar2);
        i(view, 0);
    }

    public static void o(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i3) {
        if (Build.VERSION.SDK_INT >= 29) {
            u0.c(view, context, iArr, attributeSet, typedArray, i3, 0);
        }
    }

    public static void p(View view, c cVar) {
        if (cVar == null && (d(view) instanceof a)) {
            cVar = new c();
        }
        view.setAccessibilityDelegate(cVar == null ? null : cVar.f9078b);
    }

    public static void q(View view, CharSequence charSequence) {
        new e0(R.id.tag_accessibility_pane_title, CharSequence.class, 8, 28, 1).d(view, charSequence);
        f0 f0Var = f;
        if (charSequence == null) {
            f0Var.f9090a.remove(view);
            view.removeOnAttachStateChangeListener(f0Var);
            i0.o(view.getViewTreeObserver(), f0Var);
        } else {
            f0Var.f9090a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(f0Var);
            if (l0.b(view)) {
                view.getViewTreeObserver().addOnGlobalLayoutListener(f0Var);
            }
        }
    }
}
