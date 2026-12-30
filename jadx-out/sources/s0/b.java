package s0;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import com.jieli.bluetooth.constant.GattError;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import n0.j0;
import o0.h;
import o0.l;
import y4.f;
import z2.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class b extends n0.c {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Rect f10090n = new Rect(Integer.MAX_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final f f10091o = new f(21);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final e f10092p = new e(21);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AccessibilityManager f10096h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final View f10097i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public a f10098j;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f10093d = new Rect();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Rect f10094e = new Rect();
    public final Rect f = new Rect();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f10095g = new int[2];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f10099k = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f10100l = Integer.MIN_VALUE;
    public int m = Integer.MIN_VALUE;

    public b(View view) {
        this.f10097i = view;
        this.f10096h = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        view.setFocusable(true);
        WeakHashMap weakHashMap = a1.f9068a;
        if (i0.c(view) == 0) {
            i0.s(view, 1);
        }
    }

    @Override // n0.c
    public final a2.c b(View view) {
        if (this.f10098j == null) {
            this.f10098j = new a(this);
        }
        return this.f10098j;
    }

    @Override // n0.c
    public final void d(View view, h hVar) {
        this.f9077a.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
        t(hVar);
    }

    public final boolean j(int i3) {
        if (this.f10100l != i3) {
            return false;
        }
        this.f10100l = Integer.MIN_VALUE;
        v(i3, false);
        x(i3, 8);
        return true;
    }

    public final AccessibilityEvent k(int i3, int i6) {
        View view = this.f10097i;
        if (i3 == -1) {
            AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain(i6);
            view.onInitializeAccessibilityEvent(accessibilityEventObtain);
            return accessibilityEventObtain;
        }
        AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain(i6);
        h hVarR = r(i3);
        accessibilityEventObtain2.getText().add(hVarR.e());
        AccessibilityNodeInfo accessibilityNodeInfo = hVarR.f9378a;
        accessibilityEventObtain2.setContentDescription(accessibilityNodeInfo.getContentDescription());
        accessibilityEventObtain2.setScrollable(accessibilityNodeInfo.isScrollable());
        accessibilityEventObtain2.setPassword(accessibilityNodeInfo.isPassword());
        accessibilityEventObtain2.setEnabled(accessibilityNodeInfo.isEnabled());
        accessibilityEventObtain2.setChecked(accessibilityNodeInfo.isChecked());
        if (accessibilityEventObtain2.getText().isEmpty() && accessibilityEventObtain2.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateEventForVirtualViewId()");
        }
        accessibilityEventObtain2.setClassName(accessibilityNodeInfo.getClassName());
        l.a(accessibilityEventObtain2, view, i3);
        accessibilityEventObtain2.setPackageName(view.getContext().getPackageName());
        return accessibilityEventObtain2;
    }

    public final h l(int i3) {
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
        h hVar = new h(accessibilityNodeInfoObtain);
        accessibilityNodeInfoObtain.setEnabled(true);
        accessibilityNodeInfoObtain.setFocusable(true);
        hVar.h("android.view.View");
        Rect rect = f10090n;
        accessibilityNodeInfoObtain.setBoundsInParent(rect);
        accessibilityNodeInfoObtain.setBoundsInScreen(rect);
        View view = this.f10097i;
        accessibilityNodeInfoObtain.setParent(view);
        u(i3, hVar);
        if (hVar.e() == null && accessibilityNodeInfoObtain.getContentDescription() == null) {
            throw new RuntimeException("Callbacks must add text or a content description in populateNodeForVirtualViewId()");
        }
        Rect rect2 = this.f10094e;
        hVar.d(rect2);
        if (rect2.equals(rect)) {
            throw new RuntimeException("Callbacks must set parent bounds in populateNodeForVirtualViewId()");
        }
        int actions = accessibilityNodeInfoObtain.getActions();
        if ((actions & 64) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        if ((actions & 128) != 0) {
            throw new RuntimeException("Callbacks must not add ACTION_CLEAR_ACCESSIBILITY_FOCUS in populateNodeForVirtualViewId()");
        }
        accessibilityNodeInfoObtain.setPackageName(view.getContext().getPackageName());
        hVar.f9379b = i3;
        accessibilityNodeInfoObtain.setSource(view, i3);
        if (this.f10099k == i3) {
            accessibilityNodeInfoObtain.setAccessibilityFocused(true);
            hVar.a(128);
        } else {
            accessibilityNodeInfoObtain.setAccessibilityFocused(false);
            hVar.a(64);
        }
        boolean z4 = this.f10100l == i3;
        if (z4) {
            hVar.a(2);
        } else if (accessibilityNodeInfoObtain.isFocusable()) {
            hVar.a(1);
        }
        accessibilityNodeInfoObtain.setFocused(z4);
        int[] iArr = this.f10095g;
        view.getLocationOnScreen(iArr);
        Rect rect3 = this.f10093d;
        accessibilityNodeInfoObtain.getBoundsInScreen(rect3);
        if (rect3.equals(rect)) {
            hVar.d(rect3);
            rect3.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
        }
        Rect rect4 = this.f;
        if (view.getLocalVisibleRect(rect4)) {
            rect4.offset(iArr[0] - view.getScrollX(), iArr[1] - view.getScrollY());
            if (rect3.intersect(rect4)) {
                accessibilityNodeInfoObtain.setBoundsInScreen(rect3);
                if (!rect3.isEmpty() && view.getWindowVisibility() == 0) {
                    Object parent = view.getParent();
                    while (parent instanceof View) {
                        View view2 = (View) parent;
                        if (view2.getAlpha() > 0.0f && view2.getVisibility() == 0) {
                            parent = view2.getParent();
                        }
                    }
                    if (parent != null) {
                        hVar.f9378a.setVisibleToUser(true);
                    }
                }
            }
        }
        return hVar;
    }

    public final boolean m(MotionEvent motionEvent) {
        int i3;
        AccessibilityManager accessibilityManager = this.f10096h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled()) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 7 || action == 9) {
            int iN = n(motionEvent.getX(), motionEvent.getY());
            int i6 = this.m;
            if (i6 != iN) {
                this.m = iN;
                x(iN, 128);
                x(i6, GattError.GATT_CONN_CANCEL);
            }
            if (iN == Integer.MIN_VALUE) {
                return false;
            }
        } else {
            if (action != 10 || (i3 = this.m) == Integer.MIN_VALUE) {
                return false;
            }
            if (i3 != Integer.MIN_VALUE) {
                this.m = Integer.MIN_VALUE;
                x(Integer.MIN_VALUE, 128);
                x(i3, GattError.GATT_CONN_CANCEL);
                return true;
            }
        }
        return true;
    }

    public abstract int n(float f, float f3);

    public abstract void o(ArrayList arrayList);

    public final void p(int i3) {
        View view;
        ViewParent parent;
        if (i3 == Integer.MIN_VALUE || !this.f10096h.isEnabled() || (parent = (view = this.f10097i).getParent()) == null) {
            return;
        }
        AccessibilityEvent accessibilityEventK = k(i3, 2048);
        o0.b.b(accessibilityEventK, 0);
        parent.requestSendAccessibilityEvent(view, accessibilityEventK);
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0152 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x00bc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:41:0x00be A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:46:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:48:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:51:0x0104  */
    /* JADX WARN: Code duplicated, block: B:54:0x010d  */
    /* JADX WARN: Code duplicated, block: B:57:0x011a  */
    /* JADX WARN: Code duplicated, block: B:66:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x014d  */
    /* JADX WARN: Code duplicated, block: B:89:0x01a5  */
    public final boolean q(int i3, Rect rect) {
        int i6;
        int i7;
        Object obj;
        h hVar;
        int i8;
        int i9;
        int i10;
        Rect rect2;
        int i11;
        Rect rect3;
        int i12;
        h hVar2;
        int i13;
        int I;
        int iJ;
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        p.l lVar = new p.l();
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            lVar.c(((Integer) arrayList.get(i14)).intValue(), l(((Integer) arrayList.get(i14)).intValue()));
        }
        int i15 = this.f10100l;
        h hVar3 = i15 == Integer.MIN_VALUE ? null : (h) lVar.b(i15, null);
        f fVar = f10091o;
        e eVar = f10092p;
        View view = this.f10097i;
        if (i3 == 1 || i3 == 2) {
            i6 = -1;
            i7 = 0;
            WeakHashMap weakHashMap = a1.f9068a;
            boolean z4 = j0.d(view) == 1;
            eVar.getClass();
            int i16 = lVar.f9794c;
            ArrayList arrayList2 = new ArrayList(i16);
            for (int i17 = 0; i17 < i16; i17++) {
                arrayList2.add((h) lVar.f9793b[i17]);
            }
            Collections.sort(arrayList2, new c(z4, fVar));
            if (i3 == 1) {
                int size = arrayList2.size();
                if (hVar3 != null) {
                    size = arrayList2.indexOf(hVar3);
                }
                int i18 = size - 1;
                if (i18 >= 0) {
                    obj = arrayList2.get(i18);
                } else {
                    obj = null;
                }
            } else {
                if (i3 != 2) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD}.");
                }
                int size2 = arrayList2.size();
                int iLastIndexOf = (hVar3 == null ? -1 : arrayList2.lastIndexOf(hVar3)) + 1;
                if (iLastIndexOf < size2) {
                    obj = arrayList2.get(iLastIndexOf);
                } else {
                    obj = null;
                }
            }
            hVar = (h) obj;
        } else {
            if (i3 != 17 && i3 != 33 && i3 != 66 && i3 != 130) {
                throw new IllegalArgumentException("direction must be one of {FOCUS_FORWARD, FOCUS_BACKWARD, FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
            }
            Rect rect4 = new Rect();
            int i19 = this.f10100l;
            if (i19 != Integer.MIN_VALUE) {
                r(i19).d(rect4);
            } else {
                if (rect != null) {
                    rect4.set(rect);
                } else {
                    int width = view.getWidth();
                    int height = view.getHeight();
                    if (i3 == 17) {
                        i10 = -1;
                        rect4.set(width, 0, width, height);
                    } else if (i3 == 33) {
                        i10 = -1;
                        rect4.set(0, height, width, height);
                    } else if (i3 == 66) {
                        i10 = -1;
                        rect4.set(-1, 0, -1, height);
                    } else {
                        if (i3 != 130) {
                            throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                        }
                        i10 = -1;
                        rect4.set(0, -1, width, -1);
                    }
                }
                rect2 = new Rect(rect4);
                if (i3 != 17) {
                    i7 = 0;
                    rect2.offset(rect4.width() + 1, 0);
                } else if (i3 != 33) {
                    i7 = 0;
                    rect2.offset(0, rect4.height() + 1);
                } else if (i3 != 66) {
                    i7 = 0;
                    rect2.offset(-(rect4.width() + 1), 0);
                } else {
                    if (i3 == 130) {
                        throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                    }
                    i7 = 0;
                    rect2.offset(0, -(rect4.height() + 1));
                }
                eVar.getClass();
                i11 = lVar.f9794c;
                rect3 = new Rect();
                hVar = null;
                for (i12 = i7; i12 < i11; i12++) {
                    hVar2 = (h) lVar.f9793b[i12];
                    if (hVar2 == hVar3) {
                        fVar.getClass();
                        hVar2.d(rect3);
                        if (u3.f.E(i3, rect4, rect3)) {
                            if (u3.f.E(i3, rect4, rect2) || u3.f.e(i3, rect4, rect3, rect2)) {
                                rect2.set(rect3);
                                hVar = hVar2;
                            } else if (u3.f.e(i3, rect4, rect2, rect3)) {
                                int I2 = u3.f.I(i3, rect4, rect3);
                                int iJ2 = u3.f.J(i3, rect4, rect3);
                                i13 = (iJ2 * iJ2) + (I2 * 13 * I2);
                                I = u3.f.I(i3, rect4, rect2);
                                iJ = u3.f.J(i3, rect4, rect2);
                                if (i13 < (iJ * iJ) + (I * 13 * I)) {
                                    rect2.set(rect3);
                                    hVar = hVar2;
                                }
                            }
                        }
                    }
                }
                i6 = i10;
            }
            i10 = -1;
            rect2 = new Rect(rect4);
            if (i3 != 17) {
                i7 = 0;
                rect2.offset(rect4.width() + 1, 0);
            } else if (i3 != 33) {
                i7 = 0;
                rect2.offset(0, rect4.height() + 1);
            } else if (i3 != 66) {
                i7 = 0;
                rect2.offset(-(rect4.width() + 1), 0);
            } else {
                if (i3 == 130) {
                    throw new IllegalArgumentException("direction must be one of {FOCUS_UP, FOCUS_DOWN, FOCUS_LEFT, FOCUS_RIGHT}.");
                }
                i7 = 0;
                rect2.offset(0, -(rect4.height() + 1));
            }
            eVar.getClass();
            i11 = lVar.f9794c;
            rect3 = new Rect();
            hVar = null;
            while (i12 < i11) {
                hVar2 = (h) lVar.f9793b[i12];
                if (hVar2 == hVar3) {
                    fVar.getClass();
                    hVar2.d(rect3);
                    if (u3.f.E(i3, rect4, rect3)) {
                        if (u3.f.E(i3, rect4, rect2)) {
                            rect2.set(rect3);
                            hVar = hVar2;
                        } else if (u3.f.e(i3, rect4, rect2, rect3)) {
                            int I3 = u3.f.I(i3, rect4, rect3);
                            int iJ3 = u3.f.J(i3, rect4, rect3);
                            i13 = (iJ3 * iJ3) + (I3 * 13 * I3);
                            I = u3.f.I(i3, rect4, rect2);
                            iJ = u3.f.J(i3, rect4, rect2);
                            if (i13 < (iJ * iJ) + (I * 13 * I)) {
                                rect2.set(rect3);
                                hVar = hVar2;
                            }
                        }
                    }
                }
            }
            i6 = i10;
        }
        h hVar4 = hVar;
        if (hVar4 == null) {
            i9 = Integer.MIN_VALUE;
        } else {
            int i20 = i7;
            while (true) {
                if (i20 >= lVar.f9794c) {
                    i8 = i6;
                    break;
                }
                if (lVar.f9793b[i20] == hVar4) {
                    i8 = i20;
                    break;
                }
                i20++;
            }
            i9 = lVar.f9792a[i8];
        }
        return w(i9);
    }

    public final h r(int i3) {
        if (i3 != -1) {
            return l(i3);
        }
        View view = this.f10097i;
        AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(view);
        h hVar = new h(accessibilityNodeInfoObtain);
        WeakHashMap weakHashMap = a1.f9068a;
        view.onInitializeAccessibilityNodeInfo(accessibilityNodeInfoObtain);
        ArrayList arrayList = new ArrayList();
        o(arrayList);
        if (accessibilityNodeInfoObtain.getChildCount() > 0 && arrayList.size() > 0) {
            throw new RuntimeException("Views cannot have both real and virtual children");
        }
        int size = arrayList.size();
        for (int i6 = 0; i6 < size; i6++) {
            hVar.f9378a.addChild(view, ((Integer) arrayList.get(i6)).intValue());
        }
        return hVar;
    }

    public abstract boolean s(int i3, int i6, Bundle bundle);

    public abstract void u(int i3, h hVar);

    public final boolean w(int i3) {
        int i6;
        View view = this.f10097i;
        if ((!view.isFocused() && !view.requestFocus()) || (i6 = this.f10100l) == i3) {
            return false;
        }
        if (i6 != Integer.MIN_VALUE) {
            j(i6);
        }
        if (i3 == Integer.MIN_VALUE) {
            return false;
        }
        this.f10100l = i3;
        v(i3, true);
        x(i3, 8);
        return true;
    }

    public final void x(int i3, int i6) {
        View view;
        ViewParent parent;
        if (i3 == Integer.MIN_VALUE || !this.f10096h.isEnabled() || (parent = (view = this.f10097i).getParent()) == null) {
            return;
        }
        parent.requestSendAccessibilityEvent(view, k(i3, i6));
    }

    public void t(h hVar) {
    }

    public void v(int i3, boolean z4) {
    }
}
