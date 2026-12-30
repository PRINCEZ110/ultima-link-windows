package s0;

import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityManager;
import android.view.accessibility.AccessibilityNodeInfo;
import java.util.WeakHashMap;
import n0.a1;
import n0.i0;
import o0.h;

/* JADX INFO: loaded from: classes.dex */
public final class a extends a2.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f10089d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar) {
        super(21);
        this.f10089d = bVar;
    }

    @Override // a2.c
    public final h t(int i3) {
        return new h(AccessibilityNodeInfo.obtain(this.f10089d.r(i3).f9378a));
    }

    @Override // a2.c
    public final h v(int i3) {
        b bVar = this.f10089d;
        int i6 = i3 == 2 ? bVar.f10099k : bVar.f10100l;
        if (i6 == Integer.MIN_VALUE) {
            return null;
        }
        return t(i6);
    }

    @Override // a2.c
    public final boolean z(int i3, int i6, Bundle bundle) {
        int i7;
        b bVar = this.f10089d;
        View view = bVar.f10097i;
        if (i3 == -1) {
            WeakHashMap weakHashMap = a1.f9068a;
            return i0.j(view, i6, bundle);
        }
        if (i6 == 1) {
            return bVar.w(i3);
        }
        if (i6 == 2) {
            return bVar.j(i3);
        }
        if (i6 != 64) {
            if (i6 != 128) {
                return bVar.s(i3, i6, bundle);
            }
            if (bVar.f10099k != i3) {
                return false;
            }
            bVar.f10099k = Integer.MIN_VALUE;
            view.invalidate();
            bVar.x(i3, 65536);
            return true;
        }
        AccessibilityManager accessibilityManager = bVar.f10096h;
        if (!accessibilityManager.isEnabled() || !accessibilityManager.isTouchExplorationEnabled() || (i7 = bVar.f10099k) == i3) {
            return false;
        }
        if (i7 != Integer.MIN_VALUE) {
            bVar.f10099k = Integer.MIN_VALUE;
            view.invalidate();
            bVar.x(i7, 65536);
        }
        bVar.f10099k = i3;
        view.invalidate();
        bVar.x(i3, 32768);
        return true;
    }
}
