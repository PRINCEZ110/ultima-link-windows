package com.jieli.bluetooth.interfaces.rcsp.translation;

import android.bluetooth.BluetoothDevice;
import com.jieli.bluetooth.bean.translation.AudioData;
import com.jieli.bluetooth.bean.translation.TranslationMode;
import com.jieli.bluetooth.interfaces.rcsp.callback.OnRcspActionCallback;

/* JADX INFO: loaded from: classes.dex */
public interface ITranslationOp {
    void addTranslationCallback(TranslationCallback translationCallback);

    void destroy();

    void enterMode(TranslationMode translationMode, TranslationCallback translationCallback);

    void exitMode(OnRcspActionCallback<Integer> onRcspActionCallback);

    BluetoothDevice getDevice();

    TranslationMode getTranslationMode();

    boolean isInit();

    boolean isSupportCallTranslationWithStereo();

    boolean isSupportTranslation();

    boolean isUseA2DPPlay();

    boolean isWorking();

    void removeTranslationCallback(TranslationCallback translationCallback);

    void requestTranslationMode(OnRcspActionCallback<TranslationMode> onRcspActionCallback);

    void writeAudioData(AudioData audioData, OnRcspActionCallback<Boolean> onRcspActionCallback);
}
