package j;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Build;
import android.os.Handler;
import android.os.Parcelable;
import android.util.Log;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.appcompat.widget.e0;
import androidx.appcompat.widget.i2;
import androidx.appcompat.widget.j2;
import androidx.appcompat.widget.l2;
import androidx.appcompat.widget.u1;
import com.yscoco.kanha.R;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.WeakHashMap;
import n0.a1;
import n0.j0;

/* JADX INFO: loaded from: classes.dex */
public final class e extends s implements View.OnKeyListener, PopupWindow.OnDismissListener {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f8725b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8726c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f8727d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f8728e;
    public final Handler f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f8735n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public View f8736o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f8737p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f8738q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f8739r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f8740s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f8741t;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f8743v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public w f8744w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public ViewTreeObserver f8745x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public PopupWindow.OnDismissListener f8746y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public boolean f8747z;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f8729g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ArrayList f8730h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final androidx.appcompat.widget.t f8731i = new androidx.appcompat.widget.t(4, this);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final com.google.android.material.search.b f8732j = new com.google.android.material.search.b(2, this);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final a2.b f8733k = new a2.b(22, this);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f8734l = 0;
    public int m = 0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f8742u = false;

    public e(Context context, View view, int i3, boolean z4) {
        this.f8725b = context;
        this.f8735n = view;
        this.f8727d = i3;
        this.f8728e = z4;
        WeakHashMap weakHashMap = a1.f9068a;
        this.f8737p = j0.d(view) != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.f8726c = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.f = new Handler();
    }

    @Override // j.x
    public final void a(k kVar, boolean z4) {
        ArrayList arrayList = this.f8730h;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                i3 = -1;
                break;
            } else if (kVar == ((d) arrayList.get(i3)).f8722b) {
                break;
            } else {
                i3++;
            }
        }
        if (i3 < 0) {
            return;
        }
        int i6 = i3 + 1;
        if (i6 < arrayList.size()) {
            ((d) arrayList.get(i6)).f8722b.c(false);
        }
        d dVar = (d) arrayList.remove(i3);
        k kVar2 = dVar.f8722b;
        l2 l2Var = dVar.f8721a;
        e0 e0Var = l2Var.f799z;
        kVar2.r(this);
        if (this.f8747z) {
            i2.b(e0Var, null);
            e0Var.setAnimationStyle(0);
        }
        l2Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.f8737p = ((d) arrayList.get(size2 - 1)).f8723c;
        } else {
            View view = this.f8735n;
            WeakHashMap weakHashMap = a1.f9068a;
            this.f8737p = j0.d(view) == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z4) {
                ((d) arrayList.get(0)).f8722b.c(false);
                return;
            }
            return;
        }
        dismiss();
        w wVar = this.f8744w;
        if (wVar != null) {
            wVar.a(kVar, true);
        }
        ViewTreeObserver viewTreeObserver = this.f8745x;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.f8745x.removeGlobalOnLayoutListener(this.f8731i);
            }
            this.f8745x = null;
        }
        this.f8736o.removeOnAttachStateChangeListener(this.f8732j);
        this.f8746y.onDismiss();
    }

    @Override // j.b0
    public final boolean b() {
        ArrayList arrayList = this.f8730h;
        return arrayList.size() > 0 && ((d) arrayList.get(0)).f8721a.f799z.isShowing();
    }

    @Override // j.b0
    public final void d() {
        if (b()) {
            return;
        }
        ArrayList arrayList = this.f8729g;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            w((k) obj);
        }
        arrayList.clear();
        View view = this.f8735n;
        this.f8736o = view;
        if (view != null) {
            boolean z4 = this.f8745x == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.f8745x = viewTreeObserver;
            if (z4) {
                viewTreeObserver.addOnGlobalLayoutListener(this.f8731i);
            }
            this.f8736o.addOnAttachStateChangeListener(this.f8732j);
        }
    }

    @Override // j.b0
    public final void dismiss() {
        ArrayList arrayList = this.f8730h;
        int size = arrayList.size();
        if (size > 0) {
            d[] dVarArr = (d[]) arrayList.toArray(new d[size]);
            for (int i3 = size - 1; i3 >= 0; i3--) {
                d dVar = dVarArr[i3];
                if (dVar.f8721a.f799z.isShowing()) {
                    dVar.f8721a.dismiss();
                }
            }
        }
    }

    @Override // j.x
    public final void f(boolean z4) {
        ArrayList arrayList = this.f8730h;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ListAdapter adapter = ((d) obj).f8721a.f778c.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((h) adapter).notifyDataSetChanged();
        }
    }

    @Override // j.b0
    public final u1 g() {
        ArrayList arrayList = this.f8730h;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((d) arrayList.get(arrayList.size() - 1)).f8721a.f778c;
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
    public final void l(w wVar) {
        this.f8744w = wVar;
    }

    @Override // j.x
    public final boolean m(d0 d0Var) {
        ArrayList arrayList = this.f8730h;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            d dVar = (d) obj;
            if (d0Var == dVar.f8722b) {
                dVar.f8721a.f778c.requestFocus();
                return true;
            }
        }
        if (!d0Var.hasVisibleItems()) {
            return false;
        }
        n(d0Var);
        w wVar = this.f8744w;
        if (wVar != null) {
            wVar.e(d0Var);
        }
        return true;
    }

    @Override // j.s
    public final void n(k kVar) {
        kVar.b(this, this.f8725b);
        if (b()) {
            w(kVar);
        } else {
            this.f8729g.add(kVar);
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        d dVar;
        ArrayList arrayList = this.f8730h;
        int size = arrayList.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                dVar = null;
                break;
            }
            dVar = (d) arrayList.get(i3);
            if (!dVar.f8721a.f799z.isShowing()) {
                break;
            } else {
                i3++;
            }
        }
        if (dVar != null) {
            dVar.f8722b.c(false);
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i3, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i3 != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // j.s
    public final void p(View view) {
        if (this.f8735n != view) {
            this.f8735n = view;
            int i3 = this.f8734l;
            WeakHashMap weakHashMap = a1.f9068a;
            this.m = Gravity.getAbsoluteGravity(i3, j0.d(view));
        }
    }

    @Override // j.s
    public final void q(boolean z4) {
        this.f8742u = z4;
    }

    @Override // j.s
    public final void r(int i3) {
        if (this.f8734l != i3) {
            this.f8734l = i3;
            View view = this.f8735n;
            WeakHashMap weakHashMap = a1.f9068a;
            this.m = Gravity.getAbsoluteGravity(i3, j0.d(view));
        }
    }

    @Override // j.s
    public final void s(int i3) {
        this.f8738q = true;
        this.f8740s = i3;
    }

    @Override // j.s
    public final void t(PopupWindow.OnDismissListener onDismissListener) {
        this.f8746y = onDismissListener;
    }

    @Override // j.s
    public final void u(boolean z4) {
        this.f8743v = z4;
    }

    @Override // j.s
    public final void v(int i3) {
        this.f8739r = true;
        this.f8741t = i3;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:101:0x01f0  */
    /* JADX WARN: Code duplicated, block: B:111:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:0x010a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0112  */
    /* JADX WARN: Code duplicated, block: B:62:0x0128  */
    /* JADX WARN: Code duplicated, block: B:65:0x0157  */
    /* JADX WARN: Code duplicated, block: B:67:0x0163  */
    /* JADX WARN: Code duplicated, block: B:69:0x0166  */
    /* JADX WARN: Code duplicated, block: B:70:0x0168  */
    /* JADX WARN: Code duplicated, block: B:74:0x0170  */
    /* JADX WARN: Code duplicated, block: B:75:0x0172  */
    /* JADX WARN: Code duplicated, block: B:78:0x017c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:81:0x0194  */
    /* JADX WARN: Code duplicated, block: B:85:0x01b9 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:87:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:88:0x01c1 A[PHI: r5
  0x01c1: PHI (r5v17 int) = (r5v9 int), (r5v18 int) binds: [B:89:0x01c3, B:87:0x01bd] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:89:0x01c3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:92:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:94:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:97:0x01e1  */
    public final void w(k kVar) {
        boolean z4;
        int i3;
        d dVar;
        View childAt;
        Rect rect;
        Rect rect2;
        int i6;
        e0 e0Var;
        u1 u1Var;
        int[] iArr;
        Rect rect3;
        int i7;
        boolean z6;
        int[] iArr2;
        int[] iArr3;
        int i8;
        int i9;
        int width;
        Method method;
        MenuItem item;
        h hVar;
        int headersCount;
        int firstVisiblePosition;
        Context context = this.f8725b;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        h hVar2 = new h(kVar, layoutInflaterFrom, this.f8728e, R.layout.abc_cascading_menu_item_layout);
        if (!b() && this.f8742u) {
            hVar2.f8757c = true;
        } else if (b()) {
            int size = kVar.f.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    z4 = false;
                    break;
                }
                MenuItem item2 = kVar.getItem(i10);
                if (item2.isVisible() && item2.getIcon() != null) {
                    z4 = true;
                    break;
                }
                i10++;
            }
            hVar2.f8757c = z4;
        }
        int iO = s.o(hVar2, context, this.f8726c);
        l2 l2Var = new l2(context, null, this.f8727d, 0);
        l2Var.C = this.f8733k;
        l2Var.f789p = this;
        l2Var.f799z.setOnDismissListener(this);
        l2Var.f788o = this.f8735n;
        l2Var.f786l = this.m;
        l2Var.f798y = true;
        l2Var.f799z.setFocusable(true);
        l2Var.f799z.setInputMethodMode(2);
        l2Var.q(hVar2);
        l2Var.r(iO);
        l2Var.f786l = this.m;
        ArrayList arrayList = this.f8730h;
        if (arrayList.size() > 0) {
            dVar = (d) arrayList.get(arrayList.size() - 1);
            k kVar2 = dVar.f8722b;
            int size2 = kVar2.f.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size2) {
                    item = null;
                    break;
                }
                item = kVar2.getItem(i11);
                if (item.hasSubMenu() && kVar == item.getSubMenu()) {
                    break;
                } else {
                    i11++;
                }
            }
            if (item == null) {
                i3 = 1;
                childAt = null;
            } else {
                u1 u1Var2 = dVar.f8721a.f778c;
                ListAdapter adapter = u1Var2.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    headersCount = headerViewListAdapter.getHeadersCount();
                    hVar = (h) headerViewListAdapter.getWrappedAdapter();
                } else {
                    hVar = (h) adapter;
                    headersCount = 0;
                }
                int count = hVar.getCount();
                i3 = 1;
                int i12 = 0;
                while (true) {
                    if (i12 >= count) {
                        i12 = -1;
                        break;
                    } else if (item == hVar.getItem(i12)) {
                        break;
                    } else {
                        i12++;
                    }
                }
                if (i12 != -1 && (firstVisiblePosition = (i12 + headersCount) - u1Var2.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < u1Var2.getChildCount()) {
                    childAt = u1Var2.getChildAt(firstVisiblePosition);
                }
            }
            if (childAt != null) {
                i6 = Build.VERSION.SDK_INT;
                e0Var = l2Var.f799z;
                if (i6 <= 28) {
                    method = l2.D;
                    if (method != null) {
                        try {
                            method.invoke(e0Var, Boolean.FALSE);
                        } catch (Exception unused) {
                            Log.i("MenuPopupWindow", "Could not invoke setTouchModal() on PopupWindow. Oh well.");
                        }
                    }
                } else {
                    j2.a(e0Var, false);
                }
                i2.a(l2Var.f799z, null);
                u1Var = ((d) arrayList.get(arrayList.size() - 1)).f8721a.f778c;
                iArr = new int[2];
                u1Var.getLocationOnScreen(iArr);
                rect3 = new Rect();
                this.f8736o.getWindowVisibleDisplayFrame(rect3);
                if (this.f8737p == i3) {
                    if (u1Var.getWidth() + iArr[0] + iO > rect3.right) {
                        i7 = 0;
                    } else {
                        i7 = 1;
                    }
                } else if (iArr[0] - iO < 0) {
                    i7 = 1;
                } else {
                    i7 = 0;
                }
                if (i7 == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                this.f8737p = i7;
                if (Build.VERSION.SDK_INT >= 26) {
                    l2Var.f788o = childAt;
                    i9 = 0;
                    i8 = 0;
                } else {
                    iArr2 = new int[2];
                    this.f8735n.getLocationOnScreen(iArr2);
                    iArr3 = new int[2];
                    childAt.getLocationOnScreen(iArr3);
                    if ((this.m & 7) == 5) {
                        iArr2[0] = this.f8735n.getWidth() + iArr2[0];
                        iArr3[0] = childAt.getWidth() + iArr3[0];
                    }
                    i8 = iArr3[0] - iArr2[0];
                    i9 = iArr3[1] - iArr2[1];
                }
                if ((this.m & 5) == 5) {
                    if (z6) {
                        width = i8 + iO;
                    } else {
                        iO = childAt.getWidth();
                        width = i8 - iO;
                    }
                } else if (z6) {
                    width = i8 + childAt.getWidth();
                } else {
                    width = i8 - iO;
                }
                l2Var.f = width;
                l2Var.f785k = true;
                l2Var.f784j = true;
                l2Var.j(i9);
            } else {
                if (this.f8738q) {
                    l2Var.f = this.f8740s;
                }
                if (this.f8739r) {
                    l2Var.j(this.f8741t);
                }
                rect = this.f8819a;
                if (rect != null) {
                    rect2 = new Rect(rect);
                } else {
                    rect2 = null;
                }
                l2Var.f797x = rect2;
            }
            arrayList.add(new d(l2Var, kVar, this.f8737p));
            l2Var.d();
            u1 u1Var3 = l2Var.f778c;
            u1Var3.setOnKeyListener(this);
            if (dVar == null || !this.f8743v || kVar.m == null) {
                return;
            }
            FrameLayout frameLayout = (FrameLayout) layoutInflaterFrom.inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) u1Var3, false);
            TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
            frameLayout.setEnabled(false);
            textView.setText(kVar.m);
            u1Var3.addHeaderView(frameLayout, null, false);
            l2Var.d();
            return;
        }
        i3 = 1;
        dVar = null;
        childAt = null;
        if (childAt != null) {
            i6 = Build.VERSION.SDK_INT;
            e0Var = l2Var.f799z;
            if (i6 <= 28) {
                method = l2.D;
                if (method != null) {
                    method.invoke(e0Var, Boolean.FALSE);
                }
            } else {
                j2.a(e0Var, false);
            }
            i2.a(l2Var.f799z, null);
            u1Var = ((d) arrayList.get(arrayList.size() - 1)).f8721a.f778c;
            iArr = new int[2];
            u1Var.getLocationOnScreen(iArr);
            rect3 = new Rect();
            this.f8736o.getWindowVisibleDisplayFrame(rect3);
            if (this.f8737p == i3) {
                if (u1Var.getWidth() + iArr[0] + iO > rect3.right) {
                    i7 = 0;
                } else {
                    i7 = 1;
                }
            } else if (iArr[0] - iO < 0) {
                i7 = 1;
            } else {
                i7 = 0;
            }
            if (i7 == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.f8737p = i7;
            if (Build.VERSION.SDK_INT >= 26) {
                l2Var.f788o = childAt;
                i9 = 0;
                i8 = 0;
            } else {
                iArr2 = new int[2];
                this.f8735n.getLocationOnScreen(iArr2);
                iArr3 = new int[2];
                childAt.getLocationOnScreen(iArr3);
                if ((this.m & 7) == 5) {
                    iArr2[0] = this.f8735n.getWidth() + iArr2[0];
                    iArr3[0] = childAt.getWidth() + iArr3[0];
                }
                i8 = iArr3[0] - iArr2[0];
                i9 = iArr3[1] - iArr2[1];
            }
            if ((this.m & 5) == 5) {
                if (z6) {
                    width = i8 + iO;
                } else {
                    iO = childAt.getWidth();
                    width = i8 - iO;
                }
            } else if (z6) {
                width = i8 + childAt.getWidth();
            } else {
                width = i8 - iO;
            }
            l2Var.f = width;
            l2Var.f785k = true;
            l2Var.f784j = true;
            l2Var.j(i9);
        } else {
            if (this.f8738q) {
                l2Var.f = this.f8740s;
            }
            if (this.f8739r) {
                l2Var.j(this.f8741t);
            }
            rect = this.f8819a;
            if (rect != null) {
                rect2 = new Rect(rect);
            } else {
                rect2 = null;
            }
            l2Var.f797x = rect2;
        }
        arrayList.add(new d(l2Var, kVar, this.f8737p));
        l2Var.d();
        u1 u1Var4 = l2Var.f778c;
        u1Var4.setOnKeyListener(this);
        if (dVar == null) {
        }
    }

    @Override // j.x
    public final void e(Parcelable parcelable) {
    }
}
