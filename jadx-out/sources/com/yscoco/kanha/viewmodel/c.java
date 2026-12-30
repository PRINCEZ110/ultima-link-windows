package com.yscoco.kanha.viewmodel;

import com.yscoco.kanha.data.UiInfo;
import com.yscoco.kanha.data.UiInfoBT;
import com.yscoco.kanha.model.KeySettingModel;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class c implements KeySettingModel.IDataListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8246a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ KeySettingViewModel f8247b;

    public /* synthetic */ c(KeySettingViewModel keySettingViewModel, int i3) {
        this.f8246a = i3;
        this.f8247b = keySettingViewModel;
    }

    @Override // com.yscoco.kanha.model.KeySettingModel.IDataListener
    public final void onResult(Object obj) {
        switch (this.f8246a) {
            case 0:
                this.f8247b.lambda$getUiInfoLiveData$0((UiInfo) obj);
                break;
            case 1:
                this.f8247b.lambda$getUiInfoCaseBTLiveData$2((UiInfoBT) obj);
                break;
            default:
                this.f8247b.lambda$getUiInfoBTLiveData$1((UiInfoBT) obj);
                break;
        }
    }
}
