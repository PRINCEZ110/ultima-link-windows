package com.yscoco.kanha.ui;

import android.app.AlertDialog;
import android.view.View;
import com.yscoco.kanha.data.DeviceListItem;
import com.yscoco.kanha.databinding.DialogDeviceRenameBinding;
import com.yscoco.kanha.databinding.DialogPickerBinding;
import com.yscoco.kanha.ui.adapter.DeviceListAdapter;
import com.yscoco.kanha.ui.adapter.DeviceScanListAdapter;
import com.yscoco.kanha.ui.dialog.DeviceRenameFragment;
import com.yscoco.kanha.ui.dialog.PickerDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k implements View.OnClickListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8236a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f8237b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f8238c;

    public /* synthetic */ k(int i3, Object obj, Object obj2) {
        this.f8236a = i3;
        this.f8237b = obj;
        this.f8238c = obj2;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.f8236a) {
            case 0:
                ((SplashActivity) this.f8237b).lambda$showPolicyDialog$2((AlertDialog) this.f8238c, view);
                break;
            case 1:
                ((DeviceListAdapter) this.f8237b).lambda$onBindViewHolder$0((DeviceListItem) this.f8238c, view);
                break;
            case 2:
                ((DeviceScanListAdapter) this.f8237b).lambda$onBindViewHolder$0((DeviceListItem) this.f8238c, view);
                break;
            case 3:
                ((DeviceRenameFragment) this.f8237b).lambda$onCreateDialog$0((DialogDeviceRenameBinding) this.f8238c, view);
                break;
            default:
                ((PickerDialogFragment) this.f8237b).lambda$onCreateDialog$0((DialogPickerBinding) this.f8238c, view);
                break;
        }
    }
}
