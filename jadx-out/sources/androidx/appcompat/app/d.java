package androidx.appcompat.app;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* JADX INFO: loaded from: classes.dex */
public final class d implements AdapterView.OnItemClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f284a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e f285b;

    public d(e eVar, h hVar) {
        this.f285b = eVar;
        this.f284a = hVar;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i3, long j2) {
        e eVar = this.f285b;
        DialogInterface.OnClickListener onClickListener = eVar.f293h;
        h hVar = this.f284a;
        onClickListener.onClick(hVar.f340b, i3);
        if (eVar.f294i) {
            return;
        }
        hVar.f340b.dismiss();
    }
}
