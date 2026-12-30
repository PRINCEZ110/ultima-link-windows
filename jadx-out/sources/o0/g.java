package o0;

import android.R;
import android.os.Build;
import android.view.accessibility.AccessibilityNodeInfo;
import com.bluetrum.fota.OtaConstants;
import com.jieli.bluetooth.bean.message.MessageInfo;
import com.jieli.bluetooth.constant.GattError;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f9364e = new g(1);
    public static final g f = new g(2);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final g f9365g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final g f9366h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final g f9367i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final g f9368j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final g f9369k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final g f9370l;
    public static final g m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final g f9371n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final g f9372o;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f9373a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9374b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Class f9375c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f9376d;

    static {
        new g(4);
        new g(8);
        f9365g = new g(16);
        new g(32);
        new g(64);
        new g(128);
        new g(m.class, GattError.GATT_CONN_CANCEL);
        new g(m.class, MessageInfo.LIMIT_TOTAL_LEN);
        new g(n.class, 1024);
        new g(n.class, 2048);
        f9366h = new g(OtaConstants.DEFAULT_BLOCK_SIZE);
        f9367i = new g(8192);
        new g(16384);
        new g(32768);
        new g(65536);
        new g(r.class, 131072);
        f9368j = new g(262144);
        f9369k = new g(524288);
        f9370l = new g(1048576);
        new g(s.class, 2097152);
        int i3 = Build.VERSION.SDK_INT;
        new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
        new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, p.class);
        m = new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
        new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
        f9371n = new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
        new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
        new g(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP : null, R.id.accessibilityActionPageUp, null, null, null);
        new g(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN : null, R.id.accessibilityActionPageDown, null, null, null);
        new g(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT : null, R.id.accessibilityActionPageLeft, null, null, null);
        new g(i3 >= 29 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT : null, R.id.accessibilityActionPageRight, null, null, null);
        new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
        f9372o = new g(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, q.class);
        new g(i3 >= 26 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW : null, R.id.accessibilityActionMoveWindow, null, null, o.class);
        new g(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP : null, R.id.accessibilityActionShowTooltip, null, null, null);
        new g(i3 >= 28 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP : null, R.id.accessibilityActionHideTooltip, null, null, null);
        new g(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
        new g(i3 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
        new g(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
        new g(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
        new g(i3 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
        new g(i3 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
    }

    public g(int i3) {
        this(null, i3, null, null, null);
    }

    public final int a() {
        return ((AccessibilityNodeInfo.AccessibilityAction) this.f9373a).getId();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof g)) {
            return false;
        }
        Object obj2 = ((g) obj).f9373a;
        Object obj3 = this.f9373a;
        if (obj3 == null) {
            return obj2 == null;
        }
        return obj3.equals(obj2);
    }

    public final int hashCode() {
        Object obj = this.f9373a;
        if (obj != null) {
            return obj.hashCode();
        }
        return 0;
    }

    public g(Class cls, int i3) {
        this(null, i3, null, null, cls);
    }

    public g(Object obj, int i3, CharSequence charSequence, t tVar, Class cls) {
        this.f9374b = i3;
        this.f9376d = tVar;
        if (obj == null) {
            this.f9373a = new AccessibilityNodeInfo.AccessibilityAction(i3, charSequence);
        } else {
            this.f9373a = obj;
        }
        this.f9375c = cls;
    }
}
