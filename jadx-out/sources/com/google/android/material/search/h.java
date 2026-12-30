package com.google.android.material.search;

import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import n0.a1;
import n0.k2;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ SearchView f4723b;

    public /* synthetic */ h(SearchView searchView, int i3) {
        this.f4722a = i3;
        this.f4723b = searchView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k2 k2VarH;
        k2 k2VarH2;
        switch (this.f4722a) {
            case 0:
                SearchView searchView = this.f4723b;
                EditText editText = searchView.f4690j;
                if (editText.requestFocus()) {
                    editText.sendAccessibilityEvent(8);
                }
                if (searchView.f4702w && (k2VarH = a1.h(editText)) != null) {
                    k2VarH.f9108a.n0();
                } else {
                    ((InputMethodManager) c0.d.b(editText.getContext(), InputMethodManager.class)).showSoftInput(editText, 1);
                }
                break;
            case 1:
                SearchView searchView2 = this.f4723b;
                EditText editText2 = searchView2.f4690j;
                editText2.clearFocus();
                SearchBar searchBar = searchView2.f4697r;
                if (searchBar != null) {
                    searchBar.requestFocus();
                }
                if (searchView2.f4702w && (k2VarH2 = a1.h(editText2)) != null) {
                    k2VarH2.f9108a.K();
                } else {
                    InputMethodManager inputMethodManager = (InputMethodManager) c0.d.b(editText2.getContext(), InputMethodManager.class);
                    if (inputMethodManager != null) {
                        inputMethodManager.hideSoftInputFromWindow(editText2.getWindowToken(), 0);
                    }
                }
                break;
            default:
                this.f4723b.d();
                break;
        }
    }
}
