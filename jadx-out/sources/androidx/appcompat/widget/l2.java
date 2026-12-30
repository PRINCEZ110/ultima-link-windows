package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes.dex */
public final class l2 extends g2 implements h2 {
    public static final Method D;
    public a2.b C;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                D = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView, androidx.appcompat.widget.u1] */
    @Override // androidx.appcompat.widget.g2
    public final u1 a(final Context context, final boolean z4) {
        ?? r3 = new u1(context, z4) { // from class: androidx.appcompat.widget.MenuPopupWindow$MenuDropDownListView
            public final int m;

            /* JADX INFO: renamed from: n, reason: collision with root package name */
            public final int f636n;

            /* JADX INFO: renamed from: o, reason: collision with root package name */
            public h2 f637o;

            /* JADX INFO: renamed from: p, reason: collision with root package name */
            public j.m f638p;

            {
                super(context, z4);
                if (1 == k2.a(context.getResources().getConfiguration())) {
                    this.m = 21;
                    this.f636n = 22;
                } else {
                    this.m = 22;
                    this.f636n = 21;
                }
            }

            @Override // androidx.appcompat.widget.u1, android.view.View
            public final boolean onHoverEvent(MotionEvent motionEvent) {
                j.h hVar;
                int headersCount;
                int iPointToPosition;
                int i3;
                if (this.f637o != null) {
                    ListAdapter adapter = getAdapter();
                    if (adapter instanceof HeaderViewListAdapter) {
                        HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                        headersCount = headerViewListAdapter.getHeadersCount();
                        hVar = (j.h) headerViewListAdapter.getWrappedAdapter();
                    } else {
                        hVar = (j.h) adapter;
                        headersCount = 0;
                    }
                    j.m mVarB = (motionEvent.getAction() == 10 || (iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY())) == -1 || (i3 = iPointToPosition - headersCount) < 0 || i3 >= hVar.getCount()) ? null : hVar.b(i3);
                    j.m mVar = this.f638p;
                    if (mVar != mVarB) {
                        j.k kVar = hVar.f8755a;
                        if (mVar != null) {
                            this.f637o.e(kVar, mVar);
                        }
                        this.f638p = mVarB;
                        if (mVarB != null) {
                            this.f637o.l(kVar, mVarB);
                        }
                    }
                }
                return super.onHoverEvent(motionEvent);
            }

            @Override // android.widget.ListView, android.widget.AbsListView, android.view.View, android.view.KeyEvent.Callback
            public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
                ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
                if (listMenuItemView != null && i3 == this.m) {
                    if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                        performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
                    }
                    return true;
                }
                if (listMenuItemView == null || i3 != this.f636n) {
                    return super.onKeyDown(i3, keyEvent);
                }
                setSelection(-1);
                ListAdapter adapter = getAdapter();
                (adapter instanceof HeaderViewListAdapter ? (j.h) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (j.h) adapter).f8755a.c(false);
                return true;
            }

            public void setHoverListener(h2 h2Var) {
                this.f637o = h2Var;
            }

            @Override // androidx.appcompat.widget.u1, android.widget.AbsListView
            public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
                super.setSelector(drawable);
            }
        };
        r3.setHoverListener(this);
        return r3;
    }

    @Override // androidx.appcompat.widget.h2
    public final void e(j.k kVar, MenuItem menuItem) {
        a2.b bVar = this.C;
        if (bVar != null) {
            bVar.e(kVar, menuItem);
        }
    }

    @Override // androidx.appcompat.widget.h2
    public final void l(j.k kVar, j.m mVar) {
        a2.b bVar = this.C;
        if (bVar != null) {
            bVar.l(kVar, mVar);
        }
    }
}
