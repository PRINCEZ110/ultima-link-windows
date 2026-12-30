package com.google.android.material.datepicker;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.s0;
import com.google.android.material.internal.CheckableImageButton;
import com.yscoco.kanha.R;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.WeakHashMap;
import n0.a1;
import n0.h2;
import n0.i2;
import n0.j1;
import n0.j2;
import n0.k1;
import n0.l0;
import n0.o0;

/* JADX INFO: loaded from: classes.dex */
public final class s<S> extends androidx.fragment.app.o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f4322a = new LinkedHashSet();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashSet f4323b = new LinkedHashSet();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final LinkedHashSet f4324c = new LinkedHashSet();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashSet f4325d = new LinkedHashSet();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f4326e;
    public DateSelector f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public z f4327g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public CalendarConstraints f4328h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public DayViewDecorator f4329i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public MaterialCalendar f4330j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4331k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public CharSequence f4332l;
    public boolean m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f4333n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f4334o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public CharSequence f4335p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4336q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public CharSequence f4337r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public TextView f4338s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public TextView f4339t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public CheckableImageButton f4340u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public y4.j f4341v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public Button f4342w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f4343x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public CharSequence f4344y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public CharSequence f4345z;

    public static int i(Context context) {
        Resources resources = context.getResources();
        int dimensionPixelOffset = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_content_padding);
        Month month = new Month(e0.f());
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.mtrl_calendar_day_width);
        int dimensionPixelOffset2 = resources.getDimensionPixelOffset(R.dimen.mtrl_calendar_month_horizontal_padding);
        int i3 = month.f4262d;
        return ((i3 - 1) * dimensionPixelOffset2) + (dimensionPixelSize * i3) + (dimensionPixelOffset * 2);
    }

    public static boolean j(Context context, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(o3.e.E(context, R.attr.materialCalendarStyle, MaterialCalendar.class.getCanonicalName()).data, new int[]{i3});
        boolean z4 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        return z4;
    }

    public final DateSelector h() {
        if (this.f == null) {
            this.f = (DateSelector) getArguments().getParcelable("DATE_SELECTOR_KEY");
        }
        return this.f;
    }

    public final void k() {
        Context contextRequireContext = requireContext();
        int iM = this.f4326e;
        if (iM == 0) {
            iM = h().m(contextRequireContext);
        }
        DateSelector dateSelectorH = h();
        CalendarConstraints calendarConstraints = this.f4328h;
        DayViewDecorator dayViewDecorator = this.f4329i;
        MaterialCalendar materialCalendar = new MaterialCalendar();
        Bundle bundle = new Bundle();
        bundle.putInt("THEME_RES_ID_KEY", iM);
        bundle.putParcelable("GRID_SELECTOR_KEY", dateSelectorH);
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints);
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", dayViewDecorator);
        bundle.putParcelable("CURRENT_MONTH_KEY", calendarConstraints.f4234d);
        materialCalendar.setArguments(bundle);
        this.f4330j = materialCalendar;
        boolean z4 = this.f4340u.f4418d;
        z zVar = materialCalendar;
        if (z4) {
            DateSelector dateSelectorH2 = h();
            CalendarConstraints calendarConstraints2 = this.f4328h;
            t tVar = new t();
            Bundle bundle2 = new Bundle();
            bundle2.putInt("THEME_RES_ID_KEY", iM);
            bundle2.putParcelable("DATE_SELECTOR_KEY", dateSelectorH2);
            bundle2.putParcelable("CALENDAR_CONSTRAINTS_KEY", calendarConstraints2);
            tVar.setArguments(bundle2);
            zVar = tVar;
        }
        this.f4327g = zVar;
        this.f4338s.setText((z4 && getResources().getConfiguration().orientation == 2) ? this.f4345z : this.f4344y);
        String strD = h().d(getContext());
        this.f4339t.setContentDescription(h().b(requireContext()));
        this.f4339t.setText(strD);
        s0 childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
        aVar.c(R.id.mtrl_calendar_frame, this.f4327g, null, 2);
        if (aVar.f1712g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        aVar.f1689p.t(aVar, false);
        this.f4327g.g(new r(this, 0));
    }

    public final void l(CheckableImageButton checkableImageButton) {
        this.f4340u.setContentDescription(this.f4340u.f4418d ? checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_calendar_input_mode) : checkableImageButton.getContext().getString(R.string.mtrl_picker_toggle_to_text_input_mode));
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        Iterator it = this.f4324c.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnCancelListener) it.next()).onCancel(dialogInterface);
        }
        super.onCancel(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null) {
            bundle = getArguments();
        }
        this.f4326e = bundle.getInt("OVERRIDE_THEME_RES_ID");
        this.f = (DateSelector) bundle.getParcelable("DATE_SELECTOR_KEY");
        this.f4328h = (CalendarConstraints) bundle.getParcelable("CALENDAR_CONSTRAINTS_KEY");
        this.f4329i = (DayViewDecorator) bundle.getParcelable("DAY_VIEW_DECORATOR_KEY");
        this.f4331k = bundle.getInt("TITLE_TEXT_RES_ID_KEY");
        this.f4332l = bundle.getCharSequence("TITLE_TEXT_KEY");
        this.f4333n = bundle.getInt("INPUT_MODE_KEY");
        this.f4334o = bundle.getInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f4335p = bundle.getCharSequence("POSITIVE_BUTTON_TEXT_KEY");
        this.f4336q = bundle.getInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY");
        this.f4337r = bundle.getCharSequence("NEGATIVE_BUTTON_TEXT_KEY");
        CharSequence text = this.f4332l;
        if (text == null) {
            text = requireContext().getResources().getText(this.f4331k);
        }
        this.f4344y = text;
        if (text != null) {
            CharSequence[] charSequenceArrSplit = TextUtils.split(String.valueOf(text), "\n");
            if (charSequenceArrSplit.length > 1) {
                text = charSequenceArrSplit[0];
            }
        } else {
            text = null;
        }
        this.f4345z = text;
    }

    @Override // androidx.fragment.app.o
    public final Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Context contextRequireContext2 = requireContext();
        int iM = this.f4326e;
        if (iM == 0) {
            iM = h().m(contextRequireContext2);
        }
        Dialog dialog = new Dialog(contextRequireContext, iM);
        Context context = dialog.getContext();
        this.m = j(context, android.R.attr.windowFullscreen);
        int i3 = o3.e.E(context, R.attr.colorSurface, s.class.getCanonicalName()).data;
        y4.j jVar = new y4.j(context, null, R.attr.materialCalendarStyle, R.style.Widget_MaterialComponents_MaterialCalendar);
        this.f4341v = jVar;
        jVar.k(context);
        this.f4341v.m(ColorStateList.valueOf(i3));
        y4.j jVar2 = this.f4341v;
        View decorView = dialog.getWindow().getDecorView();
        WeakHashMap weakHashMap = a1.f9068a;
        jVar2.l(o0.i(decorView));
        return dialog;
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View viewInflate = layoutInflater.inflate(this.m ? R.layout.mtrl_picker_fullscreen : R.layout.mtrl_picker_dialog, viewGroup);
        Context context = viewInflate.getContext();
        if (this.m) {
            viewInflate.findViewById(R.id.mtrl_calendar_frame).setLayoutParams(new LinearLayout.LayoutParams(i(context), -2));
        } else {
            viewInflate.findViewById(R.id.mtrl_calendar_main_pane).setLayoutParams(new LinearLayout.LayoutParams(i(context), -1));
        }
        TextView textView = (TextView) viewInflate.findViewById(R.id.mtrl_picker_header_selection_text);
        this.f4339t = textView;
        WeakHashMap weakHashMap = a1.f9068a;
        int i3 = 1;
        l0.f(textView, 1);
        this.f4340u = (CheckableImageButton) viewInflate.findViewById(R.id.mtrl_picker_header_toggle);
        this.f4338s = (TextView) viewInflate.findViewById(R.id.mtrl_picker_title_text);
        this.f4340u.setTag("TOGGLE_BUTTON_TAG");
        CheckableImageButton checkableImageButton = this.f4340u;
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{android.R.attr.state_checked}, u3.f.t(context, R.drawable.material_ic_calendar_black_24dp));
        int i6 = 0;
        stateListDrawable.addState(new int[0], u3.f.t(context, R.drawable.material_ic_edit_black_24dp));
        checkableImageButton.setImageDrawable(stateListDrawable);
        this.f4340u.setChecked(this.f4333n != 0);
        a1.p(this.f4340u, null);
        l(this.f4340u);
        int i7 = 2;
        this.f4340u.setOnClickListener(new q(this, i7));
        this.f4342w = (Button) viewInflate.findViewById(R.id.confirm_button);
        if (h().t()) {
            this.f4342w.setEnabled(true);
        } else {
            this.f4342w.setEnabled(false);
        }
        this.f4342w.setTag("CONFIRM_BUTTON_TAG");
        CharSequence charSequence = this.f4335p;
        if (charSequence != null) {
            this.f4342w.setText(charSequence);
        } else {
            int i8 = this.f4334o;
            if (i8 != 0) {
                this.f4342w.setText(i8);
            }
        }
        this.f4342w.setOnClickListener(new q(this, i6));
        a1.p(this.f4342w, new com.google.android.material.button.e(i7, this));
        Button button = (Button) viewInflate.findViewById(R.id.cancel_button);
        button.setTag("CANCEL_BUTTON_TAG");
        CharSequence charSequence2 = this.f4337r;
        if (charSequence2 != null) {
            button.setText(charSequence2);
        } else {
            int i9 = this.f4336q;
            if (i9 != 0) {
                button.setText(i9);
            }
        }
        button.setOnClickListener(new q(this, i3));
        return viewInflate;
    }

    @Override // androidx.fragment.app.o, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        Iterator it = this.f4325d.iterator();
        while (it.hasNext()) {
            ((DialogInterface.OnDismissListener) it.next()).onDismiss(dialogInterface);
        }
        ViewGroup viewGroup = (ViewGroup) getView();
        if (viewGroup != null) {
            viewGroup.removeAllViews();
        }
        super.onDismiss(dialogInterface);
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putInt("OVERRIDE_THEME_RES_ID", this.f4326e);
        bundle.putParcelable("DATE_SELECTOR_KEY", this.f);
        CalendarConstraints calendarConstraints = this.f4328h;
        b bVar = new b();
        int i3 = b.f4277c;
        int i6 = b.f4277c;
        bVar.f4279b = new DateValidatorPointForward(Long.MIN_VALUE);
        long j2 = calendarConstraints.f4231a.f;
        long j5 = calendarConstraints.f4232b.f;
        bVar.f4278a = Long.valueOf(calendarConstraints.f4234d.f);
        int i7 = calendarConstraints.f4235e;
        CalendarConstraints.DateValidator dateValidator = calendarConstraints.f4233c;
        bVar.f4279b = dateValidator;
        MaterialCalendar materialCalendar = this.f4330j;
        Month month = materialCalendar == null ? null : materialCalendar.f;
        if (month != null) {
            bVar.f4278a = Long.valueOf(month.f);
        }
        Bundle bundle2 = new Bundle();
        bundle2.putParcelable("DEEP_COPY_VALIDATOR_KEY", dateValidator);
        Month monthC = Month.c(j2);
        Month monthC2 = Month.c(j5);
        CalendarConstraints.DateValidator dateValidator2 = (CalendarConstraints.DateValidator) bundle2.getParcelable("DEEP_COPY_VALIDATOR_KEY");
        Long l6 = bVar.f4278a;
        bundle.putParcelable("CALENDAR_CONSTRAINTS_KEY", new CalendarConstraints(monthC, monthC2, dateValidator2, l6 == null ? null : Month.c(l6.longValue()), i7));
        bundle.putParcelable("DAY_VIEW_DECORATOR_KEY", this.f4329i);
        bundle.putInt("TITLE_TEXT_RES_ID_KEY", this.f4331k);
        bundle.putCharSequence("TITLE_TEXT_KEY", this.f4332l);
        bundle.putInt("POSITIVE_BUTTON_TEXT_RES_ID_KEY", this.f4334o);
        bundle.putCharSequence("POSITIVE_BUTTON_TEXT_KEY", this.f4335p);
        bundle.putInt("NEGATIVE_BUTTON_TEXT_RES_ID_KEY", this.f4336q);
        bundle.putCharSequence("NEGATIVE_BUTTON_TEXT_KEY", this.f4337r);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0282  */
    /* JADX WARN: Code duplicated, block: B:103:0x0296  */
    /* JADX WARN: Code duplicated, block: B:104:0x0299  */
    /* JADX WARN: Code duplicated, block: B:107:0x02a8  */
    /* JADX WARN: Code duplicated, block: B:108:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:112:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:114:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:117:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:121:0x0302  */
    /* JADX WARN: Code duplicated, block: B:122:0x0308  */
    /* JADX WARN: Code duplicated, block: B:124:0x030c  */
    /* JADX WARN: Code duplicated, block: B:126:0x0313  */
    /* JADX WARN: Code duplicated, block: B:58:0x019b  */
    /* JADX WARN: Code duplicated, block: B:59:0x01a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:62:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b5  */
    /* JADX WARN: Code duplicated, block: B:67:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:68:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01d6  */
    /* JADX WARN: Code duplicated, block: B:73:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:74:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:77:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:79:0x01fd  */
    /* JADX WARN: Code duplicated, block: B:82:0x020d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0210  */
    /* JADX WARN: Code duplicated, block: B:86:0x0246  */
    /* JADX WARN: Code duplicated, block: B:87:0x0248  */
    /* JADX WARN: Code duplicated, block: B:89:0x024e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0252  */
    /* JADX WARN: Code duplicated, block: B:93:0x025c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0263  */
    /* JADX WARN: Code duplicated, block: B:97:0x0273  */
    /* JADX WARN: Code duplicated, block: B:99:0x027a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [no.nordicsemi.android.support.v18.scanner.b] */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v56 */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onStart() {
        int i3;
        boolean z4;
        double d3;
        double d7;
        boolean z6;
        ?? r15;
        View decorView;
        int i6;
        no.nordicsemi.android.support.v18.scanner.b h2Var;
        no.nordicsemi.android.support.v18.scanner.b j2Var;
        ?? r3;
        ?? r8;
        ?? r6;
        View decorView2;
        int i7;
        h2 h2Var2;
        ?? j2Var2;
        ThreadLocal threadLocal;
        double[] dArr;
        int i8;
        int iRed;
        int iGreen;
        int iBlue;
        double d8;
        double d9;
        double dPow;
        double d10;
        double dPow2;
        double d11;
        double dPow3;
        double d12;
        ThreadLocal threadLocal2;
        double[] dArr2;
        int i9;
        int iRed2;
        int iGreen2;
        int iBlue2;
        double d13;
        double d14;
        double dPow4;
        double d15;
        double dPow5;
        double d16;
        double dPow6;
        double d17;
        super.onStart();
        Window window = requireDialog().getWindow();
        if (this.m) {
            window.setLayout(-1, -1);
            window.setBackgroundDrawable(this.f4341v);
            if (!this.f4343x) {
                View viewFindViewById = requireView().findViewById(R.id.fullscreen_header);
                Integer numValueOf = viewFindViewById.getBackground() instanceof ColorDrawable ? Integer.valueOf(((ColorDrawable) viewFindViewById.getBackground()).getColor()) : null;
                int i10 = Build.VERSION.SDK_INT;
                boolean z7 = numValueOf == null || numValueOf.intValue() == 0;
                int iO = u3.f.o(window.getContext(), android.R.attr.colorBackground, -16777216);
                if (z7) {
                    numValueOf = Integer.valueOf(iO);
                }
                if (i10 >= 30) {
                    k1.a(window, false);
                } else {
                    j1.a(window, false);
                }
                window.getContext();
                int iE = i10 < 27 ? e0.a.e(u3.f.o(window.getContext(), android.R.attr.navigationBarColor, -16777216), 128) : 0;
                window.setStatusBarColor(0);
                window.setNavigationBarColor(iE);
                int iIntValue = numValueOf.intValue();
                if (iIntValue != 0) {
                    d3 = 0.9505d;
                    ThreadLocal threadLocal3 = e0.a.f8371a;
                    double[] dArr3 = (double[]) threadLocal3.get();
                    if (dArr3 == null) {
                        dArr3 = new double[3];
                        threadLocal3.set(dArr3);
                    }
                    int iRed3 = Color.red(iIntValue);
                    d7 = 0.1192d;
                    int iGreen3 = Color.green(iIntValue);
                    int iBlue3 = Color.blue(iIntValue);
                    if (dArr3.length != 3) {
                        throw new IllegalArgumentException("outXyz must have a length of 3.");
                    }
                    z4 = true;
                    r15 = 1;
                    double d18 = ((double) iRed3) / 255.0d;
                    double dPow7 = d18 < 0.04045d ? d18 / 12.92d : Math.pow((d18 + 0.055d) / 1.055d, 2.4d);
                    i3 = iO;
                    double d19 = ((double) iGreen3) / 255.0d;
                    double dPow8 = d19 < 0.04045d ? d19 / 12.92d : Math.pow((d19 + 0.055d) / 1.055d, 2.4d);
                    double d20 = ((double) iBlue3) / 255.0d;
                    double dPow9 = d20 < 0.04045d ? d20 / 12.92d : Math.pow((d20 + 0.055d) / 1.055d, 2.4d);
                    dArr3[0] = ((dPow9 * 0.1805d) + (dPow8 * 0.3576d) + (dPow7 * 0.4124d)) * 100.0d;
                    double d21 = ((dPow9 * 0.0722d) + (dPow8 * 0.7152d) + (dPow7 * 0.2126d)) * 100.0d;
                    dArr3[1] = d21;
                    dArr3[2] = ((dPow9 * 0.9505d) + (dPow8 * 0.1192d) + (dPow7 * 0.0193d)) * 100.0d;
                    if (d21 / 100.0d > 0.5d) {
                        z6 = true;
                    }
                    decorView = window.getDecorView();
                    i6 = Build.VERSION.SDK_INT;
                    if (i6 >= 30) {
                        j2Var = new j2(window);
                    } else {
                        if (i6 >= 26) {
                            h2Var = new i2(window, decorView);
                        } else {
                            h2Var = new h2(window, decorView);
                        }
                        j2Var = h2Var;
                    }
                    j2Var.i0(z6);
                    if (i3 != 0) {
                        threadLocal2 = e0.a.f8371a;
                        dArr2 = (double[]) threadLocal2.get();
                        if (dArr2 == null) {
                            i9 = 3;
                            dArr2 = new double[3];
                            threadLocal2.set(dArr2);
                        } else {
                            i9 = 3;
                        }
                        iRed2 = Color.red(i3);
                        iGreen2 = Color.green(i3);
                        iBlue2 = Color.blue(i3);
                        if (dArr2.length == i9) {
                            throw new IllegalArgumentException("outXyz must have a length of 3.");
                        }
                        d13 = ((double) iRed2) / 255.0d;
                        if (d13 < 0.04045d) {
                            dPow4 = d13 / 12.92d;
                            d14 = 2.4d;
                        } else {
                            d14 = 2.4d;
                            dPow4 = Math.pow((d13 + 0.055d) / 1.055d, 2.4d);
                        }
                        d15 = ((double) iGreen2) / 255.0d;
                        if (d15 < 0.04045d) {
                            dPow5 = d15 / 12.92d;
                        } else {
                            dPow5 = Math.pow((d15 + 0.055d) / 1.055d, d14);
                        }
                        double[] dArr4 = dArr2;
                        d16 = ((double) iBlue2) / 255.0d;
                        if (d16 < 0.04045d) {
                            dPow6 = d16 / 12.92d;
                        } else {
                            dPow6 = Math.pow((d16 + 0.055d) / 1.055d, d14);
                        }
                        dArr4[0] = ((dPow6 * 0.1805d) + (dPow5 * 0.3576d) + (dPow4 * 0.4124d)) * 100.0d;
                        d17 = ((dPow6 * 0.0722d) + (dPow5 * 0.7152d) + (dPow4 * 0.2126d)) * 100.0d;
                        dArr4[r15] = d17;
                        dArr4[2] = ((dPow6 * d3) + (dPow5 * d7) + (dPow4 * 0.0193d)) * 100.0d;
                        if (d17 / 100.0d > 0.5d) {
                            r3 = r15;
                        } else {
                            r3 = 0;
                        }
                    } else {
                        r3 = 0;
                    }
                    if (iE != 0) {
                        threadLocal = e0.a.f8371a;
                        dArr = (double[]) threadLocal.get();
                        if (dArr == null) {
                            i8 = 3;
                            dArr = new double[3];
                            threadLocal.set(dArr);
                        } else {
                            i8 = 3;
                        }
                        iRed = Color.red(iE);
                        iGreen = Color.green(iE);
                        iBlue = Color.blue(iE);
                        if (dArr.length == i8) {
                            throw new IllegalArgumentException("outXyz must have a length of 3.");
                        }
                        d8 = ((double) iRed) / 255.0d;
                        if (d8 < 0.04045d) {
                            dPow = d8 / 12.92d;
                            d9 = 2.4d;
                        } else {
                            d9 = 2.4d;
                            dPow = Math.pow((d8 + 0.055d) / 1.055d, 2.4d);
                        }
                        d10 = ((double) iGreen) / 255.0d;
                        if (d10 < 0.04045d) {
                            dPow2 = d10 / 12.92d;
                        } else {
                            dPow2 = Math.pow((d10 + 0.055d) / 1.055d, d9);
                        }
                        d11 = ((double) iBlue) / 255.0d;
                        if (d11 < 0.04045d) {
                            dPow3 = d11 / 12.92d;
                        } else {
                            dPow3 = Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
                        }
                        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
                        d12 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
                        dArr[r15] = d12;
                        dArr[2] = ((dPow3 * d3) + (dPow2 * d7) + (dPow * 0.0193d)) * 100.0d;
                        r8 = r3;
                        if (d12 / 100.0d > 0.5d) {
                            r6 = r15;
                        }
                        decorView2 = window.getDecorView();
                        i7 = Build.VERSION.SDK_INT;
                        if (i7 >= 30) {
                            j2Var2 = new j2(window);
                        } else {
                            if (i7 >= 26) {
                                h2Var2 = new i2(window, decorView2);
                            } else {
                                h2Var2 = new h2(window, decorView2);
                            }
                            j2Var2 = h2Var2;
                        }
                        j2Var2.h0(r6);
                        b6.x xVar = new b6.x(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                        WeakHashMap weakHashMap = a1.f9068a;
                        o0.u(viewFindViewById, xVar);
                        this.f4343x = r15;
                    } else {
                        r8 = r3 == true ? 1 : 0;
                    }
                    if (iE == 0 || r8 == 0) {
                        r6 = 0;
                    } else {
                        r6 = r15;
                    }
                    decorView2 = window.getDecorView();
                    i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 30) {
                        j2Var2 = new j2(window);
                    } else {
                        if (i7 >= 26) {
                            h2Var2 = new i2(window, decorView2);
                        } else {
                            h2Var2 = new h2(window, decorView2);
                        }
                        j2Var2 = h2Var2;
                    }
                    j2Var2.h0(r6);
                    b6.x xVar2 = new b6.x(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                    WeakHashMap weakHashMap2 = a1.f9068a;
                    o0.u(viewFindViewById, xVar2);
                    this.f4343x = r15;
                } else {
                    iE = iE;
                    i3 = iO;
                    z4 = true;
                    d3 = 0.9505d;
                    d7 = 0.1192d;
                }
                z6 = false;
                r15 = z4;
                decorView = window.getDecorView();
                i6 = Build.VERSION.SDK_INT;
                if (i6 >= 30) {
                    j2Var = new j2(window);
                } else {
                    if (i6 >= 26) {
                        h2Var = new i2(window, decorView);
                    } else {
                        h2Var = new h2(window, decorView);
                    }
                    j2Var = h2Var;
                }
                j2Var.i0(z6);
                if (i3 != 0) {
                    threadLocal2 = e0.a.f8371a;
                    dArr2 = (double[]) threadLocal2.get();
                    if (dArr2 == null) {
                        i9 = 3;
                        dArr2 = new double[3];
                        threadLocal2.set(dArr2);
                    } else {
                        i9 = 3;
                    }
                    iRed2 = Color.red(i3);
                    iGreen2 = Color.green(i3);
                    iBlue2 = Color.blue(i3);
                    if (dArr2.length == i9) {
                        throw new IllegalArgumentException("outXyz must have a length of 3.");
                    }
                    d13 = ((double) iRed2) / 255.0d;
                    if (d13 < 0.04045d) {
                        dPow4 = d13 / 12.92d;
                        d14 = 2.4d;
                    } else {
                        d14 = 2.4d;
                        dPow4 = Math.pow((d13 + 0.055d) / 1.055d, 2.4d);
                    }
                    d15 = ((double) iGreen2) / 255.0d;
                    if (d15 < 0.04045d) {
                        dPow5 = d15 / 12.92d;
                    } else {
                        dPow5 = Math.pow((d15 + 0.055d) / 1.055d, d14);
                    }
                    double[] dArr5 = dArr2;
                    d16 = ((double) iBlue2) / 255.0d;
                    if (d16 < 0.04045d) {
                        dPow6 = d16 / 12.92d;
                    } else {
                        dPow6 = Math.pow((d16 + 0.055d) / 1.055d, d14);
                    }
                    dArr5[0] = ((dPow6 * 0.1805d) + (dPow5 * 0.3576d) + (dPow4 * 0.4124d)) * 100.0d;
                    d17 = ((dPow6 * 0.0722d) + (dPow5 * 0.7152d) + (dPow4 * 0.2126d)) * 100.0d;
                    dArr5[r15] = d17;
                    dArr5[2] = ((dPow6 * d3) + (dPow5 * d7) + (dPow4 * 0.0193d)) * 100.0d;
                    if (d17 / 100.0d > 0.5d) {
                        r3 = r15;
                    } else {
                        r3 = 0;
                    }
                } else {
                    r3 = 0;
                }
                if (iE != 0) {
                    threadLocal = e0.a.f8371a;
                    dArr = (double[]) threadLocal.get();
                    if (dArr == null) {
                        i8 = 3;
                        dArr = new double[3];
                        threadLocal.set(dArr);
                    } else {
                        i8 = 3;
                    }
                    iRed = Color.red(iE);
                    iGreen = Color.green(iE);
                    iBlue = Color.blue(iE);
                    if (dArr.length == i8) {
                        throw new IllegalArgumentException("outXyz must have a length of 3.");
                    }
                    d8 = ((double) iRed) / 255.0d;
                    if (d8 < 0.04045d) {
                        dPow = d8 / 12.92d;
                        d9 = 2.4d;
                    } else {
                        d9 = 2.4d;
                        dPow = Math.pow((d8 + 0.055d) / 1.055d, 2.4d);
                    }
                    d10 = ((double) iGreen) / 255.0d;
                    if (d10 < 0.04045d) {
                        dPow2 = d10 / 12.92d;
                    } else {
                        dPow2 = Math.pow((d10 + 0.055d) / 1.055d, d9);
                    }
                    d11 = ((double) iBlue) / 255.0d;
                    if (d11 < 0.04045d) {
                        dPow3 = d11 / 12.92d;
                    } else {
                        dPow3 = Math.pow((d11 + 0.055d) / 1.055d, 2.4d);
                    }
                    dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
                    d12 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
                    dArr[r15] = d12;
                    dArr[2] = ((dPow3 * d3) + (dPow2 * d7) + (dPow * 0.0193d)) * 100.0d;
                    r8 = r3;
                    if (d12 / 100.0d > 0.5d) {
                        r6 = r15;
                    }
                    decorView2 = window.getDecorView();
                    i7 = Build.VERSION.SDK_INT;
                    if (i7 >= 30) {
                        j2Var2 = new j2(window);
                    } else {
                        if (i7 >= 26) {
                            h2Var2 = new i2(window, decorView2);
                        } else {
                            h2Var2 = new h2(window, decorView2);
                        }
                        j2Var2 = h2Var2;
                    }
                    j2Var2.h0(r6);
                    b6.x xVar3 = new b6.x(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                    WeakHashMap weakHashMap3 = a1.f9068a;
                    o0.u(viewFindViewById, xVar3);
                    this.f4343x = r15;
                } else {
                    r8 = r3 == true ? 1 : 0;
                }
                if (iE == 0) {
                }
                r6 = 0;
                decorView2 = window.getDecorView();
                i7 = Build.VERSION.SDK_INT;
                if (i7 >= 30) {
                    j2Var2 = new j2(window);
                } else {
                    if (i7 >= 26) {
                        h2Var2 = new i2(window, decorView2);
                    } else {
                        h2Var2 = new h2(window, decorView2);
                    }
                    j2Var2 = h2Var2;
                }
                j2Var2.h0(r6);
                b6.x xVar4 = new b6.x(viewFindViewById, viewFindViewById.getLayoutParams().height, viewFindViewById.getPaddingTop());
                WeakHashMap weakHashMap4 = a1.f9068a;
                o0.u(viewFindViewById, xVar4);
                this.f4343x = r15;
            }
        } else {
            window.setLayout(-2, -2);
            int dimensionPixelOffset = getResources().getDimensionPixelOffset(R.dimen.mtrl_calendar_dialog_background_inset);
            Rect rect = new Rect(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset);
            window.setBackgroundDrawable(new InsetDrawable((Drawable) this.f4341v, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset));
            window.getDecorView().setOnTouchListener(new l4.a(requireDialog(), rect));
        }
        k();
    }

    @Override // androidx.fragment.app.o, androidx.fragment.app.Fragment
    public final void onStop() {
        this.f4327g.f4366a.clear();
        super.onStop();
    }
}
