package androidx.appcompat.widget;

import android.database.DataSetObserver;

/* JADX INFO: loaded from: classes.dex */
public final class s extends DataSetObserver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ActivityChooserView f937b;

    public /* synthetic */ s(ActivityChooserView activityChooserView, int i3) {
        this.f936a = i3;
        this.f937b = activityChooserView;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        switch (this.f936a) {
            case 0:
                super.onChanged();
                this.f937b.f551a.notifyDataSetChanged();
                return;
            default:
                super.onChanged();
                this.f937b.f551a.getClass();
                throw null;
        }
    }

    @Override // android.database.DataSetObserver
    public void onInvalidated() {
        switch (this.f936a) {
            case 0:
                super.onInvalidated();
                this.f937b.f551a.notifyDataSetInvalidated();
                break;
            default:
                super.onInvalidated();
                break;
        }
    }
}
