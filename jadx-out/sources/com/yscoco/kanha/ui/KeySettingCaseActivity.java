package com.yscoco.kanha.ui;

import android.view.View;
import androidx.appcompat.app.u0;
import androidx.viewpager2.widget.ViewPager2;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.DeviceChip;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.DeviceSide;
import com.yscoco.kanha.constant.protocol.UiAction;
import com.yscoco.kanha.constant.protocol.UiActionBT;
import com.yscoco.kanha.constant.protocol.UiFunction;
import com.yscoco.kanha.constant.protocol.UiFunctionBT;
import com.yscoco.kanha.data.BatteryInfo;
import com.yscoco.kanha.data.DeviceInfo;
import com.yscoco.kanha.data.KeySettingItem;
import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.databinding.ActivityKeySettingCaseBinding;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.ui.adapter.KeySettingAdapter;
import com.yscoco.kanha.ui.adapter.KeySettingBtAdapter;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.ui.dialog.PickerDialogFragment;
import com.yscoco.kanha.viewmodel.DeviceViewModel;
import com.yscoco.kanha.viewmodel.KeySettingViewModel;
import com.yscoco.lib.util.LogUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingCaseActivity extends BaseActivity<ActivityKeySettingCaseBinding> {
    private KeySettingAdapter adapter;
    private KeySettingBtAdapter adapter2;
    private DeviceInfo currentDeviceInfo;
    private DeviceViewModel deviceViewModel;
    private DeviceSide mDeviceSide = DeviceSide.LEFT;
    private final PickerDialogFragment pickerDialogFragment = new PickerDialogFragment();
    private KeySettingViewModel viewModel;

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.KeySettingCaseActivity$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT;
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction;
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT;

        static {
            int[] iArr = new int[UiActionBT.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT = iArr;
            try {
                iArr[UiActionBT.LEFT_CLICK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.RIGHT_CLICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.CASE_CLICK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.LEFT_DOUBLE_CLICK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.RIGHT_DOUBLE_CLICK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.CASE_DOUBLE_CLICK.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.LEFT_TRIPLE_HIT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.RIGHT_TRIPLE_HIT.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.CASE_TRIPLE_HIT.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.LEFT_LONG_PRESS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.RIGHT_LONG_PRESS.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[UiActionBT.CASE_LONG_PRESS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            int[] iArr2 = new int[UiFunctionBT.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT = iArr2;
            try {
                iArr2[UiFunctionBT.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.RECALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.VOICE_ASSISTANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.PREVIOUS_SONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.NEXT_SONG.ordinal()] = 5;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.INCREASE_VOLUME.ordinal()] = 6;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.DECREASE_VOLUME.ordinal()] = 7;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.PLAY_OR_PAUSE.ordinal()] = 8;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.GAME_MODE.ordinal()] = 9;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.ANC_SETTING.ordinal()] = 10;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.SPACE_MODE.ordinal()] = 11;
            } catch (NoSuchFieldError unused23) {
            }
            int[] iArr3 = new int[UiFunction.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction = iArr3;
            try {
                iArr3[UiFunction.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PREVIOUS_SONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.NEXT_SONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.INCREASE_VOLUME.ordinal()] = 4;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.DECREASE_VOLUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused28) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PLAY_OR_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused29) {
            }
        }
    }

    private List<UiFunctionBT> getAvailableFunctionsForDevice(DeviceSide deviceSide, UiActionBT uiActionBT) {
        DeviceInfo currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        int i3 = 0;
        if (currentDeviceInfo == null) {
            UiFunctionBT[] uiFunctionBTArrValues = UiFunctionBT.values();
            ArrayList arrayList = new ArrayList(uiFunctionBTArrValues.length);
            int length = uiFunctionBTArrValues.length;
            while (i3 < length) {
                UiFunctionBT uiFunctionBT = uiFunctionBTArrValues[i3];
                Objects.requireNonNull(uiFunctionBT);
                arrayList.add(uiFunctionBT);
                i3++;
            }
            return Collections.unmodifiableList(arrayList);
        }
        Product productById = Product.getProductById(currentDeviceInfo.getProductId());
        if (productById == null) {
            UiFunctionBT[] uiFunctionBTArrValues2 = UiFunctionBT.values();
            ArrayList arrayList2 = new ArrayList(uiFunctionBTArrValues2.length);
            int length2 = uiFunctionBTArrValues2.length;
            while (i3 < length2) {
                UiFunctionBT uiFunctionBT2 = uiFunctionBTArrValues2[i3];
                Objects.requireNonNull(uiFunctionBT2);
                arrayList2.add(uiFunctionBT2);
                i3++;
            }
            return Collections.unmodifiableList(arrayList2);
        }
        if (productById == Product.XH68) {
            return getXH68FunctionsForAction(uiActionBT);
        }
        ArrayList arrayList3 = new ArrayList();
        UiFunctionBT uiFunctionBT3 = UiFunctionBT.NONE;
        arrayList3.add(uiFunctionBT3);
        UiFunctionBT uiFunctionBT4 = UiFunctionBT.PLAY_OR_PAUSE;
        arrayList3.add(uiFunctionBT4);
        UiFunctionBT uiFunctionBT5 = UiFunctionBT.PREVIOUS_SONG;
        arrayList3.add(uiFunctionBT5);
        UiFunctionBT uiFunctionBT6 = UiFunctionBT.NEXT_SONG;
        arrayList3.add(uiFunctionBT6);
        if (productById == Product.BOOM_211 || productById == Product.BOOM_311) {
            arrayList3.add(UiFunctionBT.INCREASE_VOLUME);
            arrayList3.add(UiFunctionBT.DECREASE_VOLUME);
            arrayList3.add(UiFunctionBT.RECALL);
            arrayList3.add(UiFunctionBT.VOICE_ASSISTANT);
        }
        if (deviceSide != DeviceSide.CASE) {
            return arrayList3;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(uiFunctionBT3);
        arrayList4.add(uiFunctionBT4);
        arrayList4.add(uiFunctionBT5);
        arrayList4.add(uiFunctionBT6);
        return arrayList4;
    }

    private int getUiFunctionString(UiFunction uiFunction) {
        if (uiFunction == null) {
            return R.string.none;
        }
        switch (AnonymousClass2.$SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[uiFunction.ordinal()]) {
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
        switch (AnonymousClass2.$SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[uiFunctionBT.ordinal()]) {
            case 1:
                return R.string.none;
            case 2:
                return R.string.callback;
            case 3:
                return R.string.voice_assistant;
            case 4:
                return R.string.previous_song;
            case 5:
                return R.string.next_song;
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

    private List<UiFunctionBT> getXH68FunctionsForAction(UiActionBT uiActionBT) {
        ArrayList arrayList = new ArrayList();
        switch (AnonymousClass2.$SwitchMap$com$yscoco$kanha$constant$protocol$UiActionBT[uiActionBT.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                arrayList.add(UiFunctionBT.NONE);
                arrayList.add(UiFunctionBT.PLAY_OR_PAUSE);
                arrayList.add(UiFunctionBT.PREVIOUS_SONG);
                arrayList.add(UiFunctionBT.NEXT_SONG);
                arrayList.add(UiFunctionBT.VOICE_ASSISTANT);
                arrayList.add(UiFunctionBT.GAME_MODE);
                break;
            case 10:
            case 11:
            case 12:
                arrayList.add(UiFunctionBT.NONE);
                arrayList.add(UiFunctionBT.ANC_SETTING);
                arrayList.add(UiFunctionBT.VOICE_ASSISTANT);
                arrayList.add(UiFunctionBT.GAME_MODE);
                arrayList.add(UiFunctionBT.SPACE_MODE);
                break;
            default:
                UiFunctionBT[] uiFunctionBTArrValues = UiFunctionBT.values();
                ArrayList arrayList2 = new ArrayList(uiFunctionBTArrValues.length);
                for (UiFunctionBT uiFunctionBT : uiFunctionBTArrValues) {
                    Objects.requireNonNull(uiFunctionBT);
                    arrayList2.add(uiFunctionBT);
                }
                arrayList.addAll(Collections.unmodifiableList(arrayList2));
                break;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(Boolean bool) {
        updateUi(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$1(UiInfoBT uiInfoBT) {
        updateKeySettingUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$2(UiInfoBT uiInfoBT) {
        updateCaseKeySettingUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3(View view) {
        if (DeviceManager.getInstance().getCurrentProduct() != Product.XH68) {
            this.viewModel.reset();
            return;
        }
        KeySettingViewModel keySettingViewModel = this.viewModel;
        DeviceSide deviceSide = DeviceSide.LEFT;
        UiActionBT uiActionBT = UiActionBT.LEFT_CLICK;
        UiFunctionBT uiFunctionBT = UiFunctionBT.PLAY_OR_PAUSE;
        keySettingViewModel.setUiBT(deviceSide, uiActionBT, uiFunctionBT);
        KeySettingViewModel keySettingViewModel2 = this.viewModel;
        UiActionBT uiActionBT2 = UiActionBT.LEFT_DOUBLE_CLICK;
        UiFunctionBT uiFunctionBT2 = UiFunctionBT.NEXT_SONG;
        keySettingViewModel2.setUiBT(deviceSide, uiActionBT2, uiFunctionBT2);
        KeySettingViewModel keySettingViewModel3 = this.viewModel;
        UiActionBT uiActionBT3 = UiActionBT.LEFT_TRIPLE_HIT;
        UiFunctionBT uiFunctionBT3 = UiFunctionBT.PREVIOUS_SONG;
        keySettingViewModel3.setUiBT(deviceSide, uiActionBT3, uiFunctionBT3);
        KeySettingViewModel keySettingViewModel4 = this.viewModel;
        UiActionBT uiActionBT4 = UiActionBT.LEFT_LONG_PRESS;
        UiFunctionBT uiFunctionBT4 = UiFunctionBT.SPACE_MODE;
        keySettingViewModel4.setUiBT(deviceSide, uiActionBT4, uiFunctionBT4);
        KeySettingViewModel keySettingViewModel5 = this.viewModel;
        DeviceSide deviceSide2 = DeviceSide.RIGHT;
        keySettingViewModel5.setUiBT(deviceSide2, UiActionBT.RIGHT_CLICK, uiFunctionBT);
        this.viewModel.setUiBT(deviceSide2, UiActionBT.RIGHT_DOUBLE_CLICK, uiFunctionBT2);
        this.viewModel.setUiBT(deviceSide2, UiActionBT.RIGHT_TRIPLE_HIT, uiFunctionBT3);
        this.viewModel.setUiBT(deviceSide2, UiActionBT.RIGHT_LONG_PRESS, uiFunctionBT4);
        KeySettingViewModel keySettingViewModel6 = this.viewModel;
        DeviceSide deviceSide3 = DeviceSide.CASE;
        keySettingViewModel6.setUiBT(deviceSide3, UiActionBT.CASE_CLICK, uiFunctionBT);
        this.viewModel.setUiBT(deviceSide3, UiActionBT.CASE_DOUBLE_CLICK, uiFunctionBT2);
        this.viewModel.setUiBT(deviceSide3, UiActionBT.CASE_TRIPLE_HIT, uiFunctionBT3);
        this.viewModel.setUiBT(deviceSide3, UiActionBT.CASE_LONG_PRESS, UiFunctionBT.ANC_SETTING);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$4(View view) {
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSelectDialog$5(List list, DeviceSide deviceSide, UiAction uiAction, int i3, String str) {
        this.viewModel.setUi(deviceSide, uiAction, (UiFunction) list.get(i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$showSelectDialogbt$6(List list, DeviceSide deviceSide, UiActionBT uiActionBT, int i3, String str) {
        this.viewModel.setUiBT(deviceSide, uiActionBT, (UiFunctionBT) list.get(i3));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSelectDialog(DeviceSide deviceSide, UiAction uiAction, UiFunction uiFunction) {
        UiInfo uiInfo;
        List<UiFunction> uiFunctionList;
        if (this.pickerDialogFragment.isAdded() || !this.isVisible || isDestroyed() || (uiInfo = (UiInfo) this.viewModel.getUiInfoLiveData().d()) == null || (uiFunctionList = uiInfo.getUiFunctionList()) == null || uiFunctionList.isEmpty()) {
            return;
        }
        int iIndexOf = uiFunctionList.indexOf(uiFunction);
        ArrayList arrayList = new ArrayList();
        Iterator<UiFunction> it = uiFunctionList.iterator();
        while (it.hasNext()) {
            arrayList.add(getString(getUiFunctionString(it.next())));
        }
        this.pickerDialogFragment.setData(arrayList);
        this.pickerDialogFragment.setSelectedListener(new f(this, uiFunctionList, deviceSide, uiAction, 3));
        this.pickerDialogFragment.setDefaultPosition(iIndexOf);
        this.pickerDialogFragment.show(getSupportFragmentManager(), this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSelectDialogbt(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT) {
        List<UiFunctionBT> availableFunctionsForDevice;
        if (this.pickerDialogFragment.isAdded() || !this.isVisible || isDestroyed() || ((UiInfoBT) this.viewModel.getUiInfoBTLiveData().d()) == null || (availableFunctionsForDevice = getAvailableFunctionsForDevice(deviceSide, uiActionBT)) == null || availableFunctionsForDevice.isEmpty()) {
            return;
        }
        int iIndexOf = availableFunctionsForDevice.indexOf(uiFunctionBT);
        if (iIndexOf == -1) {
            iIndexOf = 0;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<UiFunctionBT> it = availableFunctionsForDevice.iterator();
        while (it.hasNext()) {
            arrayList.add(getString(getUiFunctionStringbt(it.next())));
        }
        this.pickerDialogFragment.setData(arrayList);
        this.pickerDialogFragment.setSelectedListener(new f(this, availableFunctionsForDevice, deviceSide, uiActionBT, 2));
        this.pickerDialogFragment.setDefaultPosition(iIndexOf);
        this.pickerDialogFragment.show(getSupportFragmentManager(), this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateBatteryUI(BatteryInfo batteryInfo) {
        this.currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
        com.blankj.utilcode.util.e.e("batteryInfo:123" + batteryInfo);
        if (DeviceManager.getInstance().getCurrentDeviceInfo() == null) {
            return;
        }
        if (batteryInfo.getLeftBattery() == 0) {
            this.currentDeviceInfo.setSide(0);
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_211.getProductId()) {
                com.blankj.utilcode.util.e.e("batteryInfo:1234567" + batteryInfo);
                this.adapter2.notifyDataSetChanged();
            } else {
                this.adapter.notifyDataSetChanged();
            }
        } else if (batteryInfo.getRightBattery() == 0) {
            this.currentDeviceInfo.setSide(1);
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_211.getProductId()) {
                com.blankj.utilcode.util.e.e("batteryInfo:12345678" + batteryInfo);
                this.adapter2.notifyDataSetChanged();
            } else {
                this.adapter.notifyDataSetChanged();
            }
        } else {
            this.currentDeviceInfo.setSide(2);
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_211.getProductId()) {
                com.blankj.utilcode.util.e.e("batteryInfo:123456" + batteryInfo);
                this.adapter2.notifyDataSetChanged();
            } else {
                this.adapter.notifyDataSetChanged();
            }
        }
        if (this.currentDeviceInfo.getProductId() == Product.XH68.getProductId()) {
            ((ActivityKeySettingCaseBinding) this.binding).reset.setVisibility(8);
        } else {
            ((ActivityKeySettingCaseBinding) this.binding).reset.setVisibility(0);
        }
    }

    private void updateCaseKeySettingUI() {
        DeviceChip deviceChip = Product.getProductById(DeviceManager.getInstance().getCurrentDeviceInfo().getProductId()).getDeviceChip();
        DeviceChip deviceChip2 = DeviceChip.BT;
        if (deviceChip == deviceChip2) {
            ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.setAdapter(this.adapter2);
            this.adapter2.setOnItemClickListener(new h(this, 0));
        }
        if (deviceChip == deviceChip2) {
            UiInfoBT uiInfoBT = (UiInfoBT) this.viewModel.getUiInfoBTLiveData().d();
            UiInfoBT uiInfoBT2 = (UiInfoBT) this.viewModel.getUiInfoCaseBTLiveData().d();
            if (uiInfoBT == null || uiInfoBT2 == null) {
                return;
            }
            ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.c(this.adapter2.getSide(), false);
            ArrayList arrayList = new ArrayList();
            KeySettingItem keySettingItem = new KeySettingItem();
            keySettingItem.setDeviceSide(DeviceSide.LEFT);
            keySettingItem.setUiInfoBT(uiInfoBT);
            arrayList.add(keySettingItem);
            KeySettingItem keySettingItem2 = new KeySettingItem();
            keySettingItem2.setDeviceSide(DeviceSide.RIGHT);
            keySettingItem2.setUiInfoBT(uiInfoBT);
            arrayList.add(keySettingItem2);
            KeySettingItem keySettingItem3 = new KeySettingItem();
            keySettingItem3.setDeviceSide(DeviceSide.CASE);
            keySettingItem3.setUiInfoBT(uiInfoBT2);
            arrayList.add(keySettingItem3);
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                LogUtil.info("uiInfoBT", ((KeySettingItem) obj).getUiInfoBT().toString());
            }
            this.adapter2.submitList(arrayList);
            UiFunctionBT leftOneClickFunction = uiInfoBT.getLeftOneClickFunction();
            UiFunctionBT uiFunctionBT = UiFunctionBT.PLAY_OR_PAUSE;
            if (leftOneClickFunction == uiFunctionBT && uiInfoBT.getRightOneClickFunction() == uiFunctionBT && uiInfoBT.getLeftTwoClickFunction() == UiFunctionBT.PREVIOUS_SONG && uiInfoBT.getRightTwoClickFunction() == UiFunctionBT.NEXT_SONG) {
                ((ActivityKeySettingCaseBinding) this.binding).reset.setAlpha(0.6f);
                ((ActivityKeySettingCaseBinding) this.binding).reset.setEnabled(false);
            } else {
                ((ActivityKeySettingCaseBinding) this.binding).reset.setAlpha(1.0f);
                ((ActivityKeySettingCaseBinding) this.binding).reset.setEnabled(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateDotsIndicator(int i3) {
        ((ActivityKeySettingCaseBinding) this.binding).ivDot1.setImageResource(R.drawable.ic_dot_unselected);
        ((ActivityKeySettingCaseBinding) this.binding).ivDot2.setImageResource(R.drawable.ic_dot_unselected);
        ((ActivityKeySettingCaseBinding) this.binding).ivDot3.setImageResource(R.drawable.ic_dot_unselected);
        if (i3 == 0) {
            ((ActivityKeySettingCaseBinding) this.binding).ivDot1.setImageResource(R.drawable.ic_dot_selected);
        } else if (i3 == 1) {
            ((ActivityKeySettingCaseBinding) this.binding).ivDot2.setImageResource(R.drawable.ic_dot_selected);
        } else {
            if (i3 != 2) {
                return;
            }
            ((ActivityKeySettingCaseBinding) this.binding).ivDot3.setImageResource(R.drawable.ic_dot_selected);
        }
    }

    private void updateKeySettingUI() {
        UiInfoBT uiInfoBT;
        DeviceChip deviceChip = Product.getProductById(DeviceManager.getInstance().getCurrentDeviceInfo().getProductId()).getDeviceChip();
        DeviceChip deviceChip2 = DeviceChip.JL;
        if (deviceChip == deviceChip2) {
            ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.setAdapter(this.adapter);
            this.adapter.setOnItemClickListener(new h(this, 1));
        } else if (deviceChip == DeviceChip.BT) {
            ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.setAdapter(this.adapter2);
            this.adapter2.setOnItemClickListener(new h(this, 0));
        }
        if (deviceChip == deviceChip2) {
            UiInfo uiInfo = (UiInfo) this.viewModel.getUiInfoLiveData().d();
            if (uiInfo == null) {
                return;
            }
            ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.c(this.adapter.getSide(), false);
            ArrayList arrayList = new ArrayList();
            KeySettingItem keySettingItem = new KeySettingItem();
            keySettingItem.setDeviceSide(DeviceSide.LEFT);
            keySettingItem.setUiInfo(uiInfo);
            arrayList.add(keySettingItem);
            KeySettingItem keySettingItem2 = new KeySettingItem();
            keySettingItem2.setDeviceSide(DeviceSide.RIGHT);
            keySettingItem2.setUiInfo(uiInfo);
            arrayList.add(keySettingItem2);
            KeySettingItem keySettingItem3 = new KeySettingItem();
            keySettingItem3.setDeviceSide(DeviceSide.CASE);
            keySettingItem3.setUiInfo(uiInfo);
            arrayList.add(keySettingItem3);
            this.adapter.submitList(arrayList);
            if (DeviceManager.getInstance().getCurrentProduct() == Product.BOOM_311) {
                UiFunction leftOneClickFunction = uiInfo.getLeftOneClickFunction();
                UiFunction uiFunction = UiFunction.PLAY_OR_PAUSE;
                if (leftOneClickFunction == uiFunction && uiInfo.getLeftTwoClickFunction() == UiFunction.PREVIOUS_SONG && uiInfo.getRightOneClickFunction() == uiFunction && uiInfo.getRightTwoClickFunction() == UiFunction.NEXT_SONG) {
                    ((ActivityKeySettingCaseBinding) this.binding).reset.setAlpha(0.6f);
                    ((ActivityKeySettingCaseBinding) this.binding).reset.setEnabled(false);
                    return;
                } else {
                    ((ActivityKeySettingCaseBinding) this.binding).reset.setAlpha(1.0f);
                    ((ActivityKeySettingCaseBinding) this.binding).reset.setEnabled(true);
                    return;
                }
            }
            return;
        }
        if (deviceChip != DeviceChip.BT || (uiInfoBT = (UiInfoBT) this.viewModel.getUiInfoBTLiveData().d()) == null) {
            return;
        }
        ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.c(this.adapter2.getSide(), false);
        ArrayList arrayList2 = new ArrayList();
        KeySettingItem keySettingItem4 = new KeySettingItem();
        keySettingItem4.setDeviceSide(DeviceSide.LEFT);
        keySettingItem4.setUiInfoBT(uiInfoBT);
        arrayList2.add(keySettingItem4);
        KeySettingItem keySettingItem5 = new KeySettingItem();
        keySettingItem5.setDeviceSide(DeviceSide.RIGHT);
        keySettingItem5.setUiInfoBT(uiInfoBT);
        arrayList2.add(keySettingItem5);
        KeySettingItem keySettingItem6 = new KeySettingItem();
        keySettingItem6.setDeviceSide(DeviceSide.CASE);
        UiInfoBT uiInfoBT2 = (UiInfoBT) this.viewModel.getUiInfoCaseBTLiveData().d();
        if (uiInfoBT2 != null) {
            keySettingItem6.setUiInfoBT(uiInfoBT2);
        } else {
            UiInfoBT uiInfoBT3 = new UiInfoBT();
            UiActionBT[] uiActionBTArrValues = UiActionBT.values();
            ArrayList arrayList3 = new ArrayList(uiActionBTArrValues.length);
            for (UiActionBT uiActionBT : uiActionBTArrValues) {
                Objects.requireNonNull(uiActionBT);
                arrayList3.add(uiActionBT);
            }
            uiInfoBT3.setUiActionList(Collections.unmodifiableList(arrayList3));
            UiFunctionBT[] uiFunctionBTArrValues = UiFunctionBT.values();
            ArrayList arrayList4 = new ArrayList(uiFunctionBTArrValues.length);
            for (UiFunctionBT uiFunctionBT : uiFunctionBTArrValues) {
                Objects.requireNonNull(uiFunctionBT);
                arrayList4.add(uiFunctionBT);
            }
            uiInfoBT3.setUiFunctionList(Collections.unmodifiableList(arrayList4));
            UiFunctionBT uiFunctionBT2 = UiFunctionBT.NONE;
            uiInfoBT3.setCaseOneClickFunction(uiFunctionBT2);
            uiInfoBT3.setCaseTwoClickFunction(uiFunctionBT2);
            uiInfoBT3.setCaseThreeClickFunction(uiFunctionBT2);
            uiInfoBT3.setCaseLongClickFunction(uiFunctionBT2);
            keySettingItem6.setUiInfoBT(uiInfoBT3);
        }
        arrayList2.add(keySettingItem6);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            LogUtil.info("uiInfoBT", ((KeySettingItem) obj).getUiInfoBT().toString());
        }
        this.adapter2.submitList(arrayList2);
        UiFunctionBT leftOneClickFunction2 = uiInfoBT.getLeftOneClickFunction();
        UiFunctionBT uiFunctionBT3 = UiFunctionBT.PLAY_OR_PAUSE;
        if (leftOneClickFunction2 == uiFunctionBT3 && uiInfoBT.getRightOneClickFunction() == uiFunctionBT3 && uiInfoBT.getLeftTwoClickFunction() == UiFunctionBT.PREVIOUS_SONG && uiInfoBT.getRightTwoClickFunction() == UiFunctionBT.NEXT_SONG) {
            ((ActivityKeySettingCaseBinding) this.binding).reset.setAlpha(0.6f);
            ((ActivityKeySettingCaseBinding) this.binding).reset.setEnabled(false);
        } else {
            ((ActivityKeySettingCaseBinding) this.binding).reset.setAlpha(1.0f);
            ((ActivityKeySettingCaseBinding) this.binding).reset.setEnabled(true);
        }
    }

    private void updateUi(boolean z4) {
        if (z4) {
            return;
        }
        finish();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initData() {
        DeviceViewModel deviceViewModel = (DeviceViewModel) new u0(this).s(DeviceViewModel.class);
        this.deviceViewModel = deviceViewModel;
        deviceViewModel.getConnectStateLiveData().e(this, new h(this, 2));
        KeySettingViewModel keySettingViewModel = (KeySettingViewModel) new u0(this).s(KeySettingViewModel.class);
        this.viewModel = keySettingViewModel;
        keySettingViewModel.getUiInfoBTLiveData().e(this, new h(this, 3));
        this.viewModel.getUiInfoCaseBTLiveData().e(this, new h(this, 4));
        this.deviceViewModel.getBatteryLiveData().e(this, new h(this, 5));
        this.deviceViewModel.getBattery();
        this.currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        final int i3 = 0;
        ((ActivityKeySettingCaseBinding) this.binding).reset.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingCaseActivity f8233b;

            {
                this.f8233b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f8233b.lambda$initListener$3(view);
                        break;
                    default:
                        this.f8233b.lambda$initListener$4(view);
                        break;
                }
            }
        });
        final int i6 = 1;
        ((ActivityKeySettingCaseBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.i

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingCaseActivity f8233b;

            {
                this.f8233b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        this.f8233b.lambda$initListener$3(view);
                        break;
                    default:
                        this.f8233b.lambda$initListener$4(view);
                        break;
                }
            }
        });
        ViewPager2 viewPager2 = ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting;
        ((ArrayList) viewPager2.f2532c.f2523b).add(new androidx.viewpager2.widget.k() { // from class: com.yscoco.kanha.ui.KeySettingCaseActivity.1
            @Override // androidx.viewpager2.widget.k
            public void onPageSelected(int i7) {
                KeySettingCaseActivity.this.updateDotsIndicator(i7);
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        this.adapter = new KeySettingAdapter();
        this.adapter2 = new KeySettingBtAdapter();
        ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.setOffscreenPageLimit(3);
        ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.setAdapter(this.adapter);
        ((ActivityKeySettingCaseBinding) this.binding).vpKeySetting.setPageTransformer(new androidx.viewpager2.widget.c());
        updateDotsIndicator(0);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityKeySettingCaseBinding getViewBinding() {
        return ActivityKeySettingCaseBinding.inflate(getLayoutInflater());
    }
}
