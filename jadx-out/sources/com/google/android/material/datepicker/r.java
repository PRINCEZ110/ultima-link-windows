package com.google.android.material.datepicker;

import androidx.fragment.app.Fragment;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Fragment f4321b;

    public /* synthetic */ r(Fragment fragment, int i3) {
        this.f4320a = i3;
        this.f4321b = fragment;
    }

    public final void a() {
        switch (this.f4320a) {
            case 0:
                ((s) this.f4321b).f4342w.setEnabled(false);
                break;
            default:
                Iterator it = ((t) this.f4321b).f4366a.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).a();
                }
                break;
        }
    }

    public final void b(Object obj) {
        switch (this.f4320a) {
            case 0:
                s sVar = (s) this.f4321b;
                String strD = sVar.h().d(sVar.getContext());
                sVar.f4339t.setContentDescription(sVar.h().b(sVar.requireContext()));
                sVar.f4339t.setText(strD);
                sVar.f4342w.setEnabled(sVar.h().t());
                break;
            default:
                Iterator it = ((t) this.f4321b).f4366a.iterator();
                while (it.hasNext()) {
                    ((r) it.next()).b(obj);
                }
                break;
        }
    }
}
