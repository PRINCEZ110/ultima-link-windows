package androidx.appcompat.widget;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.ViewGroup;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: loaded from: classes.dex */
public final class t2 implements TextWatcher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f946a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f947b;

    public /* synthetic */ t2(ViewGroup viewGroup, int i3) {
        this.f946a = i3;
        this.f947b = viewGroup;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(Editable editable) {
        switch (this.f946a) {
            case 0:
            case 1:
                break;
            default:
                TextInputLayout textInputLayout = (TextInputLayout) this.f947b;
                textInputLayout.t(!textInputLayout.f4924y0, false);
                if (textInputLayout.f4897k) {
                    textInputLayout.n(editable);
                }
                if (textInputLayout.f4912s) {
                    textInputLayout.u(editable);
                }
                break;
        }
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        int i8 = this.f946a;
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(CharSequence charSequence, int i3, int i6, int i7) {
        switch (this.f946a) {
            case 0:
                SearchView searchView = (SearchView) this.f947b;
                Editable text = searchView.f654p.getText();
                searchView.V = text;
                boolean zIsEmpty = TextUtils.isEmpty(text);
                searchView.v(!zIsEmpty);
                int i8 = 8;
                if (searchView.U && !searchView.N && zIsEmpty) {
                    searchView.f659u.setVisibility(8);
                    i8 = 0;
                }
                searchView.f661w.setVisibility(i8);
                searchView.r();
                searchView.u();
                charSequence.toString();
                break;
            case 1:
                ((com.google.android.material.search.SearchView) this.f947b).f4691k.setVisibility(charSequence.length() > 0 ? 0 : 8);
                break;
        }
    }

    private final void a(Editable editable) {
    }

    private final void b(Editable editable) {
    }

    private final void c(int i3, int i6, int i7, CharSequence charSequence) {
    }

    private final void d(int i3, int i6, int i7, CharSequence charSequence) {
    }

    private final void e(int i3, int i6, int i7, CharSequence charSequence) {
    }

    private final void f(int i3, int i6, int i7, CharSequence charSequence) {
    }
}
