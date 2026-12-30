package com.google.android.material.search;

import android.animation.AnimatorSet;
import android.view.Menu;
import android.view.View;
import android.widget.EditText;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import com.google.android.material.internal.ClippableRoundedCornerLayout;
import com.google.android.material.internal.d0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f4719b;

    public /* synthetic */ e(SearchView searchView, int i3) {
        this.f4718a = i3;
        this.f4719b = searchView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f4718a) {
            case 0:
                SearchView searchView = this.f4719b;
                if (!searchView.f4704y.equals(SearchView.TransitionState.f4711d)) {
                    SearchView.TransitionState transitionState = searchView.f4704y;
                    SearchView.TransitionState transitionState2 = SearchView.TransitionState.f4710c;
                    if (!transitionState.equals(transitionState2)) {
                        final q qVar = searchView.f4694o;
                        SearchView searchView2 = qVar.f4735a;
                        ClippableRoundedCornerLayout clippableRoundedCornerLayout = qVar.f4737c;
                        if (qVar.m != null) {
                            EditText editText = qVar.f4742i;
                            if (searchView2.c()) {
                                searchView2.d();
                            }
                            searchView2.setTransitionState(transitionState2);
                            Toolbar toolbar = qVar.f4740g;
                            Menu menu = toolbar.getMenu();
                            if (menu != null) {
                                menu.clear();
                            }
                            if (qVar.m.getMenuResId() == -1 || !searchView2.f4700u) {
                                toolbar.setVisibility(8);
                            } else {
                                toolbar.m(qVar.m.getMenuResId());
                                ActionMenuView actionMenuViewG = d0.g(toolbar);
                                if (actionMenuViewG != null) {
                                    for (int i3 = 0; i3 < actionMenuViewG.getChildCount(); i3++) {
                                        View childAt = actionMenuViewG.getChildAt(i3);
                                        childAt.setClickable(false);
                                        childAt.setFocusable(false);
                                        childAt.setFocusableInTouchMode(false);
                                    }
                                }
                                toolbar.setVisibility(0);
                            }
                            editText.setText(qVar.m.getText());
                            editText.setSelection(editText.getText().length());
                            clippableRoundedCornerLayout.setVisibility(4);
                            final int i6 = 0;
                            clippableRoundedCornerLayout.post(new Runnable() { // from class: com.google.android.material.search.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i6) {
                                        case 0:
                                            q qVar2 = qVar;
                                            AnimatorSet animatorSetC = qVar2.c(true);
                                            animatorSetC.addListener(new m(qVar2));
                                            animatorSetC.start();
                                            break;
                                        default:
                                            q qVar3 = qVar;
                                            ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = qVar3.f4737c;
                                            clippableRoundedCornerLayout2.setTranslationY(clippableRoundedCornerLayout2.getHeight());
                                            AnimatorSet animatorSetG = qVar3.g(true);
                                            animatorSetG.addListener(new o(qVar3));
                                            animatorSetG.start();
                                            break;
                                    }
                                }
                            });
                        } else {
                            if (searchView2.c()) {
                                searchView2.postDelayed(new h(searchView2, 2), 150L);
                            }
                            clippableRoundedCornerLayout.setVisibility(4);
                            final int i7 = 1;
                            clippableRoundedCornerLayout.post(new Runnable() { // from class: com.google.android.material.search.l
                                @Override // java.lang.Runnable
                                public final void run() {
                                    switch (i7) {
                                        case 0:
                                            q qVar2 = qVar;
                                            AnimatorSet animatorSetC = qVar2.c(true);
                                            animatorSetC.addListener(new m(qVar2));
                                            animatorSetC.start();
                                            break;
                                        default:
                                            q qVar3 = qVar;
                                            ClippableRoundedCornerLayout clippableRoundedCornerLayout2 = qVar3.f4737c;
                                            clippableRoundedCornerLayout2.setTranslationY(clippableRoundedCornerLayout2.getHeight());
                                            AnimatorSet animatorSetG = qVar3.g(true);
                                            animatorSetG.addListener(new o(qVar3));
                                            animatorSetG.start();
                                            break;
                                    }
                                }
                            });
                        }
                        searchView.setModalForAccessibility(true);
                        break;
                    }
                }
                break;
            case 1:
                SearchView searchView3 = this.f4719b;
                if (!searchView3.f4704y.equals(SearchView.TransitionState.f4709b) && !searchView3.f4704y.equals(SearchView.TransitionState.f4708a)) {
                    q qVar2 = searchView3.f4694o;
                    SearchView searchView4 = qVar2.f4735a;
                    if (qVar2.m != null) {
                        if (searchView4.c()) {
                            searchView4.b();
                        }
                        AnimatorSet animatorSetC = qVar2.c(false);
                        animatorSetC.addListener(new n(qVar2));
                        animatorSetC.start();
                    } else {
                        if (searchView4.c()) {
                            searchView4.b();
                        }
                        AnimatorSet animatorSetG = qVar2.g(false);
                        animatorSetG.addListener(new p(qVar2));
                        animatorSetG.start();
                    }
                    searchView3.setModalForAccessibility(false);
                    break;
                }
                break;
            default:
                SearchView searchView5 = this.f4719b;
                searchView5.f4690j.setText("");
                searchView5.d();
                break;
        }
    }
}
