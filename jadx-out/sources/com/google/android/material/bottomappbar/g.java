package com.google.android.material.bottomappbar;

import android.graphics.Rect;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.internal.d0;
import com.yscoco.kanha.R;

/* JADX INFO: loaded from: classes.dex */
public final class g implements View.OnLayoutChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ BottomAppBar.Behavior f4062a;

    public g(BottomAppBar.Behavior behavior) {
        this.f4062a = behavior;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i3, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        BottomAppBar.Behavior behavior = this.f4062a;
        Rect rect = behavior.f4042j;
        BottomAppBar bottomAppBar = (BottomAppBar) behavior.f4043k.get();
        if (bottomAppBar != null) {
            int i13 = bottomAppBar.f4028f0;
            if ((view instanceof FloatingActionButton) || (view instanceof ExtendedFloatingActionButton)) {
                int height = view.getHeight();
                if (view instanceof FloatingActionButton) {
                    FloatingActionButton floatingActionButton = (FloatingActionButton) view;
                    rect.set(0, 0, floatingActionButton.getMeasuredWidth(), floatingActionButton.getMeasuredHeight());
                    floatingActionButton.j(rect);
                    int iHeight = rect.height();
                    bottomAppBar.J(iHeight);
                    bottomAppBar.setFabCornerSize(floatingActionButton.getShapeAppearanceModel().f10972e.a(new RectF(rect)));
                    height = iHeight;
                }
                y.e eVar = (y.e) view.getLayoutParams();
                if (behavior.f4044l == 0) {
                    if (bottomAppBar.f4027e0 == 1) {
                        ((ViewGroup.MarginLayoutParams) eVar).bottomMargin = bottomAppBar.getBottomInset() + (bottomAppBar.getResources().getDimensionPixelOffset(R.dimen.mtrl_bottomappbar_fab_bottom_margin) - ((view.getMeasuredHeight() - height) / 2));
                    }
                    ((ViewGroup.MarginLayoutParams) eVar).leftMargin = bottomAppBar.getLeftInset();
                    ((ViewGroup.MarginLayoutParams) eVar).rightMargin = bottomAppBar.getRightInset();
                    if (d0.l(view)) {
                        ((ViewGroup.MarginLayoutParams) eVar).leftMargin += i13;
                    } else {
                        ((ViewGroup.MarginLayoutParams) eVar).rightMargin += i13;
                    }
                }
                int i14 = BottomAppBar.f4022v0;
                bottomAppBar.I();
                return;
            }
        }
        view.removeOnLayoutChangeListener(this);
    }
}
