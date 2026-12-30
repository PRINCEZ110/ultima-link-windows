package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.drawerlayout.widget.DrawerLayout;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t1 extends n0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2291d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f2292e;
    public final Object f;

    public t1(u1 u1Var) {
        this.f2291d = 0;
        this.f = new WeakHashMap();
        this.f2292e = u1Var;
    }

    @Override // n0.c
    public final boolean a(View view, AccessibilityEvent accessibilityEvent) {
        int i3 = this.f2291d;
        View.AccessibilityDelegate accessibilityDelegate = this.f9077a;
        Object obj = this.f;
        switch (i3) {
            case 0:
                n0.c cVar = (n0.c) ((WeakHashMap) obj).get(view);
                return cVar != null ? cVar.a(view, accessibilityEvent) : accessibilityDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
            default:
                DrawerLayout drawerLayout = (DrawerLayout) obj;
                if (accessibilityEvent.getEventType() != 32) {
                    return accessibilityDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
                }
                accessibilityEvent.getText();
                View viewE = drawerLayout.e();
                if (viewE != null) {
                    int iG = drawerLayout.g(viewE);
                    drawerLayout.getClass();
                    WeakHashMap weakHashMap = n0.a1.f9068a;
                    Gravity.getAbsoluteGravity(iG, n0.j0.d(drawerLayout));
                }
                return true;
        }
    }

    @Override // n0.c
    public a2.c b(View view) {
        switch (this.f2291d) {
            case 0:
                n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(view);
                return cVar != null ? cVar.b(view) : super.b(view);
            default:
                return super.b(view);
        }
    }

    @Override // n0.c
    public final void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f2291d) {
            case 0:
                n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(view);
                if (cVar == null) {
                    super.c(view, accessibilityEvent);
                } else {
                    cVar.c(view, accessibilityEvent);
                }
                break;
            default:
                super.c(view, accessibilityEvent);
                accessibilityEvent.setClassName("androidx.drawerlayout.widget.DrawerLayout");
                break;
        }
    }

    @Override // n0.c
    public final void d(View view, o0.h hVar) {
        int i3 = this.f2291d;
        Object obj = this.f2292e;
        View.AccessibilityDelegate accessibilityDelegate = this.f9077a;
        switch (i3) {
            case 0:
                AccessibilityNodeInfo accessibilityNodeInfo = hVar.f9378a;
                u1 u1Var = (u1) obj;
                RecyclerView recyclerView = u1Var.f2297d;
                RecyclerView recyclerView2 = u1Var.f2297d;
                if (recyclerView.L() || recyclerView2.getLayoutManager() == null) {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                } else {
                    recyclerView2.getLayoutManager().R(view, hVar);
                    n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(view);
                    if (cVar != null) {
                        cVar.d(view, hVar);
                    } else {
                        accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                    }
                }
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo2 = hVar.f9378a;
                if (DrawerLayout.E) {
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                } else {
                    AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain(accessibilityNodeInfo2);
                    accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfoObtain);
                    hVar.f9379b = -1;
                    accessibilityNodeInfo2.setSource(view);
                    WeakHashMap weakHashMap = n0.a1.f9068a;
                    Object objF = n0.i0.f(view);
                    if (objF instanceof View) {
                        accessibilityNodeInfo2.setParent((View) objF);
                    }
                    Rect rect = (Rect) obj;
                    accessibilityNodeInfoObtain.getBoundsInScreen(rect);
                    accessibilityNodeInfo2.setBoundsInScreen(rect);
                    accessibilityNodeInfo2.setVisibleToUser(accessibilityNodeInfoObtain.isVisibleToUser());
                    accessibilityNodeInfo2.setPackageName(accessibilityNodeInfoObtain.getPackageName());
                    hVar.h(accessibilityNodeInfoObtain.getClassName());
                    hVar.j(accessibilityNodeInfoObtain.getContentDescription());
                    accessibilityNodeInfo2.setEnabled(accessibilityNodeInfoObtain.isEnabled());
                    accessibilityNodeInfo2.setFocused(accessibilityNodeInfoObtain.isFocused());
                    accessibilityNodeInfo2.setAccessibilityFocused(accessibilityNodeInfoObtain.isAccessibilityFocused());
                    accessibilityNodeInfo2.setSelected(accessibilityNodeInfoObtain.isSelected());
                    hVar.a(accessibilityNodeInfoObtain.getActions());
                    accessibilityNodeInfoObtain.recycle();
                    ViewGroup viewGroup = (ViewGroup) view;
                    int childCount = viewGroup.getChildCount();
                    for (int i6 = 0; i6 < childCount; i6++) {
                        View childAt = viewGroup.getChildAt(i6);
                        if (DrawerLayout.h(childAt)) {
                            accessibilityNodeInfo2.addChild(childAt);
                        }
                    }
                }
                hVar.h("androidx.drawerlayout.widget.DrawerLayout");
                accessibilityNodeInfo2.setFocusable(false);
                accessibilityNodeInfo2.setFocused(false);
                accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) o0.g.f9364e.f9373a);
                accessibilityNodeInfo2.removeAction((AccessibilityNodeInfo.AccessibilityAction) o0.g.f.f9373a);
                break;
        }
    }

    @Override // n0.c
    public void e(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f2291d) {
            case 0:
                n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(view);
                if (cVar == null) {
                    super.e(view, accessibilityEvent);
                } else {
                    cVar.e(view, accessibilityEvent);
                }
                break;
            default:
                super.e(view, accessibilityEvent);
                break;
        }
    }

    @Override // n0.c
    public final boolean f(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f2291d) {
            case 0:
                n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(viewGroup);
                return cVar != null ? cVar.f(viewGroup, view, accessibilityEvent) : this.f9077a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
            default:
                if (DrawerLayout.E || DrawerLayout.h(view)) {
                    return this.f9077a.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
                }
                return false;
        }
    }

    @Override // n0.c
    public boolean g(View view, int i3, Bundle bundle) {
        switch (this.f2291d) {
            case 0:
                u1 u1Var = (u1) this.f2292e;
                RecyclerView recyclerView = u1Var.f2297d;
                RecyclerView recyclerView2 = u1Var.f2297d;
                if (recyclerView.L() || recyclerView2.getLayoutManager() == null) {
                    return super.g(view, i3, bundle);
                }
                n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(view);
                if (cVar == null ? super.g(view, i3, bundle) : cVar.g(view, i3, bundle)) {
                    return true;
                }
                j1 j1Var = recyclerView2.getLayoutManager().f2114b.f2002b;
                return false;
            default:
                return super.g(view, i3, bundle);
        }
    }

    @Override // n0.c
    public void h(View view, int i3) {
        switch (this.f2291d) {
            case 0:
                n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(view);
                if (cVar == null) {
                    super.h(view, i3);
                } else {
                    cVar.h(view, i3);
                }
                break;
            default:
                super.h(view, i3);
                break;
        }
    }

    @Override // n0.c
    public void i(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f2291d) {
            case 0:
                n0.c cVar = (n0.c) ((WeakHashMap) this.f).get(view);
                if (cVar == null) {
                    super.i(view, accessibilityEvent);
                } else {
                    cVar.i(view, accessibilityEvent);
                }
                break;
            default:
                super.i(view, accessibilityEvent);
                break;
        }
    }

    public t1(DrawerLayout drawerLayout) {
        this.f2291d = 1;
        this.f = drawerLayout;
        this.f2292e = new Rect();
    }
}
