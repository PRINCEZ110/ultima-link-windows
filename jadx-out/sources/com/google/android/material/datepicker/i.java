package com.google.android.material.datepicker;

import android.text.TextUtils;
import androidx.appcompat.app.l0;
import com.google.android.material.textfield.TextInputLayout;
import com.yscoco.kanha.R;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
public abstract class i extends com.google.android.material.internal.c0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextInputLayout f4297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final SimpleDateFormat f4298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final CalendarConstraints f4299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final l0 f4301e;
    public h f;

    public i(String str, SimpleDateFormat simpleDateFormat, TextInputLayout textInputLayout, CalendarConstraints calendarConstraints) {
        this.f4298b = simpleDateFormat;
        this.f4297a = textInputLayout;
        this.f4299c = calendarConstraints;
        this.f4300d = textInputLayout.getContext().getString(R.string.mtrl_picker_out_of_range);
        this.f4301e = new l0(2, this, str);
    }

    public abstract void a();

    public abstract void b(Long l6);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r9v3, types: [com.google.android.material.datepicker.h, java.lang.Runnable] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.material.internal.c0, android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        CalendarConstraints calendarConstraints = this.f4299c;
        TextInputLayout textInputLayout = this.f4297a;
        l0 l0Var = this.f4301e;
        textInputLayout.removeCallbacks(l0Var);
        textInputLayout.removeCallbacks(this.f);
        textInputLayout.setError(null);
        b(null);
        if (TextUtils.isEmpty(charSequence)) {
            return;
        }
        try {
            Date date = this.f4298b.parse(charSequence.toString());
            textInputLayout.setError(null);
            final long time = date.getTime();
            if (calendarConstraints.f4233c.q(time)) {
                Calendar calendarC = e0.c(calendarConstraints.f4231a.f4259a);
                calendarC.set(5, 1);
                if (calendarC.getTimeInMillis() <= time) {
                    Month month = calendarConstraints.f4232b;
                    int i8 = month.f4263e;
                    Calendar calendarC2 = e0.c(month.f4259a);
                    calendarC2.set(5, i8);
                    if (time <= calendarC2.getTimeInMillis()) {
                        b(Long.valueOf(date.getTime()));
                        return;
                    }
                }
            }
            ?? r9 = new Runnable() { // from class: com.google.android.material.datepicker.h
                @Override // java.lang.Runnable
                public final void run() {
                    String strK = o3.e.k(time);
                    i iVar = this.f4294a;
                    iVar.f4297a.setError(String.format(iVar.f4300d, strK.replace(' ', (char) 160)));
                    iVar.a();
                }
            };
            this.f = r9;
            textInputLayout.postDelayed(r9, 1000L);
        } catch (ParseException unused) {
            textInputLayout.postDelayed(l0Var, 1000L);
        }
    }
}
