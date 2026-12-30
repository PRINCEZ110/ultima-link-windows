package com.google.android.material.datepicker;

import android.R;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ListAdapter;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.p0;
import com.google.android.material.button.MaterialButton;
import n0.a1;

/* JADX INFO: loaded from: classes.dex */
public final class MaterialCalendar<S> extends z {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4243b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public DateSelector f4244c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public CalendarConstraints f4245d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public DayViewDecorator f4246e;
    public Month f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public CalendarSelector f4247g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f4248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public RecyclerView f4249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public RecyclerView f4250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public View f4251k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public View f4252l;
    public View m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public View f4253n;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CalendarSelector {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final CalendarSelector f4254a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CalendarSelector f4255b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ CalendarSelector[] f4256c;

        static {
            CalendarSelector calendarSelector = new CalendarSelector("DAY", 0);
            f4254a = calendarSelector;
            CalendarSelector calendarSelector2 = new CalendarSelector("YEAR", 1);
            f4255b = calendarSelector2;
            f4256c = new CalendarSelector[]{calendarSelector, calendarSelector2};
        }

        public static CalendarSelector valueOf(String str) {
            return (CalendarSelector) Enum.valueOf(CalendarSelector.class, str);
        }

        public static CalendarSelector[] values() {
            return (CalendarSelector[]) f4256c.clone();
        }
    }

    @Override // com.google.android.material.datepicker.z
    public final void g(r rVar) {
        this.f4366a.add(rVar);
    }

    public final void h(Month month) {
        y yVar = (y) this.f4250j.getAdapter();
        int iF = yVar.f4361a.f4231a.f(month);
        int iF2 = iF - yVar.f4361a.f4231a.f(this.f);
        boolean z4 = Math.abs(iF2) > 3;
        boolean z6 = iF2 > 0;
        this.f = month;
        if (z4 && z6) {
            this.f4250j.b0(iF - 3);
            this.f4250j.post(new a3.m(iF, 3, this));
        } else if (!z4) {
            this.f4250j.post(new a3.m(iF, 3, this));
        } else {
            this.f4250j.b0(iF + 3);
            this.f4250j.post(new a3.m(iF, 3, this));
        }
    }

    public final void i(CalendarSelector calendarSelector) {
        this.f4247g = calendarSelector;
        if (calendarSelector == CalendarSelector.f4255b) {
            this.f4249i.getLayoutManager().l0(this.f.f4261c - ((h0) this.f4249i.getAdapter()).f4296a.f4245d.f4231a.f4261c);
            this.m.setVisibility(0);
            this.f4253n.setVisibility(8);
            this.f4251k.setVisibility(8);
            this.f4252l.setVisibility(8);
            return;
        }
        if (calendarSelector == CalendarSelector.f4254a) {
            this.m.setVisibility(8);
            this.f4253n.setVisibility(0);
            this.f4251k.setVisibility(0);
            this.f4252l.setVisibility(0);
            h(this.f);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f4243b = bundle.getInt("THEME_RES_ID_KEY");
        this.f4244c = (DateSelector) bundle.getParcelable("GRID_SELECTOR_KEY");
        this.f4245d = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f4246e = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f = (Month) bundle.getParcelable("CURRENT_MONTH_KEY");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i3;
        int i6;
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(getContext(), this.f4243b);
        this.f4248h = new c(contextThemeWrapper);
        LayoutInflater layoutInflaterCloneInContext = layoutInflater.cloneInContext(contextThemeWrapper);
        Month month = this.f4245d.f4231a;
        if (s.j(contextThemeWrapper, R.attr.windowFullscreen)) {
            i3 = com.yscoco.kanha.R.layout.mtrl_calendar_vertical;
            i6 = 1;
        } else {
            i3 = com.yscoco.kanha.R.layout.mtrl_calendar_horizontal;
            i6 = 0;
        }
        View viewInflate = layoutInflaterCloneInContext.inflate(i3, viewGroup, false);
        Resources resources = requireContext().getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_calendar_navigation_bottom_padding) + resources.getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_calendar_navigation_top_padding) + resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.mtrl_calendar_navigation_height);
        int dimensionPixelSize = resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.mtrl_calendar_days_of_week_height);
        int i7 = v.f4350g;
        viewInflate.setMinimumHeight(dimensionPixelOffset + dimensionPixelSize + (resources.getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_calendar_month_vertical_padding) * (i7 - 1)) + (resources.getDimensionPixelSize(com.yscoco.kanha.R.dimen.mtrl_calendar_day_height) * i7) + resources.getDimensionPixelOffset(com.yscoco.kanha.R.dimen.mtrl_calendar_bottom_padding));
        GridView gridView = (GridView) viewInflate.findViewById(com.yscoco.kanha.R.id.mtrl_calendar_days_of_week);
        a1.p(gridView, new androidx.core.widget.j(1));
        int i8 = this.f4245d.f4235e;
        gridView.setAdapter((ListAdapter) (i8 > 0 ? new k(i8) : new k()));
        gridView.setNumColumns(month.f4262d);
        gridView.setEnabled(false);
        this.f4250j = (RecyclerView) viewInflate.findViewById(com.yscoco.kanha.R.id.mtrl_calendar_months);
        getContext();
        this.f4250j.setLayoutManager(new m(this, i6, i6));
        this.f4250j.setTag("MONTHS_VIEW_GROUP_TAG");
        y yVar = new y(contextThemeWrapper, this.f4244c, this.f4245d, this.f4246e, new n(this));
        this.f4250j.setAdapter(yVar);
        int integer = contextThemeWrapper.getResources().getInteger(com.yscoco.kanha.R.integer.mtrl_calendar_year_selector_span);
        RecyclerView recyclerView = (RecyclerView) viewInflate.findViewById(com.yscoco.kanha.R.id.mtrl_calendar_year_selector_frame);
        this.f4249i = recyclerView;
        if (recyclerView != null) {
            recyclerView.setHasFixedSize(true);
            this.f4249i.setLayoutManager(new GridLayoutManager(integer));
            this.f4249i.setAdapter(new h0(this));
            this.f4249i.g(new o(this));
        }
        if (viewInflate.findViewById(com.yscoco.kanha.R.id.month_navigation_fragment_toggle) != null) {
            MaterialButton materialButton = (MaterialButton) viewInflate.findViewById(com.yscoco.kanha.R.id.month_navigation_fragment_toggle);
            materialButton.setTag("SELECTOR_TOGGLE_TAG");
            a1.p(materialButton, new com.google.android.material.button.e(1, this));
            View viewFindViewById = viewInflate.findViewById(com.yscoco.kanha.R.id.month_navigation_previous);
            this.f4251k = viewFindViewById;
            viewFindViewById.setTag("NAVIGATION_PREV_TAG");
            View viewFindViewById2 = viewInflate.findViewById(com.yscoco.kanha.R.id.month_navigation_next);
            this.f4252l = viewFindViewById2;
            viewFindViewById2.setTag("NAVIGATION_NEXT_TAG");
            this.m = viewInflate.findViewById(com.yscoco.kanha.R.id.mtrl_calendar_year_selector_frame);
            this.f4253n = viewInflate.findViewById(com.yscoco.kanha.R.id.mtrl_calendar_day_selector_frame);
            i(CalendarSelector.f4254a);
            materialButton.setText(this.f.e());
            this.f4250j.h(new p(this, yVar, materialButton));
            materialButton.setOnClickListener(new q(this, 3));
            this.f4252l.setOnClickListener(new l(this, yVar, 1));
            this.f4251k.setOnClickListener(new l(this, yVar, 0));
        }
        if (!s.j(contextThemeWrapper, R.attr.windowFullscreen)) {
            new p0().a(this.f4250j);
        }
        this.f4250j.b0(yVar.f4361a.f4231a.f(this.f));
        a1.p(this.f4250j, new androidx.core.widget.j(2));
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("THEME_RES_ID_KEY", this.f4243b);
        bundle.putParcelable("GRID_SELECTOR_KEY", this.f4244c);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", this.f4245d);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f4246e);
        bundle.putParcelable("CURRENT_MONTH_KEY", this.f);
    }
}
