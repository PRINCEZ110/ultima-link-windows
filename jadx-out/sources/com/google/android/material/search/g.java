package com.google.android.material.search;

import android.view.MotionEvent;
import android.view.View;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements View.OnTouchListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4720a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f4721b;

    public /* synthetic */ g(int i3, Object obj) {
        this.f4720a = i3;
        this.f4721b = obj;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        int i3 = this.f4720a;
        Object obj = this.f4721b;
        switch (i3) {
            case 0:
                SearchView searchView = (SearchView) obj;
                int i6 = SearchView.A;
                if (searchView.c()) {
                    searchView.b();
                }
                break;
            default:
                com.google.android.material.textfield.j jVar = (com.google.android.material.textfield.j) obj;
                if (motionEvent.getAction() == 1) {
                    long jCurrentTimeMillis = System.currentTimeMillis() - jVar.f4954o;
                    if (jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300) {
                        jVar.m = false;
                    }
                    jVar.t();
                    jVar.m = true;
                    jVar.f4954o = System.currentTimeMillis();
                }
                break;
        }
        return false;
    }
}
