package com.yscoco.kanha.ui;

import android.view.View;
import com.google.android.material.sidesheet.SideSheetBehavior;
import no.nordicsemi.android.support.v18.scanner.ScanSettings;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class d implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8206a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f8207b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8208c;

    public /* synthetic */ d(int i3, int i6, Object obj) {
        this.f8206a = i6;
        this.f8208c = obj;
        this.f8207b = i3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f8206a) {
            case 0:
                ((HomeActivity) this.f8208c).lambda$changeFragment$0(this.f8207b);
                break;
            case 1:
                ((d0.b) this.f8208c).g(this.f8207b);
                break;
            case 2:
                no.nordicsemi.android.support.v18.scanner.d dVar = ((no.nordicsemi.android.support.v18.scanner.c) this.f8208c).f9322b;
                ScanSettings scanSettings = dVar.f9310g;
                no.nordicsemi.android.support.v18.scanner.j jVar = dVar.f9311h;
                if (!scanSettings.f9298j || scanSettings.f9293d == 1) {
                    jVar.onScanFailed(this.f8207b);
                } else {
                    scanSettings.f9298j = false;
                    no.nordicsemi.android.support.v18.scanner.b bVarH = no.nordicsemi.android.support.v18.scanner.b.H();
                    try {
                        bVarH.q0(jVar);
                        break;
                    } catch (Exception unused) {
                    }
                    try {
                        bVarH.p0(dVar.f, scanSettings, jVar, dVar.f9312i);
                    } catch (Exception unused2) {
                        return;
                    }
                }
                break;
            default:
                SideSheetBehavior sideSheetBehavior = (SideSheetBehavior) this.f8208c;
                View view = (View) sideSheetBehavior.f4758o.get();
                if (view != null) {
                    sideSheetBehavior.u(view, this.f8207b, false);
                }
                break;
        }
    }
}
