package com.yscoco.kanha.viewmodel;

import androidx.lifecycle.n0;
import androidx.lifecycle.y;
import com.yscoco.kanha.constant.EqConstant;
import com.yscoco.kanha.constant.Product;
import com.yscoco.kanha.constant.protocol.EqPreset;
import com.yscoco.kanha.data.EqInfo;
import com.yscoco.kanha.database.entity.EqInfoEntity;
import com.yscoco.kanha.manager.DeviceManager;
import com.yscoco.kanha.model.EqModel;
import com.yscoco.kanha.model.EqModelImpl;

/* JADX INFO: loaded from: classes.dex */
public class EqViewModel extends n0 {
    private static final String TAG = "EqViewModel";
    private EqModel.IDataCallback<EqInfo> eqInfoListener;
    private y eqInfoLiveData;
    private final EqModel model = EqModelImpl.getInstance();

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getEqInfoLiveData$0(EqInfo eqInfo) {
        this.eqInfoLiveData.i(eqInfo);
    }

    public void getEqInfo() {
        this.model.getEqInfo();
    }

    public y getEqInfoLiveData() {
        if (this.eqInfoLiveData == null) {
            this.eqInfoLiveData = new y();
            EqModel.IDataCallback<EqInfo> iDataCallback = new EqModel.IDataCallback() { // from class: com.yscoco.kanha.viewmodel.b
                @Override // com.yscoco.kanha.model.EqModel.IDataCallback
                public final void onResult(Object obj) {
                    this.f8245a.lambda$getEqInfoLiveData$0((EqInfo) obj);
                }
            };
            this.eqInfoListener = iDataCallback;
            this.model.setEqInfoListener(iDataCallback);
            getEqInfo();
        }
        return this.eqInfoLiveData;
    }

    @Override // androidx.lifecycle.n0
    public void onCleared() {
        super.onCleared();
        EqModel.IDataCallback<EqInfo> iDataCallback = this.eqInfoListener;
        if (iDataCallback != null) {
            this.model.removeEqInfoListener(iDataCallback);
            this.eqInfoListener = null;
        }
        this.model.onClean();
    }

    public void saveAllEqData(EqPreset eqPreset, float[] fArr) {
        this.model.saveLastCheckedEqPreset(eqPreset);
        this.model.saveEqData(eqPreset, EqConstant.DEFAULT_FREQ, fArr);
    }

    public void saveEqChecked(EqPreset eqPreset) {
        this.model.saveLastCheckedEqPreset(eqPreset);
    }

    public void setDataToDevice(EqPreset eqPreset, float[] fArr) {
        this.model.setEqDataToDevice(EqConstant.DEFAULT_FREQ, fArr, eqPreset);
    }

    public void setEQ3(EqPreset eqPreset) {
        this.model.setEqData2(eqPreset);
    }

    public void setEq(final EqPreset eqPreset) {
        if (eqPreset.getValue() < 6) {
            this.model.setEqPreset(eqPreset);
        } else if (DeviceManager.getInstance().getCurrentDeviceInfo().getProductId() == Product.BOOM_211.getProductId()) {
            this.model.setEqPreset(eqPreset);
        } else {
            this.model.getEqData(eqPreset, new EqModel.IEqInfoEntityCallback() { // from class: com.yscoco.kanha.viewmodel.EqViewModel.1
                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onFail() {
                    EqViewModel.this.model.setEqDataToDevice(EqConstant.DEFAULT_FREQ, EqConstant.DEFAULT_GAIN, eqPreset);
                }

                @Override // com.yscoco.kanha.model.EqModel.IEqInfoEntityCallback
                public void onResult(EqInfoEntity eqInfoEntity) {
                    int length = EqConstant.DEFAULT_FREQ.length;
                    float[] fArr = new float[length];
                    for (int i3 = 0; i3 < length; i3++) {
                        fArr[i3] = eqInfoEntity.getGain().get(i3).floatValue();
                    }
                    EqViewModel.this.model.setEqDataToDevice(EqConstant.DEFAULT_FREQ, fArr, eqPreset);
                }
            });
        }
    }

    public void setEq2(EqPreset eqPreset) {
        this.model.setEqData(eqPreset);
    }
}
