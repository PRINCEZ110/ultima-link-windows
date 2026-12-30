package androidx.core.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.ScrollView;
import androidx.drawerlayout.widget.DrawerLayout;

/* JADX INFO: loaded from: classes.dex */
public final class j extends n0.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1520d;

    public /* synthetic */ j(int i3) {
        this.f1520d = i3;
    }

    @Override // n0.c
    public void c(View view, AccessibilityEvent accessibilityEvent) {
        switch (this.f1520d) {
            case 0:
                super.c(view, accessibilityEvent);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                accessibilityEvent.setClassName(ScrollView.class.getName());
                accessibilityEvent.setScrollable(nestedScrollView.getScrollRange() > 0);
                accessibilityEvent.setScrollX(nestedScrollView.getScrollX());
                accessibilityEvent.setScrollY(nestedScrollView.getScrollY());
                o0.k.c(accessibilityEvent, nestedScrollView.getScrollX());
                o0.k.d(accessibilityEvent, nestedScrollView.getScrollRange());
                break;
            default:
                super.c(view, accessibilityEvent);
                break;
        }
    }

    @Override // n0.c
    public final void d(View view, o0.h hVar) {
        int scrollRange;
        switch (this.f1520d) {
            case 0:
                this.f9077a.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                hVar.h(ScrollView.class.getName());
                if (nestedScrollView.isEnabled() && (scrollRange = nestedScrollView.getScrollRange()) > 0) {
                    hVar.o(true);
                    if (nestedScrollView.getScrollY() > 0) {
                        hVar.b(o0.g.f9367i);
                        hVar.b(o0.g.m);
                    }
                    if (nestedScrollView.getScrollY() < scrollRange) {
                        hVar.b(o0.g.f9366h);
                        hVar.b(o0.g.f9371n);
                    }
                    break;
                }
                break;
            case 1:
                AccessibilityNodeInfo accessibilityNodeInfo = hVar.f9378a;
                this.f9077a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
                accessibilityNodeInfo.setCollectionInfo(null);
                break;
            case 2:
                this.f9077a.onInitializeAccessibilityNodeInfo(view, hVar.f9378a);
                hVar.o(false);
                break;
            case 3:
                AccessibilityNodeInfo accessibilityNodeInfo2 = hVar.f9378a;
                this.f9077a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo2);
                accessibilityNodeInfo2.setCollectionInfo(null);
                break;
            default:
                AccessibilityNodeInfo accessibilityNodeInfo3 = hVar.f9378a;
                this.f9077a.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo3);
                if (!DrawerLayout.h(view)) {
                    accessibilityNodeInfo3.setParent(null);
                }
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0075  */
    /* JADX WARN: Code duplicated, block: B:31:0x0092  */
    @Override // n0.c
    public boolean g(View view, int i3, Bundle bundle) {
        int iMin;
        switch (this.f1520d) {
            case 0:
                if (super.g(view, i3, bundle)) {
                    return true;
                }
                NestedScrollView nestedScrollView = (NestedScrollView) view;
                if (nestedScrollView.isEnabled()) {
                    int height = nestedScrollView.getHeight();
                    Rect rect = new Rect();
                    if (nestedScrollView.getMatrix().isIdentity() && nestedScrollView.getGlobalVisibleRect(rect)) {
                        height = rect.height();
                    }
                    if (i3 == 4096) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.t(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i3 == 8192 || i3 == 16908344) {
                        int iMax = Math.max(nestedScrollView.getScrollY() - ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), 0);
                        if (iMax != nestedScrollView.getScrollY()) {
                            nestedScrollView.t(0 - nestedScrollView.getScrollX(), iMax - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    } else if (i3 == 16908346) {
                        iMin = Math.min(nestedScrollView.getScrollY() + ((height - nestedScrollView.getPaddingBottom()) - nestedScrollView.getPaddingTop()), nestedScrollView.getScrollRange());
                        if (iMin != nestedScrollView.getScrollY()) {
                            nestedScrollView.t(0 - nestedScrollView.getScrollX(), iMin - nestedScrollView.getScrollY(), true);
                            return true;
                        }
                    }
                }
                return false;
            default:
                return super.g(view, i3, bundle);
        }
    }
}
