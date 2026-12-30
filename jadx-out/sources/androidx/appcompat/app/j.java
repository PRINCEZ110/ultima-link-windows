package androidx.appcompat.app;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.yscoco.kanha.R;
import java.lang.reflect.InvocationTargetException;
import java.util.WeakHashMap;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
public final class j extends androidx.activity.h implements DialogInterface, m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public g0 f367c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final h0 f368d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f369e;

    /* JADX WARN: Type inference failed for: r2v2, types: [androidx.appcompat.app.h0] */
    public j(ContextThemeWrapper contextThemeWrapper, int i3) {
        int i6;
        int iD = d(contextThemeWrapper, i3);
        if (iD == 0) {
            TypedValue typedValue = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue, true);
            i6 = typedValue.resourceId;
        } else {
            i6 = iD;
        }
        super(contextThemeWrapper, i6);
        this.f368d = new n0.n() { // from class: androidx.appcompat.app.h0
            @Override // n0.n
            public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                return this.f360a.f(keyEvent);
            }
        };
        q qVarB = b();
        if (iD == 0) {
            TypedValue typedValue2 = new TypedValue();
            contextThemeWrapper.getTheme().resolveAttribute(R.attr.dialogTheme, typedValue2, true);
            iD = typedValue2.resourceId;
        }
        ((g0) qVarB).T = iD;
        qVarB.d();
        this.f369e = new h(getContext(), this, getWindow());
    }

    public static int d(Context context, int i3) {
        if (((i3 >>> 24) & 255) >= 1) {
            return i3;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        return typedValue.resourceId;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        g0 g0Var = (g0) b();
        g0Var.y();
        ((ViewGroup) g0Var.A.findViewById(android.R.id.content)).addView(view, layoutParams);
        g0Var.m.a(g0Var.f325l.getCallback());
    }

    public final q b() {
        if (this.f367c == null) {
            m0 m0Var = q.f391a;
            this.f367c = new g0(getContext(), getWindow(), this, this);
        }
        return this.f367c;
    }

    public final void c(Bundle bundle) {
        b().a();
        super.onCreate(bundle);
        b().d();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void dismiss() {
        super.dismiss();
        b().e();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return no.nordicsemi.android.support.v18.scanner.b.z(this.f368d, getWindow().getDecorView(), this, keyEvent);
    }

    public final void e(CharSequence charSequence) {
        super.setTitle(charSequence);
        b().n(charSequence);
    }

    public final boolean f(KeyEvent keyEvent) {
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.app.Dialog
    public final View findViewById(int i3) throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        g0 g0Var = (g0) b();
        g0Var.y();
        return g0Var.f325l.findViewById(i3);
    }

    @Override // android.app.Dialog
    public final void invalidateOptionsMenu() {
        b().b();
    }

    @Override // androidx.activity.h, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        int i3;
        ListAdapter listAdapter;
        View viewFindViewById;
        c(bundle);
        h hVar = this.f369e;
        hVar.f340b.setContentView(hVar.f353q);
        Context context = hVar.f339a;
        Window window = hVar.f341c;
        View viewFindViewById2 = window.findViewById(R.id.parentPanel);
        View viewFindViewById3 = viewFindViewById2.findViewById(R.id.topPanel);
        View viewFindViewById4 = viewFindViewById2.findViewById(R.id.contentPanel);
        View viewFindViewById5 = viewFindViewById2.findViewById(R.id.buttonPanel);
        ViewGroup viewGroup = (ViewGroup) viewFindViewById2.findViewById(R.id.customPanel);
        window.setFlags(131072, 131072);
        viewGroup.setVisibility(8);
        View viewFindViewById6 = viewGroup.findViewById(R.id.topPanel);
        View viewFindViewById7 = viewGroup.findViewById(R.id.contentPanel);
        View viewFindViewById8 = viewGroup.findViewById(R.id.buttonPanel);
        ViewGroup viewGroupA = h.a(viewFindViewById6, viewFindViewById3);
        ViewGroup viewGroupA2 = h.a(viewFindViewById7, viewFindViewById4);
        ViewGroup viewGroupA3 = h.a(viewFindViewById8, viewFindViewById5);
        NestedScrollView nestedScrollView = (NestedScrollView) window.findViewById(R.id.scrollView);
        hVar.f346i = nestedScrollView;
        nestedScrollView.setFocusable(false);
        hVar.f346i.setNestedScrollingEnabled(false);
        TextView textView = (TextView) viewGroupA2.findViewById(android.R.id.message);
        hVar.m = textView;
        if (textView != null) {
            textView.setVisibility(8);
            hVar.f346i.removeView(hVar.m);
            if (hVar.f343e != null) {
                ViewGroup viewGroup2 = (ViewGroup) hVar.f346i.getParent();
                int iIndexOfChild = viewGroup2.indexOfChild(hVar.f346i);
                viewGroup2.removeViewAt(iIndexOfChild);
                viewGroup2.addView(hVar.f343e, iIndexOfChild, new ViewGroup.LayoutParams(-1, -1));
            } else {
                viewGroupA2.setVisibility(8);
            }
        }
        Button button = (Button) viewGroupA3.findViewById(android.R.id.button1);
        hVar.f = button;
        c cVar = hVar.f359w;
        button.setOnClickListener(cVar);
        if (TextUtils.isEmpty(null)) {
            hVar.f.setVisibility(8);
            i3 = 0;
        } else {
            hVar.f.setText((CharSequence) null);
            hVar.f.setVisibility(0);
            i3 = 1;
        }
        Button button2 = (Button) viewGroupA3.findViewById(android.R.id.button2);
        hVar.f344g = button2;
        button2.setOnClickListener(cVar);
        if (TextUtils.isEmpty(null)) {
            hVar.f344g.setVisibility(8);
        } else {
            hVar.f344g.setText((CharSequence) null);
            hVar.f344g.setVisibility(0);
            i3 |= 2;
        }
        Button button3 = (Button) viewGroupA3.findViewById(android.R.id.button3);
        hVar.f345h = button3;
        button3.setOnClickListener(cVar);
        if (TextUtils.isEmpty(null)) {
            hVar.f345h.setVisibility(8);
        } else {
            hVar.f345h.setText((CharSequence) null);
            hVar.f345h.setVisibility(0);
            i3 |= 4;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogCenterButtons, typedValue, true);
        if (typedValue.data != 0) {
            if (i3 == 1) {
                Button button4 = hVar.f;
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) button4.getLayoutParams();
                layoutParams.gravity = 1;
                layoutParams.weight = 0.5f;
                button4.setLayoutParams(layoutParams);
            } else if (i3 == 2) {
                Button button5 = hVar.f344g;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) button5.getLayoutParams();
                layoutParams2.gravity = 1;
                layoutParams2.weight = 0.5f;
                button5.setLayoutParams(layoutParams2);
            } else if (i3 == 4) {
                Button button6 = hVar.f345h;
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) button6.getLayoutParams();
                layoutParams3.gravity = 1;
                layoutParams3.weight = 0.5f;
                button6.setLayoutParams(layoutParams3);
            }
        }
        if (i3 == 0) {
            viewGroupA3.setVisibility(8);
        }
        if (hVar.f350n != null) {
            viewGroupA.addView(hVar.f350n, 0, new ViewGroup.LayoutParams(-1, -2));
            window.findViewById(R.id.title_template).setVisibility(8);
        } else {
            hVar.f348k = (ImageView) window.findViewById(android.R.id.icon);
            if (TextUtils.isEmpty(hVar.f342d) || !hVar.f357u) {
                window.findViewById(R.id.title_template).setVisibility(8);
                hVar.f348k.setVisibility(8);
                viewGroupA.setVisibility(8);
            } else {
                TextView textView2 = (TextView) window.findViewById(R.id.alertTitle);
                hVar.f349l = textView2;
                textView2.setText(hVar.f342d);
                Drawable drawable = hVar.f347j;
                if (drawable != null) {
                    hVar.f348k.setImageDrawable(drawable);
                } else {
                    hVar.f349l.setPadding(hVar.f348k.getPaddingLeft(), hVar.f348k.getPaddingTop(), hVar.f348k.getPaddingRight(), hVar.f348k.getPaddingBottom());
                    hVar.f348k.setVisibility(8);
                }
            }
        }
        boolean z4 = viewGroup.getVisibility() != 8;
        int i6 = (viewGroupA == null || viewGroupA.getVisibility() == 8) ? 0 : 1;
        boolean z6 = viewGroupA3.getVisibility() != 8;
        if (!z6 && (viewFindViewById = viewGroupA2.findViewById(R.id.textSpacerNoButtons)) != null) {
            viewFindViewById.setVisibility(0);
        }
        if (i6 != 0) {
            NestedScrollView nestedScrollView2 = hVar.f346i;
            if (nestedScrollView2 != null) {
                nestedScrollView2.setClipToPadding(true);
            }
            View viewFindViewById9 = hVar.f343e != null ? viewGroupA.findViewById(R.id.titleDividerNoCustom) : null;
            if (viewFindViewById9 != null) {
                viewFindViewById9.setVisibility(0);
            }
        } else {
            View viewFindViewById10 = viewGroupA2.findViewById(R.id.textSpacerNoTitle);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
        }
        AlertController$RecycleListView alertController$RecycleListView = hVar.f343e;
        if (alertController$RecycleListView != null && (!z6 || i6 == 0)) {
            alertController$RecycleListView.setPadding(alertController$RecycleListView.getPaddingLeft(), i6 != 0 ? alertController$RecycleListView.getPaddingTop() : alertController$RecycleListView.f270a, alertController$RecycleListView.getPaddingRight(), z6 ? alertController$RecycleListView.getPaddingBottom() : alertController$RecycleListView.f271b);
        }
        if (!z4) {
            View view = hVar.f343e;
            if (view == null) {
                view = hVar.f346i;
            }
            if (view != null) {
                int i7 = z6 ? 2 : 0;
                View viewFindViewById11 = window.findViewById(R.id.scrollIndicatorUp);
                View viewFindViewById12 = window.findViewById(R.id.scrollIndicatorDown);
                WeakHashMap weakHashMap = a1.f9068a;
                n0.p0.d(view, i6 | i7, 3);
                if (viewFindViewById11 != null) {
                    viewGroupA2.removeView(viewFindViewById11);
                }
                if (viewFindViewById12 != null) {
                    viewGroupA2.removeView(viewFindViewById12);
                }
            }
        }
        AlertController$RecycleListView alertController$RecycleListView2 = hVar.f343e;
        if (alertController$RecycleListView2 == null || (listAdapter = hVar.f351o) == null) {
            return;
        }
        alertController$RecycleListView2.setAdapter(listAdapter);
        int i8 = hVar.f352p;
        if (i8 > -1) {
            alertController$RecycleListView2.setItemChecked(i8, true);
            alertController$RecycleListView2.setSelection(i8);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f369e.f346i;
        if (nestedScrollView == null || !nestedScrollView.h(keyEvent)) {
            return super.onKeyDown(i3, keyEvent);
        }
        return true;
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i3, KeyEvent keyEvent) {
        NestedScrollView nestedScrollView = this.f369e.f346i;
        if (nestedScrollView == null || !nestedScrollView.h(keyEvent)) {
            return super.onKeyUp(i3, keyEvent);
        }
        return true;
    }

    @Override // androidx.activity.h, android.app.Dialog
    public final void onStop() throws IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        super.onStop();
        g0 g0Var = (g0) b();
        g0Var.C();
        a aVar = g0Var.f327o;
        if (aVar != null) {
            aVar.m(false);
        }
    }

    @Override // androidx.appcompat.app.m
    public final i.b onWindowStartingSupportActionMode(i.a aVar) {
        return null;
    }

    @Override // android.app.Dialog
    public final void setContentView(int i3) {
        b().h(i3);
    }

    @Override // android.app.Dialog
    public final void setTitle(int i3) {
        super.setTitle(i3);
        b().n(getContext().getString(i3));
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        b().i(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        b().l(view, layoutParams);
    }

    @Override // android.app.Dialog
    public final void setTitle(CharSequence charSequence) {
        e(charSequence);
        h hVar = this.f369e;
        hVar.f342d = charSequence;
        TextView textView = hVar.f349l;
        if (textView != null) {
            textView.setText(charSequence);
        }
    }

    @Override // androidx.appcompat.app.m
    public final void onSupportActionModeFinished(i.b bVar) {
    }

    @Override // androidx.appcompat.app.m
    public final void onSupportActionModeStarted(i.b bVar) {
    }
}
