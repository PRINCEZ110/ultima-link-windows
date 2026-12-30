package androidx.appcompat.app;

import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.t3;
import com.google.android.material.internal.NavigationMenuItemView;
import com.google.android.material.navigation.NavigationBarItemView;
import com.google.android.material.navigation.NavigationBarMenuView;

/* JADX INFO: loaded from: classes.dex */
public final class c implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f280a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f281b;

    public /* synthetic */ c(int i3, Object obj) {
        this.f280a = i3;
        this.f281b = obj;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f280a) {
            case 0:
                h hVar = (h) this.f281b;
                hVar.f358v.obtainMessage(1, hVar.f340b).sendToTarget();
                break;
            case 1:
                ((i.b) this.f281b).a();
                break;
            case 2:
                t3 t3Var = ((Toolbar) this.f281b).M;
                j.m mVar = t3Var == null ? null : t3Var.f949b;
                if (mVar != null) {
                    mVar.collapseActionView();
                }
                break;
            case 3:
                NavigationMenuItemView navigationMenuItemView = (NavigationMenuItemView) view;
                com.google.android.material.internal.t tVar = (com.google.android.material.internal.t) this.f281b;
                com.google.android.material.internal.l lVar = tVar.f4529e;
                boolean z4 = true;
                if (lVar != null) {
                    lVar.f4519c = true;
                }
                j.m itemData = navigationMenuItemView.getItemData();
                boolean zQ = tVar.f4527c.q(itemData, tVar, 0);
                if (itemData != null && itemData.isCheckable() && zQ) {
                    tVar.f4529e.b(itemData);
                } else {
                    z4 = false;
                }
                com.google.android.material.internal.l lVar2 = tVar.f4529e;
                if (lVar2 != null) {
                    lVar2.f4519c = false;
                }
                if (z4) {
                    tVar.f(false);
                }
                break;
            default:
                j.m itemData2 = ((NavigationBarItemView) view).getItemData();
                NavigationBarMenuView navigationBarMenuView = (NavigationBarMenuView) this.f281b;
                if (!navigationBarMenuView.C.q(itemData2, navigationBarMenuView.B, 0)) {
                    itemData2.setChecked(true);
                }
                break;
        }
    }
}
