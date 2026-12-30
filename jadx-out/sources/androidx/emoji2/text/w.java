package androidx.emoji2.text;

import android.text.Editable;
import android.text.SpannableStringBuilder;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class w extends SpannableStringBuilder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f1631a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f1632b;

    public w(Class cls, CharSequence charSequence) {
        super(charSequence);
        this.f1632b = new ArrayList();
        no.nordicsemi.android.support.v18.scanner.b.h(cls, "watcherClass cannot be null");
        this.f1631a = cls;
    }

    public final void a() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f1632b;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((v) arrayList.get(i3)).f1630b.incrementAndGet();
            i3++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    public final void b() {
        e();
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f1632b;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((v) arrayList.get(i3)).onTextChanged(this, 0, length(), length());
            i3++;
        }
    }

    public final v c(Object obj) {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f1632b;
            if (i3 >= arrayList.size()) {
                return null;
            }
            v vVar = (v) arrayList.get(i3);
            if (vVar.f1629a == obj) {
                return vVar;
            }
            i3++;
        }
    }

    public final boolean d(Object obj) {
        if (obj != null) {
            return this.f1631a == obj.getClass();
        }
        return false;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable delete(int i3, int i6) {
        super.delete(i3, i6);
        return this;
    }

    public final void e() {
        int i3 = 0;
        while (true) {
            ArrayList arrayList = this.f1632b;
            if (i3 >= arrayList.size()) {
                return;
            }
            ((v) arrayList.get(i3)).f1630b.decrementAndGet();
            i3++;
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanEnd(Object obj) {
        v vVarC;
        if (d(obj) && (vVarC = c(obj)) != null) {
            obj = vVarC;
        }
        return super.getSpanEnd(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanFlags(Object obj) {
        v vVarC;
        if (d(obj) && (vVarC = c(obj)) != null) {
            obj = vVarC;
        }
        return super.getSpanFlags(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int getSpanStart(Object obj) {
        v vVarC;
        if (d(obj) && (vVarC = c(obj)) != null) {
            obj = vVarC;
        }
        return super.getSpanStart(obj);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final Object[] getSpans(int i3, int i6, Class cls) {
        if (this.f1631a != cls) {
            return super.getSpans(i3, i6, cls);
        }
        v[] vVarArr = (v[]) super.getSpans(i3, i6, v.class);
        Object[] objArr = (Object[]) Array.newInstance((Class<?>) cls, vVarArr.length);
        for (int i7 = 0; i7 < vVarArr.length; i7++) {
            objArr[i7] = vVarArr[i7].f1629a;
        }
        return objArr;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i3, CharSequence charSequence) {
        super.insert(i3, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spanned
    public final int nextSpanTransition(int i3, int i6, Class cls) {
        if (cls == null || this.f1631a == cls) {
            cls = v.class;
        }
        return super.nextSpanTransition(i3, i6, cls);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void removeSpan(Object obj) {
        v vVarC;
        if (d(obj)) {
            vVarC = c(obj);
            if (vVarC != null) {
                obj = vVarC;
            }
        } else {
            vVarC = null;
        }
        super.removeSpan(obj);
        if (vVarC != null) {
            this.f1632b.remove(vVarC);
        }
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i3, int i6, CharSequence charSequence) {
        replace(i3, i6, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Spannable
    public final void setSpan(Object obj, int i3, int i6, int i7) {
        if (d(obj)) {
            v vVar = new v(obj);
            this.f1632b.add(vVar);
            obj = vVar;
        }
        super.setSpan(obj, i3, i6, i7);
    }

    @Override // android.text.SpannableStringBuilder, java.lang.CharSequence
    public final CharSequence subSequence(int i3, int i6) {
        return new w(this.f1631a, this, i3, i6);
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder delete(int i3, int i6) {
        super.delete(i3, i6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i3, CharSequence charSequence) {
        super.insert(i3, charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final /* bridge */ /* synthetic */ Editable replace(int i3, int i6, CharSequence charSequence, int i7, int i8) {
        replace(i3, i6, charSequence, i7, i8);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence) {
        super.append(charSequence);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final Editable insert(int i3, CharSequence charSequence, int i6, int i7) {
        super.insert(i3, charSequence, i6, i7);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i3, int i6, CharSequence charSequence) {
        a();
        super.replace(i3, i6, charSequence);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(char c2) {
        super.append(c2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder insert(int i3, CharSequence charSequence, int i6, int i7) {
        super.insert(i3, charSequence, i6, i7);
        return this;
    }

    public w(Class cls, w wVar, int i3, int i6) {
        super(wVar, i3, i6);
        this.f1632b = new ArrayList();
        no.nordicsemi.android.support.v18.scanner.b.h(cls, "watcherClass cannot be null");
        this.f1631a = cls;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(char c2) {
        super.append(c2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(char c2) {
        super.append(c2);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable
    public final SpannableStringBuilder replace(int i3, int i6, CharSequence charSequence, int i7, int i8) {
        a();
        super.replace(i3, i6, charSequence, i7, i8);
        e();
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Editable append(CharSequence charSequence, int i3, int i6) {
        super.append(charSequence, i3, i6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final SpannableStringBuilder append(CharSequence charSequence, int i3, int i6) {
        super.append(charSequence, i3, i6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder, android.text.Editable, java.lang.Appendable
    public final Appendable append(CharSequence charSequence, int i3, int i6) {
        super.append(charSequence, i3, i6);
        return this;
    }

    @Override // android.text.SpannableStringBuilder
    public final SpannableStringBuilder append(CharSequence charSequence, Object obj, int i3) {
        super.append(charSequence, obj, i3);
        return this;
    }
}
