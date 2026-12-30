package com.yscoco.kanha.ui;

import android.util.Log;
import android.view.View;
import android.widget.SeekBar;
import androidx.appcompat.app.u0;
import androidx.lifecycle.z;
import com.yscoco.kanha.R;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.EqPreset;
import com.yscoco.kanha.data.EqInfo;
import com.yscoco.kanha.databinding.ActivityEqBinding;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.ui.adapter.EqlistAdapter;
import com.yscoco.kanha.ui.base.BaseActivity;
import com.yscoco.kanha.viewmodel.DeviceViewModel;
import com.yscoco.kanha.viewmodel.EqViewModel;
import com.yscoco.lib.util.LogUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

/* JADX INFO: loaded from: classes.dex */
public class EqActivity extends BaseActivity<ActivityEqBinding> {
    private DeviceViewModel deviceViewModel;
    private EqPreset eqPreset;
    private final SeekBar.OnSeekBarChangeListener eqSeekBarChangeListener = new SeekBar.OnSeekBarChangeListener() { // from class: com.yscoco.kanha.ui.EqActivity.1
        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onProgressChanged(SeekBar seekBar, int i3, boolean z4) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStartTrackingTouch(SeekBar seekBar) {
        }

        @Override // android.widget.SeekBar.OnSeekBarChangeListener
        public void onStopTrackingTouch(SeekBar seekBar) {
            EqInfo eqInfo = (EqInfo) EqActivity.this.viewModel.getEqInfoLiveData().d();
            if (eqInfo == null) {
                return;
            }
            EqActivity.this.viewModel.setDataToDevice(eqInfo.getEqPreset(), EqActivity.this.getEqViewData());
            EqActivity.this.viewModel.saveEqChecked(eqInfo.getEqPreset());
            EqActivity.this.viewModel.saveAllEqData(eqInfo.getEqPreset(), EqActivity.this.getEqViewData());
        }
    };
    private EqlistAdapter eqlistAdapter1;
    private EqlistAdapter eqlistAdapter2;
    List<EqInfo> mdata;
    List<EqInfo> mdata2;
    private EqViewModel viewModel;

    /* JADX INFO: renamed from: com.yscoco.kanha.ui.EqActivity$5, reason: invalid class name */
    public static /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset;

        static {
            int[] iArr = new int[EqPreset.values().length];
            $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset = iArr;
            try {
                iArr[EqPreset.NATURE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.ROCK_ROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.POP_MUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.CLASSIC_MUSIC.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.JAZZ.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.COUNTRY_MUSIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.Signature_Sound.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.Balance_Sound.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.CUSTOM1.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[EqPreset.CUSTOM2.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    private void enableEqAdjust(boolean z4) {
        Log.i("998899889988", String.valueOf(z4));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq1.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq2.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq3.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq4.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq5.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq6.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq7.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq8.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq9.setEnabled(z4);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq10.setEnabled(z4);
    }

    private int gainToProgress(float f) {
        return (int) (((f - (-10.0f)) / 20.0f) * 100.0f);
    }

    private String getEqPresetName(EqPreset eqPreset) {
        switch (AnonymousClass5.$SwitchMap$com$yscoco$kanha$constant$protocol$EqPreset[eqPreset.ordinal()]) {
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
                return getString(R.string.signature);
            case 8:
                return getString(R.string.Balance);
            case 9:
                return getString(R.string.custom_1);
            case 10:
                return getString(R.string.custom_2);
            default:
                return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public float[] getEqViewData() {
        return new float[]{progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq1.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq2.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq3.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq4.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq5.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq6.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq7.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq8.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq9.getProgress()), progressToGain(((ActivityEqBinding) this.binding).icEqAdjust.sbEq10.getProgress())};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initData$0(Boolean bool) {
        updateUi(bool.booleanValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initData$1(EqInfo eqInfo) {
        return eqInfo.getEqPreset() == EqPreset.CLASSIC_MUSIC;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$initData$2(EqInfo eqInfo) {
        return eqInfo.getEqPreset() == EqPreset.Signature_Sound || eqInfo.getEqPreset() == EqPreset.Balance_Sound;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initListener$3(View view) {
        finish();
    }

    private float progressToGain(int i3) {
        return (float) (((((double) i3) * 0.01d) * 20.0d) - 10.0d);
    }

    private void setEqView(float[] fArr) {
        LogUtil.info(this.TAG, "setEqView data =" + Arrays.toString(fArr));
        float[] fArr2 = new float[10];
        System.arraycopy(fArr, 0, fArr2, 0, Math.min(fArr.length, 10));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq1.setProgress(gainToProgress(fArr2[0]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq2.setProgress(gainToProgress(fArr2[1]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq3.setProgress(gainToProgress(fArr2[2]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq4.setProgress(gainToProgress(fArr2[3]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq5.setProgress(gainToProgress(fArr2[4]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq6.setProgress(gainToProgress(fArr2[5]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq7.setProgress(gainToProgress(fArr2[6]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq8.setProgress(gainToProgress(fArr2[7]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq9.setProgress(gainToProgress(fArr2[8]));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq10.setProgress(gainToProgress(fArr2[9]));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateEqUI(EqInfo eqInfo) {
        boolean z4;
        LogUtil.info(this.TAG, Arrays.toString(eqInfo.getGain()));
        EqPreset eqPreset = eqInfo.getEqPreset();
        this.eqPreset = eqPreset;
        if (eqPreset == EqPreset.CUSTOM1 || eqPreset == EqPreset.CUSTOM2) {
            LogUtil.info(this.TAG, "可滑动");
            enableEqAdjust(true);
            float[] gain = eqInfo.getGain();
            int length = gain.length;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    z4 = false;
                    break;
                } else {
                    if (gain[i3] != 0.0f) {
                        z4 = true;
                        break;
                    }
                    i3++;
                }
            }
            ((ActivityEqBinding) this.binding).eqRest.setAlpha(z4 ? 1.0f : 0.5f);
            ((ActivityEqBinding) this.binding).eqRest.setEnabled(z4);
            ((ActivityEqBinding) this.binding).tvReset2.setAlpha(z4 ? 1.0f : 0.5f);
            ((ActivityEqBinding) this.binding).tvReset2.setEnabled(z4);
        } else {
            enableEqAdjust(false);
        }
        for (EqInfo eqInfo2 : this.mdata) {
            if (eqInfo2.getEqPreset() == eqPreset) {
                eqInfo2.setSelect(true);
            } else {
                eqInfo2.setSelect(false);
            }
        }
        for (EqInfo eqInfo3 : this.mdata2) {
            if (eqInfo3.getEqPreset() == eqPreset) {
                eqInfo3.setSelect(true);
            } else {
                eqInfo3.setSelect(false);
            }
        }
        Log.i("99898998", this.mdata.toString());
        this.eqlistAdapter1.notifyDataSetChanged();
        this.eqlistAdapter2.notifyDataSetChanged();
        setEqView(eqInfo.getGain());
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
        final int i3 = 0;
        deviceViewModel.getConnectStateLiveData().e(this, new z(this) { // from class: com.yscoco.kanha.ui.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EqActivity f8204b;

            {
                this.f8204b = this;
            }

            @Override // androidx.lifecycle.z
            public final void onChanged(Object obj) {
                switch (i3) {
                    case 0:
                        this.f8204b.lambda$initData$0((Boolean) obj);
                        break;
                    default:
                        this.f8204b.updateEqUI((EqInfo) obj);
                        break;
                }
            }
        });
        EqViewModel eqViewModel = (EqViewModel) new u0(this).s(EqViewModel.class);
        this.viewModel = eqViewModel;
        final int i6 = 1;
        eqViewModel.getEqInfoLiveData().e(this, new z(this) { // from class: com.yscoco.kanha.ui.b

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            public final /* synthetic */ EqActivity f8204b;

            {
                this.f8204b = this;
            }

            @Override // androidx.lifecycle.z
            public final void onChanged(Object obj) {
                switch (i6) {
                    case 0:
                        this.f8204b.lambda$initData$0((Boolean) obj);
                        break;
                    default:
                        this.f8204b.updateEqUI((EqInfo) obj);
                        break;
                }
            }
        });
        this.mdata = new ArrayList();
        EqPreset[] eqPresetArrValues = EqPreset.values();
        for (EqPreset eqPreset : eqPresetArrValues) {
            Log.i("99998888", eqPreset.toString());
            EqInfo eqInfo = new EqInfo();
            eqInfo.setEqPreset(eqPreset);
            eqInfo.setName(getEqPresetName(eqPreset));
            if (!eqInfo.getName().equals(getString(R.string.custom_1)) && !eqInfo.getName().equals(getString(R.string.custom_2))) {
                this.mdata.add(eqInfo);
            }
        }
        this.mdata2 = new ArrayList();
        for (EqPreset eqPreset2 : eqPresetArrValues) {
            Log.i("99998888123", eqPreset2.toString());
            EqInfo eqInfo2 = new EqInfo();
            eqInfo2.setEqPreset(eqPreset2);
            eqInfo2.setName(getEqPresetName(eqPreset2));
            if (eqInfo2.getName().equals(getString(R.string.custom_1)) || eqInfo2.getName().equals(getString(R.string.custom_2))) {
                this.mdata2.add(eqInfo2);
            }
        }
        if (DeviceManager.getInstance().getCurrentProduct() == Product.BOOM_141) {
            final int i7 = 0;
            this.mdata.removeIf(new Predicate() { // from class: com.yscoco.kanha.ui.c
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    EqInfo eqInfo3 = (EqInfo) obj;
                    switch (i7) {
                        case 0:
                            return EqActivity.lambda$initData$1(eqInfo3);
                        default:
                            return EqActivity.lambda$initData$2(eqInfo3);
                    }
                }
            });
        }
        Product currentProduct = DeviceManager.getInstance().getCurrentProduct();
        if (currentProduct == null || !currentProduct.isSupportSignatureBalanceEq()) {
            final int i8 = 1;
            this.mdata.removeIf(new Predicate() { // from class: com.yscoco.kanha.ui.c
                @Override // java.util.function.Predicate
                public final boolean test(Object obj) {
                    EqInfo eqInfo3 = (EqInfo) obj;
                    switch (i8) {
                        case 0:
                            return EqActivity.lambda$initData$1(eqInfo3);
                        default:
                            return EqActivity.lambda$initData$2(eqInfo3);
                    }
                }
            });
        }
        this.eqlistAdapter2 = new EqlistAdapter(this.mdata2);
        Log.i("99998888", this.mdata.toString());
        EqlistAdapter eqlistAdapter = new EqlistAdapter(this.mdata);
        this.eqlistAdapter1 = eqlistAdapter;
        eqlistAdapter.setOnItemClickListener(new EqlistAdapter.OnItemClickListener() { // from class: com.yscoco.kanha.ui.EqActivity.2
            @Override // com.yscoco.kanha.ui.adapter.EqlistAdapter.OnItemClickListener
            public void onClick(EqPreset eqPreset3) {
                if (eqPreset3 != EqPreset.Signature_Sound && eqPreset3 != EqPreset.Balance_Sound) {
                    EqActivity.this.viewModel.setEq(eqPreset3);
                    return;
                }
                EqActivity.this.viewModel.saveEqChecked(eqPreset3);
                if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_211.getProductId() || DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.YT06_PRO.getProductId()) {
                    EqActivity.this.viewModel.setEQ3(eqPreset3);
                } else {
                    EqActivity.this.viewModel.setEq2(eqPreset3);
                }
            }
        });
        ((ActivityEqBinding) this.binding).recyclerViewPreset.setAdapter(this.eqlistAdapter1);
        ((ActivityEqBinding) this.binding).recyclerViewCustom.setAdapter(this.eqlistAdapter2);
        this.eqlistAdapter2.setOnItemClickListener(new EqlistAdapter.OnItemClickListener() { // from class: com.yscoco.kanha.ui.EqActivity.3
            @Override // com.yscoco.kanha.ui.adapter.EqlistAdapter.OnItemClickListener
            public void onClick(EqPreset eqPreset3) {
                EqActivity.this.eqPreset = eqPreset3;
                EqActivity.this.viewModel.saveEqChecked(eqPreset3);
                EqActivity.this.viewModel.setEq(eqPreset3);
            }
        });
        ((ActivityEqBinding) this.binding).llReset.setOnClickListener(new View.OnClickListener() { // from class: com.yscoco.kanha.ui.EqActivity.4
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (EqActivity.this.eqPreset == EqPreset.CUSTOM1 || EqActivity.this.eqPreset == EqPreset.CUSTOM2) {
                    float[] fArr = {0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f};
                    EqActivity.this.viewModel.setDataToDevice(EqActivity.this.eqPreset, fArr);
                    EqActivity.this.viewModel.saveEqChecked(EqActivity.this.eqPreset);
                    EqActivity.this.viewModel.saveAllEqData(EqActivity.this.eqPreset, fArr);
                }
            }
        });
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initListener() {
        ((ActivityEqBinding) this.binding).ivArrow.setOnClickListener(new com.google.android.material.textfield.a(4, this));
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq1.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq2.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq3.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq4.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq5.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq6.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq7.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq8.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq9.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
        ((ActivityEqBinding) this.binding).icEqAdjust.sbEq10.setOnSeekBarChangeListener(this.eqSeekBarChangeListener);
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public void initView() {
    }

    @Override // com.yscoco.kanha.ui.base.BaseActivity
    public ActivityEqBinding getViewBinding() {
        return ActivityEqBinding.inflate(getLayoutInflater());
    }
}
