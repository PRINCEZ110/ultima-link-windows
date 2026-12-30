package com.yscoco.kanha.ui;

import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.ui.dialog.PickerDialogFragment;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f implements PickerDialogFragment.OnSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8213a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BaseActivity f8214b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ List f8215c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DeviceSide f8216d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Enum f8217e;

    public /* synthetic */ f(BaseActivity baseActivity, List list, DeviceSide deviceSide, Enum r4, int i3) {
        this.f8213a = i3;
        this.f8214b = baseActivity;
        this.f8215c = list;
        this.f8216d = deviceSide;
        this.f8217e = r4;
    }

    @Override // com.yscoco.kanha.ui.dialog.PickerDialogFragment.OnSelectedListener
    public final void onSelected(int i3, String str) {
        switch (this.f8213a) {
            case 0:
                ((KeySettingActivity) this.f8214b).lambda$showSelectDialog$5(this.f8215c, this.f8216d, (UiAction) this.f8217e, i3, str);
                break;
            case 1:
                ((KeySettingActivity) this.f8214b).lambda$showSelectDialogbt$6(this.f8215c, this.f8216d, (UiActionBT) this.f8217e, i3, str);
                break;
            case 2:
                ((KeySettingCaseActivity) this.f8214b).lambda$showSelectDialogbt$6(this.f8215c, this.f8216d, (UiActionBT) this.f8217e, i3, str);
                break;
            default:
                ((KeySettingCaseActivity) this.f8214b).lambda$showSelectDialog$5(this.f8215c, this.f8216d, (UiAction) this.f8217e, i3, str);
                break;
        }
    }
}
