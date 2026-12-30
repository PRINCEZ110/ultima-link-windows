package androidx.appcompat.widget;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Color;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.view.Display;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.google.android.material.internal.NavigationMenuView;
import com.google.android.material.navigation.NavigationView;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class t implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f943a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f944b;

    public /* synthetic */ t(int i3, Object obj) {
        this.f943a = i3;
        this.f944b = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        m mVar;
        j.w wVar;
        Activity activity;
        Rect rect;
        int i3 = this.f943a;
        int i6 = 0;
        Object obj = this.f944b;
        switch (i3) {
            case 0:
                ActivityChooserView activityChooserView = (ActivityChooserView) obj;
                if (activityChooserView.b()) {
                    if (!activityChooserView.isShown()) {
                        activityChooserView.getListPopupWindow().dismiss();
                        break;
                    } else {
                        activityChooserView.getListPopupWindow().d();
                        n0.d dVar = activityChooserView.f556g;
                        if (dVar != null && (mVar = dVar.f9082a) != null && (wVar = mVar.f859e) != null) {
                            wVar.e(mVar.f857c);
                            break;
                        }
                    }
                }
                break;
            case 1:
                AppCompatSpinner appCompatSpinner = (AppCompatSpinner) obj;
                if (!appCompatSpinner.getInternalPopup().b()) {
                    appCompatSpinner.f.n(k0.b(appCompatSpinner), k0.a(appCompatSpinner));
                }
                ViewTreeObserver viewTreeObserver = appCompatSpinner.getViewTreeObserver();
                if (viewTreeObserver != null) {
                    j0.a(viewTreeObserver, this);
                }
                break;
            case 2:
                q0 q0Var = (q0) obj;
                AppCompatSpinner appCompatSpinner2 = q0Var.G;
                q0Var.getClass();
                WeakHashMap weakHashMap = n0.a1.f9068a;
                if (n0.l0.b(appCompatSpinner2) && appCompatSpinner2.getGlobalVisibleRect(q0Var.E)) {
                    q0Var.s();
                    q0Var.d();
                } else {
                    q0Var.dismiss();
                }
                break;
            case 3:
                NavigationView navigationView = (NavigationView) obj;
                int[] iArr = navigationView.f4635k;
                navigationView.getLocationOnScreen(iArr);
                boolean z4 = iArr[1] == 0;
                com.google.android.material.internal.t tVar = navigationView.f4633i;
                if (tVar.f4545w != z4) {
                    tVar.f4545w = z4;
                    int i7 = (tVar.f4526b.getChildCount() == 0 && tVar.f4545w) ? tVar.f4547y : 0;
                    NavigationMenuView navigationMenuView = tVar.f4525a;
                    navigationMenuView.setPadding(0, i7, 0, navigationMenuView.getPaddingBottom());
                }
                navigationView.setDrawTopInsetForeground(z4 && navigationView.f4637n);
                int i8 = iArr[0];
                navigationView.setDrawLeftInsetForeground(i8 == 0 || navigationView.getWidth() + i8 == 0);
                Context context = navigationView.getContext();
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        activity = null;
                    } else if (context instanceof Activity) {
                        activity = (Activity) context;
                    } else {
                        context = ((ContextWrapper) context).getBaseContext();
                    }
                }
                if (activity != null) {
                    int i9 = Build.VERSION.SDK_INT;
                    int i10 = com.google.android.material.internal.d0.f4500d;
                    WindowManager windowManager = (WindowManager) activity.getSystemService("window");
                    if (i9 >= 30) {
                        rect = com.google.android.material.internal.h0.a(windowManager);
                    } else {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        Point point = new Point();
                        defaultDisplay.getRealSize(point);
                        rect = new Rect();
                        rect.right = point.x;
                        rect.bottom = point.y;
                    }
                    navigationView.setDrawBottomInsetForeground((rect.height() - navigationView.getHeight() == iArr[1]) == true && (Color.alpha(activity.getWindow().getNavigationBarColor()) != 0) == true && navigationView.f4638o);
                    navigationView.setDrawRightInsetForeground(rect.width() == iArr[0] || rect.width() - navigationView.getWidth() == iArr[0]);
                }
                break;
            case 4:
                j.e eVar = (j.e) obj;
                ArrayList arrayList = eVar.f8730h;
                if (eVar.b() && arrayList.size() > 0 && !((j.d) arrayList.get(0)).f8721a.f798y) {
                    View view = eVar.f8736o;
                    if (view != null && view.isShown()) {
                        int size = arrayList.size();
                        while (i6 < size) {
                            Object obj2 = arrayList.get(i6);
                            i6++;
                            ((j.d) obj2).f8721a.d();
                        }
                    } else {
                        eVar.dismiss();
                    }
                    break;
                }
                break;
            default:
                j.c0 c0Var = (j.c0) obj;
                l2 l2Var = c0Var.f8709h;
                if (c0Var.b() && !l2Var.f798y) {
                    View view2 = c0Var.m;
                    if (view2 != null && view2.isShown()) {
                        l2Var.d();
                    } else {
                        c0Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
