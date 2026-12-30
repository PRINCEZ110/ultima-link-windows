package com.jieli.bluetooth.interfaces.rcsp.translation;

import com.jieli.bluetooth.bean.translation.AudioData;
import com.jieli.bluetooth.bean.translation.TranslationMode;

/* JADX INFO: loaded from: classes.dex */
public interface IAITranslationApi {
    boolean isWorking();

    void startTranslating(TranslationMode translationMode, AITranslationCallback aITranslationCallback);

    void stopTranslating();

    void writeAudio(AudioData audioData);
}
