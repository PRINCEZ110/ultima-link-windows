package com.yscoco.kanha.ui.fragment;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.Toast;
import androidx.appcompat.app.u0;
import androidx.constraintlayout.widget.m;
import androidx.fragment.app.FragmentActivity;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.DeviceChip;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.AncMode;
import com.yscoco.kanha.constant.protocol.EqPreset;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.constant.protocol.WorkMode;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.EqInfo;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.databinding.FragmentDeviceBinding;
import com.yscoco.kanha.manager.ActivityManager;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.ui.ActivityDualConnection;
import com.yscoco.kanha.ui.DeviceFindActivity;
import com.yscoco.kanha.ui.EqActivity;
import com.yscoco.kanha.ui.HomeActivity;
import com.yscoco.kanha.ui.KeySettingActivity;
import com.yscoco.kanha.ui.KeySettingCaseActivity;
import com.yscoco.kanha.ui.OtaUpgradeActivity;
import com.yscoco.kanha.ui.base.BaseFragment;
import com.yscoco.kanha.ui.dialog.DeviceRenameFragment;
import com.yscoco.kanha.ui.dialog.MsgDialogFragment;
import com.yscoco.kanha.ui.dialog.PickerDialogFragment;
import com.yscoco.kanha.viewmodel.DevicePopViewModel;
import com.yscoco.kanha.viewmodel.DeviceViewModel;
import com.yscoco.kanha.viewmodel.EqViewModel;
import com.yscoco.kanha.viewmodel.KeySettingViewModel;
import com.yscoco.lib.util.MultiLanguageUtils;
import com.yscoco.lib.util.ThemeUtil;
import com.yscoco.lib.util.ToastUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class DeviceFragment extends BaseFragment<FragmentDeviceBinding> {
    private m defaultClBatteryConstraints;
    private DeviceInfo deviceInfo;
    private DevicePopViewModel devicePopViewModel;
    private EqViewModel eqViewModel;
    private List<String> language;
    private DeviceViewModel viewModel;
    private KeySettingViewModel viewModel2;
    private final PickerDialogFragment pickerDialogFragment = new PickerDialogFragment();
    private final MsgDialogFragment msgDialogFragment = new MsgDialogFragment();
    private final DeviceRenameFragment deviceRenameFragment = new DeviceRenameFragment();
    private boolean isLdacSwitchChangingByCode = false;

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.fragment.DeviceFragment$11, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass11 {
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$AncMode;
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset;
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction;
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT;

        static {
            int[] iArr = new int[UiFunctionBT.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT = iArr;
            try {
                iArr[UiFunctionBT.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.VOICE_ASSISTANT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.PREVIOUS_SONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.NEXT_SONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.RECALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.INCREASE_VOLUME.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.DECREASE_VOLUME.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.PLAY_OR_PAUSE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.GAME_MODE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.ANC_SETTING.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.SPACE_MODE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            int[] iArr2 = new int[EqPreset.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset = iArr2;
            try {
                iArr2[EqPreset.NATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.ROCK_ROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.POP_MUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.CLASSIC_MUSIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.JAZZ.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.COUNTRY_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.CUSTOM1.ordinal()] = 7;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.CUSTOM2.ordinal()] = 8;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.Balance_Sound.ordinal()] = 9;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.Signature_Sound.ordinal()] = 10;
            } catch (NoSuchFieldError unused21) {
            }
            int[] iArr3 = new int[UiFunction.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction = iArr3;
            try {
                iArr3[UiFunction.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PREVIOUS_SONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.NEXT_SONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.INCREASE_VOLUME.ordinal()] = 4;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.DECREASE_VOLUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PLAY_OR_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused27) {
            }
            int[] iArr4 = new int[AncMode.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$AncMode = iArr4;
            try {
                iArr4[AncMode.OFF.ordinal()] = 1;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$AncMode[AncMode.ANC.ordinal()] = 2;
            } catch (NoSuchFieldError unused29) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$AncMode[AncMode.PASS.ordinal()] = 3;
            } catch (NoSuchFieldError unused30) {
            }
        }
    }

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.fragment.DeviceFragment$9, reason: invalid class name */
    public class AnonymousClass9 implements DeviceRenameFragment.OnDialogClick {
        public AnonymousClass9() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onConfirm$0(Boolean bool) {
            if (bool.booleanValue()) {
                DeviceFragment.this.showEditNameSuccessTip();
            } else {
                DeviceFragment.this.showEditNameFailTip();
            }
        }

        @Override // com.yscoco.kanha.ui.dialog.DeviceRenameFragment.OnDialogClick
        public void onCancel() {
        }

        @Override // com.yscoco.kanha.ui.dialog.DeviceRenameFragment.OnDialogClick
        public void onConfirm(String str) {
            DeviceFragment.this.viewModel.setDeviceName(str, new d(5, this));
        }
    }

    private void applyHeadsetCaseBatteryConstraints() {
        m mVar = new m();
        mVar.e(((FragmentDeviceBinding) this.binding).clBattery);
        int id = ((FragmentDeviceBinding) this.binding).ivBatteryCase.getId();
        int id2 = ((FragmentDeviceBinding) this.binding).tvBatteryCase.getId();
        int iApplyDimension = (int) TypedValue.applyDimension(1, 8.0f, getResources().getDisplayMetrics());
        mVar.d(id, 6);
        mVar.d(id, 7);
        mVar.d(id, 3);
        mVar.d(id, 4);
        mVar.d(id2, 6);
        mVar.d(id2, 7);
        mVar.d(id2, 3);
        mVar.d(id2, 4);
        mVar.f(id, 6, 0, 6, 0);
        mVar.f(id, 3, 0, 3, iApplyDimension);
        mVar.f(id2, 3, id, 4, 0);
        mVar.f(id2, 6, 0, 6, 0);
        mVar.b(((FragmentDeviceBinding) this.binding).clBattery);
    }

    public static int compareVersion(String str, String str2) {
        String[] strArrSplit = str.split("\\.");
        String[] strArrSplit2 = str2.split("\\.");
        for (int i3 = 0; i3 < strArrSplit.length && i3 < strArrSplit2.length; i3++) {
            int i6 = Integer.parseInt(strArrSplit[i3]);
            int i7 = Integer.parseInt(strArrSplit2[i3]);
            if (i6 < i7) {
                return -1;
            }
            if (i6 > i7) {
                return 1;
            }
        }
        if (strArrSplit.length != strArrSplit2.length) {
            return strArrSplit.length - strArrSplit2.length;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dealLanguageSwitch(int i3, String str) {
        if (str.equals(getString(R.string.language_nepali))) {
            MultiLanguageUtils.changeLanguage(c(), "ne", "");
        }
        if (str.equals(getString(R.string.language_hindi))) {
            MultiLanguageUtils.changeLanguage(c(), "hi", "");
        }
        if (str.equals(getString(R.string.language_english))) {
            FragmentActivity fragmentActivityC = c();
            Locale locale = Locale.ENGLISH;
            MultiLanguageUtils.changeLanguage(fragmentActivityC, locale.getLanguage(), locale.getCountry());
        }
        if (str.equals(getString(R.string.follow_system))) {
            MultiLanguageUtils.changeLanguage(c(), "", "");
        }
        ActivityManager.getInstance().recreate();
        ((HomeActivity) c()).changeFragment(0);
    }

    private String getEqPresetName(EqPreset eqPreset) {
        switch (AnonymousClass11.$SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[eqPreset.ordinal()]) {
            case 1:
                return getString(R.string.nature);
            case 2:
                return getString(R.string.rock_roll);
            case 3:
                return getString(R.string.pop_music);
            case 4:
                return getString(R.string.classical_music);
            case 5:
                return getString(R.string.jazz);
            case 6:
                return getString(R.string.country_music);
            case 7:
                return getString(R.string.custom_1);
            case 8:
                return getString(R.string.custom_2);
            case 9:
                return getString(R.string.Balance);
            case 10:
                return getString(R.string.signature);
            default:
                return null;
        }
    }

    private int getUiFunctionString(UiFunction uiFunction) {
        if (uiFunction == null) {
            return R.string.none;
        }
        switch (AnonymousClass11.$SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[uiFunction.ordinal()]) {
            case 1:
                return R.string.none;
            case 2:
                return R.string.previous_song;
            case 3:
                return R.string.next_song;
            case 4:
                return R.string.increase_volume;
            case 5:
                return R.string.decrease_volume;
            case 6:
                return R.string.play_or_pause;
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    private int getUiFunctionStringbt(UiFunctionBT uiFunctionBT) {
        if (uiFunctionBT == null) {
            return R.string.none;
        }
        switch (AnonymousClass11.$SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[uiFunctionBT.ordinal()]) {
            case 1:
                return R.string.none;
            case 2:
                return R.string.voice_assistant;
            case 3:
                return R.string.previous_song;
            case 4:
                return R.string.next_song;
            case 5:
                return R.string.callback;
            case 6:
                return R.string.increase_volume;
            case 7:
                return R.string.decrease_volume;
            case 8:
                return R.string.play_or_pause;
            case 9:
                return R.string.game_mode;
            case 10:
                return R.string.anc;
            case 11:
                return R.string.space_mode;
            default:
                throw new IncompatibleClassChangeError();
        }
    }

    private boolean isDeviceDisconnected() {
        return !Boolean.TRUE.equals(this.viewModel.getConnectStateLiveData().d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isShowDisconnected() {
        if (!isDeviceDisconnected()) {
            return false;
        }
        showDeviceDisconnectTip();
        return true;
    }

    private void jumpDeviceFindActivity() {
        startActivity(new Intent(c(), (Class<?>) DeviceFindActivity.class));
    }

    private void jumpEqActivity() {
        startActivity(new Intent(c(), (Class<?>) EqActivity.class));
    }

    private void jumpKeySettingActivity() {
        startActivity(new Intent(c(), (Class<?>) KeySettingActivity.class));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$10(View view) {
        if (isShowDisconnected()) {
            return;
        }
        showLdacConfirmDialog(((FragmentDeviceBinding) this.binding).swLdac, !((FragmentDeviceBinding) this.binding).swLdac.isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$11(CompoundButton compoundButton, boolean z4) {
        if (compoundButton.isPressed()) {
            if (isShowDisconnected()) {
                compoundButton.setChecked(!compoundButton.isChecked());
            } else {
                this.viewModel.setDualConnect(compoundButton.isChecked());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$2(View view) {
        jumpDeviceFindActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3(View view) {
        showLanguageDialog();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$4(View view) {
        if (isShowDisconnected()) {
            return;
        }
        if (this.viewModel.isSupportAnc()) {
            this.viewModel.setAncMode(AncMode.ANC);
        } else {
            ToastUtil.showToast(getContext(), getString(R.string.not_support_anc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$5(View view) {
        if (isShowDisconnected()) {
            return;
        }
        if (this.viewModel.isSupportAnc()) {
            this.viewModel.setAncMode(AncMode.OFF);
        } else {
            ToastUtil.showToast(getContext(), getString(R.string.not_support_anc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$6(View view) {
        if (isShowDisconnected()) {
            return;
        }
        if (this.viewModel.isSupportAnc()) {
            this.viewModel.setAncMode(AncMode.PASS);
        } else {
            ToastUtil.showToast(getContext(), getString(R.string.not_support_anc));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$7(CompoundButton compoundButton, boolean z4) {
        if (compoundButton.isPressed()) {
            if (isShowDisconnected()) {
                compoundButton.setChecked(!compoundButton.isChecked());
                return;
            }
            Product currentProduct = DeviceManager.getInstance().getCurrentProduct();
            if (currentProduct == null || !currentProduct.isSupportGameMode()) {
                compoundButton.setChecked(!compoundButton.isChecked());
            } else if (compoundButton.isChecked()) {
                this.viewModel.setWorkMode(WorkMode.GAME);
            } else {
                this.viewModel.setWorkMode(WorkMode.NORMAL);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$8(CompoundButton compoundButton, boolean z4) {
        if (compoundButton.isPressed()) {
            if (isShowDisconnected()) {
                compoundButton.setChecked(!compoundButton.isChecked());
            } else if (this.viewModel.isSupportSpatialAudio()) {
                this.viewModel.setSpaceMode(compoundButton.isChecked());
            } else {
                compoundButton.setChecked(!compoundButton.isChecked());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$9(CompoundButton compoundButton, boolean z4) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateKeysetting$0(UiInfo uiInfo) {
        UiInfo uiInfo2 = (UiInfo) this.viewModel2.getUiInfoLiveData().d();
        if (uiInfo2 != null) {
            ((FragmentDeviceBinding) this.binding).tvRightEar.setText("R:" + getString(getUiFunctionString(uiInfo2.getRightOneClickFunction())));
            ((FragmentDeviceBinding) this.binding).tvLeftEar.setText("L:" + getString(getUiFunctionString(uiInfo2.getLeftOneClickFunction())));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateKeysetting$1(UiInfoBT uiInfoBT) {
        UiInfoBT uiInfoBT2 = (UiInfoBT) this.viewModel2.getUiInfoBTLiveData().d();
        if (uiInfoBT2 != null) {
            ((FragmentDeviceBinding) this.binding).tvRightEar.setText("R:" + getString(getUiFunctionStringbt(uiInfoBT2.getRightOneClickFunction())));
            ((FragmentDeviceBinding) this.binding).tvLeftEar.setText("L:" + getString(getUiFunctionStringbt(uiInfoBT2.getLeftOneClickFunction())));
        }
    }

    private void showDeviceDisconnectTip() {
        ToastUtil.showToast(c(), getString(R.string.device_not_connected));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEditNameFailTip() {
        if (this.msgDialogFragment.isAdded()) {
            return;
        }
        this.msgDialogFragment.setTitle(getString(R.string.rename_device));
        this.msgDialogFragment.setMsg(getString(R.string.edit_device_name_failed));
        this.msgDialogFragment.setShowCancel(false);
        this.msgDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showEditNameSuccessTip() {
        if (this.msgDialogFragment.isAdded()) {
            return;
        }
        this.msgDialogFragment.setTitle(getString(R.string.edit_device_name_success));
        this.msgDialogFragment.setMsg(getString(R.string.edit_device_name_reboot));
        this.msgDialogFragment.setShowCancel(false);
        this.msgDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    private void showLanguageDialog() {
        int i3;
        if (this.pickerDialogFragment.isAdded()) {
            return;
        }
        this.pickerDialogFragment.setData(this.language);
        this.pickerDialogFragment.setSelectedListener(new a(this, 11));
        Locale languageSetting = MultiLanguageUtils.getLanguageSetting();
        if (languageSetting.getLanguage().equals("ne")) {
            i3 = 2;
        } else {
            i3 = languageSetting.getLanguage().equals("hi") ? 1 : 0;
        }
        this.pickerDialogFragment.setDefaultPosition(i3);
        this.pickerDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    private void showLdacConfirmDialog(final Switch r3, final boolean z4) {
        if (this.msgDialogFragment.isAdded()) {
            return;
        }
        this.msgDialogFragment.setTitle(getString(R.string.ldac_mode));
        this.msgDialogFragment.setMsg("After Switch Sony-LDAC Sound mode, the earbuds will temporarily reconnect to switch the audio protocol.\nDuring this process, The earbuds may disconnect briefly, and the app will return to the connection interface.");
        this.msgDialogFragment.setShowCancel(true);
        this.msgDialogFragment.setConfirmText(getString(R.string.ok));
        this.msgDialogFragment.setOnDialogClick(new MsgDialogFragment.OnDialogClick() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.10
            @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
            public void onCancel() {
            }

            @Override // com.yscoco.kanha.ui.dialog.MsgDialogFragment.OnDialogClick
            public void onConfirm() {
                DeviceFragment.this.isLdacSwitchChangingByCode = true;
                r3.setChecked(z4);
                DeviceFragment.this.isLdacSwitchChangingByCode = false;
                DeviceFragment.this.viewModel.setLdacMode(z4);
            }
        });
        this.msgDialogFragment.show(getChildFragmentManager(), this.TAG);
    }

    private void showRenameDialog() {
        if (this.deviceRenameFragment.isAdded()) {
            return;
        }
        this.deviceRenameFragment.setOnDialogClick(new AnonymousClass9());
        this.deviceRenameFragment.show(getChildFragmentManager(), this.TAG);
    }

    private void showToast(String str) {
        Toast.makeText(c(), str, 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateAncModeUI(AncMode ancMode) {
        ((FragmentDeviceBinding) this.binding).btAnc.setSelected(false);
        ((FragmentDeviceBinding) this.binding).btOff.setSelected(false);
        ((FragmentDeviceBinding) this.binding).btPass.setSelected(false);
        int i3 = AnonymousClass11.$SwitchMap$com$yscoco$kanha$constant$protocol$AncMode[ancMode.ordinal()];
        if (i3 == 1) {
            ((FragmentDeviceBinding) this.binding).btOff.setSelected(true);
        } else if (i3 == 2) {
            ((FragmentDeviceBinding) this.binding).btAnc.setSelected(true);
        } else {
            if (i3 != 3) {
                return;
            }
            ((FragmentDeviceBinding) this.binding).btPass.setSelected(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @SuppressLint({"SetTextI18n"})
    public void updateBatteryUI(BatteryInfo batteryInfo) {
        DeviceInfo deviceInfo = this.deviceInfo;
        if (deviceInfo == null) {
            return;
        }
        Product productById = Product.getProductById(deviceInfo.getProductId());
        Product.HeadsetDeviceType headsetDeviceType = productById != null ? productById.getHeadsetDeviceType() : null;
        if (headsetDeviceType == Product.HeadsetDeviceType.HEAD_MOUNTED || headsetDeviceType == Product.HeadsetDeviceType.SPEAKER) {
            m mVar = this.defaultClBatteryConstraints;
            if (mVar != null) {
                mVar.b(((FragmentDeviceBinding) this.binding).clBattery);
            }
            applyHeadsetCaseBatteryConstraints();
            ((FragmentDeviceBinding) this.binding).ivBatteryLeft.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).tvBatteryLeft.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).ivBatteryRight.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).tvBatteryRight.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).ivBatteryCase.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).tvBatteryCase.setVisibility(0);
            int caseBattery = batteryInfo.getCaseBattery();
            if (caseBattery <= 0) {
                caseBattery = batteryInfo.getLeftBattery();
            }
            ((FragmentDeviceBinding) this.binding).tvBatteryCase.setText(caseBattery + "%");
            return;
        }
        m mVar2 = this.defaultClBatteryConstraints;
        if (mVar2 != null) {
            mVar2.b(((FragmentDeviceBinding) this.binding).clBattery);
        }
        ((FragmentDeviceBinding) this.binding).ivBatteryLeft.setVisibility(0);
        ((FragmentDeviceBinding) this.binding).tvBatteryLeft.setVisibility(0);
        ((FragmentDeviceBinding) this.binding).ivBatteryRight.setVisibility(0);
        ((FragmentDeviceBinding) this.binding).tvBatteryRight.setVisibility(0);
        ((FragmentDeviceBinding) this.binding).tvBatteryLeft.setText(batteryInfo.getLeftBattery() + "%");
        ((FragmentDeviceBinding) this.binding).tvBatteryRight.setText(batteryInfo.getRightBattery() + "%");
        if (this.deviceInfo.getProductId() == Product.XH68.getProductId()) {
            ((FragmentDeviceBinding) this.binding).ivBatteryCase.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).tvBatteryCase.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).tvBatteryCase.setText(batteryInfo.getCaseBattery() + "%");
        } else {
            ((FragmentDeviceBinding) this.binding).ivBatteryCase.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).tvBatteryCase.setVisibility(8);
        }
        if (batteryInfo.getLeftBattery() == 0) {
            this.deviceInfo.setSide(0);
        }
        if (batteryInfo.getRightBattery() == 0) {
            this.deviceInfo.setSide(1);
        } else {
            if (batteryInfo.getLeftBattery() == 0 || batteryInfo.getRightBattery() == 0) {
                return;
            }
            this.deviceInfo.setSide(2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateConnectStateUI(boolean z4) {
        ((FragmentDeviceBinding) this.binding).tvConnectionState.setText(z4 ? R.string.connected : R.string.disconnect);
        ((FragmentDeviceBinding) this.binding).tvConnectionState.setSelected(z4);
        if (!z4) {
            ((FragmentDeviceBinding) this.binding).tvBatteryLeft.setText("-");
            ((FragmentDeviceBinding) this.binding).tvBatteryRight.setText("-");
            ((FragmentDeviceBinding) this.binding).tvBatteryCase.setText("-");
            m mVar = this.defaultClBatteryConstraints;
            if (mVar != null) {
                mVar.b(((FragmentDeviceBinding) this.binding).clBattery);
            }
            ((FragmentDeviceBinding) this.binding).ivBatteryLeft.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).tvBatteryLeft.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).ivBatteryRight.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).tvBatteryRight.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).ivBatteryCase.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).tvBatteryCase.setVisibility(8);
            ((HomeActivity) c()).changeFragment(0);
            return;
        }
        this.viewModel.getDeviceName();
        this.viewModel.getBattery();
        this.viewModel.getDoubleDeviceName();
        this.viewModel.getWorkMode();
        this.viewModel.getSpaceMode();
        this.viewModel.getLdacMode();
        this.viewModel.getDoubleConnect();
        this.viewModel.getAncMode();
        this.eqViewModel.getEqInfo();
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        this.deviceInfo = currentDeviceInfo;
        if (Product.getProductById(currentDeviceInfo.getProductId()).isSupportAnc()) {
            ((FragmentDeviceBinding) this.binding).clAnc.setVisibility(0);
        } else {
            ((FragmentDeviceBinding) this.binding).clAnc.setVisibility(8);
        }
        DeviceInfo deviceInfo = this.deviceInfo;
        if (deviceInfo != null) {
            ((FragmentDeviceBinding) this.binding).ivDeviceImage.setImageResource(deviceInfo.getImageResId());
        }
        if (this.deviceInfo.getProductId() == Product.AK.getProductId() || this.deviceInfo.getProductId() == Product.f8169x2.getProductId()) {
            ((FragmentDeviceBinding) this.binding).btBl.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).btSg.setVisibility(0);
        } else {
            ((FragmentDeviceBinding) this.binding).btBl.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).btSg.setVisibility(8);
        }
        Product productById = Product.getProductById(this.deviceInfo.getProductId());
        boolean z6 = productById != null && productById.isSupportDualConnect();
        boolean z7 = productById != null && productById.isSupportSpatialAudio();
        boolean z8 = productById != null && productById.isSupportLdac();
        ((FragmentDeviceBinding) this.binding).clSettings2.setVisibility(productById != null && productById.isSupportGameMode() ? 0 : 8);
        if (this.deviceInfo.getProductId() == Product.XH68.getProductId()) {
            ((FragmentDeviceBinding) this.binding).tvGameDesc.setVisibility(0);
        } else {
            ((FragmentDeviceBinding) this.binding).tvGameDesc.setVisibility(8);
        }
        ((FragmentDeviceBinding) this.binding).tvDoubleConnectDesc.setVisibility(z6 ? 0 : 8);
        ((FragmentDeviceBinding) this.binding).tvLdacDesc.setVisibility(z8 ? 0 : 8);
        if (this.deviceInfo.getProductId() == Product.BOOM_181.getProductId()) {
            ((FragmentDeviceBinding) this.binding).button.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).tvFirmwareDate.setVisibility(0);
            ((FragmentDeviceBinding) this.binding).dateUpdate.setVisibility(0);
            String version = this.viewModel.getVersion();
            ((FragmentDeviceBinding) this.binding).tvFirmwareDate.setText("Firmware version:V" + version);
            updateVersion(version);
        } else {
            ((FragmentDeviceBinding) this.binding).button.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).tvFirmwareDate.setVisibility(8);
            ((FragmentDeviceBinding) this.binding).dateUpdate.setVisibility(8);
        }
        ((FragmentDeviceBinding) this.binding).clDoubleConnect.setVisibility(z6 ? 0 : 8);
        ((FragmentDeviceBinding) this.binding).clSpace.setVisibility(z7 ? 0 : 8);
        ((FragmentDeviceBinding) this.binding).clLdac.setVisibility(z8 ? 0 : 8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDeviceNameUI(String str) {
        ((FragmentDeviceBinding) this.binding).textView.setText(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDoubleConnectMode(WorkMode workMode) {
        if (workMode == WorkMode.GAME) {
            ((FragmentDeviceBinding) this.binding).swDoubleConnect.setChecked(true);
        } else {
            ((FragmentDeviceBinding) this.binding).swDoubleConnect.setChecked(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEqInfoUI(EqInfo eqInfo) {
        EqPreset eqPreset = eqInfo.getEqPreset();
        ((FragmentDeviceBinding) this.binding).deviceEq.setText(getEqPresetName(eqPreset));
        if (eqPreset == EqPreset.Signature_Sound) {
            ((FragmentDeviceBinding) this.binding).btSg.setSelected(true);
            ((FragmentDeviceBinding) this.binding).btBl.setSelected(false);
        } else if (eqPreset == EqPreset.Balance_Sound) {
            ((FragmentDeviceBinding) this.binding).btBl.setSelected(true);
            ((FragmentDeviceBinding) this.binding).btSg.setSelected(false);
        } else {
            ((FragmentDeviceBinding) this.binding).btBl.setSelected(false);
            ((FragmentDeviceBinding) this.binding).btSg.setSelected(false);
        }
    }

    private void updateKeysetting() {
        DeviceInfo deviceInfo = this.deviceInfo;
        if (deviceInfo == null) {
            return;
        }
        Product productById = Product.getProductById(deviceInfo.getProductId());
        if (productById.getDeviceChip() == DeviceChip.JL) {
            this.viewModel2.getUiInfoLiveData().e(this, new a(this, 2));
        }
        if (productById.getDeviceChip() == DeviceChip.BT) {
            this.viewModel2.getUiInfoBTLiveData().e(this, new a(this, 3));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateLdacMode(WorkMode workMode) {
        if (workMode == WorkMode.GAME) {
            ((FragmentDeviceBinding) this.binding).swLdac.setChecked(true);
        } else {
            ((FragmentDeviceBinding) this.binding).swLdac.setChecked(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateSpaceMode(WorkMode workMode) {
        if (workMode == WorkMode.GAME) {
            ((FragmentDeviceBinding) this.binding).swSpace.setChecked(true);
        } else {
            ((FragmentDeviceBinding) this.binding).swSpace.setChecked(false);
        }
    }

    private void updateVersion(String str) {
        String strSubstring = str.substring(Math.max(0, str.length() - 5));
        ((FragmentDeviceBinding) this.binding).tvFirmwareDate.setText("Firmware version:V" + strSubstring);
        if (compareVersion(strSubstring, "1.0.0") == 0) {
            ((FragmentDeviceBinding) this.binding).dateUpdate.setText(R.string.latest_version);
            ((FragmentDeviceBinding) this.binding).button.setVisibility(8);
        } else {
            ((FragmentDeviceBinding) this.binding).dateUpdate.setText(R.string.has_new_version_to_update);
            ((FragmentDeviceBinding) this.binding).button.setVisibility(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateWorkMode(WorkMode workMode) {
        if (workMode == WorkMode.GAME) {
            ((FragmentDeviceBinding) this.binding).swGameMode.setChecked(true);
        } else {
            ((FragmentDeviceBinding) this.binding).swGameMode.setChecked(false);
        }
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment, androidx.lifecycle.i
    public b1.b getDefaultViewModelCreationExtras() {
        return b1.a.f2580b;
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initData() {
        Object[] objArr = {getString(R.string.language_english), getString(R.string.language_hindi), getString(R.string.language_nepali)};
        ArrayList arrayList = new ArrayList(3);
        for (int i3 = 0; i3 < 3; i3++) {
            Object obj = objArr[i3];
            Objects.requireNonNull(obj);
            arrayList.add(obj);
        }
        this.language = Collections.unmodifiableList(arrayList);
        this.eqViewModel = (EqViewModel) new u0(this).s(EqViewModel.class);
        this.viewModel2 = (KeySettingViewModel) new u0(this).s(KeySettingViewModel.class);
        DeviceViewModel deviceViewModel = (DeviceViewModel) new u0(this).s(DeviceViewModel.class);
        this.viewModel = deviceViewModel;
        deviceViewModel.getConnectStateLiveData().e(this, new a(this, 0));
        this.viewModel.getDeviceNameLiveData().e(this, new a(this, 1));
        this.viewModel.getDeviceName();
        this.viewModel.getBatteryLiveData().e(this, new a(this, 4));
        this.viewModel.getAncModeLiveData().e(this, new a(this, 5));
        this.viewModel.getWorkModeLiveData().e(this, new a(this, 6));
        this.viewModel.getDoubleConnectLiveData().e(this, new a(this, 7));
        this.viewModel.getSpaceModeLiveData().e(this, new a(this, 8));
        this.viewModel.getLdacLiveData().e(this, new a(this, 9));
        this.eqViewModel.getEqInfoLiveData().e(this, new a(this, 10));
        updateKeysetting();
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initListener() {
        final int i3 = 0;
        ((FragmentDeviceBinding) this.binding).meFindDevice.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8221b;

            {
                this.f8221b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f8221b.lambda$initListener$2(view);
                        break;
                    case 1:
                        this.f8221b.lambda$initListener$3(view);
                        break;
                    case 2:
                        this.f8221b.lambda$initListener$4(view);
                        break;
                    case 3:
                        this.f8221b.lambda$initListener$5(view);
                        break;
                    case 4:
                        this.f8221b.lambda$initListener$6(view);
                        break;
                    default:
                        this.f8221b.lambda$initListener$10(view);
                        break;
                }
            }
        });
        final int i6 = 1;
        ((FragmentDeviceBinding) this.binding).meLanguage.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8221b;

            {
                this.f8221b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        this.f8221b.lambda$initListener$2(view);
                        break;
                    case 1:
                        this.f8221b.lambda$initListener$3(view);
                        break;
                    case 2:
                        this.f8221b.lambda$initListener$4(view);
                        break;
                    case 3:
                        this.f8221b.lambda$initListener$5(view);
                        break;
                    case 4:
                        this.f8221b.lambda$initListener$6(view);
                        break;
                    default:
                        this.f8221b.lambda$initListener$10(view);
                        break;
                }
            }
        });
        ((FragmentDeviceBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                FragmentActivity fragmentActivityC = DeviceFragment.this.c();
                if (fragmentActivityC instanceof HomeActivity) {
                    ((HomeActivity) fragmentActivityC).changeFragment(0);
                }
            }
        });
        ((FragmentDeviceBinding) this.binding).button.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DeviceFragment.this.startActivity(new Intent(DeviceFragment.this.getContext(), (Class<?>) OtaUpgradeActivity.class));
            }
        });
        final int i7 = 2;
        ((FragmentDeviceBinding) this.binding).btAnc.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8221b;

            {
                this.f8221b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i7) {
                    case 0:
                        this.f8221b.lambda$initListener$2(view);
                        break;
                    case 1:
                        this.f8221b.lambda$initListener$3(view);
                        break;
                    case 2:
                        this.f8221b.lambda$initListener$4(view);
                        break;
                    case 3:
                        this.f8221b.lambda$initListener$5(view);
                        break;
                    case 4:
                        this.f8221b.lambda$initListener$6(view);
                        break;
                    default:
                        this.f8221b.lambda$initListener$10(view);
                        break;
                }
            }
        });
        final int i8 = 3;
        ((FragmentDeviceBinding) this.binding).btOff.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8221b;

            {
                this.f8221b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i8) {
                    case 0:
                        this.f8221b.lambda$initListener$2(view);
                        break;
                    case 1:
                        this.f8221b.lambda$initListener$3(view);
                        break;
                    case 2:
                        this.f8221b.lambda$initListener$4(view);
                        break;
                    case 3:
                        this.f8221b.lambda$initListener$5(view);
                        break;
                    case 4:
                        this.f8221b.lambda$initListener$6(view);
                        break;
                    default:
                        this.f8221b.lambda$initListener$10(view);
                        break;
                }
            }
        });
        final int i9 = 4;
        ((FragmentDeviceBinding) this.binding).btPass.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8221b;

            {
                this.f8221b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i9) {
                    case 0:
                        this.f8221b.lambda$initListener$2(view);
                        break;
                    case 1:
                        this.f8221b.lambda$initListener$3(view);
                        break;
                    case 2:
                        this.f8221b.lambda$initListener$4(view);
                        break;
                    case 3:
                        this.f8221b.lambda$initListener$5(view);
                        break;
                    case 4:
                        this.f8221b.lambda$initListener$6(view);
                        break;
                    default:
                        this.f8221b.lambda$initListener$10(view);
                        break;
                }
            }
        });
        final int i10 = 0;
        ((FragmentDeviceBinding) this.binding).swGameMode.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.yscoco.kanha.ui.fragment.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8223b;

            {
                this.f8223b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                switch (i10) {
                    case 0:
                        this.f8223b.lambda$initListener$7(compoundButton, z4);
                        break;
                    case 1:
                        this.f8223b.lambda$initListener$8(compoundButton, z4);
                        break;
                    case 2:
                        this.f8223b.lambda$initListener$9(compoundButton, z4);
                        break;
                    default:
                        this.f8223b.lambda$initListener$11(compoundButton, z4);
                        break;
                }
            }
        });
        final int i11 = 1;
        ((FragmentDeviceBinding) this.binding).swSpace.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.yscoco.kanha.ui.fragment.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8223b;

            {
                this.f8223b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                switch (i11) {
                    case 0:
                        this.f8223b.lambda$initListener$7(compoundButton, z4);
                        break;
                    case 1:
                        this.f8223b.lambda$initListener$8(compoundButton, z4);
                        break;
                    case 2:
                        this.f8223b.lambda$initListener$9(compoundButton, z4);
                        break;
                    default:
                        this.f8223b.lambda$initListener$11(compoundButton, z4);
                        break;
                }
            }
        });
        ((FragmentDeviceBinding) this.binding).swLdac.setClickable(false);
        ((FragmentDeviceBinding) this.binding).swLdac.setFocusable(false);
        final int i12 = 2;
        ((FragmentDeviceBinding) this.binding).swLdac.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.yscoco.kanha.ui.fragment.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8223b;

            {
                this.f8223b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                switch (i12) {
                    case 0:
                        this.f8223b.lambda$initListener$7(compoundButton, z4);
                        break;
                    case 1:
                        this.f8223b.lambda$initListener$8(compoundButton, z4);
                        break;
                    case 2:
                        this.f8223b.lambda$initListener$9(compoundButton, z4);
                        break;
                    default:
                        this.f8223b.lambda$initListener$11(compoundButton, z4);
                        break;
                }
            }
        });
        final int i13 = 5;
        ((FragmentDeviceBinding) this.binding).llLdac.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.fragment.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8221b;

            {
                this.f8221b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i13) {
                    case 0:
                        this.f8221b.lambda$initListener$2(view);
                        break;
                    case 1:
                        this.f8221b.lambda$initListener$3(view);
                        break;
                    case 2:
                        this.f8221b.lambda$initListener$4(view);
                        break;
                    case 3:
                        this.f8221b.lambda$initListener$5(view);
                        break;
                    case 4:
                        this.f8221b.lambda$initListener$6(view);
                        break;
                    default:
                        this.f8221b.lambda$initListener$10(view);
                        break;
                }
            }
        });
        final int i14 = 3;
        ((FragmentDeviceBinding) this.binding).swDoubleConnect.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener(this) { // from class: com.yscoco.kanha.ui.fragment.c

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ DeviceFragment f8223b;

            {
                this.f8223b = this;
            }

            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z4) {
                switch (i14) {
                    case 0:
                        this.f8223b.lambda$initListener$7(compoundButton, z4);
                        break;
                    case 1:
                        this.f8223b.lambda$initListener$8(compoundButton, z4);
                        break;
                    case 2:
                        this.f8223b.lambda$initListener$9(compoundButton, z4);
                        break;
                    default:
                        this.f8223b.lambda$initListener$11(compoundButton, z4);
                        break;
                }
            }
        });
        ((FragmentDeviceBinding) this.binding).clSettings1.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DeviceFragment.this.isShowDisconnected()) {
                    return;
                }
                DeviceFragment.this.startActivity(new Intent(DeviceFragment.this.c(), (Class<?>) EqActivity.class));
            }
        });
        ((FragmentDeviceBinding) this.binding).btBl.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DeviceFragment.this.eqViewModel.setEq2(EqPreset.Balance_Sound);
            }
        });
        ((FragmentDeviceBinding) this.binding).btSg.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DeviceFragment.this.eqViewModel.setEq2(EqPreset.Signature_Sound);
            }
        });
        ((FragmentDeviceBinding) this.binding).keySettings1.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DeviceFragment.this.isShowDisconnected()) {
                    return;
                }
                DeviceFragment.this.deviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
                Product productById = Product.getProductById(DeviceFragment.this.deviceInfo.getProductId());
                if (productById == null) {
                    return;
                }
                if (productById.getHeadsetDeviceType() == Product.HeadsetDeviceType.HEAD_MOUNTED) {
                    ToastUtil.showToast(DeviceFragment.this.c(), DeviceFragment.this.getString(R.string.key_setting_not_supported_headset));
                    return;
                }
                if (productById.getHeadsetDeviceType() == Product.HeadsetDeviceType.SPEAKER) {
                    ToastUtil.showToast(DeviceFragment.this.c(), DeviceFragment.this.getString(R.string.key_setting_not_supported_speaker));
                } else if (productById.isCaseKeySetting()) {
                    DeviceFragment.this.startActivity(new Intent(DeviceFragment.this.c(), (Class<?>) KeySettingCaseActivity.class));
                } else {
                    DeviceFragment.this.startActivity(new Intent(DeviceFragment.this.c(), (Class<?>) KeySettingActivity.class));
                }
            }
        });
        ((FragmentDeviceBinding) this.binding).button.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.7
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (DeviceFragment.this.isShowDisconnected()) {
                    return;
                }
                DeviceFragment.this.startActivity(new Intent(DeviceFragment.this.c(), (Class<?>) OtaUpgradeActivity.class));
            }
        });
        ((FragmentDeviceBinding) this.binding).meDoubleDevice.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.fragment.DeviceFragment.8
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                DeviceFragment.this.startActivity(new Intent(DeviceFragment.this.c(), (Class<?>) ActivityDualConnection.class));
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public void initView() {
        ((FragmentDeviceBinding) this.binding).btOff.setSelected(true);
        ((FragmentDeviceBinding) this.binding).titleBar.setPadding(0, ThemeUtil.getStatusBarHeight(requireContext()), 0, 0);
        m mVar = new m();
        this.defaultClBatteryConstraints = mVar;
        mVar.e(((FragmentDeviceBinding) this.binding).clBattery);
    }

    @Override // com.yscoco.kanha.ui.base.BaseFragment
    public FragmentDeviceBinding getViewBinding(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return FragmentDeviceBinding.inflate(getLayoutInflater());
    }
}
