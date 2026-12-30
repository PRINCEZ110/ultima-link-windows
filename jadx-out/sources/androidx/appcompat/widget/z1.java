package androidx.appcompat.widget;

import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class z1 implements AdapterView.OnItemSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f1020b;

    public /* synthetic */ z1(int i3, Object obj) {
        this.f1019a = i3;
        this.f1020b = obj;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i3, long j2) {
        u1 u1Var;
        switch (this.f1019a) {
            case 0:
                if (i3 != -1 && (u1Var = ((g2) this.f1020b).f778c) != null) {
                    u1Var.setListSelectionHidden(false);
                    break;
                }
                break;
            default:
                ((SearchView) this.f1020b).o(i3);
                break;
        }
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
        int i3 = this.f1019a;
    }

    private final void a(AdapterView adapterView) {
    }

    private final void b(AdapterView adapterView) {
    }
}
