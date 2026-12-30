package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;
import com.google.android.material.textfield.MaterialAutoCompleteTextView;

/* JADX INFO: loaded from: classes.dex */
public final class o0 implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f904a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f905b;

    public /* synthetic */ o0(int i3, Object obj) {
        this.f904a = i3;
        this.f905b = obj;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
        Object item;
        switch (this.f904a) {
            case 0:
                q0 q0Var = (q0) this.f905b;
                AppCompatSpinner appCompatSpinner = q0Var.G;
                appCompatSpinner.setSelection(i3);
                if (appCompatSpinner.getOnItemClickListener() != null) {
                    appCompatSpinner.performItemClick(view, i3, q0Var.D.getItemId(i3));
                }
                q0Var.dismiss();
                break;
            case 1:
                ((SearchView) this.f905b).n(i3);
                break;
            default:
                MaterialAutoCompleteTextView materialAutoCompleteTextView = (MaterialAutoCompleteTextView) this.f905b;
                g2 g2Var = materialAutoCompleteTextView.f4870e;
                if (i3 < 0) {
                    item = !g2Var.f799z.isShowing() ? null : g2Var.f778c.getSelectedItem();
                } else {
                    item = materialAutoCompleteTextView.getAdapter().getItem(i3);
                }
                MaterialAutoCompleteTextView.a(materialAutoCompleteTextView, item);
                AdapterView.OnItemClickListener onItemClickListener = materialAutoCompleteTextView.getOnItemClickListener();
                if (onItemClickListener != null) {
                    if (view == null || i3 < 0) {
                        view = !g2Var.f799z.isShowing() ? null : g2Var.f778c.getSelectedView();
                        i3 = !g2Var.f799z.isShowing() ? -1 : g2Var.f778c.getSelectedItemPosition();
                        j2 = !g2Var.f799z.isShowing() ? Long.MIN_VALUE : g2Var.f778c.getSelectedItemId();
                    }
                    onItemClickListener.onItemClick(g2Var.f778c, view, i3, j2);
                }
                g2Var.dismiss();
                break;
        }
    }
}
