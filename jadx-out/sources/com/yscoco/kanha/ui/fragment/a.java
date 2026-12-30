package com.yscoco.kanha.ui.fragment;

import androidx.lifecycle.z;
import com.yscoco.kanha.constant.protocol.AncMode;
import com.yscoco.kanha.constant.protocol.WorkMode;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.data.EqInfo;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.ui.dialog.PickerDialogFragment;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements z, PickerDialogFragment.OnSelectedListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8218a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ DeviceFragment f8219b;

    public /* synthetic */ a(DeviceFragment deviceFragment, int i3) {
        this.f8218a = i3;
        this.f8219b = deviceFragment;
    }

    @Override // androidx.lifecycle.z
    public void onChanged(Object obj) {
        switch (this.f8218a) {
            case 0:
                this.f8219b.updateConnectStateUI(((Boolean) obj).booleanValue());
                break;
            case 1:
                this.f8219b.updateDeviceNameUI((String) obj);
                break;
            case 2:
                this.f8219b.lambda$updateKeysetting$0((UiInfo) obj);
                break;
            case 3:
                this.f8219b.lambda$updateKeysetting$1((UiInfoBT) obj);
                break;
            case 4:
                this.f8219b.updateBatteryUI((BatteryInfo) obj);
                break;
            case 5:
                this.f8219b.updateAncModeUI((AncMode) obj);
                break;
            case 6:
                this.f8219b.updateWorkMode((WorkMode) obj);
                break;
            case 7:
                this.f8219b.updateDoubleConnectMode((WorkMode) obj);
                break;
            case 8:
                this.f8219b.updateSpaceMode((WorkMode) obj);
                break;
            case 9:
                this.f8219b.updateLdacMode((WorkMode) obj);
                break;
            default:
                this.f8219b.updateEqInfoUI((EqInfo) obj);
                break;
        }
    }

    @Override // com.yscoco.kanha.ui.dialog.PickerDialogFragment.OnSelectedListener
    public void onSelected(int i3, String str) {
        this.f8219b.dealLanguageSwitch(i3, str);
    }
}
