package com.google.android.material.search;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.TypedArray;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.t2;
import androidx.appcompat.widget.v3;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.TouchObserverFrameLayout;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.g2;
import n0.i0;
import n0.o0;

/* JADX INFO: loaded from: classes.dex */
public class SearchView extends FrameLayout implements y.a {
    public static final /* synthetic */ int A = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final View f4682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ClippableRoundedCornerLayout f4683b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final View f4684c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final View f4685d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final FrameLayout f4686e;
    public final FrameLayout f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final MaterialToolbar f4687g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Toolbar f4688h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final TextView f4689i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final EditText f4690j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final ImageButton f4691k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final View f4692l;
    public final TouchObserverFrameLayout m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f4693n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f4694o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n4.a f4695p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final LinkedHashSet f4696q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SearchBar f4697r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f4698s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f4699t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4700u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f4701v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f4702w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4703x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public TransitionState f4704y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public HashMap f4705z;

    public static class Behavior extends y.b {
        public Behavior() {
        }

        @Override // y.b
        public final boolean d(CoordinatorLayout coordinatorLayout, View view, View view2) {
            SearchView searchView = (SearchView) view;
            if (searchView.f4697r != null || !(view2 instanceof SearchBar)) {
                return false;
            }
            searchView.setupWithSearchBar((SearchBar) view2);
            return false;
        }

        public Behavior(Context context, AttributeSet attributeSet) {
        }
    }

    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new i();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f4706c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f4707d;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f4706c = parcel.readString();
            this.f4707d = parcel.readInt();
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public final void writeToParcel(Parcel parcel, int i3) {
            super.writeToParcel(parcel, i3);
            parcel.writeString(this.f4706c);
            parcel.writeInt(this.f4707d);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class TransitionState {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final TransitionState f4708a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final TransitionState f4709b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final TransitionState f4710c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final TransitionState f4711d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ TransitionState[] f4712e;

        static {
            TransitionState transitionState = new TransitionState("HIDING", 0);
            f4708a = transitionState;
            TransitionState transitionState2 = new TransitionState("HIDDEN", 1);
            f4709b = transitionState2;
            TransitionState transitionState3 = new TransitionState("SHOWING", 2);
            f4710c = transitionState3;
            TransitionState transitionState4 = new TransitionState("SHOWN", 3);
            f4711d = transitionState4;
            f4712e = new TransitionState[]{transitionState, transitionState2, transitionState3, transitionState4};
        }

        public static TransitionState valueOf(String str) {
            return (TransitionState) Enum.valueOf(TransitionState.class, str);
        }

        public static TransitionState[] values() {
            return (TransitionState[]) f4712e.clone();
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    public static /* synthetic */ void a(SearchView searchView, g2 g2Var) {
        int iD = g2Var.d();
        searchView.setUpStatusBarSpacer(iD);
        if (searchView.f4703x) {
            return;
        }
        searchView.setStatusBarSpacerEnabledInternal(iD > 0);
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:12:0x001b  */
    private Window getActivityWindow() {
        Activity activity;
        for (Context context = getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                activity = (Activity) context;
                if (activity == null) {
                    return null;
                }
                return activity.getWindow();
            }
        }
        activity = null;
        if (activity == null) {
            return null;
        }
        return activity.getWindow();
    }

    private float getOverlayElevation() {
        SearchBar searchBar = this.f4697r;
        return searchBar != null ? searchBar.getCompatElevation() : getResources().getDimension(R.dimen.m3_searchview_elevation);
    }

    private int getStatusBarHeight() {
        int identifier = getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            return getResources().getDimensionPixelSize(identifier);
        }
        return 0;
    }

    private void setStatusBarSpacerEnabledInternal(boolean z4) {
        this.f4685d.setVisibility(z4 ? 0 : 8);
    }

    private void setUpBackgroundViewElevationOverlay(float f) {
        View view;
        n4.a aVar = this.f4695p;
        if (aVar == null || (view = this.f4684c) == null) {
            return;
        }
        view.setBackgroundColor(aVar.a(aVar.f9269d, f));
    }

    private void setUpHeaderLayout(int i3) {
        if (i3 != -1) {
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
            FrameLayout frameLayout = this.f4686e;
            frameLayout.addView(layoutInflaterFrom.inflate(i3, (ViewGroup) frameLayout, false));
            frameLayout.setVisibility(0);
        }
    }

    private void setUpStatusBarSpacer(int i3) {
        View view = this.f4685d;
        if (view.getLayoutParams().height != i3) {
            view.getLayoutParams().height = i3;
            view.requestLayout();
        }
    }

    @Override // android.view.ViewGroup
    public final void addView(View view, int i3, ViewGroup.LayoutParams layoutParams) {
        if (this.f4693n) {
            this.m.addView(view, i3, layoutParams);
        } else {
            super.addView(view, i3, layoutParams);
        }
    }

    public final void b() {
        this.f4690j.post(new h(this, 1));
    }

    public final boolean c() {
        return this.f4698s == 48;
    }

    public final void d() {
        if (this.f4701v) {
            this.f4690j.postDelayed(new h(this, 0), 100L);
        }
    }

    public final void e(ViewGroup viewGroup, boolean z4) {
        for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
            View childAt = viewGroup.getChildAt(i3);
            if (childAt != this) {
                if (childAt.findViewById(this.f4683b.getId()) != null) {
                    e((ViewGroup) childAt, z4);
                } else if (z4) {
                    this.f4705z.put(childAt, Integer.valueOf(childAt.getImportantForAccessibility()));
                    WeakHashMap weakHashMap = a1.f9068a;
                    i0.s(childAt, 4);
                } else {
                    HashMap map = this.f4705z;
                    if (map != null && map.containsKey(childAt)) {
                        int iIntValue = ((Integer) this.f4705z.get(childAt)).intValue();
                        WeakHashMap weakHashMap2 = a1.f9068a;
                        i0.s(childAt, iIntValue);
                    }
                }
            }
        }
    }

    public final void f() {
        ImageButton imageButtonI = d0.i(this.f4687g);
        if (imageButtonI == null) {
            return;
        }
        int i3 = this.f4683b.getVisibility() == 0 ? 1 : 0;
        Drawable drawableR = m2.a.R(imageButtonI.getDrawable());
        if (drawableR instanceof g.a) {
            g.a aVar = (g.a) drawableR;
            float f = i3;
            if (aVar.f8455i != f) {
                aVar.f8455i = f;
                aVar.invalidateSelf();
            }
        }
        if (drawableR instanceof com.google.android.material.internal.e) {
            ((com.google.android.material.internal.e) drawableR).a(i3);
        }
    }

    @Override // y.a
    public y.b getBehavior() {
        return new Behavior();
    }

    public TransitionState getCurrentTransitionState() {
        return this.f4704y;
    }

    public EditText getEditText() {
        return this.f4690j;
    }

    public CharSequence getHint() {
        return this.f4690j.getHint();
    }

    public TextView getSearchPrefix() {
        return this.f4689i;
    }

    public CharSequence getSearchPrefixText() {
        return this.f4689i.getText();
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public int getSoftInputMode() {
        return this.f4698s;
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public Editable getText() {
        return this.f4690j.getText();
    }

    public Toolbar getToolbar() {
        return this.f4687g;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        no.nordicsemi.android.support.v18.scanner.b.l0(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        Window activityWindow = getActivityWindow();
        if (activityWindow != null) {
            this.f4698s = activityWindow.getAttributes().softInputMode;
        }
    }

    @Override // android.view.View
    public final void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f1527a);
        setText(savedState.f4706c);
        setVisible(savedState.f4707d == 0);
    }

    @Override // android.view.View
    public final Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        Editable text = getText();
        savedState.f4706c = text == null ? null : text.toString();
        savedState.f4707d = this.f4683b.getVisibility();
        return savedState;
    }

    public void setAnimatedNavigationIcon(boolean z4) {
        this.f4699t = z4;
    }

    public void setAutoShowKeyboard(boolean z4) {
        this.f4701v = z4;
    }

    @Override // android.view.View
    public void setElevation(float f) {
        super.setElevation(f);
        setUpBackgroundViewElevationOverlay(f);
    }

    public void setHint(CharSequence charSequence) {
        this.f4690j.setHint(charSequence);
    }

    public void setMenuItemsAnimated(boolean z4) {
        this.f4700u = z4;
    }

    public void setModalForAccessibility(boolean z4) {
        ViewGroup viewGroup = (ViewGroup) getRootView();
        if (z4) {
            this.f4705z = new HashMap(viewGroup.getChildCount());
        }
        e(viewGroup, z4);
        if (z4) {
            return;
        }
        this.f4705z = null;
    }

    public void setOnMenuItemClickListener(v3 v3Var) {
        this.f4687g.setOnMenuItemClickListener(v3Var);
    }

    public void setSearchPrefixText(CharSequence charSequence) {
        TextView textView = this.f4689i;
        textView.setText(charSequence);
        textView.setVisibility(TextUtils.isEmpty(charSequence) ? 8 : 0);
    }

    public void setStatusBarSpacerEnabled(boolean z4) {
        this.f4703x = true;
        setStatusBarSpacerEnabledInternal(z4);
    }

    @SuppressLint({"KotlinPropertyAccess"})
    public void setText(CharSequence charSequence) {
        this.f4690j.setText(charSequence);
    }

    public void setToolbarTouchscreenBlocksFocus(boolean z4) {
        this.f4687g.setTouchscreenBlocksFocus(z4);
    }

    public void setTransitionState(TransitionState transitionState) {
        if (this.f4704y.equals(transitionState)) {
            return;
        }
        this.f4704y = transitionState;
        Iterator it = new LinkedHashSet(this.f4696q).iterator();
        if (it.hasNext()) {
            throw a3.n.d(it);
        }
    }

    public void setUseWindowInsetsController(boolean z4) {
        this.f4702w = z4;
    }

    public void setVisible(boolean z4) {
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = this.f4683b;
        boolean z6 = clippableRoundedCornerLayout.getVisibility() == 0;
        clippableRoundedCornerLayout.setVisibility(z4 ? 0 : 8);
        f();
        if (z6 != z4) {
            setModalForAccessibility(z4);
        }
        setTransitionState(z4 ? TransitionState.f4711d : TransitionState.f4709b);
    }

    public void setupWithSearchBar(SearchBar searchBar) {
        this.f4697r = searchBar;
        this.f4694o.m = searchBar;
        if (searchBar != null) {
            searchBar.setOnClickListener(new e(this, 0));
        }
        MaterialToolbar materialToolbar = this.f4687g;
        if (materialToolbar != null && !(m2.a.R(materialToolbar.getNavigationIcon()) instanceof g.a)) {
            if (this.f4697r == null) {
                materialToolbar.setNavigationIcon(R.drawable.ic_arrow_back_black_24);
            } else {
                Drawable drawableMutate = u3.f.t(getContext(), R.drawable.ic_arrow_back_black_24).mutate();
                if (materialToolbar.getNavigationIconTint() != null) {
                    f0.b.g(drawableMutate, materialToolbar.getNavigationIconTint().intValue());
                }
                materialToolbar.setNavigationIcon(new com.google.android.material.internal.e(this.f4697r.getNavigationIcon(), drawableMutate));
                f();
            }
        }
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.materialSearchViewStyle);
    }

    public void setHint(int i3) {
        this.f4690j.setHint(i3);
    }

    public void setText(int i3) {
        this.f4690j.setText(i3);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i3) {
        super(d5.a.a(context, attributeSet, i3, R.style.Widget_Material3_SearchView), attributeSet, i3);
        this.f4696q = new LinkedHashSet();
        this.f4698s = 16;
        this.f4704y = TransitionState.f4709b;
        Context context2 = getContext();
        TypedArray typedArrayM = d0.m(context2, attributeSet, z3.a.U, i3, R.style.Widget_Material3_SearchView, new int[0]);
        int resourceId = typedArrayM.getResourceId(14, -1);
        int resourceId2 = typedArrayM.getResourceId(0, -1);
        String string = typedArrayM.getString(3);
        String string2 = typedArrayM.getString(4);
        String string3 = typedArrayM.getString(22);
        boolean z4 = typedArrayM.getBoolean(25, false);
        this.f4699t = typedArrayM.getBoolean(8, true);
        this.f4700u = typedArrayM.getBoolean(7, true);
        boolean z6 = typedArrayM.getBoolean(15, false);
        this.f4701v = typedArrayM.getBoolean(9, true);
        typedArrayM.recycle();
        LayoutInflater.from(context2).inflate(R.layout.mtrl_search_view, this);
        this.f4693n = true;
        this.f4682a = findViewById(R.id.search_view_scrim);
        ClippableRoundedCornerLayout clippableRoundedCornerLayout = (ClippableRoundedCornerLayout) findViewById(R.id.search_view_root);
        this.f4683b = clippableRoundedCornerLayout;
        this.f4684c = findViewById(R.id.search_view_background);
        View viewFindViewById = findViewById(R.id.search_view_status_bar_spacer);
        this.f4685d = viewFindViewById;
        this.f4686e = (FrameLayout) findViewById(R.id.search_view_header_container);
        this.f = (FrameLayout) findViewById(R.id.search_view_toolbar_container);
        MaterialToolbar materialToolbar = (MaterialToolbar) findViewById(R.id.search_view_toolbar);
        this.f4687g = materialToolbar;
        this.f4688h = (Toolbar) findViewById(R.id.search_view_dummy_toolbar);
        this.f4689i = (TextView) findViewById(R.id.search_view_search_prefix);
        EditText editText = (EditText) findViewById(R.id.search_view_edit_text);
        this.f4690j = editText;
        ImageButton imageButton = (ImageButton) findViewById(R.id.search_view_clear_button);
        this.f4691k = imageButton;
        View viewFindViewById2 = findViewById(R.id.search_view_divider);
        this.f4692l = viewFindViewById2;
        TouchObserverFrameLayout touchObserverFrameLayout = (TouchObserverFrameLayout) findViewById(R.id.search_view_content_container);
        this.m = touchObserverFrameLayout;
        this.f4694o = new q(this);
        this.f4695p = new n4.a(context2);
        clippableRoundedCornerLayout.setOnTouchListener(new f());
        setUpBackgroundViewElevationOverlay(getOverlayElevation());
        setUpHeaderLayout(resourceId);
        setSearchPrefixText(string3);
        if (resourceId2 != -1) {
            editText.setTextAppearance(resourceId2);
        }
        editText.setText(string);
        editText.setHint(string2);
        if (z6) {
            materialToolbar.setNavigationIcon((Drawable) null);
        } else {
            materialToolbar.setNavigationOnClickListener(new e(this, 1));
            if (z4) {
                g.a aVar = new g.a(getContext());
                int iP = u3.f.p(this, R.attr.colorOnSurface);
                Paint paint = aVar.f8448a;
                if (iP != paint.getColor()) {
                    paint.setColor(iP);
                    aVar.invalidateSelf();
                }
                materialToolbar.setNavigationIcon(aVar);
            }
        }
        imageButton.setOnClickListener(new e(this, 2));
        editText.addTextChangedListener(new t2(this, 1));
        touchObserverFrameLayout.setOnTouchListener(new g(0, this));
        d0.e(materialToolbar, new d(this));
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewFindViewById2.getLayoutParams();
        com.jieli.bluetooth.impl.callback.g gVar = new com.jieli.bluetooth.impl.callback.g(marginLayoutParams, marginLayoutParams.leftMargin, marginLayoutParams.rightMargin, 2);
        WeakHashMap weakHashMap = a1.f9068a;
        o0.u(viewFindViewById2, gVar);
        setUpStatusBarSpacer(getStatusBarHeight());
        o0.u(viewFindViewById, new d(this));
    }
}
