package com.yscoco.kanha.model;

import com.yscoco.kanha.constant.protocol.EqPreset;
import com.yscoco.kanha.data.EqInfo;
import com.yscoco.kanha.database.entity.EqInfoEntity;

/* JADX INFO: loaded from: classes.dex */
public interface EqModel {

    public interface IDataCallback<T> {
        void onResult(T t6);
    }

    public interface IEqInfoEntityCallback {
        void onFail();

        void onResult(EqInfoEntity eqInfoEntity);
    }

    EqPreset getCheckedEqPreset();

    void getEqData(EqPreset eqPreset, IEqInfoEntityCallback iEqInfoEntityCallback);

    void getEqDataFromDevice();

    void getEqInfo();

    void onClean();

    void removeEqInfoListener(IDataCallback<EqInfo> iDataCallback);

    void saveEqData(EqPreset eqPreset, int[] iArr, float[] fArr);

    void saveLastCheckedEqPreset(EqPreset eqPreset);

    void setEqData(EqPreset eqPreset);

    void setEqData2(EqPreset eqPreset);

    void setEqDataToDevice(int[] iArr, float[] fArr, EqPreset eqPreset);

    void setEqInfoListener(IDataCallback<EqInfo> iDataCallback);

    void setEqPreset(EqPreset eqPreset);
}
