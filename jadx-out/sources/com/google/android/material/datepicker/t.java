package com.google.android.material.datepicker;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes.dex */
public final class t<S> extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4346b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DateSelector f4347c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CalendarConstraints f4348d;

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f4346b = bundle.getInt("THEME_RES_ID_KEY");
        this.f4347c = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f4348d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return this.f4347c.z(layoutInflater.cloneInContext(new ContextThemeWrapper(getContext(), this.f4346b)), viewGroup, this.f4348d, new r(this, 1));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f4346b);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f4347c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f4348d);
    }
}
