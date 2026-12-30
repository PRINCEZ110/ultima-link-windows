package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.Gravity;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import androidx.customview.view.AbsSavedState;
import com.umeng.commonsdk.statistics.UMErrorCode;
import com.yscoco.kanha.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public class Toolbar extends ViewGroup {
    public ColorStateList A;
    public boolean B;
    public boolean C;
    public final ArrayList D;
    public final ArrayList E;
    public final int[] F;
    public final n0.r G;
    public ArrayList H;
    public v3 I;
    public final a2.b J;
    public z3 K;
    public m L;
    public t3 M;
    public androidx.appcompat.app.q0 N;
    public a2.b O;
    public boolean P;
    public OnBackInvokedCallback Q;
    public OnBackInvokedDispatcher R;
    public boolean S;
    public final a3.l T;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ActionMenuView f693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AppCompatTextView f694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AppCompatTextView f695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public AppCompatImageButton f696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AppCompatImageView f697e;
    public final Drawable f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CharSequence f698g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public AppCompatImageButton f699h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public View f700i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Context f701j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f702k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f703l;
    public int m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f704n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f705o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f706p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f707q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f708r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f709s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public p2 f710t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f711u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f712v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final int f713w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public CharSequence f714x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f715y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ColorStateList f716z;

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new w3();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f717c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public boolean f718d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f717c = parcel.readInt();
            this.f718d = parcel.readInt() != 0;
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeInt(this.f717c);
            parcel.writeInt(this.f718d ? 1 : 0);
        }
    }

    public Toolbar(Context context) {
        this(context, null);
    }

    private ArrayList<MenuItem> getCurrentMenuItems() {
        ArrayList<MenuItem> arrayList = new ArrayList<>();
        Menu menu = getMenu();
        for (int i3 = 0; i3 < menu.size(); i3++) {
            arrayList.add(menu.getItem(i3));
        }
        return arrayList;
    }

    private MenuInflater getMenuInflater() {
        return new i.j(getContext());
    }

    public static u3 h() {
        u3 u3Var = new u3(-2, -2);
        u3Var.f969b = 0;
        u3Var.f968a = 8388627;
        return u3Var;
    }

    public static u3 i(ViewGroup.LayoutParams layoutParams) {
        boolean z4 = layoutParams instanceof u3;
        if (z4) {
            u3 u3Var = (u3) layoutParams;
            u3 u3Var2 = new u3(u3Var);
            u3Var2.f969b = 0;
            u3Var2.f969b = u3Var.f969b;
            return u3Var2;
        }
        if (z4) {
            u3 u3Var3 = new u3((u3) layoutParams);
            u3Var3.f969b = 0;
            return u3Var3;
        }
        if (!(layoutParams instanceof ViewGroup.MarginLayoutParams)) {
            u3 u3Var4 = new u3(layoutParams);
            u3Var4.f969b = 0;
            return u3Var4;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        u3 u3Var5 = new u3(marginLayoutParams);
        u3Var5.f969b = 0;
        ((ViewGroup.MarginLayoutParams) u3Var5).leftMargin = marginLayoutParams.leftMargin;
        ((ViewGroup.MarginLayoutParams) u3Var5).topMargin = marginLayoutParams.topMargin;
        ((ViewGroup.MarginLayoutParams) u3Var5).rightMargin = marginLayoutParams.rightMargin;
        ((ViewGroup.MarginLayoutParams) u3Var5).bottomMargin = marginLayoutParams.bottomMargin;
        return u3Var5;
    }

    public static int k(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return n0.o.b(marginLayoutParams) + n0.o.c(marginLayoutParams);
    }

    public static int l(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        return marginLayoutParams.topMargin + marginLayoutParams.bottomMargin;
    }

    public final void a(int i3, ArrayList arrayList) {
        WeakHashMap weakHashMap = n0.a1.f9068a;
        boolean z4 = n0.j0.d(this) == 1;
        int childCount = getChildCount();
        int absoluteGravity = Gravity.getAbsoluteGravity(i3, n0.j0.d(this));
        arrayList.clear();
        if (!z4) {
            for (int i6 = 0; i6 < childCount; i6++) {
                View childAt = getChildAt(i6);
                u3 u3Var = (u3) childAt.getLayoutParams();
                if (u3Var.f969b == 0 && u(childAt)) {
                    int i7 = u3Var.f968a;
                    WeakHashMap weakHashMap2 = n0.a1.f9068a;
                    int iD = n0.j0.d(this);
                    int absoluteGravity2 = Gravity.getAbsoluteGravity(i7, iD) & 7;
                    if (absoluteGravity2 != 1 && absoluteGravity2 != 3 && absoluteGravity2 != 5) {
                        absoluteGravity2 = iD == 1 ? 5 : 3;
                    }
                    if (absoluteGravity2 == absoluteGravity) {
                        arrayList.add(childAt);
                    }
                }
            }
            return;
        }
        for (int i8 = childCount - 1; i8 >= 0; i8--) {
            View childAt2 = getChildAt(i8);
            u3 u3Var2 = (u3) childAt2.getLayoutParams();
            if (u3Var2.f969b == 0 && u(childAt2)) {
                int i9 = u3Var2.f968a;
                WeakHashMap weakHashMap3 = n0.a1.f9068a;
                int iD2 = n0.j0.d(this);
                int absoluteGravity3 = Gravity.getAbsoluteGravity(i9, iD2) & 7;
                if (absoluteGravity3 != 1 && absoluteGravity3 != 3 && absoluteGravity3 != 5) {
                    absoluteGravity3 = iD2 == 1 ? 5 : 3;
                }
                if (absoluteGravity3 == absoluteGravity) {
                    arrayList.add(childAt2);
                }
            }
        }
    }

    public final void b(View view, boolean z4) {
        u3 u3VarI;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            u3VarI = h();
        } else {
            u3VarI = !checkLayoutParams(layoutParams) ? i(layoutParams) : (u3) layoutParams;
        }
        u3VarI.f969b = 1;
        if (!z4 || this.f700i == null) {
            addView(view, u3VarI);
        } else {
            view.setLayoutParams(u3VarI);
            this.E.add(view);
        }
    }

    public final void c() {
        if (this.f699h == null) {
            AppCompatImageButton appCompatImageButton = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            this.f699h = appCompatImageButton;
            appCompatImageButton.setImageDrawable(this.f);
            this.f699h.setContentDescription(this.f698g);
            u3 u3VarH = h();
            u3VarH.f968a = (this.f704n & UMErrorCode.E_UM_BE_DEFLATE_FAILED) | 8388611;
            u3VarH.f969b = 2;
            this.f699h.setLayoutParams(u3VarH);
            this.f699h.setOnClickListener(new androidx.appcompat.app.c(2, this));
        }
    }

    @Override // android.view.ViewGroup
    public final boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return super.checkLayoutParams(layoutParams) && (layoutParams instanceof u3);
    }

    public final void d() {
        if (this.f710t == null) {
            p2 p2Var = new p2();
            p2Var.f917a = 0;
            p2Var.f918b = 0;
            p2Var.f919c = Integer.MIN_VALUE;
            p2Var.f920d = Integer.MIN_VALUE;
            p2Var.f921e = 0;
            p2Var.f = 0;
            p2Var.f922g = false;
            p2Var.f923h = false;
            this.f710t = p2Var;
        }
    }

    public final void e() {
        f();
        ActionMenuView actionMenuView = this.f693a;
        if (actionMenuView.f540p == null) {
            j.k kVar = (j.k) actionMenuView.getMenu();
            if (this.M == null) {
                this.M = new t3(this);
            }
            this.f693a.setExpandedActionViewsExclusive(true);
            kVar.b(this.M, this.f701j);
            w();
        }
    }

    public final void f() {
        if (this.f693a == null) {
            ActionMenuView actionMenuView = new ActionMenuView(getContext());
            this.f693a = actionMenuView;
            actionMenuView.setPopupTheme(this.f702k);
            this.f693a.setOnMenuItemClickListener(this.J);
            ActionMenuView actionMenuView2 = this.f693a;
            androidx.appcompat.app.q0 q0Var = this.N;
            a2.c cVar = new a2.c(5, this);
            actionMenuView2.f545u = q0Var;
            actionMenuView2.f546v = cVar;
            u3 u3VarH = h();
            u3VarH.f968a = (this.f704n & UMErrorCode.E_UM_BE_DEFLATE_FAILED) | 8388613;
            this.f693a.setLayoutParams(u3VarH);
            b(this.f693a, false);
        }
    }

    public final void g() {
        if (this.f696d == null) {
            this.f696d = new AppCompatImageButton(getContext(), null, R.attr.toolbarNavigationButtonStyle);
            u3 u3VarH = h();
            u3VarH.f968a = (this.f704n & UMErrorCode.E_UM_BE_DEFLATE_FAILED) | 8388611;
            this.f696d.setLayoutParams(u3VarH);
        }
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return h();
    }

    @Override // android.view.ViewGroup
    public final /* bridge */ /* synthetic */ ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return i(layoutParams);
    }

    public CharSequence getCollapseContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f699h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getCollapseIcon() {
        AppCompatImageButton appCompatImageButton = this.f699h;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public int getContentInsetEnd() {
        p2 p2Var = this.f710t;
        if (p2Var != null) {
            return p2Var.f922g ? p2Var.f917a : p2Var.f918b;
        }
        return 0;
    }

    public int getContentInsetEndWithActions() {
        int i3 = this.f712v;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetEnd();
    }

    public int getContentInsetLeft() {
        p2 p2Var = this.f710t;
        if (p2Var != null) {
            return p2Var.f917a;
        }
        return 0;
    }

    public int getContentInsetRight() {
        p2 p2Var = this.f710t;
        if (p2Var != null) {
            return p2Var.f918b;
        }
        return 0;
    }

    public int getContentInsetStart() {
        p2 p2Var = this.f710t;
        if (p2Var != null) {
            return p2Var.f922g ? p2Var.f918b : p2Var.f917a;
        }
        return 0;
    }

    public int getContentInsetStartWithNavigation() {
        int i3 = this.f711u;
        return i3 != Integer.MIN_VALUE ? i3 : getContentInsetStart();
    }

    public int getCurrentContentInsetEnd() {
        j.k kVar;
        ActionMenuView actionMenuView = this.f693a;
        return (actionMenuView == null || (kVar = actionMenuView.f540p) == null || !kVar.hasVisibleItems()) ? getContentInsetEnd() : Math.max(getContentInsetEnd(), Math.max(this.f712v, 0));
    }

    public int getCurrentContentInsetLeft() {
        WeakHashMap weakHashMap = n0.a1.f9068a;
        return n0.j0.d(this) == 1 ? getCurrentContentInsetEnd() : getCurrentContentInsetStart();
    }

    public int getCurrentContentInsetRight() {
        WeakHashMap weakHashMap = n0.a1.f9068a;
        return n0.j0.d(this) == 1 ? getCurrentContentInsetStart() : getCurrentContentInsetEnd();
    }

    public int getCurrentContentInsetStart() {
        return getNavigationIcon() != null ? Math.max(getContentInsetStart(), Math.max(this.f711u, 0)) : getContentInsetStart();
    }

    public Drawable getLogo() {
        AppCompatImageView appCompatImageView = this.f697e;
        if (appCompatImageView != null) {
            return appCompatImageView.getDrawable();
        }
        return null;
    }

    public CharSequence getLogoDescription() {
        AppCompatImageView appCompatImageView = this.f697e;
        if (appCompatImageView != null) {
            return appCompatImageView.getContentDescription();
        }
        return null;
    }

    public Menu getMenu() {
        e();
        return this.f693a.getMenu();
    }

    public View getNavButtonView() {
        return this.f696d;
    }

    public CharSequence getNavigationContentDescription() {
        AppCompatImageButton appCompatImageButton = this.f696d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getContentDescription();
        }
        return null;
    }

    public Drawable getNavigationIcon() {
        AppCompatImageButton appCompatImageButton = this.f696d;
        if (appCompatImageButton != null) {
            return appCompatImageButton.getDrawable();
        }
        return null;
    }

    public m getOuterActionMenuPresenter() {
        return this.L;
    }

    public Drawable getOverflowIcon() {
        e();
        return this.f693a.getOverflowIcon();
    }

    public Context getPopupContext() {
        return this.f701j;
    }

    public int getPopupTheme() {
        return this.f702k;
    }

    public CharSequence getSubtitle() {
        return this.f715y;
    }

    public final TextView getSubtitleTextView() {
        return this.f695c;
    }

    public CharSequence getTitle() {
        return this.f714x;
    }

    public int getTitleMarginBottom() {
        return this.f709s;
    }

    public int getTitleMarginEnd() {
        return this.f707q;
    }

    public int getTitleMarginStart() {
        return this.f706p;
    }

    public int getTitleMarginTop() {
        return this.f708r;
    }

    public final TextView getTitleTextView() {
        return this.f694b;
    }

    public l1 getWrapper() {
        if (this.K == null) {
            this.K = new z3(this, true);
        }
        return this.K;
    }

    public final int j(View view, int i3) {
        u3 u3Var = (u3) view.getLayoutParams();
        int measuredHeight = view.getMeasuredHeight();
        int i6 = i3 > 0 ? (measuredHeight - i3) / 2 : 0;
        int i7 = u3Var.f968a & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        if (i7 != 16 && i7 != 48 && i7 != 80) {
            i7 = this.f713w & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
        }
        if (i7 == 48) {
            return getPaddingTop() - i6;
        }
        if (i7 == 80) {
            return (((getHeight() - getPaddingBottom()) - measuredHeight) - ((ViewGroup.MarginLayoutParams) u3Var).bottomMargin) - i6;
        }
        int paddingTop = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int height = getHeight();
        int iMax = (((height - paddingTop) - paddingBottom) - measuredHeight) / 2;
        int i8 = ((ViewGroup.MarginLayoutParams) u3Var).topMargin;
        if (iMax < i8) {
            iMax = i8;
        } else {
            int i9 = (((height - paddingBottom) - measuredHeight) - iMax) - paddingTop;
            int i10 = ((ViewGroup.MarginLayoutParams) u3Var).bottomMargin;
            if (i9 < i10) {
                iMax = Math.max(0, iMax - (i10 - i9));
            }
        }
        return paddingTop + iMax;
    }

    public void m(int i3) {
        getMenuInflater().inflate(i3, getMenu());
    }

    public final void n() {
        ArrayList arrayList = this.H;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            getMenu().removeItem(((MenuItem) obj).getItemId());
        }
        getMenu();
        ArrayList<MenuItem> currentMenuItems = getCurrentMenuItems();
        getMenuInflater();
        Iterator it = this.G.f9130b.iterator();
        if (it.hasNext()) {
            throw a3.n.d(it);
        }
        ArrayList<MenuItem> currentMenuItems2 = getCurrentMenuItems();
        currentMenuItems2.removeAll(currentMenuItems);
        this.H = currentMenuItems2;
    }

    public final boolean o(View view) {
        return view.getParent() == this || this.E.contains(view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        w();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        removeCallbacks(this.T);
        w();
    }

    @Override // android.view.View
    public final boolean onHoverEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 9) {
            this.C = false;
        }
        if (!this.C) {
            boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
            if (actionMasked == 9 && !zOnHoverEvent) {
                this.C = true;
            }
        }
        if (actionMasked != 10 && actionMasked != 3) {
            return true;
        }
        this.C = false;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x027d  */
    /* JADX WARN: Code duplicated, block: B:103:0x028f A[LOOP:0: B:102:0x028d->B:103:0x028f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:106:0x02a7 A[LOOP:1: B:105:0x02a5->B:106:0x02a7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:109:0x02c7 A[LOOP:2: B:108:0x02c5->B:109:0x02c7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:113:0x030d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:114:0x030f  */
    /* JADX WARN: Code duplicated, block: B:115:0x0313  */
    /* JADX WARN: Code duplicated, block: B:118:0x031a A[LOOP:3: B:117:0x0318->B:118:0x031a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:19:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:20:0x0064  */
    /* JADX WARN: Code duplicated, block: B:21:0x006b  */
    /* JADX WARN: Code duplicated, block: B:24:0x0079 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:25:0x007b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082  */
    /* JADX WARN: Code duplicated, block: B:29:0x00b6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:31:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:35:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:36:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:40:0x0101  */
    /* JADX WARN: Code duplicated, block: B:42:0x0106  */
    /* JADX WARN: Code duplicated, block: B:43:0x011f  */
    /* JADX WARN: Code duplicated, block: B:46:0x0125 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x0127  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:50:0x012e  */
    /* JADX WARN: Code duplicated, block: B:51:0x0131  */
    /* JADX WARN: Code duplicated, block: B:54:0x0143  */
    /* JADX WARN: Code duplicated, block: B:56:0x014b A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:63:0x0164  */
    /* JADX WARN: Code duplicated, block: B:65:0x0168  */
    /* JADX WARN: Code duplicated, block: B:67:0x0179  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:70:0x0187  */
    /* JADX WARN: Code duplicated, block: B:72:0x0193  */
    /* JADX WARN: Code duplicated, block: B:73:0x019d  */
    /* JADX WARN: Code duplicated, block: B:75:0x01aa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:77:0x01af  */
    /* JADX WARN: Code duplicated, block: B:80:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:81:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:83:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:84:0x020d  */
    /* JADX WARN: Code duplicated, block: B:86:0x0210  */
    /* JADX WARN: Code duplicated, block: B:88:0x0218 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x021a  */
    /* JADX WARN: Code duplicated, block: B:91:0x021e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0232  */
    /* JADX WARN: Code duplicated, block: B:95:0x0255  */
    /* JADX WARN: Code duplicated, block: B:97:0x0258  */
    /* JADX WARN: Code duplicated, block: B:98:0x027a  */
    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z4, int i3, int i6, int i7, int i8) {
        int iQ;
        int iR;
        int iMax;
        int iMin;
        boolean zU;
        boolean zU2;
        int measuredHeight;
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        u3 u3Var;
        u3 u3Var2;
        int i9;
        boolean z6;
        int i10;
        int i11;
        int paddingTop;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int iMax2;
        int i18;
        int i19;
        int i20;
        int i21;
        ArrayList arrayList;
        int size;
        int iQ2;
        int i22;
        int size2;
        int i23;
        int i24;
        int size3;
        int i25;
        int i26;
        int measuredWidth;
        int i27;
        int i28;
        int i29;
        int size4;
        WeakHashMap weakHashMap = n0.a1.f9068a;
        boolean z7 = n0.j0.d(this) == 1;
        int width = getWidth();
        int height = getHeight();
        int paddingLeft = getPaddingLeft();
        int paddingRight = getPaddingRight();
        int paddingTop2 = getPaddingTop();
        int paddingBottom = getPaddingBottom();
        int i30 = width - paddingRight;
        int[] iArr = this.F;
        iArr[1] = 0;
        iArr[0] = 0;
        int iD = n0.i0.d(this);
        int iMin2 = iD >= 0 ? Math.min(iD, i8 - i6) : 0;
        if (u(this.f696d)) {
            if (z7) {
                iR = r(this.f696d, i30, iMin2, iArr);
                iQ = paddingLeft;
            } else {
                iQ = q(this.f696d, paddingLeft, iMin2, iArr);
            }
            if (u(this.f699h)) {
                if (z7) {
                    iR = r(this.f699h, iR, iMin2, iArr);
                } else {
                    iQ = q(this.f699h, iQ, iMin2, iArr);
                }
            }
            if (u(this.f693a)) {
                if (z7) {
                    iQ = q(this.f693a, iQ, iMin2, iArr);
                } else {
                    iR = r(this.f693a, iR, iMin2, iArr);
                }
            }
            int currentContentInsetLeft = getCurrentContentInsetLeft();
            int currentContentInsetRight = getCurrentContentInsetRight();
            iArr[0] = Math.max(0, currentContentInsetLeft - iQ);
            iArr[1] = Math.max(0, currentContentInsetRight - (i30 - iR));
            iMax = Math.max(iQ, currentContentInsetLeft);
            iMin = Math.min(iR, i30 - currentContentInsetRight);
            if (u(this.f700i)) {
                if (z7) {
                    iMin = r(this.f700i, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f700i, iMax, iMin2, iArr);
                }
            }
            if (u(this.f697e)) {
                if (z7) {
                    iMin = r(this.f697e, iMin, iMin2, iArr);
                } else {
                    iMax = q(this.f697e, iMax, iMin2, iArr);
                }
            }
            zU = u(this.f694b);
            zU2 = u(this.f695c);
            if (zU) {
                u3 u3Var3 = (u3) this.f694b.getLayoutParams();
                measuredHeight = this.f694b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) u3Var3).topMargin + ((ViewGroup.MarginLayoutParams) u3Var3).bottomMargin;
            } else {
                measuredHeight = 0;
            }
            if (zU2) {
                u3 u3Var4 = (u3) this.f695c.getLayoutParams();
                measuredHeight = this.f695c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) u3Var4).topMargin + ((ViewGroup.MarginLayoutParams) u3Var4).bottomMargin + measuredHeight;
            }
            if (zU || zU2) {
                if (zU) {
                    appCompatTextView = this.f694b;
                } else {
                    appCompatTextView = this.f695c;
                }
                if (zU2) {
                    appCompatTextView2 = this.f695c;
                } else {
                    appCompatTextView2 = this.f694b;
                }
                u3Var = (u3) appCompatTextView.getLayoutParams();
                u3Var2 = (u3) appCompatTextView2.getLayoutParams();
                i9 = measuredHeight;
                z6 = (!zU && this.f694b.getMeasuredWidth() > 0) || (zU2 && this.f695c.getMeasuredWidth() > 0);
                i10 = this.f713w & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
                i11 = iMax;
                if (i10 == 48) {
                    paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) u3Var).topMargin + this.f708r;
                } else if (i10 != 80) {
                    iMax2 = (((height - paddingTop2) - paddingBottom) - i9) / 2;
                    i18 = ((ViewGroup.MarginLayoutParams) u3Var).topMargin + this.f708r;
                    if (iMax2 < i18) {
                        iMax2 = i18;
                    } else {
                        i19 = (((height - paddingBottom) - i9) - iMax2) - paddingTop2;
                        i20 = ((ViewGroup.MarginLayoutParams) u3Var).bottomMargin;
                        i21 = this.f709s;
                        if (i19 < i20 + i21) {
                            iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) u3Var2).bottomMargin + i21) - i19));
                        }
                    }
                    paddingTop = paddingTop2 + iMax2;
                } else {
                    paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) u3Var2).bottomMargin) - this.f709s) - i9;
                }
                if (z7) {
                    if (z6) {
                        i15 = this.f706p;
                    } else {
                        i15 = 0;
                    }
                    int i31 = i15 - iArr[1];
                    iMin -= Math.max(0, i31);
                    iArr[1] = Math.max(0, -i31);
                    if (zU) {
                        u3 u3Var5 = (u3) this.f694b.getLayoutParams();
                        int measuredWidth2 = iMin - this.f694b.getMeasuredWidth();
                        int measuredHeight2 = this.f694b.getMeasuredHeight() + paddingTop;
                        this.f694b.layout(measuredWidth2, paddingTop, iMin, measuredHeight2);
                        i16 = measuredWidth2 - this.f707q;
                        paddingTop = measuredHeight2 + ((ViewGroup.MarginLayoutParams) u3Var5).bottomMargin;
                    } else {
                        i16 = iMin;
                    }
                    if (zU2) {
                        int i32 = paddingTop + ((ViewGroup.MarginLayoutParams) ((u3) this.f695c.getLayoutParams())).topMargin;
                        this.f695c.layout(iMin - this.f695c.getMeasuredWidth(), i32, iMin, this.f695c.getMeasuredHeight() + i32);
                        i17 = iMin - this.f707q;
                    } else {
                        i17 = iMin;
                    }
                    if (z6) {
                        iMin = Math.min(i16, i17);
                    }
                    iMax = i11;
                } else {
                    if (z6) {
                        i12 = this.f706p;
                    } else {
                        i12 = 0;
                    }
                    int i33 = i12 - iArr[0];
                    iMax = Math.max(0, i33) + i11;
                    iArr[0] = Math.max(0, -i33);
                    if (zU) {
                        u3 u3Var6 = (u3) this.f694b.getLayoutParams();
                        int measuredWidth3 = this.f694b.getMeasuredWidth() + iMax;
                        int measuredHeight3 = this.f694b.getMeasuredHeight() + paddingTop;
                        this.f694b.layout(iMax, paddingTop, measuredWidth3, measuredHeight3);
                        i13 = measuredWidth3 + this.f707q;
                        paddingTop = measuredHeight3 + ((ViewGroup.MarginLayoutParams) u3Var6).bottomMargin;
                    } else {
                        i13 = iMax;
                    }
                    if (zU2) {
                        int i34 = paddingTop + ((ViewGroup.MarginLayoutParams) ((u3) this.f695c.getLayoutParams())).topMargin;
                        int measuredWidth4 = this.f695c.getMeasuredWidth() + iMax;
                        this.f695c.layout(iMax, i34, measuredWidth4, this.f695c.getMeasuredHeight() + i34);
                        i14 = measuredWidth4 + this.f707q;
                    } else {
                        i14 = iMax;
                    }
                    if (z6) {
                        iMax = Math.max(i13, i14);
                    }
                }
            }
            arrayList = this.D;
            a(3, arrayList);
            size = arrayList.size();
            iQ2 = iMax;
            for (i22 = 0; i22 < size; i22++) {
                iQ2 = q((View) arrayList.get(i22), iQ2, iMin2, iArr);
            }
            a(5, arrayList);
            size2 = arrayList.size();
            for (i23 = 0; i23 < size2; i23++) {
                iMin = r((View) arrayList.get(i23), iMin, iMin2, iArr);
            }
            a(1, arrayList);
            int i35 = iArr[0];
            i24 = iArr[1];
            size3 = arrayList.size();
            i25 = i35;
            i26 = 0;
            measuredWidth = 0;
            while (i26 < size3) {
                View view = (View) arrayList.get(i26);
                u3 u3Var7 = (u3) view.getLayoutParams();
                int i36 = i24;
                int i37 = ((ViewGroup.MarginLayoutParams) u3Var7).leftMargin - i25;
                int i38 = ((ViewGroup.MarginLayoutParams) u3Var7).rightMargin - i36;
                int iMax3 = Math.max(0, i37);
                int iMax4 = Math.max(0, i38);
                int iMax5 = Math.max(0, -i37);
                int iMax6 = Math.max(0, -i38);
                measuredWidth += view.getMeasuredWidth() + iMax3 + iMax4;
                i26++;
                i25 = iMax5;
                i24 = iMax6;
            }
            i28 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
            i29 = measuredWidth + i28;
            if (i28 >= iQ2) {
                if (i29 > iMin) {
                    iQ2 = i28 - (i29 - iMin);
                } else {
                    iQ2 = i28;
                }
            }
            size4 = arrayList.size();
            for (i27 = 0; i27 < size4; i27++) {
                iQ2 = q((View) arrayList.get(i27), iQ2, iMin2, iArr);
            }
            arrayList.clear();
        }
        iQ = paddingLeft;
        iR = i30;
        if (u(this.f699h)) {
            if (z7) {
                iR = r(this.f699h, iR, iMin2, iArr);
            } else {
                iQ = q(this.f699h, iQ, iMin2, iArr);
            }
        }
        if (u(this.f693a)) {
            if (z7) {
                iQ = q(this.f693a, iQ, iMin2, iArr);
            } else {
                iR = r(this.f693a, iR, iMin2, iArr);
            }
        }
        int currentContentInsetLeft2 = getCurrentContentInsetLeft();
        int currentContentInsetRight2 = getCurrentContentInsetRight();
        iArr[0] = Math.max(0, currentContentInsetLeft2 - iQ);
        iArr[1] = Math.max(0, currentContentInsetRight2 - (i30 - iR));
        iMax = Math.max(iQ, currentContentInsetLeft2);
        iMin = Math.min(iR, i30 - currentContentInsetRight2);
        if (u(this.f700i)) {
            if (z7) {
                iMin = r(this.f700i, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f700i, iMax, iMin2, iArr);
            }
        }
        if (u(this.f697e)) {
            if (z7) {
                iMin = r(this.f697e, iMin, iMin2, iArr);
            } else {
                iMax = q(this.f697e, iMax, iMin2, iArr);
            }
        }
        zU = u(this.f694b);
        zU2 = u(this.f695c);
        if (zU) {
            u3 u3Var8 = (u3) this.f694b.getLayoutParams();
            measuredHeight = this.f694b.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) u3Var8).topMargin + ((ViewGroup.MarginLayoutParams) u3Var8).bottomMargin;
        } else {
            measuredHeight = 0;
        }
        if (zU2) {
            u3 u3Var9 = (u3) this.f695c.getLayoutParams();
            measuredHeight = this.f695c.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) u3Var9).topMargin + ((ViewGroup.MarginLayoutParams) u3Var9).bottomMargin + measuredHeight;
        }
        if (zU) {
            if (zU) {
                appCompatTextView = this.f694b;
            } else {
                appCompatTextView = this.f695c;
            }
            if (zU2) {
                appCompatTextView2 = this.f695c;
            } else {
                appCompatTextView2 = this.f694b;
            }
            u3Var = (u3) appCompatTextView.getLayoutParams();
            u3Var2 = (u3) appCompatTextView2.getLayoutParams();
            i9 = measuredHeight;
            if (zU) {
            }
            i10 = this.f713w & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
            i11 = iMax;
            if (i10 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) u3Var).topMargin + this.f708r;
            } else if (i10 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i9) / 2;
                i18 = ((ViewGroup.MarginLayoutParams) u3Var).topMargin + this.f708r;
                if (iMax2 < i18) {
                    iMax2 = i18;
                } else {
                    i19 = (((height - paddingBottom) - i9) - iMax2) - paddingTop2;
                    i20 = ((ViewGroup.MarginLayoutParams) u3Var).bottomMargin;
                    i21 = this.f709s;
                    if (i19 < i20 + i21) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) u3Var2).bottomMargin + i21) - i19));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) u3Var2).bottomMargin) - this.f709s) - i9;
            }
            if (z7) {
                if (z6) {
                    i15 = this.f706p;
                } else {
                    i15 = 0;
                }
                int i39 = i15 - iArr[1];
                iMin -= Math.max(0, i39);
                iArr[1] = Math.max(0, -i39);
                if (zU) {
                    u3 u3Var10 = (u3) this.f694b.getLayoutParams();
                    int measuredWidth5 = iMin - this.f694b.getMeasuredWidth();
                    int measuredHeight4 = this.f694b.getMeasuredHeight() + paddingTop;
                    this.f694b.layout(measuredWidth5, paddingTop, iMin, measuredHeight4);
                    i16 = measuredWidth5 - this.f707q;
                    paddingTop = measuredHeight4 + ((ViewGroup.MarginLayoutParams) u3Var10).bottomMargin;
                } else {
                    i16 = iMin;
                }
                if (zU2) {
                    int i310 = paddingTop + ((ViewGroup.MarginLayoutParams) ((u3) this.f695c.getLayoutParams())).topMargin;
                    this.f695c.layout(iMin - this.f695c.getMeasuredWidth(), i310, iMin, this.f695c.getMeasuredHeight() + i310);
                    i17 = iMin - this.f707q;
                } else {
                    i17 = iMin;
                }
                if (z6) {
                    iMin = Math.min(i16, i17);
                }
                iMax = i11;
            } else {
                if (z6) {
                    i12 = this.f706p;
                } else {
                    i12 = 0;
                }
                int i311 = i12 - iArr[0];
                iMax = Math.max(0, i311) + i11;
                iArr[0] = Math.max(0, -i311);
                if (zU) {
                    u3 u3Var11 = (u3) this.f694b.getLayoutParams();
                    int measuredWidth6 = this.f694b.getMeasuredWidth() + iMax;
                    int measuredHeight5 = this.f694b.getMeasuredHeight() + paddingTop;
                    this.f694b.layout(iMax, paddingTop, measuredWidth6, measuredHeight5);
                    i13 = measuredWidth6 + this.f707q;
                    paddingTop = measuredHeight5 + ((ViewGroup.MarginLayoutParams) u3Var11).bottomMargin;
                } else {
                    i13 = iMax;
                }
                if (zU2) {
                    int i312 = paddingTop + ((ViewGroup.MarginLayoutParams) ((u3) this.f695c.getLayoutParams())).topMargin;
                    int measuredWidth7 = this.f695c.getMeasuredWidth() + iMax;
                    this.f695c.layout(iMax, i312, measuredWidth7, this.f695c.getMeasuredHeight() + i312);
                    i14 = measuredWidth7 + this.f707q;
                } else {
                    i14 = iMax;
                }
                if (z6) {
                    iMax = Math.max(i13, i14);
                }
            }
        } else {
            if (zU) {
                appCompatTextView = this.f694b;
            } else {
                appCompatTextView = this.f695c;
            }
            if (zU2) {
                appCompatTextView2 = this.f695c;
            } else {
                appCompatTextView2 = this.f694b;
            }
            u3Var = (u3) appCompatTextView.getLayoutParams();
            u3Var2 = (u3) appCompatTextView2.getLayoutParams();
            i9 = measuredHeight;
            if (zU) {
            }
            i10 = this.f713w & UMErrorCode.E_UM_BE_DEFLATE_FAILED;
            i11 = iMax;
            if (i10 == 48) {
                paddingTop = getPaddingTop() + ((ViewGroup.MarginLayoutParams) u3Var).topMargin + this.f708r;
            } else if (i10 != 80) {
                iMax2 = (((height - paddingTop2) - paddingBottom) - i9) / 2;
                i18 = ((ViewGroup.MarginLayoutParams) u3Var).topMargin + this.f708r;
                if (iMax2 < i18) {
                    iMax2 = i18;
                } else {
                    i19 = (((height - paddingBottom) - i9) - iMax2) - paddingTop2;
                    i20 = ((ViewGroup.MarginLayoutParams) u3Var).bottomMargin;
                    i21 = this.f709s;
                    if (i19 < i20 + i21) {
                        iMax2 = Math.max(0, iMax2 - ((((ViewGroup.MarginLayoutParams) u3Var2).bottomMargin + i21) - i19));
                    }
                }
                paddingTop = paddingTop2 + iMax2;
            } else {
                paddingTop = (((height - paddingBottom) - ((ViewGroup.MarginLayoutParams) u3Var2).bottomMargin) - this.f709s) - i9;
            }
            if (z7) {
                if (z6) {
                    i15 = this.f706p;
                } else {
                    i15 = 0;
                }
                int i313 = i15 - iArr[1];
                iMin -= Math.max(0, i313);
                iArr[1] = Math.max(0, -i313);
                if (zU) {
                    u3 u3Var12 = (u3) this.f694b.getLayoutParams();
                    int measuredWidth8 = iMin - this.f694b.getMeasuredWidth();
                    int measuredHeight6 = this.f694b.getMeasuredHeight() + paddingTop;
                    this.f694b.layout(measuredWidth8, paddingTop, iMin, measuredHeight6);
                    i16 = measuredWidth8 - this.f707q;
                    paddingTop = measuredHeight6 + ((ViewGroup.MarginLayoutParams) u3Var12).bottomMargin;
                } else {
                    i16 = iMin;
                }
                if (zU2) {
                    int i314 = paddingTop + ((ViewGroup.MarginLayoutParams) ((u3) this.f695c.getLayoutParams())).topMargin;
                    this.f695c.layout(iMin - this.f695c.getMeasuredWidth(), i314, iMin, this.f695c.getMeasuredHeight() + i314);
                    i17 = iMin - this.f707q;
                } else {
                    i17 = iMin;
                }
                if (z6) {
                    iMin = Math.min(i16, i17);
                }
                iMax = i11;
            } else {
                if (z6) {
                    i12 = this.f706p;
                } else {
                    i12 = 0;
                }
                int i315 = i12 - iArr[0];
                iMax = Math.max(0, i315) + i11;
                iArr[0] = Math.max(0, -i315);
                if (zU) {
                    u3 u3Var13 = (u3) this.f694b.getLayoutParams();
                    int measuredWidth9 = this.f694b.getMeasuredWidth() + iMax;
                    int measuredHeight7 = this.f694b.getMeasuredHeight() + paddingTop;
                    this.f694b.layout(iMax, paddingTop, measuredWidth9, measuredHeight7);
                    i13 = measuredWidth9 + this.f707q;
                    paddingTop = measuredHeight7 + ((ViewGroup.MarginLayoutParams) u3Var13).bottomMargin;
                } else {
                    i13 = iMax;
                }
                if (zU2) {
                    int i316 = paddingTop + ((ViewGroup.MarginLayoutParams) ((u3) this.f695c.getLayoutParams())).topMargin;
                    int measuredWidth10 = this.f695c.getMeasuredWidth() + iMax;
                    this.f695c.layout(iMax, i316, measuredWidth10, this.f695c.getMeasuredHeight() + i316);
                    i14 = measuredWidth10 + this.f707q;
                } else {
                    i14 = iMax;
                }
                if (z6) {
                    iMax = Math.max(i13, i14);
                }
            }
        }
        arrayList = this.D;
        a(3, arrayList);
        size = arrayList.size();
        iQ2 = iMax;
        while (i22 < size) {
            iQ2 = q((View) arrayList.get(i22), iQ2, iMin2, iArr);
        }
        a(5, arrayList);
        size2 = arrayList.size();
        while (i23 < size2) {
            iMin = r((View) arrayList.get(i23), iMin, iMin2, iArr);
        }
        a(1, arrayList);
        int i317 = iArr[0];
        i24 = iArr[1];
        size3 = arrayList.size();
        i25 = i317;
        i26 = 0;
        measuredWidth = 0;
        while (i26 < size3) {
            View view2 = (View) arrayList.get(i26);
            u3 u3Var14 = (u3) view2.getLayoutParams();
            int i318 = i24;
            int i319 = ((ViewGroup.MarginLayoutParams) u3Var14).leftMargin - i25;
            int i320 = ((ViewGroup.MarginLayoutParams) u3Var14).rightMargin - i318;
            int iMax7 = Math.max(0, i319);
            int iMax8 = Math.max(0, i320);
            int iMax9 = Math.max(0, -i319);
            int iMax10 = Math.max(0, -i320);
            measuredWidth += view2.getMeasuredWidth() + iMax7 + iMax8;
            i26++;
            i25 = iMax9;
            i24 = iMax10;
        }
        i28 = ((((width - paddingLeft) - paddingRight) / 2) + paddingLeft) - (measuredWidth / 2);
        i29 = measuredWidth + i28;
        if (i28 >= iQ2) {
            if (i29 > iMin) {
                iQ2 = i28 - (i29 - iMin);
            } else {
                iQ2 = i28;
            }
        }
        size4 = arrayList.size();
        while (i27 < size4) {
            iQ2 = q((View) arrayList.get(i27), iQ2, iMin2, iArr);
        }
        arrayList.clear();
    }

    @Override // android.view.View
    public void onMeasure(int i3, int i6) {
        int iK;
        int iMax;
        int iCombineMeasuredStates;
        int iK2;
        int iL;
        int iCombineMeasuredStates2;
        int iMax2;
        boolean zA = g4.a(this);
        int i7 = !zA ? 1 : 0;
        int i8 = 0;
        if (u(this.f696d)) {
            t(this.f696d, i3, 0, i6, this.f705o);
            iK = k(this.f696d) + this.f696d.getMeasuredWidth();
            iMax = Math.max(0, l(this.f696d) + this.f696d.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(0, this.f696d.getMeasuredState());
        } else {
            iK = 0;
            iMax = 0;
            iCombineMeasuredStates = 0;
        }
        if (u(this.f699h)) {
            t(this.f699h, i3, 0, i6, this.f705o);
            iK = k(this.f699h) + this.f699h.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f699h) + this.f699h.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f699h.getMeasuredState());
        }
        int currentContentInsetStart = getCurrentContentInsetStart();
        int iMax3 = Math.max(currentContentInsetStart, iK);
        int iMax4 = Math.max(0, currentContentInsetStart - iK);
        int[] iArr = this.F;
        iArr[zA ? 1 : 0] = iMax4;
        if (u(this.f693a)) {
            t(this.f693a, i3, iMax3, i6, this.f705o);
            iK2 = k(this.f693a) + this.f693a.getMeasuredWidth();
            iMax = Math.max(iMax, l(this.f693a) + this.f693a.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f693a.getMeasuredState());
        } else {
            iK2 = 0;
        }
        int currentContentInsetEnd = getCurrentContentInsetEnd();
        int iMax5 = iMax3 + Math.max(currentContentInsetEnd, iK2);
        iArr[i7] = Math.max(0, currentContentInsetEnd - iK2);
        if (u(this.f700i)) {
            iMax5 += s(this.f700i, i3, iMax5, i6, 0, iArr);
            iMax = Math.max(iMax, l(this.f700i) + this.f700i.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f700i.getMeasuredState());
        }
        if (u(this.f697e)) {
            iMax5 += s(this.f697e, i3, iMax5, i6, 0, iArr);
            iMax = Math.max(iMax, l(this.f697e) + this.f697e.getMeasuredHeight());
            iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, this.f697e.getMeasuredState());
        }
        int childCount = getChildCount();
        for (int i9 = 0; i9 < childCount; i9++) {
            View childAt = getChildAt(i9);
            if (((u3) childAt.getLayoutParams()).f969b == 0 && u(childAt)) {
                iMax5 += s(childAt, i3, iMax5, i6, 0, iArr);
                int iMax6 = Math.max(iMax, l(childAt) + childAt.getMeasuredHeight());
                iCombineMeasuredStates = View.combineMeasuredStates(iCombineMeasuredStates, childAt.getMeasuredState());
                iMax = iMax6;
            } else {
                iMax5 = iMax5;
            }
        }
        int i10 = iMax5;
        int i11 = this.f708r + this.f709s;
        int i12 = this.f706p + this.f707q;
        if (u(this.f694b)) {
            s(this.f694b, i3, i10 + i12, i6, i11, iArr);
            int iK3 = k(this.f694b) + this.f694b.getMeasuredWidth();
            iL = l(this.f694b) + this.f694b.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates, this.f694b.getMeasuredState());
            iMax2 = iK3;
        } else {
            iL = 0;
            iCombineMeasuredStates2 = iCombineMeasuredStates;
            iMax2 = 0;
        }
        if (u(this.f695c)) {
            iMax2 = Math.max(iMax2, s(this.f695c, i3, i10 + i12, i6, i11 + iL, iArr));
            iL += l(this.f695c) + this.f695c.getMeasuredHeight();
            iCombineMeasuredStates2 = View.combineMeasuredStates(iCombineMeasuredStates2, this.f695c.getMeasuredState());
        }
        int iMax7 = Math.max(iMax, iL);
        int paddingRight = getPaddingRight() + getPaddingLeft() + i10 + iMax2;
        int paddingBottom = getPaddingBottom() + getPaddingTop() + iMax7;
        int iResolveSizeAndState = View.resolveSizeAndState(Math.max(paddingRight, getSuggestedMinimumWidth()), i3, (-16777216) & iCombineMeasuredStates2);
        int iResolveSizeAndState2 = View.resolveSizeAndState(Math.max(paddingBottom, getSuggestedMinimumHeight()), i6, iCombineMeasuredStates2 << 16);
        if (!this.P) {
            i8 = iResolveSizeAndState2;
            break;
        }
        int childCount2 = getChildCount();
        for (int i13 = 0; i13 < childCount2; i13++) {
            View childAt2 = getChildAt(i13);
            if (u(childAt2) && childAt2.getMeasuredWidth() > 0 && childAt2.getMeasuredHeight() > 0) {
                i8 = iResolveSizeAndState2;
                break;
            }
        }
        setMeasuredDimension(iResolveSizeAndState, i8);
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        MenuItem menuItemFindItem;
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        ActionMenuView actionMenuView = this.f693a;
        j.k kVar = actionMenuView != null ? actionMenuView.f540p : null;
        int i3 = savedState.f717c;
        if (i3 != 0 && this.M != null && kVar != null && (menuItemFindItem = kVar.findItem(i3)) != null) {
            menuItemFindItem.expandActionView();
        }
        if (savedState.f718d) {
            a3.l lVar = this.T;
            removeCallbacks(lVar);
            post(lVar);
        }
    }

    @Override // android.view.View
    public final void onRtlPropertiesChanged(int i3) {
        super.onRtlPropertiesChanged(i3);
        d();
        p2 p2Var = this.f710t;
        boolean z4 = i3 == 1;
        if (z4 == p2Var.f922g) {
            return;
        }
        p2Var.f922g = z4;
        if (!p2Var.f923h) {
            p2Var.f917a = p2Var.f921e;
            p2Var.f918b = p2Var.f;
            return;
        }
        if (z4) {
            int i6 = p2Var.f920d;
            if (i6 == Integer.MIN_VALUE) {
                i6 = p2Var.f921e;
            }
            p2Var.f917a = i6;
            int i7 = p2Var.f919c;
            if (i7 == Integer.MIN_VALUE) {
                i7 = p2Var.f;
            }
            p2Var.f918b = i7;
            return;
        }
        int i8 = p2Var.f919c;
        if (i8 == Integer.MIN_VALUE) {
            i8 = p2Var.f921e;
        }
        p2Var.f917a = i8;
        int i9 = p2Var.f920d;
        if (i9 == Integer.MIN_VALUE) {
            i9 = p2Var.f;
        }
        p2Var.f918b = i9;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        j.m mVar;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        t3 t3Var = this.M;
        if (t3Var != null && (mVar = t3Var.f949b) != null) {
            savedState.f717c = mVar.f8786a;
        }
        savedState.f718d = p();
        return savedState;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            this.B = false;
        }
        if (!this.B) {
            boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
            if (actionMasked == 0 && !zOnTouchEvent) {
                this.B = true;
            }
        }
        if (actionMasked != 1 && actionMasked != 3) {
            return true;
        }
        this.B = false;
        return true;
    }

    public final boolean p() {
        m mVar;
        ActionMenuView actionMenuView = this.f693a;
        return (actionMenuView == null || (mVar = actionMenuView.f544t) == null || !mVar.g()) ? false : true;
    }

    public final int q(View view, int i3, int i6, int[] iArr) {
        u3 u3Var = (u3) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) u3Var).leftMargin - iArr[0];
        int iMax = Math.max(0, i7) + i3;
        iArr[0] = Math.max(0, -i7);
        int iJ = j(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax, iJ, iMax + measuredWidth, view.getMeasuredHeight() + iJ);
        return measuredWidth + ((ViewGroup.MarginLayoutParams) u3Var).rightMargin + iMax;
    }

    public final int r(View view, int i3, int i6, int[] iArr) {
        u3 u3Var = (u3) view.getLayoutParams();
        int i7 = ((ViewGroup.MarginLayoutParams) u3Var).rightMargin - iArr[1];
        int iMax = i3 - Math.max(0, i7);
        iArr[1] = Math.max(0, -i7);
        int iJ = j(view, i6);
        int measuredWidth = view.getMeasuredWidth();
        view.layout(iMax - measuredWidth, iJ, iMax, view.getMeasuredHeight() + iJ);
        return iMax - (measuredWidth + ((ViewGroup.MarginLayoutParams) u3Var).leftMargin);
    }

    public final int s(View view, int i3, int i6, int i7, int i8, int[] iArr) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int i9 = marginLayoutParams.leftMargin - iArr[0];
        int i10 = marginLayoutParams.rightMargin - iArr[1];
        int iMax = Math.max(0, i10) + Math.max(0, i9);
        iArr[0] = Math.max(0, -i9);
        iArr[1] = Math.max(0, -i10);
        view.measure(ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + iMax + i6, marginLayoutParams.width), ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin + i8, marginLayoutParams.height));
        return view.getMeasuredWidth() + iMax;
    }

    public void setBackInvokedCallbackEnabled(boolean z4) {
        if (this.S != z4) {
            this.S = z4;
            w();
        }
    }

    public void setCollapseContentDescription(int i3) {
        setCollapseContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setCollapseIcon(int i3) {
        setCollapseIcon(u3.f.t(getContext(), i3));
    }

    public void setCollapsible(boolean z4) {
        this.P = z4;
        requestLayout();
    }

    public void setContentInsetEndWithActions(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f712v) {
            this.f712v = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setContentInsetStartWithNavigation(int i3) {
        if (i3 < 0) {
            i3 = Integer.MIN_VALUE;
        }
        if (i3 != this.f711u) {
            this.f711u = i3;
            if (getNavigationIcon() != null) {
                requestLayout();
            }
        }
    }

    public void setLogo(int i3) {
        setLogo(u3.f.t(getContext(), i3));
    }

    public void setLogoDescription(int i3) {
        setLogoDescription(getContext().getText(i3));
    }

    public void setNavigationContentDescription(int i3) {
        setNavigationContentDescription(i3 != 0 ? getContext().getText(i3) : null);
    }

    public void setNavigationIcon(int i3) {
        setNavigationIcon(u3.f.t(getContext(), i3));
    }

    public void setNavigationOnClickListener(View.OnClickListener onClickListener) {
        g();
        this.f696d.setOnClickListener(onClickListener);
    }

    public void setOnMenuItemClickListener(v3 v3Var) {
        this.I = v3Var;
    }

    public void setOverflowIcon(Drawable drawable) {
        e();
        this.f693a.setOverflowIcon(drawable);
    }

    public void setPopupTheme(int i3) {
        if (this.f702k != i3) {
            this.f702k = i3;
            if (i3 == 0) {
                this.f701j = getContext();
            } else {
                this.f701j = new ContextThemeWrapper(getContext(), i3);
            }
        }
    }

    public void setSubtitle(int i3) {
        setSubtitle(getContext().getText(i3));
    }

    public void setSubtitleTextColor(int i3) {
        setSubtitleTextColor(ColorStateList.valueOf(i3));
    }

    public void setTitle(int i3) {
        setTitle(getContext().getText(i3));
    }

    public void setTitleMarginBottom(int i3) {
        this.f709s = i3;
        requestLayout();
    }

    public void setTitleMarginEnd(int i3) {
        this.f707q = i3;
        requestLayout();
    }

    public void setTitleMarginStart(int i3) {
        this.f706p = i3;
        requestLayout();
    }

    public void setTitleMarginTop(int i3) {
        this.f708r = i3;
        requestLayout();
    }

    public void setTitleTextColor(int i3) {
        setTitleTextColor(ColorStateList.valueOf(i3));
    }

    public final void t(View view, int i3, int i6, int i7, int i8) {
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i3, getPaddingRight() + getPaddingLeft() + marginLayoutParams.leftMargin + marginLayoutParams.rightMargin + i6, marginLayoutParams.width);
        int childMeasureSpec2 = ViewGroup.getChildMeasureSpec(i7, getPaddingBottom() + getPaddingTop() + marginLayoutParams.topMargin + marginLayoutParams.bottomMargin, marginLayoutParams.height);
        int mode = View.MeasureSpec.getMode(childMeasureSpec2);
        if (mode != 1073741824 && i8 >= 0) {
            if (mode != 0) {
                i8 = Math.min(View.MeasureSpec.getSize(childMeasureSpec2), i8);
            }
            childMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(i8, 1073741824);
        }
        view.measure(childMeasureSpec, childMeasureSpec2);
    }

    public final boolean u(View view) {
        return (view == null || view.getParent() != this || view.getVisibility() == 8) ? false : true;
    }

    public final boolean v() {
        m mVar;
        ActionMenuView actionMenuView = this.f693a;
        return (actionMenuView == null || (mVar = actionMenuView.f544t) == null || !mVar.n()) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0023  */
    public final void w() {
        boolean z4;
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        if (Build.VERSION.SDK_INT >= 33) {
            OnBackInvokedDispatcher onBackInvokedDispatcherA = s3.a(this);
            t3 t3Var = this.M;
            int i3 = 0;
            if (t3Var == null || t3Var.f949b == null || onBackInvokedDispatcherA == null) {
                z4 = false;
            } else {
                WeakHashMap weakHashMap = n0.a1.f9068a;
                if (n0.l0.b(this) && this.S) {
                    z4 = true;
                } else {
                    z4 = false;
                }
            }
            if (z4 && this.R == null) {
                if (this.Q == null) {
                    this.Q = s3.b(new r3(this, i3));
                }
                s3.c(onBackInvokedDispatcherA, this.Q);
                this.R = onBackInvokedDispatcherA;
                return;
            }
            if (z4 || (onBackInvokedDispatcher = this.R) == null) {
                return;
            }
            s3.d(onBackInvokedDispatcher, this.Q);
            this.R = null;
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.toolbarStyle);
    }

    @Override // android.view.ViewGroup
    public final ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        Context context = getContext();
        u3 u3Var = new u3(context, attributeSet);
        u3Var.f968a = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, e.a.f8348b);
        u3Var.f968a = typedArrayObtainStyledAttributes.getInt(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        u3Var.f969b = 0;
        return u3Var;
    }

    public void setCollapseContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            c();
        }
        AppCompatImageButton appCompatImageButton = this.f699h;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
        }
    }

    public void setCollapseIcon(Drawable drawable) {
        if (drawable != null) {
            c();
            this.f699h.setImageDrawable(drawable);
        } else {
            AppCompatImageButton appCompatImageButton = this.f699h;
            if (appCompatImageButton != null) {
                appCompatImageButton.setImageDrawable(this.f);
            }
        }
    }

    public void setLogo(Drawable drawable) {
        if (drawable != null) {
            if (this.f697e == null) {
                this.f697e = new AppCompatImageView(getContext());
            }
            if (!o(this.f697e)) {
                b(this.f697e, true);
            }
        } else {
            AppCompatImageView appCompatImageView = this.f697e;
            if (appCompatImageView != null && o(appCompatImageView)) {
                removeView(this.f697e);
                this.E.remove(this.f697e);
            }
        }
        AppCompatImageView appCompatImageView2 = this.f697e;
        if (appCompatImageView2 != null) {
            appCompatImageView2.setImageDrawable(drawable);
        }
    }

    public void setLogoDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence) && this.f697e == null) {
            this.f697e = new AppCompatImageView(getContext());
        }
        AppCompatImageView appCompatImageView = this.f697e;
        if (appCompatImageView != null) {
            appCompatImageView.setContentDescription(charSequence);
        }
    }

    public void setNavigationContentDescription(CharSequence charSequence) {
        if (!TextUtils.isEmpty(charSequence)) {
            g();
        }
        AppCompatImageButton appCompatImageButton = this.f696d;
        if (appCompatImageButton != null) {
            appCompatImageButton.setContentDescription(charSequence);
            no.nordicsemi.android.support.v18.scanner.b.m0(this.f696d, charSequence);
        }
    }

    public void setNavigationIcon(Drawable drawable) {
        if (drawable != null) {
            g();
            if (!o(this.f696d)) {
                b(this.f696d, true);
            }
        } else {
            AppCompatImageButton appCompatImageButton = this.f696d;
            if (appCompatImageButton != null && o(appCompatImageButton)) {
                removeView(this.f696d);
                this.E.remove(this.f696d);
            }
        }
        AppCompatImageButton appCompatImageButton2 = this.f696d;
        if (appCompatImageButton2 != null) {
            appCompatImageButton2.setImageDrawable(drawable);
        }
    }

    public void setSubtitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f695c;
            if (appCompatTextView != null && o(appCompatTextView)) {
                removeView(this.f695c);
                this.E.remove(this.f695c);
            }
        } else {
            if (this.f695c == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f695c = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f695c.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.m;
                if (i3 != 0) {
                    this.f695c.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.A;
                if (colorStateList != null) {
                    this.f695c.setTextColor(colorStateList);
                }
            }
            if (!o(this.f695c)) {
                b(this.f695c, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f695c;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f715y = charSequence;
    }

    public void setSubtitleTextColor(ColorStateList colorStateList) {
        this.A = colorStateList;
        AppCompatTextView appCompatTextView = this.f695c;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public void setTitle(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            AppCompatTextView appCompatTextView = this.f694b;
            if (appCompatTextView != null && o(appCompatTextView)) {
                removeView(this.f694b);
                this.E.remove(this.f694b);
            }
        } else {
            if (this.f694b == null) {
                Context context = getContext();
                AppCompatTextView appCompatTextView2 = new AppCompatTextView(context);
                this.f694b = appCompatTextView2;
                appCompatTextView2.setSingleLine();
                this.f694b.setEllipsize(TextUtils.TruncateAt.END);
                int i3 = this.f703l;
                if (i3 != 0) {
                    this.f694b.setTextAppearance(context, i3);
                }
                ColorStateList colorStateList = this.f716z;
                if (colorStateList != null) {
                    this.f694b.setTextColor(colorStateList);
                }
            }
            if (!o(this.f694b)) {
                b(this.f694b, true);
            }
        }
        AppCompatTextView appCompatTextView3 = this.f694b;
        if (appCompatTextView3 != null) {
            appCompatTextView3.setText(charSequence);
        }
        this.f714x = charSequence;
    }

    public void setTitleTextColor(ColorStateList colorStateList) {
        this.f716z = colorStateList;
        AppCompatTextView appCompatTextView = this.f694b;
        if (appCompatTextView != null) {
            appCompatTextView.setTextColor(colorStateList);
        }
    }

    public Toolbar(Context context, AttributeSet attributeSet, int i3) {
        super(context, attributeSet, i3);
        this.f713w = 8388627;
        this.D = new ArrayList();
        this.E = new ArrayList();
        this.F = new int[2];
        this.G = new n0.r(new r3(this, 1));
        this.H = new ArrayList();
        int i6 = 6;
        this.J = new a2.b(i6, this);
        this.T = new a3.l(i6, this);
        Context context2 = getContext();
        int[] iArr = e.a.A;
        androidx.appcompat.app.u0 u0VarJ = androidx.appcompat.app.u0.J(context2, attributeSet, iArr, i3);
        n0.a1.o(this, context, iArr, attributeSet, (TypedArray) u0VarJ.f423c, i3);
        TypedArray typedArray = (TypedArray) u0VarJ.f423c;
        this.f703l = typedArray.getResourceId(28, 0);
        this.m = typedArray.getResourceId(19, 0);
        this.f713w = typedArray.getInteger(0, 8388627);
        this.f704n = typedArray.getInteger(2, 48);
        int dimensionPixelOffset = typedArray.getDimensionPixelOffset(22, 0);
        dimensionPixelOffset = typedArray.hasValue(27) ? typedArray.getDimensionPixelOffset(27, dimensionPixelOffset) : dimensionPixelOffset;
        this.f709s = dimensionPixelOffset;
        this.f708r = dimensionPixelOffset;
        this.f707q = dimensionPixelOffset;
        this.f706p = dimensionPixelOffset;
        int dimensionPixelOffset2 = typedArray.getDimensionPixelOffset(25, -1);
        if (dimensionPixelOffset2 >= 0) {
            this.f706p = dimensionPixelOffset2;
        }
        int dimensionPixelOffset3 = typedArray.getDimensionPixelOffset(24, -1);
        if (dimensionPixelOffset3 >= 0) {
            this.f707q = dimensionPixelOffset3;
        }
        int dimensionPixelOffset4 = typedArray.getDimensionPixelOffset(26, -1);
        if (dimensionPixelOffset4 >= 0) {
            this.f708r = dimensionPixelOffset4;
        }
        int dimensionPixelOffset5 = typedArray.getDimensionPixelOffset(23, -1);
        if (dimensionPixelOffset5 >= 0) {
            this.f709s = dimensionPixelOffset5;
        }
        this.f705o = typedArray.getDimensionPixelSize(13, -1);
        int dimensionPixelOffset6 = typedArray.getDimensionPixelOffset(9, Integer.MIN_VALUE);
        int dimensionPixelOffset7 = typedArray.getDimensionPixelOffset(5, Integer.MIN_VALUE);
        int dimensionPixelSize = typedArray.getDimensionPixelSize(7, 0);
        int dimensionPixelSize2 = typedArray.getDimensionPixelSize(8, 0);
        d();
        p2 p2Var = this.f710t;
        p2Var.f923h = false;
        if (dimensionPixelSize != Integer.MIN_VALUE) {
            p2Var.f921e = dimensionPixelSize;
            p2Var.f917a = dimensionPixelSize;
        }
        if (dimensionPixelSize2 != Integer.MIN_VALUE) {
            p2Var.f = dimensionPixelSize2;
            p2Var.f918b = dimensionPixelSize2;
        }
        if (dimensionPixelOffset6 != Integer.MIN_VALUE || dimensionPixelOffset7 != Integer.MIN_VALUE) {
            p2Var.a(dimensionPixelOffset6, dimensionPixelOffset7);
        }
        this.f711u = typedArray.getDimensionPixelOffset(10, Integer.MIN_VALUE);
        this.f712v = typedArray.getDimensionPixelOffset(6, Integer.MIN_VALUE);
        this.f = u0VarJ.y(4);
        this.f698g = typedArray.getText(3);
        CharSequence text = typedArray.getText(21);
        if (!TextUtils.isEmpty(text)) {
            setTitle(text);
        }
        CharSequence text2 = typedArray.getText(18);
        if (!TextUtils.isEmpty(text2)) {
            setSubtitle(text2);
        }
        this.f701j = getContext();
        setPopupTheme(typedArray.getResourceId(17, 0));
        Drawable drawableY = u0VarJ.y(16);
        if (drawableY != null) {
            setNavigationIcon(drawableY);
        }
        CharSequence text3 = typedArray.getText(15);
        if (!TextUtils.isEmpty(text3)) {
            setNavigationContentDescription(text3);
        }
        Drawable drawableY2 = u0VarJ.y(11);
        if (drawableY2 != null) {
            setLogo(drawableY2);
        }
        CharSequence text4 = typedArray.getText(12);
        if (!TextUtils.isEmpty(text4)) {
            setLogoDescription(text4);
        }
        if (typedArray.hasValue(29)) {
            setTitleTextColor(u0VarJ.x(29));
        }
        if (typedArray.hasValue(20)) {
            setSubtitleTextColor(u0VarJ.x(20));
        }
        if (typedArray.hasValue(14)) {
            m(typedArray.getResourceId(14, 0));
        }
        u0VarJ.L();
    }
}
