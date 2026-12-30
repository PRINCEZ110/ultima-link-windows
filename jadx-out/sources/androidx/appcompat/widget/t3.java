package androidx.appcompat.widget;

import android.content.Context;
import android.os.Parcelable;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.umeng.commonsdk.statistics.UMErrorCode;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class t3 implements j.x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public j.k f948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j.m f949b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Toolbar f950c;

    public t3(Toolbar toolbar) {
        this.f950c = toolbar;
    }

    @Override // j.x
    public final boolean c(j.m mVar) {
        Toolbar toolbar = this.f950c;
        toolbar.c();
        ViewParent parent = toolbar.f699h.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.f699h);
            }
            toolbar.addView(toolbar.f699h);
        }
        View actionView = mVar.getActionView();
        toolbar.f700i = actionView;
        this.f949b = mVar;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.f700i);
            }
            u3 u3VarH = Toolbar.h();
            u3VarH.f968a = (toolbar.f704n & UMErrorCode.E_UM_BE_DEFLATE_FAILED) | 8388611;
            u3VarH.f969b = 2;
            toolbar.f700i.setLayoutParams(u3VarH);
            toolbar.addView(toolbar.f700i);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((u3) childAt.getLayoutParams()).f969b != 2 && childAt != toolbar.f693a) {
                toolbar.removeViewAt(childCount);
                toolbar.E.add(childAt);
            }
        }
        toolbar.requestLayout();
        mVar.C = true;
        mVar.f8797n.p(false);
        KeyEvent.Callback callback = toolbar.f700i;
        if (callback instanceof i.c) {
            ((i.c) callback).onActionViewExpanded();
        }
        toolbar.w();
        return true;
    }

    @Override // j.x
    public final void e(Parcelable parcelable) {
    }

    @Override // j.x
    public final void f(boolean z4) {
        if (this.f949b != null) {
            j.k kVar = this.f948a;
            if (kVar != null) {
                int size = kVar.f.size();
                for (int i3 = 0; i3 < size; i3++) {
                    if (this.f948a.getItem(i3) == this.f949b) {
                        return;
                    }
                }
            }
            k(this.f949b);
        }
    }

    @Override // j.x
    public final int getId() {
        return 0;
    }

    @Override // j.x
    public final void h(Context context, j.k kVar) {
        j.m mVar;
        j.k kVar2 = this.f948a;
        if (kVar2 != null && (mVar = this.f949b) != null) {
            kVar2.d(mVar);
        }
        this.f948a = kVar;
    }

    @Override // j.x
    public final boolean i() {
        return false;
    }

    @Override // j.x
    public final Parcelable j() {
        return null;
    }

    @Override // j.x
    public final boolean k(j.m mVar) {
        Toolbar toolbar = this.f950c;
        KeyEvent.Callback callback = toolbar.f700i;
        if (callback instanceof i.c) {
            ((i.c) callback).onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.f700i);
        toolbar.removeView(toolbar.f699h);
        toolbar.f700i = null;
        ArrayList arrayList = toolbar.E;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.f949b = null;
        toolbar.requestLayout();
        mVar.C = false;
        mVar.f8797n.p(false);
        toolbar.w();
        return true;
    }

    @Override // j.x
    public final boolean m(j.d0 d0Var) {
        return false;
    }

    @Override // j.x
    public final void a(j.k kVar, boolean z4) {
    }
}
