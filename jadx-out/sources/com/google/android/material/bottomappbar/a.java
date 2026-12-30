package com.google.android.material.bottomappbar;

import android.view.View;
import android.view.inputmethod.InputMethodManager;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4047a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f4048b;

    public /* synthetic */ a(View view, int i3) {
        this.f4047a = i3;
        this.f4048b = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i3 = this.f4047a;
        View view = this.f4048b;
        switch (i3) {
            case 0:
                int i6 = BottomAppBar.f4022v0;
                view.requestLayout();
                break;
            default:
                ((InputMethodManager) view.getContext().getSystemService("input_method")).showSoftInput(view, 0);
                break;
        }
    }
}
