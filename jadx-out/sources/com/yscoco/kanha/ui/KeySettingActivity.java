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
import com.yscoco.kanha.databinding.ActivityKeySettingBinding;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.ui.adapter.KeySettingAdapter;
import com.yscoco.kanha.ui.adapter.KeySettingBtAdapter;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.ui.dialog.PickerDialogFragment;
import com.yscoco.kanha.viewmodel.DeviceViewModel;
import com.yscoco.kanha.viewmodel.KeySettingViewModel;
import com.yscoco.lib.util.LogUtil;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class KeySettingActivity extends BaseActivity<ActivityKeySettingBinding> {
    private KeySettingAdapter adapter;
    private KeySettingBtAdapter adapter2;
    private DeviceInfo currentDeviceInfo;
    private DeviceViewModel deviceViewModel;
    private DeviceSide mDeviceSide = DeviceSide.LEFT;
    private final PickerDialogFragment pickerDialogFragment = new PickerDialogFragment();
    private KeySettingViewModel viewModel;

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.KeySettingActivity$2, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass2 {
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
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.RECALL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.VOICE_ASSISTANT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.PREVIOUS_SONG.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunctionBT[UiFunctionBT.NEXT_SONG.ordinal()] = 5;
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
            int[] iArr2 = new int[UiFunction.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction = iArr2;
            try {
                iArr2[UiFunction.NONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PREVIOUS_SONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.NEXT_SONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.INCREASE_VOLUME.ordinal()] = 4;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.DECREASE_VOLUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$UiFunction[UiFunction.PLAY_OR_PAUSE.ordinal()] = 6;
            } catch (NoSuchFieldError unused17) {
            }
        }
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

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(Boolean bool) {
        updateUi(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$1(UiInfo uiInfo) {
        updateKeySettingUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$2(UiInfoBT uiInfoBT) {
        updateKeySettingUI();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3(View view) {
        if (DeviceManager.getInstance().getCurrentProduct() == Product.BOOM_141) {
            KeySettingViewModel keySettingViewModel = this.viewModel;
            DeviceSide deviceSide = DeviceSide.LEFT;
            UiAction uiAction = UiAction.CLICK;
            keySettingViewModel.setUi(deviceSide, uiAction, UiFunction.DECREASE_VOLUME);
            KeySettingViewModel keySettingViewModel2 = this.viewModel;
            UiAction uiAction2 = UiAction.DOUBLE_CLICK;
            UiFunction uiFunction = UiFunction.PLAY_OR_PAUSE;
            keySettingViewModel2.setUi(deviceSide, uiAction2, uiFunction);
            KeySettingViewModel keySettingViewModel3 = this.viewModel;
            UiAction uiAction3 = UiAction.TRIPLE_HIT;
            keySettingViewModel3.setUi(deviceSide, uiAction3, UiFunction.PREVIOUS_SONG);
            KeySettingViewModel keySettingViewModel4 = this.viewModel;
            DeviceSide deviceSide2 = DeviceSide.RIGHT;
            keySettingViewModel4.setUi(deviceSide2, uiAction, UiFunction.INCREASE_VOLUME);
            this.viewModel.setUi(deviceSide2, uiAction2, uiFunction);
            this.viewModel.setUi(deviceSide2, uiAction3, UiFunction.NEXT_SONG);
            return;
        }
        if (DeviceManager.getInstance().getCurrentProduct().getProductId() == Product.AK.getProductId()) {
            KeySettingViewModel keySettingViewModel5 = this.viewModel;
            DeviceSide deviceSide3 = DeviceSide.LEFT;
            UiAction uiAction4 = UiAction.CLICK;
            UiFunction uiFunction2 = UiFunction.PLAY_OR_PAUSE;
            keySettingViewModel5.setUi(deviceSide3, uiAction4, uiFunction2);
            KeySettingViewModel keySettingViewModel6 = this.viewModel;
            UiAction uiAction5 = UiAction.DOUBLE_CLICK;
            keySettingViewModel6.setUi(deviceSide3, uiAction5, UiFunction.PREVIOUS_SONG);
            KeySettingViewModel keySettingViewModel7 = this.viewModel;
            DeviceSide deviceSide4 = DeviceSide.RIGHT;
            keySettingViewModel7.setUi(deviceSide4, uiAction4, uiFunction2);
            this.viewModel.setUi(deviceSide4, uiAction5, UiFunction.NEXT_SONG);
            return;
        }
        if (DeviceManager.getInstance().getCurrentProduct().getProductId() == Product.f8169x2.getProductId()) {
            KeySettingViewModel keySettingViewModel8 = this.viewModel;
            DeviceSide deviceSide5 = DeviceSide.LEFT;
            UiAction uiAction6 = UiAction.CLICK;
            keySettingViewModel8.setUi(deviceSide5, uiAction6, UiFunction.DECREASE_VOLUME);
            KeySettingViewModel keySettingViewModel9 = this.viewModel;
            UiAction uiAction7 = UiAction.DOUBLE_CLICK;
            UiFunction uiFunction3 = UiFunction.PLAY_OR_PAUSE;
            keySettingViewModel9.setUi(deviceSide5, uiAction7, uiFunction3);
            KeySettingViewModel keySettingViewModel10 = this.viewModel;
            DeviceSide deviceSide6 = DeviceSide.RIGHT;
            keySettingViewModel10.setUi(deviceSide6, uiAction6, UiFunction.INCREASE_VOLUME);
            this.viewModel.setUi(deviceSide6, uiAction7, uiFunction3);
            return;
        }
        if (DeviceManager.getInstance().getCurrentProduct().getProductId() == Product.BOOM_211.getProductId()) {
            KeySettingViewModel keySettingViewModel11 = this.viewModel;
            DeviceSide deviceSide7 = DeviceSide.LEFT;
            UiActionBT uiActionBT = UiActionBT.LEFT_CLICK;
            UiFunctionBT uiFunctionBT = UiFunctionBT.PLAY_OR_PAUSE;
            keySettingViewModel11.setUiBT(deviceSide7, uiActionBT, uiFunctionBT);
            KeySettingViewModel keySettingViewModel12 = this.viewModel;
            UiActionBT uiActionBT2 = UiActionBT.LEFT_DOUBLE_CLICK;
            UiFunctionBT uiFunctionBT2 = UiFunctionBT.NEXT_SONG;
            keySettingViewModel12.setUiBT(deviceSide7, uiActionBT2, uiFunctionBT2);
            KeySettingViewModel keySettingViewModel13 = this.viewModel;
            UiActionBT uiActionBT3 = UiActionBT.LEFT_TRIPLE_HIT;
            UiFunctionBT uiFunctionBT3 = UiFunctionBT.PREVIOUS_SONG;
            keySettingViewModel13.setUiBT(deviceSide7, uiActionBT3, uiFunctionBT3);
            KeySettingViewModel keySettingViewModel14 = this.viewModel;
            DeviceSide deviceSide8 = DeviceSide.RIGHT;
            keySettingViewModel14.setUiBT(deviceSide8, UiActionBT.RIGHT_CLICK, uiFunctionBT);
            this.viewModel.setUiBT(deviceSide8, UiActionBT.RIGHT_DOUBLE_CLICK, uiFunctionBT2);
            this.viewModel.setUiBT(deviceSide8, UiActionBT.RIGHT_TRIPLE_HIT, uiFunctionBT3);
            return;
        }
        if (DeviceManager.getInstance().getCurrentProduct().getProductId() == Product.N1.getProductId()) {
            KeySettingViewModel keySettingViewModel15 = this.viewModel;
            DeviceSide deviceSide9 = DeviceSide.LEFT;
            UiAction uiAction8 = UiAction.CLICK;
            keySettingViewModel15.setUi(deviceSide9, uiAction8, UiFunction.DECREASE_VOLUME);
            KeySettingViewModel keySettingViewModel16 = this.viewModel;
            UiAction uiAction9 = UiAction.DOUBLE_CLICK;
            UiFunction uiFunction4 = UiFunction.PLAY_OR_PAUSE;
            keySettingViewModel16.setUi(deviceSide9, uiAction9, uiFunction4);
            KeySettingViewModel keySettingViewModel17 = this.viewModel;
            DeviceSide deviceSide10 = DeviceSide.RIGHT;
            keySettingViewModel17.setUi(deviceSide10, uiAction8, UiFunction.INCREASE_VOLUME);
            this.viewModel.setUi(deviceSide10, uiAction9, uiFunction4);
            return;
        }
        if (DeviceManager.getInstance().getCurrentProduct() == Product.BOOM_311) {
            KeySettingViewModel keySettingViewModel18 = this.viewModel;
            DeviceSide deviceSide11 = DeviceSide.LEFT;
            UiAction uiAction10 = UiAction.CLICK;
            UiFunction uiFunction5 = UiFunction.PLAY_OR_PAUSE;
            keySettingViewModel18.setUi(deviceSide11, uiAction10, uiFunction5);
            KeySettingViewModel keySettingViewModel19 = this.viewModel;
            UiAction uiAction11 = UiAction.DOUBLE_CLICK;
            keySettingViewModel19.setUi(deviceSide11, uiAction11, UiFunction.PREVIOUS_SONG);
            KeySettingViewModel keySettingViewModel20 = this.viewModel;
            DeviceSide deviceSide12 = DeviceSide.RIGHT;
            keySettingViewModel20.setUi(deviceSide12, uiAction10, uiFunction5);
            this.viewModel.setUi(deviceSide12, uiAction11, UiFunction.NEXT_SONG);
            return;
        }
        if (DeviceManager.getInstance().getCurrentProduct() != Product.BOOM_181) {
            this.viewModel.reset();
            return;
        }
        if (this.currentDeviceInfo.getSide() == 0) {
            KeySettingViewModel keySettingViewModel21 = this.viewModel;
            DeviceSide deviceSide13 = DeviceSide.RIGHT;
            keySettingViewModel21.setUi(deviceSide13, UiAction.CLICK, UiFunction.PLAY_OR_PAUSE);
            this.viewModel.setUi(deviceSide13, UiAction.DOUBLE_CLICK, UiFunction.NEXT_SONG);
            return;
        }
        if (this.currentDeviceInfo.getSide() == 1) {
            KeySettingViewModel keySettingViewModel22 = this.viewModel;
            DeviceSide deviceSide14 = DeviceSide.LEFT;
            keySettingViewModel22.setUi(deviceSide14, UiAction.CLICK, UiFunction.PLAY_OR_PAUSE);
            this.viewModel.setUi(deviceSide14, UiAction.DOUBLE_CLICK, UiFunction.PREVIOUS_SONG);
            return;
        }
        KeySettingViewModel keySettingViewModel23 = this.viewModel;
        DeviceSide deviceSide15 = DeviceSide.LEFT;
        UiAction uiAction12 = UiAction.CLICK;
        UiFunction uiFunction6 = UiFunction.PLAY_OR_PAUSE;
        keySettingViewModel23.setUi(deviceSide15, uiAction12, uiFunction6);
        KeySettingViewModel keySettingViewModel24 = this.viewModel;
        UiAction uiAction13 = UiAction.DOUBLE_CLICK;
        keySettingViewModel24.setUi(deviceSide15, uiAction13, UiFunction.PREVIOUS_SONG);
        KeySettingViewModel keySettingViewModel25 = this.viewModel;
        DeviceSide deviceSide16 = DeviceSide.RIGHT;
        keySettingViewModel25.setUi(deviceSide16, uiAction12, uiFunction6);
        this.viewModel.setUi(deviceSide16, uiAction13, UiFunction.NEXT_SONG);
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
        this.pickerDialogFragment.setSelectedListener(new f(this, uiFunctionList, deviceSide, uiAction, 0));
        this.pickerDialogFragment.setDefaultPosition(iIndexOf);
        this.pickerDialogFragment.show(getSupportFragmentManager(), this.TAG);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showSelectDialogbt(DeviceSide deviceSide, UiActionBT uiActionBT, UiFunctionBT uiFunctionBT) {
        UiInfoBT uiInfoBT;
        List<UiFunctionBT> uiFunctionBTList;
        List list;
        if (this.pickerDialogFragment.isAdded() || !this.isVisible || isDestroyed() || (uiInfoBT = (UiInfoBT) this.viewModel.getUiInfoBTLiveData().d()) == null || (uiFunctionBTList = uiInfoBT.getUiFunctionBTList()) == null || uiFunctionBTList.isEmpty()) {
            return;
        }
        Product currentProduct = DeviceManager.getInstance().getCurrentProduct();
        if (currentProduct == Product.YT06_PRO || currentProduct == Product.ABC) {
            ArrayList arrayList = new ArrayList(uiFunctionBTList);
            arrayList.remove(UiFunctionBT.ANC_SETTING);
            arrayList.remove(UiFunctionBT.SPACE_MODE);
            list = arrayList;
        } else {
            list = uiFunctionBTList;
        }
        int iIndexOf = list.indexOf(uiFunctionBT);
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(getString(getUiFunctionStringbt((UiFunctionBT) it.next())));
        }
        this.pickerDialogFragment.setData(arrayList2);
        this.pickerDialogFragment.setSelectedListener(new f(this, list, deviceSide, uiActionBT, 1));
        this.pickerDialogFragment.setDefaultPosition(Math.max(iIndexOf, 0));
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
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() != Product.BOOM_211.getProductId()) {
                ((ActivityKeySettingBinding) this.binding).ivVpTab.setRotation(180.0f);
                this.adapter.notifyDataSetChanged();
                return;
            }
            ((ActivityKeySettingBinding) this.binding).ivVpTab.setRotation(180.0f);
            com.blankj.utilcode.util.e.e("batteryInfo:1234567" + batteryInfo);
            this.adapter2.notifyDataSetChanged();
            return;
        }
        if (batteryInfo.getRightBattery() == 0) {
            this.currentDeviceInfo.setSide(1);
            if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() != Product.BOOM_211.getProductId()) {
                this.adapter.notifyDataSetChanged();
                return;
            }
            com.blankj.utilcode.util.e.e("batteryInfo:12345678" + batteryInfo);
            this.adapter2.notifyDataSetChanged();
            return;
        }
        this.currentDeviceInfo.setSide(2);
        if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() != Product.BOOM_211.getProductId()) {
            this.adapter.notifyDataSetChanged();
            return;
        }
        com.blankj.utilcode.util.e.e("batteryInfo:123456" + batteryInfo);
        this.adapter2.notifyDataSetChanged();
    }

    private void updateKeySettingUI() {
        UiInfoBT uiInfoBT;
        DeviceChip deviceChip = Product.getProductById(DeviceManager.getInstance().getCurrentDeviceInfo().getProductId()).getDeviceChip();
        DeviceChip deviceChip2 = DeviceChip.JL;
        if (deviceChip == deviceChip2) {
            ((ActivityKeySettingBinding) this.binding).vpKeySetting.setAdapter(this.adapter);
            this.adapter.setOnItemClickListener(new g(this, 4));
        } else if (deviceChip == DeviceChip.BT) {
            ((ActivityKeySettingBinding) this.binding).vpKeySetting.setAdapter(this.adapter2);
            this.adapter2.setOnItemClickListener(new g(this, 5));
        }
        if (deviceChip == deviceChip2) {
            UiInfo uiInfo = (UiInfo) this.viewModel.getUiInfoLiveData().d();
            if (uiInfo == null) {
                return;
            }
            ((ActivityKeySettingBinding) this.binding).vpKeySetting.c(this.adapter.getSide(), false);
            ArrayList arrayList = new ArrayList();
            KeySettingItem keySettingItem = new KeySettingItem();
            keySettingItem.setDeviceSide(DeviceSide.LEFT);
            keySettingItem.setUiInfo(uiInfo);
            arrayList.add(keySettingItem);
            KeySettingItem keySettingItem2 = new KeySettingItem();
            keySettingItem2.setDeviceSide(DeviceSide.RIGHT);
            keySettingItem2.setUiInfo(uiInfo);
            arrayList.add(keySettingItem2);
            this.adapter.submitList(arrayList);
            if (DeviceManager.getInstance().getCurrentProduct() == Product.BOOM_311) {
                UiFunction leftOneClickFunction = uiInfo.getLeftOneClickFunction();
                UiFunction uiFunction = UiFunction.PLAY_OR_PAUSE;
                if (leftOneClickFunction == uiFunction && uiInfo.getLeftTwoClickFunction() == UiFunction.PREVIOUS_SONG && uiInfo.getRightOneClickFunction() == uiFunction && uiInfo.getRightTwoClickFunction() == UiFunction.NEXT_SONG) {
                    ((ActivityKeySettingBinding) this.binding).reset.setAlpha(0.6f);
                    ((ActivityKeySettingBinding) this.binding).reset.setEnabled(false);
                    return;
                } else {
                    ((ActivityKeySettingBinding) this.binding).reset.setAlpha(1.0f);
                    ((ActivityKeySettingBinding) this.binding).reset.setEnabled(true);
                    return;
                }
            }
            return;
        }
        if (deviceChip != DeviceChip.BT || (uiInfoBT = (UiInfoBT) this.viewModel.getUiInfoBTLiveData().d()) == null) {
            return;
        }
        ((ActivityKeySettingBinding) this.binding).vpKeySetting.c(this.adapter2.getSide(), false);
        ArrayList arrayList2 = new ArrayList();
        KeySettingItem keySettingItem3 = new KeySettingItem();
        keySettingItem3.setDeviceSide(DeviceSide.LEFT);
        keySettingItem3.setUiInfoBT(uiInfoBT);
        arrayList2.add(keySettingItem3);
        KeySettingItem keySettingItem4 = new KeySettingItem();
        keySettingItem4.setDeviceSide(DeviceSide.RIGHT);
        keySettingItem4.setUiInfoBT(uiInfoBT);
        arrayList2.add(keySettingItem4);
        int size = arrayList2.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            LogUtil.info("uiInfoBT", ((KeySettingItem) obj).getUiInfoBT().toString());
        }
        this.adapter2.submitList(arrayList2);
        UiFunctionBT leftOneClickFunction2 = uiInfoBT.getLeftOneClickFunction();
        UiFunctionBT uiFunctionBT = UiFunctionBT.PLAY_OR_PAUSE;
        if (leftOneClickFunction2 == uiFunctionBT && uiInfoBT.getRightOneClickFunction() == uiFunctionBT && uiInfoBT.getLeftTwoClickFunction() == UiFunctionBT.PREVIOUS_SONG && uiInfoBT.getRightTwoClickFunction() == UiFunctionBT.NEXT_SONG) {
            ((ActivityKeySettingBinding) this.binding).reset.setAlpha(0.6f);
            ((ActivityKeySettingBinding) this.binding).reset.setEnabled(false);
        } else {
            ((ActivityKeySettingBinding) this.binding).reset.setAlpha(1.0f);
            ((ActivityKeySettingBinding) this.binding).reset.setEnabled(true);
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
        deviceViewModel.getConnectStateLiveData().e(this, new g(this, 0));
        KeySettingViewModel keySettingViewModel = (KeySettingViewModel) new u0(this).s(KeySettingViewModel.class);
        this.viewModel = keySettingViewModel;
        keySettingViewModel.getUiInfoLiveData().e(this, new g(this, 1));
        this.viewModel.getUiInfoBTLiveData().e(this, new g(this, 2));
        this.deviceViewModel.getBatteryLiveData().e(this, new g(this, 3));
        this.deviceViewModel.getBattery();
        this.currentDeviceInfo = DeviceManager.getInstance().getCurrentDeviceInfo();
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        final int i3 = 0;
        ((ActivityKeySettingBinding) this.binding).reset.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingActivity f8212b;

            {
                this.f8212b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i3) {
                    case 0:
                        this.f8212b.lambda$initListener$3(view);
                        break;
                    default:
                        this.f8212b.lambda$initListener$4(view);
                        break;
                }
            }
        });
        final int i6 = 1;
        ((ActivityKeySettingBinding) this.binding).ivArrow.setOnClickListener(new View.OnClickListener(this) { // from class: com.yscoco.kanha.ui.e

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ KeySettingActivity f8212b;

            {
                this.f8212b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                switch (i6) {
                    case 0:
                        this.f8212b.lambda$initListener$3(view);
                        break;
                    default:
                        this.f8212b.lambda$initListener$4(view);
                        break;
                }
            }
        });
        ViewPager2 viewPager2 = ((ActivityKeySettingBinding) this.binding).vpKeySetting;
        ((ArrayList) viewPager2.f2532c.f2523b).add(new androidx.viewpager2.widget.k() { // from class: com.yscoco.kanha.ui.KeySettingActivity.1
            @Override // androidx.viewpager2.widget.k
            public void onPageSelected(int i7) {
                ((ActivityKeySettingBinding) ((BaseActivity) KeySettingActivity.this).binding).ivVpTab.setRotation(i7 == 1 ? 180.0f : 0.0f);
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
        this.adapter = new KeySettingAdapter();
        this.adapter2 = new KeySettingBtAdapter();
        ((ActivityKeySettingBinding) this.binding).vpKeySetting.setOffscreenPageLimit(3);
        ((ActivityKeySettingBinding) this.binding).vpKeySetting.setAdapter(this.adapter);
        ((ActivityKeySettingBinding) this.binding).vpKeySetting.setPageTransformer(new androidx.viewpager2.widget.c());
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityKeySettingBinding getViewBinding() {
        return ActivityKeySettingBinding.inflate(getLayoutInflater());
    }
}
