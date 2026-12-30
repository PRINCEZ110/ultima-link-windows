package androidx.appcompat.widget;

import android.view.View;
import androidx.appcompat.view.menu.ActionMenuItemView;

/* JADX INFO: loaded from: classes.dex */
public final class j extends x1 {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f835j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ View f836k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j(View view, View view2, int i3) {
        super(view2);
        this.f835j = i3;
        this.f836k = view;
    }

    @Override // androidx.appcompat.widget.x1
    public final j.b0 b() {
        g gVar;
        switch (this.f835j) {
            case 0:
                g gVar2 = ((k) this.f836k).f853d.f872t;
                if (gVar2 == null) {
                    return null;
                }
                return gVar2.a();
            case 1:
                return ((ActivityChooserView) this.f836k).getListPopupWindow();
            default:
                j.b bVar = ((ActionMenuItemView) this.f836k).m;
                if (bVar == null || (gVar = ((h) bVar).f803a.f873u) == null) {
                    return null;
                }
                return gVar.a();
        }
    }

    @Override // androidx.appcompat.widget.x1
    public final boolean c() {
        j.b0 b0VarB;
        switch (this.f835j) {
            case 0:
                ((k) this.f836k).f853d.n();
                return true;
            case 1:
                ActivityChooserView activityChooserView = (ActivityChooserView) this.f836k;
                if (activityChooserView.b() || !activityChooserView.f560k) {
                    return true;
                }
                activityChooserView.f551a.getClass();
                throw new IllegalStateException("No data model. Did you call #setDataModel?");
            default:
                ActionMenuItemView actionMenuItemView = (ActionMenuItemView) this.f836k;
                j.j jVar = actionMenuItemView.f464k;
                return jVar != null && jVar.c(actionMenuItemView.f461h) && (b0VarB = b()) != null && b0VarB.b();
        }
    }

    @Override // androidx.appcompat.widget.x1
    public boolean d() {
        switch (this.f835j) {
            case 0:
                m mVar = ((k) this.f836k).f853d;
                if (mVar.f874v != null) {
                    return false;
                }
                mVar.d();
                return true;
            case 1:
                ((ActivityChooserView) this.f836k).a();
                return true;
            default:
                return super.d();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ActionMenuItemView actionMenuItemView) {
        super(actionMenuItemView);
        this.f835j = 2;
        this.f836k = actionMenuItemView;
    }
}
